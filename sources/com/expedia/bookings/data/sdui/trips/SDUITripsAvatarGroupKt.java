package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.rs3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsAvatarGroup.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/rs3;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarSizeType;", "toSDUITripsAvatarSizeType", "(Lmd0/rs3;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarSizeType;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsAvatarGroupKt {

    /* compiled from: SDUITripsAvatarGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[rs3.values().length];
            try {
                iArr[rs3.f199371j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[rs3.f199370i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[rs3.f199369h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[rs3.f199368g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[rs3.f199372k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final SDUITripsAvatarSizeType toSDUITripsAvatarSizeType(@NotNull rs3 rs3Var) {
        Intrinsics.checkNotNullParameter(rs3Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[rs3Var.ordinal()];
        if (i14 == 1) {
            return SDUITripsAvatarSizeType.SMALL;
        }
        if (i14 == 2) {
            return SDUITripsAvatarSizeType.MEDIUM;
        }
        if (i14 == 3) {
            return SDUITripsAvatarSizeType.LARGE;
        }
        if (i14 == 4) {
            return SDUITripsAvatarSizeType.EXTRA_LARGE;
        }
        if (i14 == 5) {
            return SDUITripsAvatarSizeType.UNKNOWN__;
        }
        throw new NoWhenBranchMatchedException();
    }
}
