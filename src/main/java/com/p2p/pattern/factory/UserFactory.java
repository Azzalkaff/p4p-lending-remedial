package com.p2p.pattern.factory;

import com.p2p.model.enumtype.Role;
import com.p2p.model.user.Admin;
import com.p2p.model.user.Borrower;
import com.p2p.model.user.Lender;
import com.p2p.model.user.User;

/**
 * Factory class for creating User objects.
 * 
 * WHY FACTORY PATTERN?
 * This pattern is chosen to abstract the complex instantiation logic of different user roles 
 * (Borrower, Lender, Admin) away from the client code. Instead of the client using 'new Borrower()' 
 * or 'new Lender()' everywhere and checking enums, the factory centralizes object creation, 
 * making the codebase open for extension if new roles are added in the future (Open-Closed Principle).
 */
public class UserFactory {

    private UserFactory() {
        // Prevent instantiation
    }

    public static User createUser(Role role, String id, String name, String email) {
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }
        
        switch (role) {
            case BORROWER:
                return new Borrower(id, name, email);
            case LENDER:
                return new Lender(id, name, email);
            case ADMIN:
                return new Admin(id, name, email);
            default:
                throw new IllegalArgumentException("Unknown role: " + role);
        }
    }
}
