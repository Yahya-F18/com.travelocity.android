package com.expedia.flights.results.trackPricesWidget.tracking;

import kotlin.Metadata;

/* compiled from: FlightsPriceAlertTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;", "", "trackPriceAlertAvailable", "", "trackPriceAlertWidgetImpression", "enabled", "", "trackPriceWidgetStateChange", "trackPriceAlertOnNotificationOff", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsPriceAlertTracking {
    void trackPriceAlertAvailable();

    void trackPriceAlertOnNotificationOff();

    void trackPriceAlertWidgetImpression(boolean enabled);

    void trackPriceWidgetStateChange(boolean enabled);
}
