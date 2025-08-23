package com.expedia.flights.rateDetails.tracking;

import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.flights.details.tracking.FlightsDetailsViewTracking;
import com.expedia.flights.details.tracking.FlightsFareChoiceTracking;
import com.expedia.flights.rateDetails.banners.tracking.FlightsBannerCardTracking;
import com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPriceSummary;
import p714wr.FlightsToggle;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: FlightsRateDetailsTracking.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005J)\u0010\u000b\u001a\u00020\n2\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H&¢\u0006\u0004\b\u000b\u0010\fJK\u0010\u0010\u001a\u00020\n2\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH&¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\nH&¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\nH&¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\nH&¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\nH&¢\u0006\u0004\b\u0018\u0010\u0013J\u0019\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "Lcom/expedia/flights/details/tracking/FlightsDetailsViewTracking;", "Lcom/expedia/flights/details/tracking/FlightsFareChoiceTracking;", "Lcom/expedia/flights/rateDetails/messagingcard/tracking/FlightsMessagingCardTracking;", "Ltz2/w;", "Lcom/expedia/flights/rateDetails/banners/tracking/FlightsBannerCardTracking;", "", "Lkotlin/Pair;", "", "analyticsList", "", "trackClickEvent", "(Ljava/util/List;)V", "microMessages", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "trackMicroMessageWithReferrer", "(Ljava/util/List;Ljava/util/List;Lcom/expedia/analytics/tracking/uisPrime/EventType;)V", "trackPageUsableTime", "()V", "trackCheckOutButtonClick", "trackViewPriceSummaryClick", "trackPageLoad", "trackBrandPoliciesWidgetExpandClick", "trackBrandPoliciesWidgetCollapseClick", "Lwr/pg;", "brandPolicies", "setBrandPolicies", "(Lwr/pg;)V", "Llq/hd;", "priceSummary", "setPriceSummary", "(Llq/hd;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsRateDetailsTracking extends FlightsDetailsViewTracking, FlightsFareChoiceTracking, FlightsMessagingCardTracking, InterfaceC74591w, FlightsBannerCardTracking {
    @Override // tz2.InterfaceC74591w
    @NotNull
    /* synthetic */ InterfaceC74590v getTracking();

    void setBrandPolicies(FlightsToggle brandPolicies);

    void setPriceSummary(FlightsPriceSummary priceSummary);

    void trackBrandPoliciesWidgetCollapseClick();

    void trackBrandPoliciesWidgetExpandClick();

    void trackCheckOutButtonClick();

    @Override // com.expedia.flights.details.tracking.FlightsDetailsViewTracking
    void trackClickEvent(@NotNull List<Pair<String, String>> analyticsList);

    @Override // com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking, com.expedia.flights.rateDetails.banners.tracking.FlightsBannerCardTracking
    void trackMicroMessageWithReferrer(@NotNull List<Pair<String, String>> analyticsList, @NotNull List<Pair<String, String>> microMessages, @NotNull EventType eventType);

    void trackPageLoad();

    void trackPageUsableTime();

    void trackViewPriceSummaryClick();
}
