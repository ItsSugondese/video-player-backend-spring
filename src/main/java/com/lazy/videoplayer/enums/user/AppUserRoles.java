package com.lazy.videoplayer.enums.user;

import lombok.Getter;

@Getter
public enum AppUserRoles {
    ROLE_SUPER_ADMIN("OWNER", "Is the one owning the software.", UserType.ADMIN), // owner
    ROLE_ADMIN("ADMIN", "Has highest level of access.", UserType.ADMIN), // worker
    ROLE_CUSTOMER("CUSTOMER", "Is the one buying the product.", UserType.CUSTOMER), // worker
    ROLE_ORDER_TAKER("ORDER_TAKER", "Is responsible for looking after user order.", UserType.EMPLOYEE), // observer
    ROLE_ORDER_HANDLER("ORDER_HANDLER", "Is responsible for stamping stuff.", UserType.EMPLOYEE),
    ROLE_ORDER_SENDER("ORDER_SENDER", "Is responsible for sending order.", UserType.EMPLOYEE),
    ROLE_ORDER_TRACKER("ORDER_TRACKER", "Is responsible for tracking order.", UserType.EMPLOYEE);


    AppUserRoles(String name, String description, UserType userType) {
        this.name = name;
        this.description = description;
        this.userType = userType;
    }

    private final String name;
    private final String description;
    private final UserType userType;
}
