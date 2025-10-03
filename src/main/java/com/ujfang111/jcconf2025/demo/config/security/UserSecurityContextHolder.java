package com.ujfang111.jcconf2025.demo.config.security;

import java.util.List;

public class UserSecurityContextHolder {

    private final List<String> regions;

    private UserSecurityContextHolder(List<String> regions) {
        this.regions = regions;
    }

    public static UserSecurityContextHolder getContext() {
        // 🔹 Demo: always return a fake user with fixed regions
        return new UserSecurityContextHolder(List.of("East Wing"));
    }

    /**
     * Example: allowed regions of the current user.
     */
    public List<String> regions() {
        return regions;
    }
}
