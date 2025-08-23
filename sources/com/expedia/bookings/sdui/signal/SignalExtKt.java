package com.expedia.bookings.sdui.signal;

import com.expedia.bookings.data.sdui.trips.SDUITripsSignal;
import com.expedia.bookings.data.sdui.trips.SDUITripsSignalType;
import kotlin.EnumC7537d0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Signal;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignalExt.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "Lc53/x;", "toSignal", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;)Lc53/x;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalType;", "Lc53/d0;", "toSignalType", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalType;)Lc53/d0;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SignalExtKt {

    /* compiled from: SignalExt.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SDUITripsSignalType.values().length];
            try {
                iArr[SDUITripsSignalType.UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SDUITripsSignalType.REMOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final Signal toSignal(@NotNull SDUITripsSignal sDUITripsSignal) {
        Intrinsics.checkNotNullParameter(sDUITripsSignal, "<this>");
        return new Signal(toSignalType(sDUITripsSignal.getType()), sDUITripsSignal.getReference());
    }

    @NotNull
    public static final EnumC7537d0 toSignalType(@NotNull SDUITripsSignalType sDUITripsSignalType) {
        Intrinsics.checkNotNullParameter(sDUITripsSignalType, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[sDUITripsSignalType.ordinal()];
        if (i14 == 1) {
            return EnumC7537d0.f38850d;
        }
        if (i14 == 2) {
            return EnumC7537d0.f38851e;
        }
        throw new NoWhenBranchMatchedException();
    }
}
