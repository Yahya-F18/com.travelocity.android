package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.o14;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsEmitSignal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/o14;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPairKey;", "toSDUITripsSignalPairKey", "(Lmd0/o14;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalPairKey;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsEmitSignalKt {

    /* compiled from: SDUITripsEmitSignal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[o14.values().length];
            try {
                iArr[o14.f196757g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o14.f196758h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o14.f196759i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final SDUITripsSignalPairKey toSDUITripsSignalPairKey(@NotNull o14 o14Var) {
        Intrinsics.checkNotNullParameter(o14Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[o14Var.ordinal()];
        if (i14 == 1) {
            return SDUITripsSignalPairKey.PRIMARY;
        }
        if (i14 == 2) {
            return SDUITripsSignalPairKey.SECONDARY;
        }
        if (i14 == 3) {
            return SDUITripsSignalPairKey.STATUS;
        }
        throw new IllegalStateException("Unknown trips signal type returned.");
    }
}
