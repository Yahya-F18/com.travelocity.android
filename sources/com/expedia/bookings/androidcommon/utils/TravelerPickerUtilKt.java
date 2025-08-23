package com.expedia.bookings.androidcommon.utils;

import kotlin.Metadata;

/* compiled from: TravelerPickerUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u001a&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001\u001a&\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001\u001a\u0016\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001\u001a\u001e\u0010\f\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"FLIGHTS_MAX_GUESTS", "", "MAX_UNDER_18", "tooManyInSeat", "", "isInLap", "infant", "adult", "youth", "tooManyInLap", "tooManyTravellers", "child", "tooManyUnder18Travellers", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TravelerPickerUtilKt {
    public static final int FLIGHTS_MAX_GUESTS = 6;
    public static final int MAX_UNDER_18 = 4;

    public static final boolean tooManyInLap(boolean z14, int i14, int i15, int i16) {
        return z14 && i14 > i15 + i16;
    }

    public static final boolean tooManyInSeat(boolean z14, int i14, int i15, int i16) {
        return !z14 && i14 > 2 && i15 + i16 == 1;
    }

    public static final boolean tooManyTravellers(int i14, int i15) {
        return i14 + i15 > 6;
    }

    public static final boolean tooManyUnder18Travellers(int i14, int i15, int i16) {
        return (i14 + i15) + i16 > 4;
    }
}
