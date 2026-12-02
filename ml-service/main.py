from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field
from typing import List
import os, glob, joblib
import numpy as np
from sklearn.linear_model import LinearRegression
from sklearn.metrics import mean_absolute_error, mean_squared_error

app = FastAPI(title="Smart Inventory Demand Prediction API", version="1.0.0")
MODEL_DIR = os.environ.get("MODEL_DIR", os.path.join(os.path.dirname(__file__), "models"))
METRICS_FILE = os.path.join(MODEL_DIR, "metrics.joblib")
os.makedirs(MODEL_DIR, exist_ok=True)

class PredictRequest(BaseModel):
    product_id: int
    horizon_days: int = Field(default=30, ge=1, le=365)
    history: List[float] = []
    current_inventory: int = 0
    category: str = ""

@app.get("/api/ml/health")
def health():
    return {"status": "UP", "model_ready": len(glob.glob(os.path.join(MODEL_DIR, "*.joblib"))) > 0}

@app.get("/api/ml/model/metrics")
def metrics():
    if not os.path.exists(METRICS_FILE):
        return {"status": "NOT_TRAINED", "mae": None, "rmse": None, "mape": None}
    return joblib.load(METRICS_FILE)

@app.post("/api/ml/train")
def train(payload: dict):
    history = payload.get("history", [])
    if len(history) < 14:
        return {"status": "INSUFFICIENT_DATA", "message": "At least 14 observations are required"}
    y = np.array(history, dtype=float)
    x = np.arange(len(y)).reshape(-1, 1)
    split = max(1, int(len(y) * 0.8))
    model = LinearRegression().fit(x[:split], y[:split])
    predicted = model.predict(x[split:])
    actual = y[split:]
    mae = float(mean_absolute_error(actual, predicted))
    rmse = float(mean_squared_error(actual, predicted) ** 0.5)
    mask = actual != 0
    mape = float(np.mean(np.abs((actual[mask]-predicted[mask])/actual[mask]))*100) if mask.any() else None
    joblib.dump(model, os.path.join(MODEL_DIR, "demand_model.joblib"))
    result = {"status": "TRAINED", "algorithm": "LinearRegression", "mae": mae, "rmse": rmse, "mape": mape}
    joblib.dump(result, METRICS_FILE)
    return result

@app.post("/api/ml/predict")
def predict(payload: PredictRequest):
    model_path = os.path.join(MODEL_DIR, "demand_model.joblib")
    if not payload.history or len(payload.history) < 14:
        return {"predicted_quantity": None, "status": "UNRELIABLE", "reason": "Insufficient historical sales data"}
    if not os.path.exists(model_path):
        train({"history": payload.history})
    model = joblib.load(model_path)
    end = len(payload.history) + payload.horizon_days
    prediction = model.predict(np.array([[end]]))[0] * payload.horizon_days
    if prediction < 0:
        prediction = 0
    return {"predicted_quantity": round(float(prediction), 2), "status": "ESTIMATED", "horizon_days": payload.horizon_days}

@app.post("/api/ml/predict/batch")
def predict_batch(payload: dict):
    items = payload.get("items", [])
    return [predict(PredictRequest(**item)) for item in items]
