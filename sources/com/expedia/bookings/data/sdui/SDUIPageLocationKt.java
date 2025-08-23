package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIPageLocation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/zl2;", "Lcom/expedia/bookings/data/sdui/SDUIPageLocation;", "toSDUIPageLocation", "(Lmd0/zl2;)Lcom/expedia/bookings/data/sdui/SDUIPageLocation;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIPageLocationKt {

    /* compiled from: SDUIPageLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[zl2.values().length];
            try {
                iArr[zl2.f207712h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zl2.f207713i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[zl2.f207714j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[zl2.f207715k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[zl2.f207716l.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[zl2.f207717m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[zl2.f207720p.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[zl2.f207721q.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[zl2.f207722r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[zl2.f207723s.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[zl2.f207724t.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[zl2.f207718n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final SDUIPageLocation toSDUIPageLocation(@NotNull zl2 zl2Var) {
        Intrinsics.checkNotNullParameter(zl2Var, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[zl2Var.ordinal()]) {
            case 1:
                return SDUIPageLocation.CHECKOUT;
            case 2:
                return SDUIPageLocation.CHECKOUT_ERROR;
            case 3:
                return SDUIPageLocation.CONFIRMATION;
            case 4:
                return SDUIPageLocation.DETAILS;
            case 5:
                return SDUIPageLocation.ENTRY;
            case 6:
                return SDUIPageLocation.FEATURES;
            case 7:
                return SDUIPageLocation.PAYMENT_ERROR;
            case 8:
                return SDUIPageLocation.POST_BOOKING;
            case 9:
                return SDUIPageLocation.SEARCH_RESULTS;
            case 10:
                return SDUIPageLocation.SYSTEM;
            case 11:
                return SDUIPageLocation.USER;
            case 12:
                return SDUIPageLocation.INSURANCE_DETAILS;
            default:
                return SDUIPageLocation.UNKNOWN;
        }
    }
}
