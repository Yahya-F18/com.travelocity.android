package com.expedia.bookings.notification;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.notifications.NotificationType;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.Flight;
import com.expedia.bookings.itin.tripstore.data.FlightLocation;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierImpl;
import com.expedia.bookings.utils.DateTimeSource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: FlightNotificationGenerator.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J*\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/notification/FlightNotificationGenerator;", "Lcom/expedia/bookings/notification/LOBNotificationGenerator;", "airlineCheckInIntervals", "Lcom/expedia/bookings/notification/AirLineCheckInIntervals;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "notificationManager", "Lcom/expedia/bookings/notification/INotificationManager;", "deeplinkGenerator", "Lcom/expedia/bookings/notification/TripsDeepLinkGenerator;", "notificationBuilder", "Lcom/expedia/bookings/notification/NotificationBuilder;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "(Lcom/expedia/bookings/notification/AirLineCheckInIntervals;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/notification/INotificationManager;Lcom/expedia/bookings/notification/TripsDeepLinkGenerator;Lcom/expedia/bookings/notification/NotificationBuilder;Lcom/expedia/bookings/utils/DateTimeSource;)V", "generateNotifications", "", "Lcom/expedia/bookings/notification/Notification;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "generateCheckinNotification", "uniqueId", "", "itinLeg", "Lcom/expedia/bookings/itin/tripstore/data/ItinLeg;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "deeplink", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightNotificationGenerator implements LOBNotificationGenerator {
    public static final int $stable = 8;

    @NotNull
    private final AirLineCheckInIntervals airlineCheckInIntervals;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final TripsDeepLinkGenerator deeplinkGenerator;

    @NotNull
    private final NotificationBuilder notificationBuilder;

    @NotNull
    private final INotificationManager notificationManager;

    @NotNull
    private final StringSource stringSource;

    public FlightNotificationGenerator(@NotNull AirLineCheckInIntervals airlineCheckInIntervals, @NotNull StringSource stringSource, @NotNull INotificationManager notificationManager, @NotNull TripsDeepLinkGenerator deeplinkGenerator, @NotNull NotificationBuilder notificationBuilder, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(airlineCheckInIntervals, "airlineCheckInIntervals");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(deeplinkGenerator, "deeplinkGenerator");
        Intrinsics.checkNotNullParameter(notificationBuilder, "notificationBuilder");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.airlineCheckInIntervals = airlineCheckInIntervals;
        this.stringSource = stringSource;
        this.notificationManager = notificationManager;
        this.deeplinkGenerator = deeplinkGenerator;
        this.notificationBuilder = notificationBuilder;
        this.dateTimeSource = dateTimeSource;
    }

    private final Notification generateCheckinNotification(String uniqueId, ItinLeg itinLeg, int index, String deeplink) {
        FlightLocation arrivalLocation;
        FlightLocation arrivalLocation2;
        ItinTime departureTime;
        Flight flight = (Flight) CollectionsKt.firstOrNull(itinLeg.getSegments());
        String airlineCode = flight != null ? flight.getAirlineCode() : null;
        String airlineName = flight != null ? flight.getAirlineName() : null;
        DateTime dateTime = (flight == null || (departureTime = flight.getDepartureTime()) == null) ? null : departureTime.getDateTime();
        Flight flight2 = (Flight) CollectionsKt.m123306I0(itinLeg.getSegments());
        String city = (flight2 == null || (arrivalLocation2 = flight2.getArrivalLocation()) == null) ? null : arrivalLocation2.getCity();
        String airportCode = (flight2 == null || (arrivalLocation = flight2.getArrivalLocation()) == null) ? null : arrivalLocation.getAirportCode();
        if (flight != null && airlineCode != null && dateTime != null && airlineName != null && city != null && airportCode != null) {
            long millis = this.airlineCheckInIntervals.getMillis(airlineCode);
            long millis2 = dateTime.getMillis();
            long millis3 = dateTime.getMillis() - millis;
            String str = uniqueId + "_" + index + "_checkin";
            if (!this.notificationManager.wasFired(str) && !this.dateTimeSource.isInThePast(dateTime)) {
                Notification notificationBuild = this.notificationBuilder.build(str, uniqueId, millis3);
                notificationBuild.setExpirationTimeMillis(millis2);
                notificationBuild.setNotificationType(NotificationType.FLIGHT_CHECK_IN);
                notificationBuild.setFlags(1L);
                notificationBuild.setIconResId(C9869R.drawable.ic_stat_flight);
                notificationBuild.setDeepLink(deeplink);
                notificationBuild.setTicker(this.stringSource.fetch(C9869R.string.Check_in_available));
                notificationBuild.setTitle(this.stringSource.fetch(C9869R.string.Check_in_available));
                notificationBuild.setBody(this.stringSource.fetchWithPhrase(C9869R.string.x_flight_to_x_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("airlinename", airlineName), TuplesKt.m122991a("destination", city))));
                notificationBuild.setImageDestination(C10001R.drawable.bg_itin_placeholder_cloud, airportCode);
                return notificationBuild;
            }
        }
        return null;
    }

    @Override // com.expedia.bookings.notification.LOBNotificationGenerator
    @NotNull
    public List<Notification> generateNotifications(@NotNull Itin itin) {
        List<ItinLeg> legs;
        Intrinsics.checkNotNullParameter(itin, "itin");
        List<ItinFlight> allFlights = itin.getAllFlights();
        ArrayList arrayList = new ArrayList();
        ArrayList<ItinFlight> arrayList2 = new ArrayList();
        for (Object obj : allFlights) {
            if (((ItinFlight) obj).getBookingStatus() == BookingStatus.BOOKED) {
                arrayList2.add(obj);
            }
        }
        for (ItinFlight itinFlight : arrayList2) {
            String uniqueID = itinFlight.getUniqueID();
            if (uniqueID != null && (legs = itinFlight.getLegs()) != null) {
                int i14 = 0;
                for (Object obj2 : legs) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    ItinLeg itinLeg = (ItinLeg) obj2;
                    String tripId = itin.getTripId();
                    String tripNumber = itin.getTripNumber();
                    if (tripId != null && tripNumber != null) {
                        Notification notificationGenerateCheckinNotification = generateCheckinNotification(uniqueID, itinLeg, i14, this.deeplinkGenerator.generateForDetails(new ItinIdentifierImpl(tripId, uniqueID, String.valueOf(i14)), tripNumber));
                        if (notificationGenerateCheckinNotification != null) {
                            arrayList.add(notificationGenerateCheckinNotification);
                        }
                    }
                    i14 = i15;
                }
            }
        }
        return arrayList;
    }
}
