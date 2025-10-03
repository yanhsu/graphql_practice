package com.ujfang111.jcconf2025.demo.common.mask;

public class PartialMask implements MaskingStrategy {

    private final int keepHead;
    private final int keepTail;

    public PartialMask() {
        this(1, 1); // 預設保留前1後1
    }

    public PartialMask(int keepHead, int keepTail) {
        this.keepHead = Math.max(0, keepHead);
        this.keepTail = Math.max(0, keepTail);
    }

    @Override
    public String mask(String input) {
        if (input == null) return null;
        int n = input.length();
        if (n == 0) return "";

        if (n <= keepHead + keepTail) {
            // 太短的字串：只保留第一個，其他遮掉
            return input.charAt(0) + "*".repeat(n - 1);
        }

        String head = input.substring(0, keepHead);
        String tail = input.substring(n - keepTail);
        String masked = "*".repeat(n - keepHead - keepTail);
        return head + masked + tail;
    }
}

