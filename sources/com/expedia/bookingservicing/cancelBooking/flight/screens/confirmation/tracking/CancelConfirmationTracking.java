package com.expedia.bookingservicing.cancelBooking.flight.screens.confirmation.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookingservicing.common.tracking.BookingServicingTracking;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: CancelConfirmationTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookingservicing/cancelBooking/flight/screens/confirmation/tracking/CancelConfirmationTracking;", "Lcom/expedia/bookingservicing/common/tracking/BookingServicingTracking;", "Ltz2/v;", "bexTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "<init>", "(Ltz2/v;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;)V", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CancelConfirmationTracking extends BookingServicingTracking {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CancelConfirmationTracking(@NotNull InterfaceC74590v bexTracking, @NotNull UISPrimeData.PageIdentity pageIdentity) {
        super(bexTracking, pageIdentity);
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
    }
}
