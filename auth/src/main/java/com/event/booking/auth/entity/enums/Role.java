package com.event.booking.auth.entity.enums;

public enum Role {
    USER,
    ORGANIZER,
    ADMIN;

    public static Role fromValue(String value) {
        for (Role role : Role.values()) {
            if (role.name().equalsIgnoreCase(value)) {
                return role;
            }
        }
        throw new IllegalArgumentException("Invalid role: " + value);
    }
}
