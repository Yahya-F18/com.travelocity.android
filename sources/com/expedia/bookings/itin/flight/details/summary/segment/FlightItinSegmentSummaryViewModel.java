package com.expedia.bookings.itin.flight.details.summary.segment;

import com.expedia.bookings.data.trips.FlightStats;
import com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModelImpl;
import com.expedia.bookings.itin.tripstore.data.Flight;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import vt3.C78332b;

/* compiled from: FlightItinSegmentSummaryViewModel.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\fR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\fR&\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001e0\u001d0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\fR&\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001e0\u001d0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\fR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\f¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModel;", "", "Lcom/expedia/bookings/itin/tripstore/data/Flight;", "segment", "", "airlineLogoUrl", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$SummaryWidgetParams;", "getSummaryWidgetParams", "(Lcom/expedia/bookings/itin/tripstore/data/Flight;Ljava/lang/String;)Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$SummaryWidgetParams;", "Lvt3/b;", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$AirlineWidgetParams;", "getCreateAirlineWidgetSubject", "()Lvt3/b;", "createAirlineWidgetSubject", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$TimingWidgetParams;", "getCreateTimingWidgetSubject", "createTimingWidgetSubject", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$TerminalGateParams;", "getUpdateTerminalGateSubject", "updateTerminalGateSubject", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$SeatingWidgetParams;", "getCreateSeatingWidgetSubject", "createSeatingWidgetSubject", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$RedEyeParams;", "getCreateRedEyeWidgetSubject", "createRedEyeWidgetSubject", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$FlightStatsParams;", "getUpdateFlightStatusViewsSubject", "updateFlightStatusViewsSubject", "Lkotlin/Pair;", "Lorg/joda/time/DateTime;", "getMakeFlightStatsCallSubject", "makeFlightStatsCallSubject", "Lcom/expedia/bookings/data/trips/FlightStats;", "getUpdateFlightStatusTimesSubject", "updateFlightStatusTimesSubject", "getBindViewsSubject", "bindViewsSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface FlightItinSegmentSummaryViewModel {
    @NotNull
    C78332b<FlightItinSegmentSummaryViewModelImpl.SummaryWidgetParams> getBindViewsSubject();

    @NotNull
    C78332b<FlightItinSegmentSummaryViewModelImpl.AirlineWidgetParams> getCreateAirlineWidgetSubject();

    @NotNull
    C78332b<FlightItinSegmentSummaryViewModelImpl.RedEyeParams> getCreateRedEyeWidgetSubject();

    @NotNull
    C78332b<FlightItinSegmentSummaryViewModelImpl.SeatingWidgetParams> getCreateSeatingWidgetSubject();

    @NotNull
    C78332b<FlightItinSegmentSummaryViewModelImpl.TimingWidgetParams> getCreateTimingWidgetSubject();

    @NotNull
    C78332b<Pair<FlightItinSegmentSummaryViewModelImpl.SummaryWidgetParams, DateTime>> getMakeFlightStatsCallSubject();

    @NotNull
    FlightItinSegmentSummaryViewModelImpl.SummaryWidgetParams getSummaryWidgetParams(@NotNull Flight segment, String airlineLogoUrl);

    @NotNull
    C78332b<Pair<FlightStats, DateTime>> getUpdateFlightStatusTimesSubject();

    @NotNull
    C78332b<FlightItinSegmentSummaryViewModelImpl.FlightStatsParams> getUpdateFlightStatusViewsSubject();

    @NotNull
    C78332b<FlightItinSegmentSummaryViewModelImpl.TerminalGateParams> getUpdateTerminalGateSubject();
}
