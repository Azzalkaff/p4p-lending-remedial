package com.p2p.model.user;

import com.p2p.model.enumtype.Role;

public class Borrower extends User {
    public Borrower(String id, String name, String email) {
        super(id, name, email, Role.BORROWER);
    }
}
