package com.expedia.bookings.notification;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.StorageSource;
import com.expedia.bookings.data.Courier;
import com.expedia.bookings.data.TNSFlight;
import com.expedia.bookings.data.TNSUser;
import com.expedia.bookings.itin.tripstore.data.Flight;
import com.expedia.bookings.itin.tripstore.data.FlightLocation;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.tripstore.extensions.FlightExtensionsKt;
import com.expedia.bookings.itin.tripstore.extensions.FlightLegsWithId;
import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import com.expedia.bookings.itin.tripstore.utils.TripSyncStateModel;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.services.ITNSServices;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.time.JodaUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import ut3.C76443a;
import zs3.InterfaceC88517g;

/* compiled from: NotificationScheduler.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\"J4\u0010&\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u00192\u0006\u0010-\u001a\u00020 H\u0002J\u0018\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082D¢\u0006\u0002\n\u0000¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/notification/NotificationScheduler;", "", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "notificationManager", "Lcom/expedia/bookings/notification/INotificationManager;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "tnsServices", "Lcom/expedia/bookings/services/ITNSServices;", "pos", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "inMemoryItins", "Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;", "localNotificationGenerator", "Lcom/expedia/bookings/notification/LocalNotificationGenerator;", "storageSource", "Lcom/expedia/bookings/androidcommon/utils/StorageSource;", "tripSyncStateModel", "Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;", "tnsCourierProvider", "Lcom/expedia/bookings/notification/TnsCourierProvider;", "<init>", "(Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/notification/INotificationManager;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/services/ITNSServices;Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;Lcom/expedia/bookings/notification/LocalNotificationGenerator;Lcom/expedia/bookings/androidcommon/utils/StorageSource;Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;Lcom/expedia/bookings/notification/TnsCourierProvider;)V", "LOGGING_TAG", "", "scheduleLocalNotifications", "", "registerForPushNotifications", "getTNSUser", "Lcom/expedia/bookings/data/TNSUser;", "siteId", "", "getTNSFlights", "", "Lcom/expedia/bookings/data/TNSFlight;", "itins", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "createTNSFlight", "segment", "Lcom/expedia/bookings/itin/tripstore/data/Flight;", "dateTimeTimeZonePattern", "leg", "Lcom/expedia/bookings/itin/tripstore/data/ItinLeg;", "uniqueId", "legCount", "isFlightDataAvailable", "", Constants.PRODUCT_FLIGHT, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class NotificationScheduler {
    public static final int $stable = 8;

    @NotNull
    private final String LOGGING_TAG;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final InMemoryItins inMemoryItins;

    @NotNull
    private final LocalNotificationGenerator localNotificationGenerator;

    @NotNull
    private final INotificationManager notificationManager;

    @NotNull
    private final IPointOfSale pos;

    @NotNull
    private final StorageSource storageSource;

    @NotNull
    private final TnsCourierProvider tnsCourierProvider;

    @NotNull
    private final ITNSServices tnsServices;

    @NotNull
    private final IUserStateManager userStateManager;

    public NotificationScheduler(@NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull INotificationManager notificationManager, @NotNull IUserStateManager userStateManager, @NotNull ITNSServices tnsServices, @NotNull IPointOfSale pos, @NotNull InMemoryItins inMemoryItins, @NotNull LocalNotificationGenerator localNotificationGenerator, @NotNull StorageSource storageSource, @NotNull TripSyncStateModel tripSyncStateModel, @NotNull TnsCourierProvider tnsCourierProvider) {
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(tnsServices, "tnsServices");
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(inMemoryItins, "inMemoryItins");
        Intrinsics.checkNotNullParameter(localNotificationGenerator, "localNotificationGenerator");
        Intrinsics.checkNotNullParameter(storageSource, "storageSource");
        Intrinsics.checkNotNullParameter(tripSyncStateModel, "tripSyncStateModel");
        Intrinsics.checkNotNullParameter(tnsCourierProvider, "tnsCourierProvider");
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.notificationManager = notificationManager;
        this.userStateManager = userStateManager;
        this.tnsServices = tnsServices;
        this.pos = pos;
        this.inMemoryItins = inMemoryItins;
        this.localNotificationGenerator = localNotificationGenerator;
        this.storageSource = storageSource;
        this.tnsCourierProvider = tnsCourierProvider;
        tripSyncStateModel.getSyncCompletedSubject().observeOn(C76443a.m239500d()).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.notification.NotificationScheduler.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                NotificationScheduler.this.scheduleLocalNotifications();
                NotificationScheduler.this.registerForPushNotifications();
            }
        });
        this.LOGGING_TAG = "NotificationScheduler";
    }

    private final TNSFlight createTNSFlight(Flight segment, String dateTimeTimeZonePattern, ItinLeg leg, String uniqueId, int legCount) {
        if (!isFlightDataAvailable(segment, uniqueId)) {
            return null;
        }
        String airlineCode = segment.getAirlineCode();
        Intrinsics.m123812g(airlineCode);
        ItinTime arrivalTime = segment.getArrivalTime();
        DateTime dateTime = arrivalTime != null ? arrivalTime.getDateTime() : null;
        Intrinsics.m123812g(dateTime);
        String str = JodaUtils.format(dateTime, dateTimeTimeZonePattern);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ItinTime departureTime = segment.getDepartureTime();
        DateTime dateTime2 = departureTime != null ? departureTime.getDateTime() : null;
        Intrinsics.m123812g(dateTime2);
        String str2 = JodaUtils.format(dateTime2, dateTimeTimeZonePattern);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        FlightLocation arrivalLocation = segment.getArrivalLocation();
        String airportCode = arrivalLocation != null ? arrivalLocation.getAirportCode() : null;
        Intrinsics.m123812g(airportCode);
        String flightNumber = segment.getFlightNumber();
        Intrinsics.m123812g(flightNumber);
        FlightLocation departureLocation = segment.getDepartureLocation();
        String airportCode2 = departureLocation != null ? departureLocation.getAirportCode() : null;
        Intrinsics.m123812g(airportCode2);
        return new TNSFlight(airlineCode, str, str2, airportCode, flightNumber, airportCode2, Intrinsics.m123810e(segment, CollectionsKt.m123304G0(leg.getSegments())), uniqueId + ":" + legCount);
    }

    @NotNull
    public final List<TNSFlight> getTNSFlights(@NotNull List<Itin> itins) {
        Intrinsics.checkNotNullParameter(itins, "itins");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = itins.iterator();
        while (it.hasNext()) {
            for (FlightLegsWithId flightLegsWithId : FlightExtensionsKt.getLegsWithIds((Itin) it.next())) {
                String id4 = flightLegsWithId.getId();
                int i14 = 0;
                for (Object obj : flightLegsWithId.getLegs()) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    ItinLeg itinLeg = (ItinLeg) obj;
                    Iterator<T> it4 = itinLeg.getSegments().iterator();
                    while (it4.hasNext()) {
                        NotificationScheduler notificationScheduler = this;
                        TNSFlight tNSFlightCreateTNSFlight = notificationScheduler.createTNSFlight((Flight) it4.next(), "yyyy-MM-dd'T'HH:mm:ss.SSSZ", itinLeg, id4, i14);
                        if (tNSFlightCreateTNSFlight != null) {
                            arrayList.add(tNSFlightCreateTNSFlight);
                        }
                        this = notificationScheduler;
                    }
                    i14 = i15;
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final TNSUser getTNSUser(int siteId) {
        return new TNSUser(String.valueOf(siteId), this.userStateManager.getTuidString(), this.userStateManager.getExpediaUserId(), this.deviceUserAgentIdProvider.getGuid());
    }

    public final boolean isFlightDataAvailable(@NotNull Flight flight, String uniqueId) {
        Intrinsics.checkNotNullParameter(flight, "flight");
        String airlineCode = flight.getAirlineCode();
        boolean z14 = airlineCode == null || airlineCode.length() == 0;
        String flightNumber = flight.getFlightNumber();
        boolean z15 = flightNumber == null || flightNumber.length() == 0;
        ItinTime arrivalTime = flight.getArrivalTime();
        String raw = arrivalTime != null ? arrivalTime.getRaw() : null;
        boolean z16 = raw == null || raw.length() == 0;
        ItinTime departureTime = flight.getDepartureTime();
        String raw2 = departureTime != null ? departureTime.getRaw() : null;
        boolean z17 = raw2 == null || raw2.length() == 0;
        FlightLocation arrivalLocation = flight.getArrivalLocation();
        String airportCode = arrivalLocation != null ? arrivalLocation.getAirportCode() : null;
        boolean z18 = airportCode == null || airportCode.length() == 0;
        FlightLocation departureLocation = flight.getDepartureLocation();
        String airportCode2 = departureLocation != null ? departureLocation.getAirportCode() : null;
        return (z14 || z15 || z16 || z17 || z18 || (airportCode2 == null || airportCode2.length() == 0) || (uniqueId == null || uniqueId.length() == 0)) ? false : true;
    }

    public final void registerForPushNotifications() {
        Log.m40552d(this.LOGGING_TAG, "registerForPushNotifications");
        Courier courier = this.tnsCourierProvider.getCourier();
        Log.m40552d(this.LOGGING_TAG, "registerForPushNotifications regId:" + (courier != null ? courier.getToken() : null));
        if (courier != null) {
            Log.m40552d(this.LOGGING_TAG, "registerForPushNotifications regId:" + courier.getToken() + " is not empty!");
            TNSUser tNSUser = getTNSUser(this.pos.getSiteId());
            List<TNSFlight> tNSFlights = getTNSFlights(this.inMemoryItins.getItins());
            if (this.storageSource.getInt("flightsCount", 0) > 0 || !tNSFlights.isEmpty()) {
                this.tnsServices.registerForFlights(tNSUser, courier, tNSFlights);
                this.storageSource.putInt("flightsCount", tNSFlights.size());
            }
        }
    }

    public final void scheduleLocalNotifications() {
        Iterator<T> it = this.localNotificationGenerator.generateNotifications().iterator();
        while (it.hasNext()) {
            this.notificationManager.searchForExistingAndUpdate((Notification) it.next());
        }
        this.notificationManager.scheduleAll();
        this.notificationManager.cancelAllExpired();
    }
}
