package com.expedia.bookings.dagger;

import android.content.Context;
import android.content.Intent;
import com.expedia.analytics.legacy.facebook.FacebookEvents;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.DeviceInfoProvider;
import com.expedia.bookings.androidcommon.utils.DeviceInfoProviderImpl;
import com.expedia.bookings.androidcommon.utils.NoOpDeviceInfoProviderImpl;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.itin.common.ItinPageUsableTracking;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.common.TaxesLabelProviderImpl;
import com.expedia.bookings.itin.confirmation.common.ItinLauncherImpl;
import com.expedia.bookings.itin.confirmation.utils.ItinCheckoutUtilImpl;
import com.expedia.bookings.itin.confirmation.utils.ItinFolderDetailsResponseStorageUtil;
import com.expedia.bookings.itin.confirmation.utils.ItinFolderDetailsResponseStorageUtilImpl;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.tracking.TripsTracking;
import com.expedia.bookings.itin.utils.GuestAndSharedHelperImpl;
import com.expedia.bookings.itin.utils.ItinOmnitureUtils;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookings.navigation.TripsIntentLauncher;
import com.expedia.bookings.navigation.TripsNavigatorImpl;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.DateTimeTypeAdapterRetainTimezone;
import com.expedia.bookings.services.FlightStatsService;
import com.expedia.bookings.services.IFlightStatsService;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.CustomerNotificationTracking;
import com.expedia.bookings.tracking.TripsCustomerNotificationTracking;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import com.expedia.bookings.utils.navigation.ItinLauncher;
import com.expedia.trips.common.navigation.TripsNavGraphSetter;
import com.expedia.trips.common.navigation.TripsNavGraphSetterImpl;
import com.expedia.trips.common.navigation.TripsNavigator;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.joda.time.DateTime;
import p005a3.C0149a;
import ut3.C76443a;
import vs3.C78305b;

/* loaded from: classes4.dex */
public final class TripModule {
    public DeviceInfoProvider provideDeviceInfo(DeviceInfoProviderImpl deviceInfoProviderImpl, TnLEvaluator tnLEvaluator) {
        return tnLEvaluator.isVariant(TnLMVTValue.TRIP_ITEM_UBER_INTEGRATION, false) ? deviceInfoProviderImpl : new NoOpDeviceInfoProviderImpl();
    }

    public FacebookEvents provideFacebookEvents() {
        return FacebookEvents.INSTANCE;
    }

    public IFlightStatsService provideFlightStatsService(EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor, Context context) {
        return new FlightStatsService(endpointProviderInterface.getFlightStatsEndpoint(), okHttpClient, interceptor, context.getString(C9869R.string.flight_stats_app_id), context.getString(C9869R.string.flight_stats_app_key), C78305b.m245982b(), C76443a.m239501e());
    }

    public C19427e provideGsonWithDateTimeAdapter() {
        return new C19428f().m53937e(DateTime.class, new DateTimeTypeAdapterRetainTimezone()).m53935c();
    }

    public ItinOmnitureUtils provideItinOmnitureUtils() {
        return ItinOmnitureUtils.INSTANCE;
    }

    public ItinPageUsableTracking provideItinPageUsableTracking() {
        return new ItinPageUsableTracking();
    }

    public TripsIntentLauncher provideTripsIntentLauncher() {
        return new TripsIntentLauncher() { // from class: com.expedia.bookings.dagger.y
            @Override // com.expedia.bookings.navigation.TripsIntentLauncher
            public final void launch(Context context, Intent intent) {
                C0149a.startActivity(context, intent, null);
            }
        };
    }

    public CustomerNotificationTracking provideCustomerNotificationTracking(TripsCustomerNotificationTracking tripsCustomerNotificationTracking) {
        return tripsCustomerNotificationTracking;
    }

    public GuestAndSharedHelper provideGuestAndSharedHelper(GuestAndSharedHelperImpl guestAndSharedHelperImpl) {
        return guestAndSharedHelperImpl;
    }

    public ItinCheckoutUtil provideItinCheckoutUtil(ItinCheckoutUtilImpl itinCheckoutUtilImpl) {
        return itinCheckoutUtilImpl;
    }

    public ItinFolderDetailsResponseStorageUtil provideItinFolderDetailsResponseStorageUtil(ItinFolderDetailsResponseStorageUtilImpl itinFolderDetailsResponseStorageUtilImpl) {
        return itinFolderDetailsResponseStorageUtilImpl;
    }

    public ItinLauncher provideItinLauncher(ItinLauncherImpl itinLauncherImpl) {
        return itinLauncherImpl;
    }

    public TaxesLabelProvider provideTaxesLabelProvider(TaxesLabelProviderImpl taxesLabelProviderImpl) {
        return taxesLabelProviderImpl;
    }

    public TripsNavigator provideTripNavigator(TripsNavigatorImpl tripsNavigatorImpl) {
        return tripsNavigatorImpl;
    }

    public TripsNavGraphSetter provideTripsNavGraphSetter(TripsNavGraphSetterImpl tripsNavGraphSetterImpl) {
        return tripsNavGraphSetterImpl;
    }

    public ITripsTracking provideTripsTracking(TripsTracking tripsTracking) {
        return tripsTracking;
    }
}
