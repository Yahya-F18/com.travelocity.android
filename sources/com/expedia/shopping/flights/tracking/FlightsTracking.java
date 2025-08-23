package com.expedia.shopping.flights.tracking;

import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import com.expedia.flights.shared.tracking.FlightsPageLoadOmnitureTracking;
import com.expedia.legacy.results.flexSearch.tracking.FlightsFlexTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsTracking.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J&\u0010\u0013\u001a\u00020\u00072\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/shopping/flights/tracking/FlightsTracking;", "Lcom/expedia/legacy/results/flexSearch/tracking/FlightsFlexTracking;", "Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;", "Lcom/expedia/flights/shared/tracking/FlightsPageLoadOmnitureTracking;", "<init>", "()V", "trackTravelerPickerClick", "", "actionLabel", "", "trackFlexSearchResponseTime", "timeInMillis", "", "trackPriceAlertAvailable", "trackPriceAlertWidgetImpression", "enabled", "", "trackPriceWidgetStateChange", "trackPriceAlertOnNotificationOff", "trackBEXAPIResults", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "shouldCallMerge", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightsTracking implements FlightsFlexTracking, FlightsPriceAlertTracking, FlightsPageLoadOmnitureTracking {
    public static final int $stable = 0;

    @NotNull
    public static final FlightsTracking INSTANCE = new FlightsTracking();

    private FlightsTracking() {
    }

    @Override // com.expedia.flights.shared.tracking.FlightsPageLoadOmnitureTracking
    public void trackBEXAPIResults(@NotNull Map<String, ? extends Object> extensions, boolean shouldCallMerge) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        FlightsOmnitureTracking.INSTANCE.trackBEXAPIResults(extensions, shouldCallMerge);
    }

    @Override // com.expedia.legacy.results.flexSearch.tracking.FlightsFlexTracking
    public void trackFlexSearchResponseTime(long timeInMillis) {
        FlightsOmnitureTracking.INSTANCE.trackFlexSearchResponseTime(timeInMillis);
    }

    @Override // com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking
    public void trackPriceAlertAvailable() {
        FlightsOmnitureTracking.INSTANCE.trackPriceAlertAvailable();
    }

    @Override // com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking
    public void trackPriceAlertOnNotificationOff() {
        FlightsOmnitureTracking.INSTANCE.trackPriceAlertOnNotificationOff();
    }

    @Override // com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking
    public void trackPriceAlertWidgetImpression(boolean enabled) {
        FlightsOmnitureTracking.INSTANCE.trackPriceAlertWidgetImpression(enabled);
    }

    @Override // com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking
    public void trackPriceWidgetStateChange(boolean enabled) {
        FlightsOmnitureTracking.INSTANCE.trackPriceWidgetStateChange(enabled);
    }

    public final void trackTravelerPickerClick(@NotNull String actionLabel) {
        Intrinsics.checkNotNullParameter(actionLabel, "actionLabel");
        FlightsOmnitureTracking.INSTANCE.trackFlightTravelerPickerClick(actionLabel);
    }
}
