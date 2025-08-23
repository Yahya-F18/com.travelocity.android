package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.zt3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsContent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/zt3;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;", "toSDUITripsContentTheme", "(Lmd0/zt3;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsContentTheme;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsContentKt {

    /* compiled from: SDUITripsContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[zt3.values().length];
            try {
                iArr[zt3.f207865g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zt3.f207866h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[zt3.f207867i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[zt3.f207868j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[zt3.f207869k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final SDUITripsContentTheme toSDUITripsContentTheme(@NotNull zt3 zt3Var) {
        Intrinsics.checkNotNullParameter(zt3Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[zt3Var.ordinal()];
        if (i14 == 1) {
            return SDUITripsContentTheme.BULLETS;
        }
        if (i14 == 2) {
            return SDUITripsContentTheme.NO_BULLETS;
        }
        if (i14 == 3) {
            return SDUITripsContentTheme.ORDERED;
        }
        if (i14 == 4) {
            return SDUITripsContentTheme.PARAGRAPH;
        }
        if (i14 == 5) {
            return SDUITripsContentTheme.PARAGRAPH;
        }
        throw new NoWhenBranchMatchedException();
    }
}
