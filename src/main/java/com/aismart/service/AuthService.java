package com.aismart.service;
import com.aismart.entity.User; import com.aismart.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository users; private final BCryptPasswordEncoder encoder;
    public AuthService(UserRepository users){this.users=users;this.encoder=new BCryptPasswordEncoder();}
    public User register(User user){
        if(users.findByUsername(user.getUsername()).isPresent()) throw new IllegalArgumentException("Username already exists");
        user.setPassword(encoder.encode(user.getPassword())); if(user.getRole()==null)user.setRole(User.Role.STAFF);
        return users.save(user);
    }
}
