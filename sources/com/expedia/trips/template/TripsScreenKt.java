package com.expedia.trips.template;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import md0.z04;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0007\u001a\u00020\u0000*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lcom/expedia/trips/template/TripsScreen;", "Lmd0/z04;", "toGraphTripsScreen", "(Lcom/expedia/trips/template/TripsScreen;)Lmd0/z04;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "getScreen", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Lcom/expedia/trips/template/TripsScreen;", "screen", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsScreenKt {

    /* compiled from: TripsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripsScreen.values().length];
            try {
                iArr[TripsScreen.TRIP_OVERVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripsScreen.TRIP_ITEM_DETAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripsScreen.TRIP_ASSIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TripsScreen.TRIP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TripsScreen.TRIP_PENDING_INVITE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TripsScreen.TRIP_RIDE_SHARE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final TripsScreen getScreen(@NotNull TripsViewArgs tripsViewArgs) {
        Intrinsics.checkNotNullParameter(tripsViewArgs, "<this>");
        if (tripsViewArgs instanceof TripsViewArgs.Overview) {
            return TripsScreen.TRIP_OVERVIEW;
        }
        if (tripsViewArgs instanceof TripsViewArgs.ItemDetails) {
            return TripsScreen.TRIP_ITEM_DETAILS;
        }
        if (tripsViewArgs instanceof TripsViewArgs.TripAssist) {
            return TripsScreen.TRIP_ASSIST;
        }
        if (tripsViewArgs instanceof TripsViewArgs.Trips) {
            return TripsScreen.TRIP_LIST;
        }
        if (tripsViewArgs instanceof TripsViewArgs.Invite) {
            return TripsScreen.TRIP_PENDING_INVITE;
        }
        if (tripsViewArgs instanceof TripsViewArgs.RideShare) {
            return TripsScreen.TRIP_RIDE_SHARE;
        }
        throw new UnsupportedOperationException(tripsViewArgs.getClass().getSimpleName() + " is not supported by Trips Template View");
    }

    @NotNull
    public static final z04 toGraphTripsScreen(@NotNull TripsScreen tripsScreen) {
        Intrinsics.checkNotNullParameter(tripsScreen, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[tripsScreen.ordinal()]) {
            case 1:
                return z04.f207347s;
            case 2:
                return z04.f207340l;
            case 3:
                return z04.f207337i;
            case 4:
                return z04.f207345q;
            case 5:
                return z04.f207335g;
            case 6:
                return z04.f207351w;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
