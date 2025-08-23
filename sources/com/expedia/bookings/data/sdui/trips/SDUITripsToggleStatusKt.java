package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.e24;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsToggleStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lmd0/e24;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus;", "toSDUITripsToggleStatus", "(Lmd0/e24;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus;", "toTripsToggleStatus", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus;)Lmd0/e24;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsToggleStatusKt {

    /* compiled from: SDUITripsToggleStatus.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[e24.values().length];
            try {
                iArr[e24.f190185g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e24.f190186h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e24.f190187i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SDUITripsToggleStatus.values().length];
            try {
                iArr2[SDUITripsToggleStatus.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SDUITripsToggleStatus.ENABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SDUITripsToggleStatus.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public static final SDUITripsToggleStatus toSDUITripsToggleStatus(@NotNull e24 e24Var) {
        Intrinsics.checkNotNullParameter(e24Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[e24Var.ordinal()];
        if (i14 == 1) {
            return SDUITripsToggleStatus.DISABLED;
        }
        if (i14 == 2) {
            return SDUITripsToggleStatus.ENABLED;
        }
        if (i14 == 3) {
            return SDUITripsToggleStatus.UNKNOWN;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final e24 toTripsToggleStatus(@NotNull SDUITripsToggleStatus sDUITripsToggleStatus) {
        Intrinsics.checkNotNullParameter(sDUITripsToggleStatus, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$1[sDUITripsToggleStatus.ordinal()];
        if (i14 == 1) {
            return e24.f190185g;
        }
        if (i14 == 2) {
            return e24.f190186h;
        }
        if (i14 == 3) {
            return e24.f190187i;
        }
        throw new NoWhenBranchMatchedException();
    }
}
