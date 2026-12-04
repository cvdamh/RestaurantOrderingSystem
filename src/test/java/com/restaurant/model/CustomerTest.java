
package com.restaurant.model;

import com.restaurant.exception.InvalidCustomerException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Test
    void shouldCreateCustomerSuccessfully() {
        Customer customer = new Customer(
                "C001",
                "John",
                "john@example.com"
        );

        assertEquals("C001", customer.getId());
        assertEquals("John", customer.getName());
        assertEquals("john@example.com", customer.getEmail());
    }

    @Test
    void shouldRejectEmptyCustomerId() {
        assertThrows(
                InvalidCustomerException.class,
                () -> new Customer("", "John", "john@example.com")
        );
    }

    @Test
    void shouldRejectNullCustomerId() {
        assertThrows(
                InvalidCustomerException.class,
                () -> new Customer(null, "John", "john@example.com")
        );
    }

    @Test
    void shouldRejectEmptyCustomerName() {
        assertThrows(
                InvalidCustomerException.class,
                () -> new Customer("C001", "", "john@example.com")
        );
    }

    @Test
    void shouldRejectInvalidEmail() {
        assertThrows(
                InvalidCustomerException.class,
                () -> new Customer("C001", "John", "invalid-email")
        );
    }

    @Test
    void shouldRejectNullEmail() {
        assertThrows(
                InvalidCustomerException.class,
                () -> new Customer("C001", "John", null)
        );
    }
}
