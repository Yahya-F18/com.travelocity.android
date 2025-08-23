package com.expedia.bookingservicing.navigation.compose;

import com.expedia.bookingservicing.navigation.compose.BookingServicingScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC48044go;
import md0.EnumC50124qp;
import md0.EnumC51969zo;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingScreen.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0006¢\u0006\u0004\b\u0002\u0010\u0007\"\u001a\u0010\b\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u001a\u0010\f\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m122960d2 = {"Lmd0/zo;", "", "toBookingServicingRoutes", "(Lmd0/zo;)Ljava/lang/String;", "Lmd0/qp;", "(Lmd0/qp;)Ljava/lang/String;", "Lmd0/go;", "(Lmd0/go;)Ljava/lang/String;", "bookingServicingRouteArgs", "Ljava/lang/String;", "getBookingServicingRouteArgs", "()Ljava/lang/String;", "sharedServicingRouteArgs", "getSharedServicingRouteArgs", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BookingServicingScreenKt {

    @NotNull
    private static final String bookingServicingRouteArgs = "airRecordLocator={airRecordLocator}&cancelType={cancelType}&obid={obid}&tripId={tripId}&tripViewId={tripViewId}&tripItemId={tripItemId}";

    @NotNull
    private static final String sharedServicingRouteArgs = "airRecordLocator={airRecordLocator}&cancelType={cancelType}&obid={obid}&tripId={tripId}&tripViewId={tripViewId}&tripItemId={tripItemId}&path={path}&intent={intent}&flow={flow}&product={product}&orderNumber={orderNumber}&orderLineGuid={orderLineGuid}";

    /* compiled from: BookingServicingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EnumC51969zo.values().length];
            try {
                iArr[EnumC51969zo.f207761i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC51969zo.f207759g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC51969zo.f207760h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EnumC48044go.values().length];
            try {
                iArr2[EnumC48044go.f191811i.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC48044go.f191809g.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC48044go.f191810h.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public static final String getBookingServicingRouteArgs() {
        return bookingServicingRouteArgs;
    }

    @NotNull
    public static final String getSharedServicingRouteArgs() {
        return sharedServicingRouteArgs;
    }

    public static final String toBookingServicingRoutes(@NotNull EnumC51969zo enumC51969zo) {
        Intrinsics.checkNotNullParameter(enumC51969zo, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[enumC51969zo.ordinal()];
        if (i14 == 1) {
            return BookingServicingScreen.FlightCancelReview.INSTANCE.getRoute();
        }
        if (i14 == 2) {
            return BookingServicingScreen.FlightCancelConfirmation.INSTANCE.getRoute();
        }
        if (i14 != 3) {
            return null;
        }
        return BookingServicingScreen.FlightCancelHeadsUp.INSTANCE.getRoute();
    }

    public static final String toBookingServicingRoutes(@NotNull EnumC50124qp enumC50124qp) {
        Intrinsics.checkNotNullParameter(enumC50124qp, "<this>");
        if (enumC50124qp == EnumC50124qp.f198529g) {
            return BookingServicingScreen.ChangeYourFlight.INSTANCE.getRoute();
        }
        return null;
    }

    public static final String toBookingServicingRoutes(@NotNull EnumC48044go enumC48044go) {
        Intrinsics.checkNotNullParameter(enumC48044go, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$1[enumC48044go.ordinal()];
        if (i14 == 1) {
            return BookingServicingScreen.FlightAcceptReview.INSTANCE.getRoute();
        }
        if (i14 == 2) {
            return BookingServicingScreen.FlightAcceptConfirm.INSTANCE.getRoute();
        }
        if (i14 != 3) {
            return null;
        }
        return BookingServicingScreen.FlightAcceptHeadsUp.INSTANCE.getRoute();
    }
}
