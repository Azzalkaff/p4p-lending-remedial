package com.p2p.model.user;

import com.p2p.model.enumtype.Role;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testBorrowerCreation() {
        User borrower = new Borrower("U001", "Budi", "budi@mail.com");
        assertEquals("U001", borrower.getId());
        assertEquals("Budi", borrower.getName());
        assertEquals("budi@mail.com", borrower.getEmail());
        assertEquals(Role.BORROWER, borrower.getRole());
    }

    @Test
    void testLenderCreation() {
        User lender = new Lender("U002", "Siti", "siti@mail.com");
        assertEquals("U002", lender.getId());
        assertEquals("Siti", lender.getName());
        assertEquals("siti@mail.com", lender.getEmail());
        assertEquals(Role.LENDER, lender.getRole());
    }

    @Test
    void testAdminCreation() {
        User admin = new Admin("A001", "Admin1", "admin@mail.com");
        assertEquals("A001", admin.getId());
        assertEquals("Admin1", admin.getName());
        assertEquals("admin@mail.com", admin.getEmail());
        assertEquals(Role.ADMIN, admin.getRole());
    }
}
