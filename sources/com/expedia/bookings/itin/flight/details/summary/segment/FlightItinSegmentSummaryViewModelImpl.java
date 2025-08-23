package com.expedia.bookings.itin.flight.details.summary.segment;

import com.expedia.android.design.component.UDSStatusBadge;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.trips.AirportResources;
import com.expedia.bookings.data.trips.CarrierCode;
import com.expedia.bookings.data.trips.FlightStats;
import com.expedia.bookings.data.trips.FlightStatsDate;
import com.expedia.bookings.data.trips.OperationalTimes;
import com.expedia.bookings.data.trips.Request;
import com.expedia.bookings.data.trips.Status;
import com.expedia.bookings.itin.tripstore.data.Flight;
import com.expedia.bookings.itin.tripstore.data.FlightLocation;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.tripstore.data.SeatInfo;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.IFlightStatsService;
import com.expedia.bookings.utils.DateRangeUtils;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.time.BaseJodaUtils;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.reactivex.rxjava3.observers.AbstractC35180d;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.LocalDateTime;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightItinSegmentSummaryViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001:\bvwxyz{|}B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010%\u001a\u0004\u0018\u00010\u00152\b\u0010#\u001a\u0004\u0018\u00010\u00152\b\u0010$\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b%\u0010\"J\u0019\u0010'\u001a\u00020\u00152\b\u0010&\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b'\u0010(J%\u0010+\u001a\u0004\u0018\u00010\u00152\b\u0010)\u001a\u0004\u0018\u00010\u00112\b\u0010*\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00152\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J-\u00107\u001a\u00020\u00152\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00104\u001a\u00020\u00152\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0006HÂ\u0003¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b?\u0010@JS\u0010B\u001a\u00020\u000e2\b\u0010A\u001a\u0004\u0018\u00010\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bB\u0010CJ%\u0010F\u001a\u0004\u0018\u00010\u00152\b\u0010D\u001a\u0004\u0018\u00010\u00152\b\u0010E\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\bF\u0010\"J!\u0010H\u001a\u00020\f2\u0006\u0010.\u001a\u00020-2\b\u0010G\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bH\u0010IJ8\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\bJ\u0010KJ\u0010\u0010L\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\bL\u0010MJ\u0010\u0010N\u001a\u000205HÖ\u0001¢\u0006\u0004\bN\u0010OJ\u001a\u0010S\u001a\u00020R2\b\u0010Q\u001a\u0004\u0018\u00010PHÖ\u0003¢\u0006\u0004\bS\u0010TR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010UR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010VR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010WR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010XR \u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R \u0010`\u001a\b\u0012\u0004\u0012\u00020_0Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u0010\\\u001a\u0004\ba\u0010^R \u0010c\u001a\b\u0012\u0004\u0012\u00020b0Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010\\\u001a\u0004\bd\u0010^R \u0010f\u001a\b\u0012\u0004\u0012\u00020e0Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bf\u0010\\\u001a\u0004\bg\u0010^R \u0010i\u001a\b\u0012\u0004\u0012\u00020h0Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010\\\u001a\u0004\bj\u0010^R \u0010l\u001a\b\u0012\u0004\u0012\u00020k0Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010\\\u001a\u0004\bm\u0010^R@\u0010p\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0011 o*\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0011\u0018\u00010n0n0Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010\\\u001a\u0004\bq\u0010^R,\u0010r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110n0Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\br\u0010\\\u001a\u0004\bs\u0010^R \u0010t\u001a\b\u0012\u0004\u0012\u00020\f0Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010\\\u001a\u0004\bu\u0010^¨\u0006~"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl;", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModel;", "Lcom/expedia/bookings/services/IFlightStatsService;", "flightStatsService", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringProvider", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/expedia/bookings/services/IFlightStatsService;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$SummaryWidgetParams;", "summaryWidgetParams", "", "bindSegmentInformationToViews", "(Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$SummaryWidgetParams;)V", "Lorg/joda/time/DateTime;", "scheduledDepartureTime", "estimatedGateDepartureTime", "estimatedGateArrivalTime", "", "airlineCode", "flightNumber", "requestUrl", "", "flightDetailsLogged", "(Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Lio/reactivex/rxjava3/observers/d;", "Lcom/expedia/bookings/data/trips/FlightStats;", "getFlightStatsObserver", "(Lorg/joda/time/DateTime;)Lio/reactivex/rxjava3/observers/d;", "airlineName", "getAirlineTitle", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "legAirlineLogoUrl", "segmentAirlineLogoUrl", "getAirlineLogoURL", "cabinCode", "getCabinCodeString", "(Ljava/lang/String;)Ljava/lang/String;", "departureDate", "arrivalDate", "getRedEyeDays", "(Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;)Ljava/lang/String;", "Lcom/expedia/bookings/itin/tripstore/data/Flight;", "segment", "getSeatsString", "(Lcom/expedia/bookings/itin/tripstore/data/Flight;)Ljava/lang/String;", "", "Lcom/expedia/bookings/itin/tripstore/data/SeatInfo;", "seatList", "seats", "", "numberOfSeats", "appendSeats", "(Ljava/util/List;Ljava/lang/String;I)Ljava/lang/String;", "component1", "()Lcom/expedia/bookings/services/IFlightStatsService;", "component2", "()Lcom/expedia/bookings/utils/DateTimeSource;", "component3", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "component4", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "flightStatus", "updateFlightStatusTimes", "(Ljava/lang/String;Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "terminal", "gate", "getTerminalGateString", "airlineLogoUrl", "getSummaryWidgetParams", "(Lcom/expedia/bookings/itin/tripstore/data/Flight;Ljava/lang/String;)Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$SummaryWidgetParams;", "copy", "(Lcom/expedia/bookings/services/IFlightStatsService;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/services/IFlightStatsService;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lvt3/b;", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$AirlineWidgetParams;", "createAirlineWidgetSubject", "Lvt3/b;", "getCreateAirlineWidgetSubject", "()Lvt3/b;", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$TimingWidgetParams;", "createTimingWidgetSubject", "getCreateTimingWidgetSubject", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$TerminalGateParams;", "updateTerminalGateSubject", "getUpdateTerminalGateSubject", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$SeatingWidgetParams;", "createSeatingWidgetSubject", "getCreateSeatingWidgetSubject", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$RedEyeParams;", "createRedEyeWidgetSubject", "getCreateRedEyeWidgetSubject", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$FlightStatsParams;", "updateFlightStatusViewsSubject", "getUpdateFlightStatusViewsSubject", "Lkotlin/Pair;", "kotlin.jvm.PlatformType", "makeFlightStatsCallSubject", "getMakeFlightStatsCallSubject", "updateFlightStatusTimesSubject", "getUpdateFlightStatusTimesSubject", "bindViewsSubject", "getBindViewsSubject", "SummaryWidgetParams", "AirlineWidgetParams", "TimingWidgetParams", "RedEyeParams", "TerminalGateParams", "SeatingWidgetParams", "FlightStatsParams", "FlightStatus", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FlightItinSegmentSummaryViewModelImpl implements FlightItinSegmentSummaryViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<SummaryWidgetParams> bindViewsSubject;

    @NotNull
    private final C78332b<AirlineWidgetParams> createAirlineWidgetSubject;

    @NotNull
    private final C78332b<RedEyeParams> createRedEyeWidgetSubject;

    @NotNull
    private final C78332b<SeatingWidgetParams> createSeatingWidgetSubject;

    @NotNull
    private final C78332b<TimingWidgetParams> createTimingWidgetSubject;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final IFlightStatsService flightStatsService;

    @NotNull
    private final C78332b<Pair<SummaryWidgetParams, DateTime>> makeFlightStatsCallSubject;

    @NotNull
    private final StringSource stringProvider;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final C78332b<Pair<FlightStats, DateTime>> updateFlightStatusTimesSubject;

    @NotNull
    private final C78332b<FlightStatsParams> updateFlightStatusViewsSubject;

    @NotNull
    private final C78332b<TerminalGateParams> updateTerminalGateSubject;

    /* compiled from: FlightItinSegmentSummaryViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$AirlineWidgetParams;", "", "airlineLogoURL", "", "airlineName", "operatedByAirlines", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAirlineLogoURL", "()Ljava/lang/String;", "getAirlineName", "getOperatedByAirlines", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class AirlineWidgetParams {
        public static final int $stable = 0;
        private final String airlineLogoURL;

        @NotNull
        private final String airlineName;
        private final String operatedByAirlines;

        public AirlineWidgetParams(String str, @NotNull String airlineName, String str2) {
            Intrinsics.checkNotNullParameter(airlineName, "airlineName");
            this.airlineLogoURL = str;
            this.airlineName = airlineName;
            this.operatedByAirlines = str2;
        }

        public static /* synthetic */ AirlineWidgetParams copy$default(AirlineWidgetParams airlineWidgetParams, String str, String str2, String str3, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = airlineWidgetParams.airlineLogoURL;
            }
            if ((i14 & 2) != 0) {
                str2 = airlineWidgetParams.airlineName;
            }
            if ((i14 & 4) != 0) {
                str3 = airlineWidgetParams.operatedByAirlines;
            }
            return airlineWidgetParams.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getAirlineLogoURL() {
            return this.airlineLogoURL;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getAirlineName() {
            return this.airlineName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getOperatedByAirlines() {
            return this.operatedByAirlines;
        }

        @NotNull
        public final AirlineWidgetParams copy(String airlineLogoURL, @NotNull String airlineName, String operatedByAirlines) {
            Intrinsics.checkNotNullParameter(airlineName, "airlineName");
            return new AirlineWidgetParams(airlineLogoURL, airlineName, operatedByAirlines);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AirlineWidgetParams)) {
                return false;
            }
            AirlineWidgetParams airlineWidgetParams = (AirlineWidgetParams) other;
            return Intrinsics.m123810e(this.airlineLogoURL, airlineWidgetParams.airlineLogoURL) && Intrinsics.m123810e(this.airlineName, airlineWidgetParams.airlineName) && Intrinsics.m123810e(this.operatedByAirlines, airlineWidgetParams.operatedByAirlines);
        }

        public final String getAirlineLogoURL() {
            return this.airlineLogoURL;
        }

        @NotNull
        public final String getAirlineName() {
            return this.airlineName;
        }

        public final String getOperatedByAirlines() {
            return this.operatedByAirlines;
        }

        public int hashCode() {
            String str = this.airlineLogoURL;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.airlineName.hashCode()) * 31;
            String str2 = this.operatedByAirlines;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AirlineWidgetParams(airlineLogoURL=" + this.airlineLogoURL + ", airlineName=" + this.airlineName + ", operatedByAirlines=" + this.operatedByAirlines + ")";
        }
    }

    /* compiled from: FlightItinSegmentSummaryViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$FlightStatsParams;", "", "indicatorContainerBackground", "", "flightStatusText", "", "flightStatusTextContDesc", "indicatorTextColor", "newDepartureTimeText", "newArrivalTimeText", "flightStatus", "Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$FlightStatus;", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$FlightStatus;)V", "getIndicatorContainerBackground", "()I", "getFlightStatusText", "()Ljava/lang/String;", "getFlightStatusTextContDesc", "getIndicatorTextColor", "getNewDepartureTimeText", "getNewArrivalTimeText", "getFlightStatus", "()Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$FlightStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FlightStatsParams {
        public static final int $stable = 0;

        @NotNull
        private final FlightStatus flightStatus;

        @NotNull
        private final String flightStatusText;

        @NotNull
        private final String flightStatusTextContDesc;
        private final int indicatorContainerBackground;
        private final int indicatorTextColor;
        private final String newArrivalTimeText;
        private final String newDepartureTimeText;

        public FlightStatsParams(int i14, @NotNull String flightStatusText, @NotNull String flightStatusTextContDesc, int i15, String str, String str2, @NotNull FlightStatus flightStatus) {
            Intrinsics.checkNotNullParameter(flightStatusText, "flightStatusText");
            Intrinsics.checkNotNullParameter(flightStatusTextContDesc, "flightStatusTextContDesc");
            Intrinsics.checkNotNullParameter(flightStatus, "flightStatus");
            this.indicatorContainerBackground = i14;
            this.flightStatusText = flightStatusText;
            this.flightStatusTextContDesc = flightStatusTextContDesc;
            this.indicatorTextColor = i15;
            this.newDepartureTimeText = str;
            this.newArrivalTimeText = str2;
            this.flightStatus = flightStatus;
        }

        public static /* synthetic */ FlightStatsParams copy$default(FlightStatsParams flightStatsParams, int i14, String str, String str2, int i15, String str3, String str4, FlightStatus flightStatus, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                i14 = flightStatsParams.indicatorContainerBackground;
            }
            if ((i16 & 2) != 0) {
                str = flightStatsParams.flightStatusText;
            }
            if ((i16 & 4) != 0) {
                str2 = flightStatsParams.flightStatusTextContDesc;
            }
            if ((i16 & 8) != 0) {
                i15 = flightStatsParams.indicatorTextColor;
            }
            if ((i16 & 16) != 0) {
                str3 = flightStatsParams.newDepartureTimeText;
            }
            if ((i16 & 32) != 0) {
                str4 = flightStatsParams.newArrivalTimeText;
            }
            if ((i16 & 64) != 0) {
                flightStatus = flightStatsParams.flightStatus;
            }
            String str5 = str4;
            FlightStatus flightStatus2 = flightStatus;
            String str6 = str3;
            String str7 = str2;
            return flightStatsParams.copy(i14, str, str7, i15, str6, str5, flightStatus2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getIndicatorContainerBackground() {
            return this.indicatorContainerBackground;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getFlightStatusText() {
            return this.flightStatusText;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getFlightStatusTextContDesc() {
            return this.flightStatusTextContDesc;
        }

        /* renamed from: component4, reason: from getter */
        public final int getIndicatorTextColor() {
            return this.indicatorTextColor;
        }

        /* renamed from: component5, reason: from getter */
        public final String getNewDepartureTimeText() {
            return this.newDepartureTimeText;
        }

        /* renamed from: component6, reason: from getter */
        public final String getNewArrivalTimeText() {
            return this.newArrivalTimeText;
        }

        @NotNull
        /* renamed from: component7, reason: from getter */
        public final FlightStatus getFlightStatus() {
            return this.flightStatus;
        }

        @NotNull
        public final FlightStatsParams copy(int indicatorContainerBackground, @NotNull String flightStatusText, @NotNull String flightStatusTextContDesc, int indicatorTextColor, String newDepartureTimeText, String newArrivalTimeText, @NotNull FlightStatus flightStatus) {
            Intrinsics.checkNotNullParameter(flightStatusText, "flightStatusText");
            Intrinsics.checkNotNullParameter(flightStatusTextContDesc, "flightStatusTextContDesc");
            Intrinsics.checkNotNullParameter(flightStatus, "flightStatus");
            return new FlightStatsParams(indicatorContainerBackground, flightStatusText, flightStatusTextContDesc, indicatorTextColor, newDepartureTimeText, newArrivalTimeText, flightStatus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightStatsParams)) {
                return false;
            }
            FlightStatsParams flightStatsParams = (FlightStatsParams) other;
            return this.indicatorContainerBackground == flightStatsParams.indicatorContainerBackground && Intrinsics.m123810e(this.flightStatusText, flightStatsParams.flightStatusText) && Intrinsics.m123810e(this.flightStatusTextContDesc, flightStatsParams.flightStatusTextContDesc) && this.indicatorTextColor == flightStatsParams.indicatorTextColor && Intrinsics.m123810e(this.newDepartureTimeText, flightStatsParams.newDepartureTimeText) && Intrinsics.m123810e(this.newArrivalTimeText, flightStatsParams.newArrivalTimeText) && this.flightStatus == flightStatsParams.flightStatus;
        }

        @NotNull
        public final FlightStatus getFlightStatus() {
            return this.flightStatus;
        }

        @NotNull
        public final String getFlightStatusText() {
            return this.flightStatusText;
        }

        @NotNull
        public final String getFlightStatusTextContDesc() {
            return this.flightStatusTextContDesc;
        }

        public final int getIndicatorContainerBackground() {
            return this.indicatorContainerBackground;
        }

        public final int getIndicatorTextColor() {
            return this.indicatorTextColor;
        }

        public final String getNewArrivalTimeText() {
            return this.newArrivalTimeText;
        }

        public final String getNewDepartureTimeText() {
            return this.newDepartureTimeText;
        }

        public int hashCode() {
            int iHashCode = ((((((Integer.hashCode(this.indicatorContainerBackground) * 31) + this.flightStatusText.hashCode()) * 31) + this.flightStatusTextContDesc.hashCode()) * 31) + Integer.hashCode(this.indicatorTextColor)) * 31;
            String str = this.newDepartureTimeText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.newArrivalTimeText;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.flightStatus.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightStatsParams(indicatorContainerBackground=" + this.indicatorContainerBackground + ", flightStatusText=" + this.flightStatusText + ", flightStatusTextContDesc=" + this.flightStatusTextContDesc + ", indicatorTextColor=" + this.indicatorTextColor + ", newDepartureTimeText=" + this.newDepartureTimeText + ", newArrivalTimeText=" + this.newArrivalTimeText + ", flightStatus=" + this.flightStatus + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FlightItinSegmentSummaryViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$FlightStatus;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "badgeStatus", "Lcom/expedia/android/design/component/UDSStatusBadge$Status;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/expedia/android/design/component/UDSStatusBadge$Status;)V", "getText", "()Ljava/lang/String;", "getBadgeStatus", "()Lcom/expedia/android/design/component/UDSStatusBadge$Status;", "ON_TIME", "DELAYED", "CANCELLED", "EARLY_DEPARTURE", "NO_DATA", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FlightStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FlightStatus[] $VALUES;
        public static final FlightStatus CANCELLED;
        public static final FlightStatus DELAYED;
        public static final FlightStatus EARLY_DEPARTURE;
        public static final FlightStatus NO_DATA;
        public static final FlightStatus ON_TIME;

        @NotNull
        private final UDSStatusBadge.Status badgeStatus;

        @NotNull
        private final String text;

        private static final /* synthetic */ FlightStatus[] $values() {
            return new FlightStatus[]{ON_TIME, DELAYED, CANCELLED, EARLY_DEPARTURE, NO_DATA};
        }

        static {
            UDSStatusBadge.Status status = UDSStatusBadge.Status.POSITIVE;
            ON_TIME = new FlightStatus("ON_TIME", 0, "OnTime", status);
            UDSStatusBadge.Status status2 = UDSStatusBadge.Status.NEGATIVE;
            DELAYED = new FlightStatus("DELAYED", 1, "Delayed", status2);
            CANCELLED = new FlightStatus("CANCELLED", 2, "Cancelled", status2);
            EARLY_DEPARTURE = new FlightStatus("EARLY_DEPARTURE", 3, "EarlyDeparture", status);
            NO_DATA = new FlightStatus("NO_DATA", 4, "NoData", status2);
            FlightStatus[] flightStatusArr$values = $values();
            $VALUES = flightStatusArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(flightStatusArr$values);
        }

        private FlightStatus(String str, int i14, String str2, UDSStatusBadge.Status status) {
            this.text = str2;
            this.badgeStatus = status;
        }

        @NotNull
        public static EnumEntries<FlightStatus> getEntries() {
            return $ENTRIES;
        }

        public static FlightStatus valueOf(String str) {
            return (FlightStatus) Enum.valueOf(FlightStatus.class, str);
        }

        public static FlightStatus[] values() {
            return (FlightStatus[]) $VALUES.clone();
        }

        @NotNull
        public final UDSStatusBadge.Status getBadgeStatus() {
            return this.badgeStatus;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }
    }

    /* compiled from: FlightItinSegmentSummaryViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$RedEyeParams;", "", "departureRedEye", "", "arrivalRedEye", "redEyeDays", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDepartureRedEye", "()Ljava/lang/String;", "getArrivalRedEye", "getRedEyeDays", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class RedEyeParams {
        public static final int $stable = 0;
        private final String arrivalRedEye;
        private final String departureRedEye;
        private final String redEyeDays;

        public RedEyeParams(String str, String str2, String str3) {
            this.departureRedEye = str;
            this.arrivalRedEye = str2;
            this.redEyeDays = str3;
        }

        public static /* synthetic */ RedEyeParams copy$default(RedEyeParams redEyeParams, String str, String str2, String str3, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = redEyeParams.departureRedEye;
            }
            if ((i14 & 2) != 0) {
                str2 = redEyeParams.arrivalRedEye;
            }
            if ((i14 & 4) != 0) {
                str3 = redEyeParams.redEyeDays;
            }
            return redEyeParams.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getDepartureRedEye() {
            return this.departureRedEye;
        }

        /* renamed from: component2, reason: from getter */
        public final String getArrivalRedEye() {
            return this.arrivalRedEye;
        }

        /* renamed from: component3, reason: from getter */
        public final String getRedEyeDays() {
            return this.redEyeDays;
        }

        @NotNull
        public final RedEyeParams copy(String departureRedEye, String arrivalRedEye, String redEyeDays) {
            return new RedEyeParams(departureRedEye, arrivalRedEye, redEyeDays);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RedEyeParams)) {
                return false;
            }
            RedEyeParams redEyeParams = (RedEyeParams) other;
            return Intrinsics.m123810e(this.departureRedEye, redEyeParams.departureRedEye) && Intrinsics.m123810e(this.arrivalRedEye, redEyeParams.arrivalRedEye) && Intrinsics.m123810e(this.redEyeDays, redEyeParams.redEyeDays);
        }

        public final String getArrivalRedEye() {
            return this.arrivalRedEye;
        }

        public final String getDepartureRedEye() {
            return this.departureRedEye;
        }

        public final String getRedEyeDays() {
            return this.redEyeDays;
        }

        public int hashCode() {
            String str = this.departureRedEye;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.arrivalRedEye;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.redEyeDays;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RedEyeParams(departureRedEye=" + this.departureRedEye + ", arrivalRedEye=" + this.arrivalRedEye + ", redEyeDays=" + this.redEyeDays + ")";
        }
    }

    /* compiled from: FlightItinSegmentSummaryViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$SeatingWidgetParams;", "", "seats", "", "cabinCodeLocalized", "bookingCode", "seatConfirmation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSeats", "()Ljava/lang/String;", "getCabinCodeLocalized", "getBookingCode", "getSeatConfirmation", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SeatingWidgetParams {
        public static final int $stable = 0;
        private final String bookingCode;
        private final String cabinCodeLocalized;
        private final String seatConfirmation;

        @NotNull
        private final String seats;

        public SeatingWidgetParams(@NotNull String seats, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(seats, "seats");
            this.seats = seats;
            this.cabinCodeLocalized = str;
            this.bookingCode = str2;
            this.seatConfirmation = str3;
        }

        public static /* synthetic */ SeatingWidgetParams copy$default(SeatingWidgetParams seatingWidgetParams, String str, String str2, String str3, String str4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = seatingWidgetParams.seats;
            }
            if ((i14 & 2) != 0) {
                str2 = seatingWidgetParams.cabinCodeLocalized;
            }
            if ((i14 & 4) != 0) {
                str3 = seatingWidgetParams.bookingCode;
            }
            if ((i14 & 8) != 0) {
                str4 = seatingWidgetParams.seatConfirmation;
            }
            return seatingWidgetParams.copy(str, str2, str3, str4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getSeats() {
            return this.seats;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCabinCodeLocalized() {
            return this.cabinCodeLocalized;
        }

        /* renamed from: component3, reason: from getter */
        public final String getBookingCode() {
            return this.bookingCode;
        }

        /* renamed from: component4, reason: from getter */
        public final String getSeatConfirmation() {
            return this.seatConfirmation;
        }

        @NotNull
        public final SeatingWidgetParams copy(@NotNull String seats, String cabinCodeLocalized, String bookingCode, String seatConfirmation) {
            Intrinsics.checkNotNullParameter(seats, "seats");
            return new SeatingWidgetParams(seats, cabinCodeLocalized, bookingCode, seatConfirmation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SeatingWidgetParams)) {
                return false;
            }
            SeatingWidgetParams seatingWidgetParams = (SeatingWidgetParams) other;
            return Intrinsics.m123810e(this.seats, seatingWidgetParams.seats) && Intrinsics.m123810e(this.cabinCodeLocalized, seatingWidgetParams.cabinCodeLocalized) && Intrinsics.m123810e(this.bookingCode, seatingWidgetParams.bookingCode) && Intrinsics.m123810e(this.seatConfirmation, seatingWidgetParams.seatConfirmation);
        }

        public final String getBookingCode() {
            return this.bookingCode;
        }

        public final String getCabinCodeLocalized() {
            return this.cabinCodeLocalized;
        }

        public final String getSeatConfirmation() {
            return this.seatConfirmation;
        }

        @NotNull
        public final String getSeats() {
            return this.seats;
        }

        public int hashCode() {
            int iHashCode = this.seats.hashCode() * 31;
            String str = this.cabinCodeLocalized;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.bookingCode;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.seatConfirmation;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SeatingWidgetParams(seats=" + this.seats + ", cabinCodeLocalized=" + this.cabinCodeLocalized + ", bookingCode=" + this.bookingCode + ", seatConfirmation=" + this.seatConfirmation + ")";
        }
    }

    /* compiled from: FlightItinSegmentSummaryViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÓ\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020FHÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010%R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010%R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0019R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0019¨\u0006H"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$SummaryWidgetParams;", "", "airlineLogoURL", "", "airlineName", "operatedByAirlines", "departureTime", "Lorg/joda/time/DateTime;", "arrivalTime", "departureAirportCode", "departureAirportCity", "arrivalAirportCode", "arrivalAirportCity", "departureTerminal", "arrivalTerminal", "seats", "cabinCodeLocalized", "bookingCode", "seatConfirmation", "redEyeDays", "airlineCode", "flightNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAirlineLogoURL", "()Ljava/lang/String;", "getAirlineName", "getOperatedByAirlines", "getDepartureTime", "()Lorg/joda/time/DateTime;", "getArrivalTime", "getDepartureAirportCode", "getDepartureAirportCity", "getArrivalAirportCode", "getArrivalAirportCity", "getDepartureTerminal", "setDepartureTerminal", "(Ljava/lang/String;)V", "getArrivalTerminal", "setArrivalTerminal", "getSeats", "getCabinCodeLocalized", "getBookingCode", "getSeatConfirmation", "getRedEyeDays", "getAirlineCode", "getFlightNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SummaryWidgetParams {
        public static final int $stable = 8;
        private final String airlineCode;
        private final String airlineLogoURL;

        @NotNull
        private final String airlineName;

        @NotNull
        private final String arrivalAirportCity;

        @NotNull
        private final String arrivalAirportCode;
        private String arrivalTerminal;
        private final DateTime arrivalTime;
        private final String bookingCode;

        @NotNull
        private final String cabinCodeLocalized;

        @NotNull
        private final String departureAirportCity;

        @NotNull
        private final String departureAirportCode;
        private String departureTerminal;
        private final DateTime departureTime;
        private final String flightNumber;
        private final String operatedByAirlines;
        private final String redEyeDays;
        private final String seatConfirmation;

        @NotNull
        private final String seats;

        public SummaryWidgetParams(String str, @NotNull String airlineName, String str2, DateTime dateTime, DateTime dateTime2, @NotNull String departureAirportCode, @NotNull String departureAirportCity, @NotNull String arrivalAirportCode, @NotNull String arrivalAirportCity, String str3, String str4, @NotNull String seats, @NotNull String cabinCodeLocalized, String str5, String str6, String str7, String str8, String str9) {
            Intrinsics.checkNotNullParameter(airlineName, "airlineName");
            Intrinsics.checkNotNullParameter(departureAirportCode, "departureAirportCode");
            Intrinsics.checkNotNullParameter(departureAirportCity, "departureAirportCity");
            Intrinsics.checkNotNullParameter(arrivalAirportCode, "arrivalAirportCode");
            Intrinsics.checkNotNullParameter(arrivalAirportCity, "arrivalAirportCity");
            Intrinsics.checkNotNullParameter(seats, "seats");
            Intrinsics.checkNotNullParameter(cabinCodeLocalized, "cabinCodeLocalized");
            this.airlineLogoURL = str;
            this.airlineName = airlineName;
            this.operatedByAirlines = str2;
            this.departureTime = dateTime;
            this.arrivalTime = dateTime2;
            this.departureAirportCode = departureAirportCode;
            this.departureAirportCity = departureAirportCity;
            this.arrivalAirportCode = arrivalAirportCode;
            this.arrivalAirportCity = arrivalAirportCity;
            this.departureTerminal = str3;
            this.arrivalTerminal = str4;
            this.seats = seats;
            this.cabinCodeLocalized = cabinCodeLocalized;
            this.bookingCode = str5;
            this.seatConfirmation = str6;
            this.redEyeDays = str7;
            this.airlineCode = str8;
            this.flightNumber = str9;
        }

        public static /* synthetic */ SummaryWidgetParams copy$default(SummaryWidgetParams summaryWidgetParams, String str, String str2, String str3, DateTime dateTime, DateTime dateTime2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i14, Object obj) {
            String str17;
            String str18;
            String str19 = (i14 & 1) != 0 ? summaryWidgetParams.airlineLogoURL : str;
            String str20 = (i14 & 2) != 0 ? summaryWidgetParams.airlineName : str2;
            String str21 = (i14 & 4) != 0 ? summaryWidgetParams.operatedByAirlines : str3;
            DateTime dateTime3 = (i14 & 8) != 0 ? summaryWidgetParams.departureTime : dateTime;
            DateTime dateTime4 = (i14 & 16) != 0 ? summaryWidgetParams.arrivalTime : dateTime2;
            String str22 = (i14 & 32) != 0 ? summaryWidgetParams.departureAirportCode : str4;
            String str23 = (i14 & 64) != 0 ? summaryWidgetParams.departureAirportCity : str5;
            String str24 = (i14 & 128) != 0 ? summaryWidgetParams.arrivalAirportCode : str6;
            String str25 = (i14 & 256) != 0 ? summaryWidgetParams.arrivalAirportCity : str7;
            String str26 = (i14 & 512) != 0 ? summaryWidgetParams.departureTerminal : str8;
            String str27 = (i14 & 1024) != 0 ? summaryWidgetParams.arrivalTerminal : str9;
            String str28 = (i14 & 2048) != 0 ? summaryWidgetParams.seats : str10;
            String str29 = (i14 & 4096) != 0 ? summaryWidgetParams.cabinCodeLocalized : str11;
            String str30 = (i14 & Segment.SIZE) != 0 ? summaryWidgetParams.bookingCode : str12;
            String str31 = str19;
            String str32 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? summaryWidgetParams.seatConfirmation : str13;
            String str33 = (i14 & 32768) != 0 ? summaryWidgetParams.redEyeDays : str14;
            String str34 = (i14 & 65536) != 0 ? summaryWidgetParams.airlineCode : str15;
            if ((i14 & 131072) != 0) {
                str18 = str34;
                str17 = summaryWidgetParams.flightNumber;
            } else {
                str17 = str16;
                str18 = str34;
            }
            return summaryWidgetParams.copy(str31, str20, str21, dateTime3, dateTime4, str22, str23, str24, str25, str26, str27, str28, str29, str30, str32, str33, str18, str17);
        }

        /* renamed from: component1, reason: from getter */
        public final String getAirlineLogoURL() {
            return this.airlineLogoURL;
        }

        /* renamed from: component10, reason: from getter */
        public final String getDepartureTerminal() {
            return this.departureTerminal;
        }

        /* renamed from: component11, reason: from getter */
        public final String getArrivalTerminal() {
            return this.arrivalTerminal;
        }

        @NotNull
        /* renamed from: component12, reason: from getter */
        public final String getSeats() {
            return this.seats;
        }

        @NotNull
        /* renamed from: component13, reason: from getter */
        public final String getCabinCodeLocalized() {
            return this.cabinCodeLocalized;
        }

        /* renamed from: component14, reason: from getter */
        public final String getBookingCode() {
            return this.bookingCode;
        }

        /* renamed from: component15, reason: from getter */
        public final String getSeatConfirmation() {
            return this.seatConfirmation;
        }

        /* renamed from: component16, reason: from getter */
        public final String getRedEyeDays() {
            return this.redEyeDays;
        }

        /* renamed from: component17, reason: from getter */
        public final String getAirlineCode() {
            return this.airlineCode;
        }

        /* renamed from: component18, reason: from getter */
        public final String getFlightNumber() {
            return this.flightNumber;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getAirlineName() {
            return this.airlineName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getOperatedByAirlines() {
            return this.operatedByAirlines;
        }

        /* renamed from: component4, reason: from getter */
        public final DateTime getDepartureTime() {
            return this.departureTime;
        }

        /* renamed from: component5, reason: from getter */
        public final DateTime getArrivalTime() {
            return this.arrivalTime;
        }

        @NotNull
        /* renamed from: component6, reason: from getter */
        public final String getDepartureAirportCode() {
            return this.departureAirportCode;
        }

        @NotNull
        /* renamed from: component7, reason: from getter */
        public final String getDepartureAirportCity() {
            return this.departureAirportCity;
        }

        @NotNull
        /* renamed from: component8, reason: from getter */
        public final String getArrivalAirportCode() {
            return this.arrivalAirportCode;
        }

        @NotNull
        /* renamed from: component9, reason: from getter */
        public final String getArrivalAirportCity() {
            return this.arrivalAirportCity;
        }

        @NotNull
        public final SummaryWidgetParams copy(String airlineLogoURL, @NotNull String airlineName, String operatedByAirlines, DateTime departureTime, DateTime arrivalTime, @NotNull String departureAirportCode, @NotNull String departureAirportCity, @NotNull String arrivalAirportCode, @NotNull String arrivalAirportCity, String departureTerminal, String arrivalTerminal, @NotNull String seats, @NotNull String cabinCodeLocalized, String bookingCode, String seatConfirmation, String redEyeDays, String airlineCode, String flightNumber) {
            Intrinsics.checkNotNullParameter(airlineName, "airlineName");
            Intrinsics.checkNotNullParameter(departureAirportCode, "departureAirportCode");
            Intrinsics.checkNotNullParameter(departureAirportCity, "departureAirportCity");
            Intrinsics.checkNotNullParameter(arrivalAirportCode, "arrivalAirportCode");
            Intrinsics.checkNotNullParameter(arrivalAirportCity, "arrivalAirportCity");
            Intrinsics.checkNotNullParameter(seats, "seats");
            Intrinsics.checkNotNullParameter(cabinCodeLocalized, "cabinCodeLocalized");
            return new SummaryWidgetParams(airlineLogoURL, airlineName, operatedByAirlines, departureTime, arrivalTime, departureAirportCode, departureAirportCity, arrivalAirportCode, arrivalAirportCity, departureTerminal, arrivalTerminal, seats, cabinCodeLocalized, bookingCode, seatConfirmation, redEyeDays, airlineCode, flightNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SummaryWidgetParams)) {
                return false;
            }
            SummaryWidgetParams summaryWidgetParams = (SummaryWidgetParams) other;
            return Intrinsics.m123810e(this.airlineLogoURL, summaryWidgetParams.airlineLogoURL) && Intrinsics.m123810e(this.airlineName, summaryWidgetParams.airlineName) && Intrinsics.m123810e(this.operatedByAirlines, summaryWidgetParams.operatedByAirlines) && Intrinsics.m123810e(this.departureTime, summaryWidgetParams.departureTime) && Intrinsics.m123810e(this.arrivalTime, summaryWidgetParams.arrivalTime) && Intrinsics.m123810e(this.departureAirportCode, summaryWidgetParams.departureAirportCode) && Intrinsics.m123810e(this.departureAirportCity, summaryWidgetParams.departureAirportCity) && Intrinsics.m123810e(this.arrivalAirportCode, summaryWidgetParams.arrivalAirportCode) && Intrinsics.m123810e(this.arrivalAirportCity, summaryWidgetParams.arrivalAirportCity) && Intrinsics.m123810e(this.departureTerminal, summaryWidgetParams.departureTerminal) && Intrinsics.m123810e(this.arrivalTerminal, summaryWidgetParams.arrivalTerminal) && Intrinsics.m123810e(this.seats, summaryWidgetParams.seats) && Intrinsics.m123810e(this.cabinCodeLocalized, summaryWidgetParams.cabinCodeLocalized) && Intrinsics.m123810e(this.bookingCode, summaryWidgetParams.bookingCode) && Intrinsics.m123810e(this.seatConfirmation, summaryWidgetParams.seatConfirmation) && Intrinsics.m123810e(this.redEyeDays, summaryWidgetParams.redEyeDays) && Intrinsics.m123810e(this.airlineCode, summaryWidgetParams.airlineCode) && Intrinsics.m123810e(this.flightNumber, summaryWidgetParams.flightNumber);
        }

        public final String getAirlineCode() {
            return this.airlineCode;
        }

        public final String getAirlineLogoURL() {
            return this.airlineLogoURL;
        }

        @NotNull
        public final String getAirlineName() {
            return this.airlineName;
        }

        @NotNull
        public final String getArrivalAirportCity() {
            return this.arrivalAirportCity;
        }

        @NotNull
        public final String getArrivalAirportCode() {
            return this.arrivalAirportCode;
        }

        public final String getArrivalTerminal() {
            return this.arrivalTerminal;
        }

        public final DateTime getArrivalTime() {
            return this.arrivalTime;
        }

        public final String getBookingCode() {
            return this.bookingCode;
        }

        @NotNull
        public final String getCabinCodeLocalized() {
            return this.cabinCodeLocalized;
        }

        @NotNull
        public final String getDepartureAirportCity() {
            return this.departureAirportCity;
        }

        @NotNull
        public final String getDepartureAirportCode() {
            return this.departureAirportCode;
        }

        public final String getDepartureTerminal() {
            return this.departureTerminal;
        }

        public final DateTime getDepartureTime() {
            return this.departureTime;
        }

        public final String getFlightNumber() {
            return this.flightNumber;
        }

        public final String getOperatedByAirlines() {
            return this.operatedByAirlines;
        }

        public final String getRedEyeDays() {
            return this.redEyeDays;
        }

        public final String getSeatConfirmation() {
            return this.seatConfirmation;
        }

        @NotNull
        public final String getSeats() {
            return this.seats;
        }

        public int hashCode() {
            String str = this.airlineLogoURL;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.airlineName.hashCode()) * 31;
            String str2 = this.operatedByAirlines;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            DateTime dateTime = this.departureTime;
            int iHashCode3 = (iHashCode2 + (dateTime == null ? 0 : dateTime.hashCode())) * 31;
            DateTime dateTime2 = this.arrivalTime;
            int iHashCode4 = (((((((((iHashCode3 + (dateTime2 == null ? 0 : dateTime2.hashCode())) * 31) + this.departureAirportCode.hashCode()) * 31) + this.departureAirportCity.hashCode()) * 31) + this.arrivalAirportCode.hashCode()) * 31) + this.arrivalAirportCity.hashCode()) * 31;
            String str3 = this.departureTerminal;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.arrivalTerminal;
            int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.seats.hashCode()) * 31) + this.cabinCodeLocalized.hashCode()) * 31;
            String str5 = this.bookingCode;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.seatConfirmation;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.redEyeDays;
            int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.airlineCode;
            int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.flightNumber;
            return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
        }

        public final void setArrivalTerminal(String str) {
            this.arrivalTerminal = str;
        }

        public final void setDepartureTerminal(String str) {
            this.departureTerminal = str;
        }

        @NotNull
        public String toString() {
            return "SummaryWidgetParams(airlineLogoURL=" + this.airlineLogoURL + ", airlineName=" + this.airlineName + ", operatedByAirlines=" + this.operatedByAirlines + ", departureTime=" + this.departureTime + ", arrivalTime=" + this.arrivalTime + ", departureAirportCode=" + this.departureAirportCode + ", departureAirportCity=" + this.departureAirportCity + ", arrivalAirportCode=" + this.arrivalAirportCode + ", arrivalAirportCity=" + this.arrivalAirportCity + ", departureTerminal=" + this.departureTerminal + ", arrivalTerminal=" + this.arrivalTerminal + ", seats=" + this.seats + ", cabinCodeLocalized=" + this.cabinCodeLocalized + ", bookingCode=" + this.bookingCode + ", seatConfirmation=" + this.seatConfirmation + ", redEyeDays=" + this.redEyeDays + ", airlineCode=" + this.airlineCode + ", flightNumber=" + this.flightNumber + ")";
        }
    }

    /* compiled from: FlightItinSegmentSummaryViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$TerminalGateParams;", "", "departureTerminalGate", "", "arrivalTerminalGate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDepartureTerminalGate", "()Ljava/lang/String;", "getArrivalTerminalGate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TerminalGateParams {
        public static final int $stable = 0;
        private final String arrivalTerminalGate;
        private final String departureTerminalGate;

        public TerminalGateParams(String str, String str2) {
            this.departureTerminalGate = str;
            this.arrivalTerminalGate = str2;
        }

        public static /* synthetic */ TerminalGateParams copy$default(TerminalGateParams terminalGateParams, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = terminalGateParams.departureTerminalGate;
            }
            if ((i14 & 2) != 0) {
                str2 = terminalGateParams.arrivalTerminalGate;
            }
            return terminalGateParams.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getDepartureTerminalGate() {
            return this.departureTerminalGate;
        }

        /* renamed from: component2, reason: from getter */
        public final String getArrivalTerminalGate() {
            return this.arrivalTerminalGate;
        }

        @NotNull
        public final TerminalGateParams copy(String departureTerminalGate, String arrivalTerminalGate) {
            return new TerminalGateParams(departureTerminalGate, arrivalTerminalGate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TerminalGateParams)) {
                return false;
            }
            TerminalGateParams terminalGateParams = (TerminalGateParams) other;
            return Intrinsics.m123810e(this.departureTerminalGate, terminalGateParams.departureTerminalGate) && Intrinsics.m123810e(this.arrivalTerminalGate, terminalGateParams.arrivalTerminalGate);
        }

        public final String getArrivalTerminalGate() {
            return this.arrivalTerminalGate;
        }

        public final String getDepartureTerminalGate() {
            return this.departureTerminalGate;
        }

        public int hashCode() {
            String str = this.departureTerminalGate;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.arrivalTerminalGate;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TerminalGateParams(departureTerminalGate=" + this.departureTerminalGate + ", arrivalTerminalGate=" + this.arrivalTerminalGate + ")";
        }
    }

    /* compiled from: FlightItinSegmentSummaryViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/details/summary/segment/FlightItinSegmentSummaryViewModelImpl$TimingWidgetParams;", "", "departureTime", "", "arrivalTime", "departureAirport", "arrivalAirport", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDepartureTime", "()Ljava/lang/String;", "getArrivalTime", "getDepartureAirport", "getArrivalAirport", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TimingWidgetParams {
        public static final int $stable = 0;

        @NotNull
        private final String arrivalAirport;

        @NotNull
        private final String arrivalTime;

        @NotNull
        private final String departureAirport;

        @NotNull
        private final String departureTime;

        public TimingWidgetParams(@NotNull String departureTime, @NotNull String arrivalTime, @NotNull String departureAirport, @NotNull String arrivalAirport) {
            Intrinsics.checkNotNullParameter(departureTime, "departureTime");
            Intrinsics.checkNotNullParameter(arrivalTime, "arrivalTime");
            Intrinsics.checkNotNullParameter(departureAirport, "departureAirport");
            Intrinsics.checkNotNullParameter(arrivalAirport, "arrivalAirport");
            this.departureTime = departureTime;
            this.arrivalTime = arrivalTime;
            this.departureAirport = departureAirport;
            this.arrivalAirport = arrivalAirport;
        }

        public static /* synthetic */ TimingWidgetParams copy$default(TimingWidgetParams timingWidgetParams, String str, String str2, String str3, String str4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = timingWidgetParams.departureTime;
            }
            if ((i14 & 2) != 0) {
                str2 = timingWidgetParams.arrivalTime;
            }
            if ((i14 & 4) != 0) {
                str3 = timingWidgetParams.departureAirport;
            }
            if ((i14 & 8) != 0) {
                str4 = timingWidgetParams.arrivalAirport;
            }
            return timingWidgetParams.copy(str, str2, str3, str4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getDepartureTime() {
            return this.departureTime;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getArrivalTime() {
            return this.arrivalTime;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getDepartureAirport() {
            return this.departureAirport;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getArrivalAirport() {
            return this.arrivalAirport;
        }

        @NotNull
        public final TimingWidgetParams copy(@NotNull String departureTime, @NotNull String arrivalTime, @NotNull String departureAirport, @NotNull String arrivalAirport) {
            Intrinsics.checkNotNullParameter(departureTime, "departureTime");
            Intrinsics.checkNotNullParameter(arrivalTime, "arrivalTime");
            Intrinsics.checkNotNullParameter(departureAirport, "departureAirport");
            Intrinsics.checkNotNullParameter(arrivalAirport, "arrivalAirport");
            return new TimingWidgetParams(departureTime, arrivalTime, departureAirport, arrivalAirport);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimingWidgetParams)) {
                return false;
            }
            TimingWidgetParams timingWidgetParams = (TimingWidgetParams) other;
            return Intrinsics.m123810e(this.departureTime, timingWidgetParams.departureTime) && Intrinsics.m123810e(this.arrivalTime, timingWidgetParams.arrivalTime) && Intrinsics.m123810e(this.departureAirport, timingWidgetParams.departureAirport) && Intrinsics.m123810e(this.arrivalAirport, timingWidgetParams.arrivalAirport);
        }

        @NotNull
        public final String getArrivalAirport() {
            return this.arrivalAirport;
        }

        @NotNull
        public final String getArrivalTime() {
            return this.arrivalTime;
        }

        @NotNull
        public final String getDepartureAirport() {
            return this.departureAirport;
        }

        @NotNull
        public final String getDepartureTime() {
            return this.departureTime;
        }

        public int hashCode() {
            return (((((this.departureTime.hashCode() * 31) + this.arrivalTime.hashCode()) * 31) + this.departureAirport.hashCode()) * 31) + this.arrivalAirport.hashCode();
        }

        @NotNull
        public String toString() {
            return "TimingWidgetParams(departureTime=" + this.departureTime + ", arrivalTime=" + this.arrivalTime + ", departureAirport=" + this.departureAirport + ", arrivalAirport=" + this.arrivalAirport + ")";
        }
    }

    public FlightItinSegmentSummaryViewModelImpl(@NotNull IFlightStatsService flightStatsService, @NotNull DateTimeSource dateTimeSource, @NotNull StringSource stringProvider, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(flightStatsService, "flightStatsService");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.flightStatsService = flightStatsService;
        this.dateTimeSource = dateTimeSource;
        this.stringProvider = stringProvider;
        this.systemEventLogger = systemEventLogger;
        C78332b<AirlineWidgetParams> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.createAirlineWidgetSubject = c78332bM246056c;
        C78332b<TimingWidgetParams> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.createTimingWidgetSubject = c78332bM246056c2;
        C78332b<TerminalGateParams> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.updateTerminalGateSubject = c78332bM246056c3;
        C78332b<SeatingWidgetParams> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.createSeatingWidgetSubject = c78332bM246056c4;
        C78332b<RedEyeParams> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.createRedEyeWidgetSubject = c78332bM246056c5;
        C78332b<FlightStatsParams> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.updateFlightStatusViewsSubject = c78332bM246056c6;
        C78332b<Pair<SummaryWidgetParams, DateTime>> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.makeFlightStatsCallSubject = c78332bM246056c7;
        C78332b<Pair<FlightStats, DateTime>> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.updateFlightStatusTimesSubject = c78332bM246056c8;
        C78332b<SummaryWidgetParams> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.bindViewsSubject = c78332bM246056c9;
        getMakeFlightStatsCallSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<SummaryWidgetParams, DateTime> pair) {
                SummaryWidgetParams summaryWidgetParamsM122970e = pair.m122970e();
                DateTime dateTimeM122971f = pair.m122971f();
                String airlineCode = summaryWidgetParamsM122970e.getAirlineCode();
                String flightNumber = summaryWidgetParamsM122970e.getFlightNumber();
                String departureAirportCode = summaryWidgetParamsM122970e.getDepartureAirportCode();
                if (airlineCode == null || flightNumber == null) {
                    return;
                }
                FlightItinSegmentSummaryViewModelImpl.this.flightStatsService.getFlightStats(airlineCode, flightNumber, dateTimeM122971f, departureAirportCode, FlightItinSegmentSummaryViewModelImpl.this.getFlightStatsObserver(dateTimeM122971f));
            }
        });
        getUpdateFlightStatusTimesSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModelImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<FlightStats, DateTime> pair) {
                Status status;
                String departureGate;
                String departureTerminal;
                String arrivalTerminal;
                String arrivalGate;
                FlightStatsDate estimatedGateArrival;
                FlightStatsDate estimatedGateDeparture;
                FlightStats flightStatsM122970e = pair.m122970e();
                DateTime dateTimeM122971f = pair.m122971f();
                Request flightStatsRequest = flightStatsM122970e.getFlightStatsRequest();
                DateTime dateTime = null;
                String url = flightStatsRequest != null ? flightStatsRequest.getUrl() : null;
                List<Status> flightStatuses = flightStatsM122970e.getFlightStatuses();
                if (flightStatuses == null || (status = (Status) CollectionsKt.firstOrNull(flightStatuses)) == null) {
                    return;
                }
                FlightItinSegmentSummaryViewModelImpl flightItinSegmentSummaryViewModelImpl = FlightItinSegmentSummaryViewModelImpl.this;
                OperationalTimes operationalTimes = status.getOperationalTimes();
                CarrierCode carrier = status.getCarrier();
                String name = carrier != null ? carrier.getName() : null;
                String flightNumber = status.getFlightNumber();
                String status2 = status.getStatus();
                DateTime dateTime2 = (operationalTimes == null || (estimatedGateDeparture = operationalTimes.getEstimatedGateDeparture()) == null) ? null : TripExtensionsKt.getDateTime(estimatedGateDeparture);
                if (operationalTimes != null && (estimatedGateArrival = operationalTimes.getEstimatedGateArrival()) != null) {
                    dateTime = TripExtensionsKt.getDateTime(estimatedGateArrival);
                }
                flightItinSegmentSummaryViewModelImpl.updateFlightStatusTimes(status2, dateTimeM122971f, dateTime2, dateTime, name, flightNumber, url);
                AirportResources airportResources = status.getAirportResources();
                String str = "";
                if (airportResources == null || (departureGate = airportResources.getDepartureGate()) == null) {
                    departureGate = "";
                }
                AirportResources airportResources2 = status.getAirportResources();
                if (airportResources2 == null || (departureTerminal = airportResources2.getDepartureTerminal()) == null) {
                    departureTerminal = "";
                }
                AirportResources airportResources3 = status.getAirportResources();
                if (airportResources3 == null || (arrivalTerminal = airportResources3.getArrivalTerminal()) == null) {
                    arrivalTerminal = "";
                }
                AirportResources airportResources4 = status.getAirportResources();
                if (airportResources4 != null && (arrivalGate = airportResources4.getArrivalGate()) != null) {
                    str = arrivalGate;
                }
                flightItinSegmentSummaryViewModelImpl.getUpdateTerminalGateSubject().onNext(new TerminalGateParams(flightItinSegmentSummaryViewModelImpl.getTerminalGateString(departureTerminal, departureGate), flightItinSegmentSummaryViewModelImpl.getTerminalGateString(arrivalTerminal, str)));
            }
        });
        getBindViewsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModelImpl.3
            @Override // zs3.InterfaceC88517g
            public final void accept(SummaryWidgetParams summaryWidgetParams) {
                FlightItinSegmentSummaryViewModelImpl flightItinSegmentSummaryViewModelImpl = FlightItinSegmentSummaryViewModelImpl.this;
                Intrinsics.m123812g(summaryWidgetParams);
                flightItinSegmentSummaryViewModelImpl.bindSegmentInformationToViews(summaryWidgetParams);
            }
        });
    }

    private final String appendSeats(List<SeatInfo> seatList, String seats, int numberOfSeats) {
        for (int i14 = 1; i14 < numberOfSeats; i14++) {
            String assigned = seatList.get(i14).getAssigned();
            if (assigned != null) {
                seats = ((Object) seats) + ", " + assigned;
            }
        }
        return seats;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindSegmentInformationToViews(com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModelImpl.SummaryWidgetParams r17) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModelImpl.bindSegmentInformationToViews(com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModelImpl$SummaryWidgetParams):void");
    }

    /* renamed from: component1, reason: from getter */
    private final IFlightStatsService getFlightStatsService() {
        return this.flightStatsService;
    }

    /* renamed from: component2, reason: from getter */
    private final DateTimeSource getDateTimeSource() {
        return this.dateTimeSource;
    }

    /* renamed from: component3, reason: from getter */
    private final StringSource getStringProvider() {
        return this.stringProvider;
    }

    /* renamed from: component4, reason: from getter */
    private final SystemEventLogger getSystemEventLogger() {
        return this.systemEventLogger;
    }

    public static /* synthetic */ FlightItinSegmentSummaryViewModelImpl copy$default(FlightItinSegmentSummaryViewModelImpl flightItinSegmentSummaryViewModelImpl, IFlightStatsService iFlightStatsService, DateTimeSource dateTimeSource, StringSource stringSource, SystemEventLogger systemEventLogger, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            iFlightStatsService = flightItinSegmentSummaryViewModelImpl.flightStatsService;
        }
        if ((i14 & 2) != 0) {
            dateTimeSource = flightItinSegmentSummaryViewModelImpl.dateTimeSource;
        }
        if ((i14 & 4) != 0) {
            stringSource = flightItinSegmentSummaryViewModelImpl.stringProvider;
        }
        if ((i14 & 8) != 0) {
            systemEventLogger = flightItinSegmentSummaryViewModelImpl.systemEventLogger;
        }
        return flightItinSegmentSummaryViewModelImpl.copy(iFlightStatsService, dateTimeSource, stringSource, systemEventLogger);
    }

    private final Map<String, String> flightDetailsLogged(DateTime scheduledDepartureTime, DateTime estimatedGateDepartureTime, DateTime estimatedGateArrivalTime, String airlineCode, String flightNumber, String requestUrl) {
        String string = estimatedGateDepartureTime != null ? estimatedGateDepartureTime.toString() : null;
        if (string == null) {
            string = "";
        }
        Pair pairM122991a = TuplesKt.m122991a("DepartureDateTimeFromFlightStats", string);
        String string2 = scheduledDepartureTime != null ? scheduledDepartureTime.toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        Pair pairM122991a2 = TuplesKt.m122991a("DepartureTimeFromAPI", string2);
        String string3 = estimatedGateArrivalTime != null ? estimatedGateArrivalTime.toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        return C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("ArrivalDateTimeFromFlightStats", string3), TuplesKt.m122991a("DepartureLocalDateTimeFromFlightStats", String.valueOf(estimatedGateDepartureTime != null ? estimatedGateDepartureTime.toLocalDateTime() : null)), TuplesKt.m122991a("DepartureLocalDateTimeFromAPI", String.valueOf(scheduledDepartureTime != null ? scheduledDepartureTime.toLocalDateTime() : null)), TuplesKt.m122991a("AirlineCode", airlineCode == null ? "" : airlineCode), TuplesKt.m122991a("FlightNumber", flightNumber == null ? "" : flightNumber), TuplesKt.m122991a("FlightStatsRequestUrl", requestUrl != null ? requestUrl : ""));
    }

    private final String getAirlineLogoURL(String legAirlineLogoUrl, String segmentAirlineLogoUrl) {
        return (segmentAirlineLogoUrl == null || segmentAirlineLogoUrl.length() == 0) ? legAirlineLogoUrl : segmentAirlineLogoUrl;
    }

    private final String getAirlineTitle(String airlineName, String flightNumber) {
        if (airlineName == null || flightNumber == null) {
            return "";
        }
        return airlineName + " " + flightNumber;
    }

    private final String getCabinCodeString(String cabinCode) {
        StringBuilder sb4 = new StringBuilder(" • ");
        if (cabinCode != null) {
            sb4.append(cabinCode);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC35180d<FlightStats> getFlightStatsObserver(final DateTime scheduledDepartureTime) {
        return new AbstractC35180d<FlightStats>() { // from class: com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModelImpl.getFlightStatsObserver.1
            @Override // ws3.InterfaceC80832a0
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                Log.m40551d("Flight Stats Call Failed. Not updating segment info.");
            }

            @Override // ws3.InterfaceC80832a0
            public void onSuccess(FlightStats flightStats) {
                Intrinsics.checkNotNullParameter(flightStats, "flightStats");
                if (flightStats.getError() == null) {
                    FlightItinSegmentSummaryViewModelImpl.this.getUpdateFlightStatusTimesSubject().onNext(new Pair<>(flightStats, scheduledDepartureTime));
                }
            }
        };
    }

    private final String getRedEyeDays(DateTime departureDate, DateTime arrivalDate) {
        StringBuilder sb4;
        if (departureDate == null || arrivalDate == null) {
            return null;
        }
        int iDaysBetween = BaseJodaUtils.daysBetween(departureDate, arrivalDate);
        if (iDaysBetween > 0) {
            sb4 = new StringBuilder(FlightsConstants.PLUS_OPERATOR);
            sb4.append(iDaysBetween);
        } else {
            sb4 = new StringBuilder();
        }
        return sb4.toString();
    }

    private final String getSeatsString(Flight segment) {
        List<SeatInfo> seatList = segment.getSeatList();
        if (seatList == null || seatList.isEmpty()) {
            Boolean boolIsSeatMapAvailable = segment.isSeatMapAvailable();
            return boolIsSeatMapAvailable != null ? boolIsSeatMapAvailable.booleanValue() : false ? this.stringProvider.fetch(C9867R.string.select_seat_prompt) : this.stringProvider.fetch(C9867R.string.seat_selection_not_available);
        }
        String assigned = ((SeatInfo) CollectionsKt.m123361v0(seatList)).getAssigned();
        if (assigned == null) {
            assigned = "";
        }
        int size = seatList.size();
        return (2 > size || size >= 7) ? seatList.size() > 6 ? appendSeats(seatList, assigned, 6) : assigned : appendSeats(seatList, assigned, seatList.size());
    }

    @NotNull
    public final FlightItinSegmentSummaryViewModelImpl copy(@NotNull IFlightStatsService flightStatsService, @NotNull DateTimeSource dateTimeSource, @NotNull StringSource stringProvider, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(flightStatsService, "flightStatsService");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        return new FlightItinSegmentSummaryViewModelImpl(flightStatsService, dateTimeSource, stringProvider, systemEventLogger);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightItinSegmentSummaryViewModelImpl)) {
            return false;
        }
        FlightItinSegmentSummaryViewModelImpl flightItinSegmentSummaryViewModelImpl = (FlightItinSegmentSummaryViewModelImpl) other;
        return Intrinsics.m123810e(this.flightStatsService, flightItinSegmentSummaryViewModelImpl.flightStatsService) && Intrinsics.m123810e(this.dateTimeSource, flightItinSegmentSummaryViewModelImpl.dateTimeSource) && Intrinsics.m123810e(this.stringProvider, flightItinSegmentSummaryViewModelImpl.stringProvider) && Intrinsics.m123810e(this.systemEventLogger, flightItinSegmentSummaryViewModelImpl.systemEventLogger);
    }

    @Override // com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModel
    @NotNull
    public C78332b<SummaryWidgetParams> getBindViewsSubject() {
        return this.bindViewsSubject;
    }

    @Override // com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModel
    @NotNull
    public C78332b<AirlineWidgetParams> getCreateAirlineWidgetSubject() {
        return this.createAirlineWidgetSubject;
    }

    @Override // com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModel
    @NotNull
    public C78332b<RedEyeParams> getCreateRedEyeWidgetSubject() {
        return this.createRedEyeWidgetSubject;
    }

    @Override // com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModel
    @NotNull
    public C78332b<SeatingWidgetParams> getCreateSeatingWidgetSubject() {
        return this.createSeatingWidgetSubject;
    }

    @Override // com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModel
    @NotNull
    public C78332b<TimingWidgetParams> getCreateTimingWidgetSubject() {
        return this.createTimingWidgetSubject;
    }

    @Override // com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModel
    @NotNull
    public C78332b<Pair<SummaryWidgetParams, DateTime>> getMakeFlightStatsCallSubject() {
        return this.makeFlightStatsCallSubject;
    }

    @Override // com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModel
    @NotNull
    public SummaryWidgetParams getSummaryWidgetParams(@NotNull Flight segment, String airlineLogoUrl) {
        String airportCode;
        String city;
        String airportCode2;
        String city2;
        Intrinsics.checkNotNullParameter(segment, "segment");
        ItinTime departureTime = segment.getDepartureTime();
        DateTime dateTime = departureTime != null ? departureTime.getDateTime() : null;
        ItinTime arrivalTime = segment.getArrivalTime();
        DateTime dateTime2 = arrivalTime != null ? arrivalTime.getDateTime() : null;
        String airlineLogoURL = getAirlineLogoURL(airlineLogoUrl, segment.getAirlineLogoURL());
        String airlineTitle = getAirlineTitle(segment.getAirlineName(), segment.getFlightNumber());
        String operatedByAirCarrierName = segment.getOperatedByAirCarrierName();
        FlightLocation departureLocation = segment.getDepartureLocation();
        if (departureLocation == null || (airportCode = departureLocation.getAirportCode()) == null) {
            airportCode = "";
        }
        FlightLocation departureLocation2 = segment.getDepartureLocation();
        if (departureLocation2 == null || (city = departureLocation2.getCity()) == null) {
            city = "";
        }
        FlightLocation arrivalLocation = segment.getArrivalLocation();
        if (arrivalLocation == null || (airportCode2 = arrivalLocation.getAirportCode()) == null) {
            airportCode2 = "";
        }
        FlightLocation arrivalLocation2 = segment.getArrivalLocation();
        if (arrivalLocation2 == null || (city2 = arrivalLocation2.getCity()) == null) {
            city2 = "";
        }
        String departureTerminal = segment.getDepartureTerminal();
        String arrivalTerminal = segment.getArrivalTerminal();
        String seatsString = getSeatsString(segment);
        String cabinCodeString = getCabinCodeString(segment.getCabinCodeLocalized());
        String bookingCode = segment.getBookingCode();
        List<SeatInfo> seatList = segment.getSeatList();
        return new SummaryWidgetParams(airlineLogoURL, airlineTitle, operatedByAirCarrierName, dateTime, dateTime2, airportCode, city, airportCode2, city2, departureTerminal, arrivalTerminal, seatsString, cabinCodeString, bookingCode, (seatList == null || !(seatList.isEmpty() ^ true)) ? null : this.stringProvider.fetch(C9867R.string.confirm_seat_selection), getRedEyeDays(dateTime, dateTime2), segment.getAirlineCode(), segment.getFlightNumber());
    }

    public final String getTerminalGateString(String terminal, String gate) {
        if ((terminal == null || terminal.length() == 0) && (gate == null || gate.length() == 0)) {
            return null;
        }
        if (terminal == null || terminal.length() == 0) {
            StringSource stringSource = this.stringProvider;
            int i14 = C9867R.string.itin_flight_summary_gate_TEMPLATE;
            Intrinsics.m123812g(gate);
            return stringSource.fetchWithPhrase(i14, C41076s.m123584f(TuplesKt.m122991a("gate", gate)));
        }
        if (gate == null || gate.length() == 0) {
            return this.stringProvider.fetchWithPhrase(C9867R.string.itin_flight_summary_terminal_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("terminal", terminal)));
        }
        return this.stringProvider.fetchWithPhrase(C9867R.string.itin_flight_summary_terminal_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("terminal", terminal))) + ", " + this.stringProvider.fetchWithPhrase(C9867R.string.itin_flight_summary_gate_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("gate", gate)));
    }

    @Override // com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModel
    @NotNull
    public C78332b<Pair<FlightStats, DateTime>> getUpdateFlightStatusTimesSubject() {
        return this.updateFlightStatusTimesSubject;
    }

    @Override // com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModel
    @NotNull
    public C78332b<FlightStatsParams> getUpdateFlightStatusViewsSubject() {
        return this.updateFlightStatusViewsSubject;
    }

    @Override // com.expedia.bookings.itin.flight.details.summary.segment.FlightItinSegmentSummaryViewModel
    @NotNull
    public C78332b<TerminalGateParams> getUpdateTerminalGateSubject() {
        return this.updateTerminalGateSubject;
    }

    public int hashCode() {
        return (((((this.flightStatsService.hashCode() * 31) + this.dateTimeSource.hashCode()) * 31) + this.stringProvider.hashCode()) * 31) + this.systemEventLogger.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightItinSegmentSummaryViewModelImpl(flightStatsService=" + this.flightStatsService + ", dateTimeSource=" + this.dateTimeSource + ", stringProvider=" + this.stringProvider + ", systemEventLogger=" + this.systemEventLogger + ")";
    }

    public final void updateFlightStatusTimes(String flightStatus, DateTime scheduledDepartureTime, DateTime estimatedGateDepartureTime, DateTime estimatedGateArrivalTime, String airlineCode, String flightNumber, String requestUrl) {
        if (Intrinsics.m123810e(flightStatus, "C")) {
            String strFetch = this.stringProvider.fetch(C9867R.string.itin_flight_summary_status_indicator_text_cancelled);
            getUpdateFlightStatusViewsSubject().onNext(new FlightStatsParams(C9867R.drawable.flight_status_indicator_error_background, strFetch, strFetch, C9867R.color.itin_status_indicator_error, null, null, FlightStatus.CANCELLED));
            return;
        }
        if (scheduledDepartureTime == null || estimatedGateDepartureTime == null || estimatedGateArrivalTime == null) {
            return;
        }
        LocalDateTime localDateTime = estimatedGateDepartureTime.toLocalDateTime();
        LocalDateTime localDateTime2 = scheduledDepartureTime.toLocalDateTime();
        Intrinsics.m123812g(localDateTime2);
        Intrinsics.m123812g(localDateTime);
        int minutesBetween = DateRangeUtils.getMinutesBetween(localDateTime2, localDateTime);
        if (minutesBetween < 0) {
            String strFetch2 = this.stringProvider.fetch(C9867R.string.itin_flight_summary_status_indicator_text_early_departure);
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new ItinFlightDelayLoggingLevel(), flightDetailsLogged(scheduledDepartureTime, estimatedGateDepartureTime, estimatedGateArrivalTime, airlineCode, flightNumber, requestUrl), null, 4, null);
            C78332b<FlightStatsParams> updateFlightStatusViewsSubject = getUpdateFlightStatusViewsSubject();
            int i14 = C9867R.drawable.flight_status_indicator_success_background;
            int i15 = C9867R.color.itin_status_indicator_success;
            String strDateTimeTohmma = LocaleBasedDateFormatUtils.dateTimeTohmma(estimatedGateDepartureTime);
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strDateTimeTohmma.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strDateTimeTohmma2 = LocaleBasedDateFormatUtils.dateTimeTohmma(estimatedGateArrivalTime);
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String lowerCase2 = strDateTimeTohmma2.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            updateFlightStatusViewsSubject.onNext(new FlightStatsParams(i14, strFetch2, strFetch2, i15, lowerCase, lowerCase2, FlightStatus.EARLY_DEPARTURE));
            return;
        }
        if (minutesBetween <= 0) {
            String strFetch3 = this.stringProvider.fetch(C9867R.string.itin_flight_summary_status_indicator_text_on_time);
            getUpdateFlightStatusViewsSubject().onNext(new FlightStatsParams(C9867R.drawable.flight_status_indicator_success_background, strFetch3, strFetch3, C9867R.color.itin_status_indicator_success, null, null, FlightStatus.ON_TIME));
            return;
        }
        StringSource stringSource = this.stringProvider;
        int i16 = C9867R.string.itin_flight_summary_status_indicator_text_delayed_by_TEMPLATE;
        DateRangeUtils dateRangeUtils = DateRangeUtils.INSTANCE;
        String strFetchWithPhrase = stringSource.fetchWithPhrase(i16, C41076s.m123584f(TuplesKt.m122991a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, dateRangeUtils.formatDurationDaysHoursMinutes(stringSource, minutesBetween))));
        StringSource stringSource2 = this.stringProvider;
        String strFetchWithPhrase2 = stringSource2.fetchWithPhrase(C9867R.string.itin_flight_summary_status_indicator_text_delayed_by_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, dateRangeUtils.getDurationContDescDaysHoursMins(stringSource2, minutesBetween))));
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new ItinFlightDelayLoggingLevel(), flightDetailsLogged(scheduledDepartureTime, estimatedGateDepartureTime, estimatedGateArrivalTime, airlineCode, flightNumber, requestUrl), null, 4, null);
        C78332b<FlightStatsParams> updateFlightStatusViewsSubject2 = getUpdateFlightStatusViewsSubject();
        int i17 = C9867R.drawable.flight_status_indicator_error_background;
        int i18 = C9867R.color.itin_status_indicator_error;
        String strDateTimeTohmma3 = LocaleBasedDateFormatUtils.dateTimeTohmma(estimatedGateDepartureTime);
        Locale locale3 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
        String lowerCase3 = strDateTimeTohmma3.toLowerCase(locale3);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        String strDateTimeTohmma4 = LocaleBasedDateFormatUtils.dateTimeTohmma(estimatedGateArrivalTime);
        Locale locale4 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
        String lowerCase4 = strDateTimeTohmma4.toLowerCase(locale4);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        updateFlightStatusViewsSubject2.onNext(new FlightStatsParams(i17, strFetchWithPhrase, strFetchWithPhrase2, i18, lowerCase3, lowerCase4, FlightStatus.DELAYED));
    }
}
