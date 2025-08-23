package com.expedia.bookings.shaketoreport;

import android.hardware.SensorEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccelerometerHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/AccelerometerHelper;", "", "<init>", "()V", "isValidEvent", "", "sensorEvent", "Landroid/hardware/SensorEvent;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AccelerometerHelper {
    public static final int $stable = 0;

    public final boolean isValidEvent(@NotNull SensorEvent sensorEvent) {
        Intrinsics.checkNotNullParameter(sensorEvent, "sensorEvent");
        float fAbs = Math.abs(sensorEvent.values[0]);
        float fAbs2 = Math.abs(sensorEvent.values[1]);
        float fAbs3 = Math.abs(sensorEvent.values[2]);
        float fM123968f = C41123b.m123968f(fAbs, C41123b.m123968f(fAbs2, fAbs3));
        float f14 = ((fAbs + fAbs2) + fAbs3) - fM123968f;
        float f15 = fAbs / 9.80665f;
        float f16 = fAbs2 / 9.80665f;
        float f17 = fAbs3 / 9.80665f;
        return Math.sqrt((double) (((f15 * f15) + (f16 * f16)) + (f17 * f17))) > 2.799999952316284d && f14 / fM123968f > 0.5f;
    }
}
