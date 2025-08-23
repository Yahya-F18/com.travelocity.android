package com.expedia.flights.rateDetails;

import com.expedia.flights.pricedrop.data.PriceDropProtectionInfoDialog;
import com.expedia.flights.pricedrop.data.PriceDropProtectionMessagingCard;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsRateDetailsHelper.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/FlightsRateDetailsHelper;", "", "<init>", "()V", "navigateToPriceDropProtectionDialog", "", "flightsRateDetailsViewModel", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsViewModel;", "navigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "rateDetailsTracking", "Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "content", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionMessagingCard;", "trackRateDetailsAnalytics", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsHelper {
    public static final int $stable = 0;

    @NotNull
    public static final FlightsRateDetailsHelper INSTANCE = new FlightsRateDetailsHelper();

    private FlightsRateDetailsHelper() {
    }

    private final void trackRateDetailsAnalytics(FlightsRateDetailsTracking rateDetailsTracking, PriceDropProtectionMessagingCard content) {
        List<Pair<String, String>> linkAnalytics = content.getLinkAnalytics();
        if (linkAnalytics != null) {
            rateDetailsTracking.trackPriceDropProtectionLearnMoreClick(linkAnalytics);
        }
        List<Pair<String, String>> displayAnalytics = content.getDisplayAnalytics();
        if (displayAnalytics != null) {
            rateDetailsTracking.trackPriceDropProtectionImpression(displayAnalytics);
        }
    }

    public final void navigateToPriceDropProtectionDialog(@NotNull FlightsRateDetailsViewModel flightsRateDetailsViewModel, @NotNull FlightsNavigationSource navigationSource, @NotNull FlightsRateDetailsTracking rateDetailsTracking, @NotNull PriceDropProtectionMessagingCard content) {
        Intrinsics.checkNotNullParameter(flightsRateDetailsViewModel, "flightsRateDetailsViewModel");
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        Intrinsics.checkNotNullParameter(rateDetailsTracking, "rateDetailsTracking");
        Intrinsics.checkNotNullParameter(content, "content");
        PriceDropProtectionInfoDialog priceDropProtectionDialog = flightsRateDetailsViewModel.getPriceDropProtectionDialog();
        if (priceDropProtectionDialog != null) {
            navigationSource.navigateFromRateDetailsToPdrpInfo(priceDropProtectionDialog);
            INSTANCE.trackRateDetailsAnalytics(rateDetailsTracking, content);
        }
    }
}
