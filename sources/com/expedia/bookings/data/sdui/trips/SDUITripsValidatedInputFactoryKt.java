package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.pw3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsValidatedInputFactory.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/pw3;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsInputType;", "toSDUITripsInputType", "(Lmd0/pw3;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsInputType;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsValidatedInputFactoryKt {

    /* compiled from: SDUITripsValidatedInputFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[pw3.values().length];
            try {
                iArr[pw3.f197995g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pw3.f197996h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[pw3.f197997i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final SDUITripsInputType toSDUITripsInputType(@NotNull pw3 pw3Var) {
        Intrinsics.checkNotNullParameter(pw3Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[pw3Var.ordinal()];
        if (i14 == 1) {
            return SDUITripsInputType.MULTIPLE;
        }
        if (i14 == 2) {
            return SDUITripsInputType.SINGLE;
        }
        if (i14 == 3) {
            return SDUITripsInputType.SINGLE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
