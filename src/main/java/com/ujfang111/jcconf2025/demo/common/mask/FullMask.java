package com.ujfang111.jcconf2025.demo.common.mask;

public class FullMask implements MaskingStrategy {
    @Override
    public String mask(String input) {
        if (input == null) return null;
        if (input.isEmpty()) return "";
        return "*".repeat(input.length());
    }
}
