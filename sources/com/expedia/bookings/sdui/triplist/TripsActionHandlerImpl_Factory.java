package com.expedia.bookings.sdui.triplist;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.tracking.ReferAFriendTracking;
import com.expedia.bookings.androidcommon.trips.TripsClickStreamTracking;
import com.expedia.bookings.androidcommon.utils.ClipboardManager;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.sdui.TripsFormInputHolder;
import com.expedia.bookings.sdui.factory.SDUIUriIntentFactory;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookings.utils.raf.ReferFriendHelper;
import com.expedia.offline.util.OfflineNetworkUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsActionHandlerImpl_Factory implements InterfaceC86007c<TripsActionHandlerImpl> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<CalendarTracking> calendarTrackingProvider;
    private final InterfaceC83974a<ClipboardManager> clipboardManagerProvider;
    private final InterfaceC83974a<TripsFormInputHolder> formInputHolderProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> navEventProducerProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<TripsObserverEvent> observerEventProvider;
    private final InterfaceC83974a<OfflineNetworkUtil> offlineNetworkUtilProvider;
    private final InterfaceC83974a<ReferAFriendTracking> referAFriendTrackingProvider;
    private final InterfaceC83974a<ReferFriendHelper> referFriendHelperProvider;
    private final InterfaceC83974a<TripsRouter> routerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripsClickStreamTracking> tripsClickStreamTrackingProvider;
    private final InterfaceC83974a<UDSDatePickerFactory> udsDatePickerFactoryProvider;
    private final InterfaceC83974a<SDUIUriIntentFactory> uriIntentFactoryProvider;

    public TripsActionHandlerImpl_Factory(InterfaceC83974a<TripsRouter> interfaceC83974a, InterfaceC83974a<TripsObserverEvent> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3, InterfaceC83974a<TripsClickStreamTracking> interfaceC83974a4, InterfaceC83974a<SDUIUriIntentFactory> interfaceC83974a5, InterfaceC83974a<TripsFormInputHolder> interfaceC83974a6, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a7, InterfaceC83974a<CalendarTracking> interfaceC83974a8, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a9, InterfaceC83974a<SystemEventLogger> interfaceC83974a10, InterfaceC83974a<ReferFriendHelper> interfaceC83974a11, InterfaceC83974a<ReferAFriendTracking> interfaceC83974a12, InterfaceC83974a<TnLEvaluator> interfaceC83974a13, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a14, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a15, InterfaceC83974a<ClipboardManager> interfaceC83974a16, InterfaceC83974a<StringSource> interfaceC83974a17) {
        this.routerProvider = interfaceC83974a;
        this.observerEventProvider = interfaceC83974a2;
        this.analyticsLoggerProvider = interfaceC83974a3;
        this.tripsClickStreamTrackingProvider = interfaceC83974a4;
        this.uriIntentFactoryProvider = interfaceC83974a5;
        this.formInputHolderProvider = interfaceC83974a6;
        this.navEventProducerProvider = interfaceC83974a7;
        this.calendarTrackingProvider = interfaceC83974a8;
        this.udsDatePickerFactoryProvider = interfaceC83974a9;
        this.systemEventLoggerProvider = interfaceC83974a10;
        this.referFriendHelperProvider = interfaceC83974a11;
        this.referAFriendTrackingProvider = interfaceC83974a12;
        this.tnLEvaluatorProvider = interfaceC83974a13;
        this.offlineNetworkUtilProvider = interfaceC83974a14;
        this.navUtilsProvider = interfaceC83974a15;
        this.clipboardManagerProvider = interfaceC83974a16;
        this.stringSourceProvider = interfaceC83974a17;
    }

    public static TripsActionHandlerImpl_Factory create(InterfaceC83974a<TripsRouter> interfaceC83974a, InterfaceC83974a<TripsObserverEvent> interfaceC83974a2, InterfaceC83974a<AnalyticsLogger> interfaceC83974a3, InterfaceC83974a<TripsClickStreamTracking> interfaceC83974a4, InterfaceC83974a<SDUIUriIntentFactory> interfaceC83974a5, InterfaceC83974a<TripsFormInputHolder> interfaceC83974a6, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a7, InterfaceC83974a<CalendarTracking> interfaceC83974a8, InterfaceC83974a<UDSDatePickerFactory> interfaceC83974a9, InterfaceC83974a<SystemEventLogger> interfaceC83974a10, InterfaceC83974a<ReferFriendHelper> interfaceC83974a11, InterfaceC83974a<ReferAFriendTracking> interfaceC83974a12, InterfaceC83974a<TnLEvaluator> interfaceC83974a13, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a14, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a15, InterfaceC83974a<ClipboardManager> interfaceC83974a16, InterfaceC83974a<StringSource> interfaceC83974a17) {
        return new TripsActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17);
    }

    public static TripsActionHandlerImpl newInstance(TripsRouter tripsRouter, TripsObserverEvent tripsObserverEvent, AnalyticsLogger analyticsLogger, TripsClickStreamTracking tripsClickStreamTracking, SDUIUriIntentFactory sDUIUriIntentFactory, TripsFormInputHolder tripsFormInputHolder, TripsNavigationEventProducer tripsNavigationEventProducer, CalendarTracking calendarTracking, UDSDatePickerFactory uDSDatePickerFactory, SystemEventLogger systemEventLogger, ReferFriendHelper referFriendHelper, ReferAFriendTracking referAFriendTracking, TnLEvaluator tnLEvaluator, OfflineNetworkUtil offlineNetworkUtil, INavUtilsWrapper iNavUtilsWrapper, ClipboardManager clipboardManager, StringSource stringSource) {
        return new TripsActionHandlerImpl(tripsRouter, tripsObserverEvent, analyticsLogger, tripsClickStreamTracking, sDUIUriIntentFactory, tripsFormInputHolder, tripsNavigationEventProducer, calendarTracking, uDSDatePickerFactory, systemEventLogger, referFriendHelper, referAFriendTracking, tnLEvaluator, offlineNetworkUtil, iNavUtilsWrapper, clipboardManager, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripsActionHandlerImpl get() {
        return newInstance(this.routerProvider.get(), this.observerEventProvider.get(), this.analyticsLoggerProvider.get(), this.tripsClickStreamTrackingProvider.get(), this.uriIntentFactoryProvider.get(), this.formInputHolderProvider.get(), this.navEventProducerProvider.get(), this.calendarTrackingProvider.get(), this.udsDatePickerFactoryProvider.get(), this.systemEventLoggerProvider.get(), this.referFriendHelperProvider.get(), this.referAFriendTrackingProvider.get(), this.tnLEvaluatorProvider.get(), this.offlineNetworkUtilProvider.get(), this.navUtilsProvider.get(), this.clipboardManagerProvider.get(), this.stringSourceProvider.get());
    }
}
