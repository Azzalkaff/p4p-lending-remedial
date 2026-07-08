package com.p2p.model.user;

import com.p2p.model.enumtype.Role;
import com.p2p.util.ValidationUtils;

public abstract class User {
    private String id;
    private String name;
    private String email;
    private Role role;

    public User(String id, String name, String email, Role role) {
        ValidationUtils.validateStringNotBlank(id, "User ID");
        ValidationUtils.validateStringNotBlank(name, "Name");
        ValidationUtils.validateEmail(email);
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }

        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }
}
