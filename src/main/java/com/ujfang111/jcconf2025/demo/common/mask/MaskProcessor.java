package com.ujfang111.jcconf2025.demo.common.mask;


import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public final class MaskProcessor {

    private static final Map<MaskType, MaskingStrategy> STRATEGIES;

    static {
        EnumMap<MaskType, MaskingStrategy> m = new EnumMap<>(MaskType.class);
        m.put(MaskType.PARTIAL, new PartialMask());
        m.put(MaskType.FULL, new FullMask());
        m.put(MaskType.LAST4, new Last4Mask());
        STRATEGIES = Collections.unmodifiableMap(m);
    }

    private MaskProcessor() {}

    public static String process(String field, MaskType maskType) {
        if (field == null) return null;
        if (maskType == null || maskType == MaskType.NONE) return field;

        MaskingStrategy s = STRATEGIES.get(maskType);
        if (s == null) return field;
        return s.mask(field);
    }
}
