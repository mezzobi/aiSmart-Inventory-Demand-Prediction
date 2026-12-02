package com.aismart.entity;

import jakarta.persistence.*;

@Entity @Table(name="users")
public class User {
    public enum Role { ADMIN, INVENTORY_MANAGER, STAFF }
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(unique=true, nullable=false) private String username;
    @Column(unique=true, nullable=false) private String email;
    @Column(nullable=false) private String password;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role=Role.STAFF;
    private String fullName;
    private boolean enabled=true;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getUsername(){return username;} public void setUsername(String v){username=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
    public Role getRole(){return role;} public void setRole(Role v){role=v;}
    public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public boolean isEnabled(){return enabled;} public void setEnabled(boolean v){enabled=v;}
}
