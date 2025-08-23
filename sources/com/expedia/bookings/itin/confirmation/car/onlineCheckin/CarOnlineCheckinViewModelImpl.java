package com.expedia.bookings.itin.confirmation.car.onlineCheckin;

import android.content.Context;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarOnlineCheckinViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/car/onlineCheckin/CarOnlineCheckinViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/car/onlineCheckin/CarOnlineCheckinViewModel;", "itinConfirmationTracking", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "viewItineraryRouter", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;)V", "goToCarDetails", "", "context", "Landroid/content/Context;", "trackImpression", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarOnlineCheckinViewModelImpl implements CarOnlineCheckinViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinConfirmationTracking itinConfirmationTracking;

    @NotNull
    private final ItinConfirmationViewItineraryRouter viewItineraryRouter;

    public CarOnlineCheckinViewModelImpl(@NotNull ItinConfirmationTracking itinConfirmationTracking, @NotNull ItinConfirmationViewItineraryRouter viewItineraryRouter) {
        Intrinsics.checkNotNullParameter(itinConfirmationTracking, "itinConfirmationTracking");
        Intrinsics.checkNotNullParameter(viewItineraryRouter, "viewItineraryRouter");
        this.itinConfirmationTracking = itinConfirmationTracking;
        this.viewItineraryRouter = viewItineraryRouter;
    }

    @Override // com.expedia.bookings.itin.confirmation.car.onlineCheckin.CarOnlineCheckinViewModel
    public void goToCarDetails(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.itinConfirmationTracking.trackGoToCarItinerary();
        this.viewItineraryRouter.route(ContextExtensionsKt.getParentActivity(context));
    }

    @Override // com.expedia.bookings.itin.confirmation.car.onlineCheckin.CarOnlineCheckinViewModel
    public void trackImpression() {
        this.itinConfirmationTracking.trackCarOnlineCheckinConfirmationPageImpression();
    }
}
