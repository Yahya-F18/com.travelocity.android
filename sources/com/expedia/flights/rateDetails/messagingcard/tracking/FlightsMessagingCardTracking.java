package com.expedia.flights.rateDetails.messagingcard.tracking;

import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsMessagingCardTracking.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005H&J\"\u0010\b\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005H&JD\u0010\t\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "", "trackClickEvent", "", "analyticsList", "", "Lkotlin/Pair;", "", "trackImpressionEvent", "trackMicroMessageWithReferrer", "microMessages", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsMessagingCardTracking {
    void trackClickEvent(@NotNull List<Pair<String, String>> analyticsList);

    void trackImpressionEvent(@NotNull List<Pair<String, String>> analyticsList);

    void trackMicroMessageWithReferrer(@NotNull List<Pair<String, String>> analyticsList, @NotNull List<Pair<String, String>> microMessages, @NotNull EventType eventType);
}
