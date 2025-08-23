package com.expedia.flights.results.tracking;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAnalytics;
import p714wr.FlightsListingMessagingCard;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: FlightsResultsTracking.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\r\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\bH&¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u0013\u001a\u00020\u00052\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u00020\u00052\u0012\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u0019\"\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "Ltz2/w;", "", "loadTimeInMillis", "nonSupplyOverHead", "", "trackPageUsableTime", "(Ljava/lang/Long;Ljava/lang/Long;)V", "", "Llq/q2;", "analytics", "trackClick", "(Ljava/util/List;)V", "trackImpression", "(Llq/q2;)V", "Lwr/ka$a;", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "trackPageLoad", "(I)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "tripType", "trackAbacusData", "(Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;)V", "", "Lcom/expedia/bookings/platformfeatures/abacus/ABTest;", "abTest", "trackExperimentExposure", "([Lcom/expedia/bookings/platformfeatures/abacus/ABTest;)V", "", "url", "track", "(Ljava/lang/String;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsResultsTracking extends InterfaceC74591w {

    /* compiled from: FlightsResultsTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackPageUsableTime$default(FlightsResultsTracking flightsResultsTracking, Long l14, Long l15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackPageUsableTime");
            }
            if ((i14 & 2) != 0) {
                l15 = null;
            }
            flightsResultsTracking.trackPageUsableTime(l14, l15);
        }
    }

    @Override // tz2.InterfaceC74591w
    @NotNull
    /* synthetic */ InterfaceC74590v getTracking();

    void track(@NotNull String url);

    void trackAbacusData(FlightSearchParams.TripType tripType);

    void trackClick(@NotNull List<FlightsAnalytics> analytics);

    void trackExperimentExposure(@NotNull ABTest... abTest);

    void trackImpression(List<FlightsListingMessagingCard.DisplayAnalytic> analytics);

    void trackImpression(@NotNull FlightsAnalytics analytics);

    void trackPageLoad(int legNumber);

    void trackPageUsableTime(Long loadTimeInMillis, Long nonSupplyOverHead);
}
