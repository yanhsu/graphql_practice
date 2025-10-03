package com.ujfang111.jcconf2025.demo.common.mask;

public class Last4Mask implements MaskingStrategy {
    @Override
    public String mask(String input) {
        if (input == null) return null;
        int n = input.length();
        if (n == 0) return "";
        if (n <= 4) return "*".repeat(n);

        String last4 = input.substring(n - 4);
        return "*".repeat(n - 4) + last4;
    }
}

