package com.expedia.bookingservicing.changeBooking.flight.p097di;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookingservicing.changeBooking.flight.tracking.ChangeYourFlightTracking;
import com.expedia.bookingservicing.changeBooking.flight.tracking.ChangeYourFlightTrackingImpl;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: ChangeYourFlightModule.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookingservicing/changeBooking/flight/di/ChangeYourFlightModule;", "", "<init>", "()V", "Ltz2/v;", "bexTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/bookingservicing/changeBooking/flight/tracking/ChangeYourFlightTracking;", "provideChangeYourFlightTracking", "(Ltz2/v;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;)Lcom/expedia/bookingservicing/changeBooking/flight/tracking/ChangeYourFlightTracking;", "providePageIdentity", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ChangeYourFlightModule {
    public static final int $stable = 0;

    @NotNull
    public static final ChangeYourFlightModule INSTANCE = new ChangeYourFlightModule();

    private ChangeYourFlightModule() {
    }

    @NotNull
    public final ChangeYourFlightTracking provideChangeYourFlightTracking(@NotNull InterfaceC74590v bexTracking, @NotNull UISPrimeData.PageIdentity pageIdentity) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        return new ChangeYourFlightTrackingImpl(bexTracking, pageIdentity);
    }

    @NotNull
    public final UISPrimeData.PageIdentity providePageIdentity() {
        return new UISPrimeData.PageIdentity(10, "F", TrackingConstantsKt.BOOKING_SERVICING_CHANGE_SCREEN_PAGE_ID);
    }
}
