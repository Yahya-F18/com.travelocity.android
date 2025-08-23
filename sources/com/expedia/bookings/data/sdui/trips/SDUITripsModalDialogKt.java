package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.vu3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsModalDialog.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/vu3;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonLayout;", "toSDUITripsDialogButtonLayout", "(Lmd0/vu3;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonLayout;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsModalDialogKt {

    /* compiled from: SDUITripsModalDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[vu3.values().length];
            try {
                iArr[vu3.f205056g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vu3.f205057h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vu3.f205058i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final SDUITripsDialogButtonLayout toSDUITripsDialogButtonLayout(@NotNull vu3 vu3Var) {
        Intrinsics.checkNotNullParameter(vu3Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[vu3Var.ordinal()];
        if (i14 == 1) {
            return SDUITripsDialogButtonLayout.INLINE;
        }
        if (i14 == 2) {
            return SDUITripsDialogButtonLayout.STACKED;
        }
        if (i14 == 3) {
            return SDUITripsDialogButtonLayout.NONE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
