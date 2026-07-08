package com.p2p.model.user;

import com.p2p.model.enumtype.Role;

public class Lender extends User {
    public Lender(String id, String name, String email) {
        super(id, name, email, Role.LENDER);
    }
}
