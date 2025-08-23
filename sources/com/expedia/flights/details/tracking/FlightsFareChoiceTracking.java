package com.expedia.flights.details.tracking;

import com.expedia.flights.pricedrop.data.PriceDropProtectionToggleCard;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsFareChoiceTracking.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005H&J\"\u0010\b\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\"\u0010\u000e\u001a\u00020\u00032\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005H&J\"\u0010\u0010\u001a\u00020\u00032\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005H&¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/details/tracking/FlightsFareChoiceTracking;", "", "trackClickEvent", "", "analyticsList", "", "Lkotlin/Pair;", "", "trackImpressionEvent", "trackPriceDropProtectionSwitch", "isChecked", "", "card", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionToggleCard;", "trackPriceDropProtectionImpression", "displayAnalytics", "trackPriceDropProtectionLearnMoreClick", "clickAnalytics", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsFareChoiceTracking {
    void trackClickEvent(@NotNull List<Pair<String, String>> analyticsList);

    void trackImpressionEvent(@NotNull List<Pair<String, String>> analyticsList);

    void trackPriceDropProtectionImpression(@NotNull List<Pair<String, String>> displayAnalytics);

    void trackPriceDropProtectionLearnMoreClick(@NotNull List<Pair<String, String>> clickAnalytics);

    void trackPriceDropProtectionSwitch(boolean isChecked, @NotNull PriceDropProtectionToggleCard card);
}
