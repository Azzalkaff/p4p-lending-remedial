package com.p2p.pattern.factory;

import com.p2p.model.enumtype.Role;
import com.p2p.model.user.Admin;
import com.p2p.model.user.Borrower;
import com.p2p.model.user.Lender;
import com.p2p.model.user.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserFactoryTest {

    @Test
    void testCreateBorrower() {
        User user = UserFactory.createUser(Role.BORROWER, "U1", "Budi", "budi@mail.com");
        assertTrue(user instanceof Borrower);
        assertEquals(Role.BORROWER, user.getRole());
    }

    @Test
    void testCreateLender() {
        User user = UserFactory.createUser(Role.LENDER, "U2", "Siti", "siti@mail.com");
        assertTrue(user instanceof Lender);
        assertEquals(Role.LENDER, user.getRole());
    }

    @Test
    void testCreateAdmin() {
        User user = UserFactory.createUser(Role.ADMIN, "A1", "Admin1", "admin@mail.com");
        assertTrue(user instanceof Admin);
        assertEquals(Role.ADMIN, user.getRole());
    }
}
