package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.us3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsBadge.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/us3;", "Lcom/expedia/bookings/data/sdui/SDUITripsBadgeTheme;", "toSDUITripsBadgeTheme", "(Lmd0/us3;)Lcom/expedia/bookings/data/sdui/SDUITripsBadgeTheme;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsBadgeKt {

    /* compiled from: SDUITripsBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[us3.values().length];
            try {
                iArr[us3.f202440g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[us3.f202441h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[us3.f202442i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[us3.f202443j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[us3.f202444k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[us3.f202445l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[us3.f202447n.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[us3.f202448o.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[us3.f202446m.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final SDUITripsBadgeTheme toSDUITripsBadgeTheme(@NotNull us3 us3Var) {
        Intrinsics.checkNotNullParameter(us3Var, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[us3Var.ordinal()]) {
            case 1:
                return SDUITripsBadgeTheme.LOYALTY_HIGH_TIER;
            case 2:
                return SDUITripsBadgeTheme.LOYALTY_LOW_TIER;
            case 3:
                return SDUITripsBadgeTheme.LOYALTY_MIDDLE_TIER;
            case 4:
                return SDUITripsBadgeTheme.SAVED;
            case 5:
                return SDUITripsBadgeTheme.STATUS_NEGATIVE;
            case 6:
                return SDUITripsBadgeTheme.STATUS_POSITIVE;
            case 7:
                return SDUITripsBadgeTheme.VIP;
            case 8:
                return SDUITripsBadgeTheme.UNKNOWN;
            case 9:
                return SDUITripsBadgeTheme.UTILITY_STANDARD;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
