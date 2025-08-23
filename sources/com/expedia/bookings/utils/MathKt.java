package com.expedia.bookings.utils;

import kotlin.Metadata;

/* compiled from: math.kt */
@Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a.\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001¨\u0006\u0007"}, m122960d2 = {"scaleValueToRange", "", "oldMin", "oldMax", "newMin", "newMax", "value", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MathKt {
    public static final float scaleValueToRange(float f14, float f15, float f16, float f17, float f18) {
        float f19 = f15 - f14;
        if (f19 == 0.0f) {
            return 0.0f;
        }
        return (((f18 - f14) * (f17 - f16)) / f19) + f16;
    }
}
