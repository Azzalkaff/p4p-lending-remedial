package com.p2p.model.user;

import com.p2p.model.enumtype.Role;

public class Admin extends User {
    public Admin(String id, String name, String email) {
        super(id, name, email, Role.ADMIN);
    }
}
