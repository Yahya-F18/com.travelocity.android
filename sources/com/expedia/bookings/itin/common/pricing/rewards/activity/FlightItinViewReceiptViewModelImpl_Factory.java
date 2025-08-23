package com.expedia.bookings.itin.common.pricing.rewards.activity;

import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightItinViewReceiptViewModelImpl_Factory implements InterfaceC86007c<FlightItinViewReceiptViewModelImpl> {
    private final InterfaceC83974a<GuestAndSharedHelper> guestAndSharedHelperProvider;
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<StringSource> stringProvider;
    private final InterfaceC83974a<ITripsTracking> tripsTrackingProvider;
    private final InterfaceC83974a<WebViewLauncher> webViewLauncherProvider;

    public FlightItinViewReceiptViewModelImpl_Factory(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<WebViewLauncher> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ITripsTracking> interfaceC83974a4, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a5, InterfaceC83974a<ItinIdentifier> interfaceC83974a6) {
        this.itinSubjectProvider = interfaceC83974a;
        this.webViewLauncherProvider = interfaceC83974a2;
        this.stringProvider = interfaceC83974a3;
        this.tripsTrackingProvider = interfaceC83974a4;
        this.guestAndSharedHelperProvider = interfaceC83974a5;
        this.identifierProvider = interfaceC83974a6;
    }

    public static FlightItinViewReceiptViewModelImpl_Factory create(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<WebViewLauncher> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ITripsTracking> interfaceC83974a4, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a5, InterfaceC83974a<ItinIdentifier> interfaceC83974a6) {
        return new FlightItinViewReceiptViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static FlightItinViewReceiptViewModelImpl newInstance(C78331a<Itin> c78331a, WebViewLauncher webViewLauncher, StringSource stringSource, ITripsTracking iTripsTracking, GuestAndSharedHelper guestAndSharedHelper, ItinIdentifier itinIdentifier) {
        return new FlightItinViewReceiptViewModelImpl(c78331a, webViewLauncher, stringSource, iTripsTracking, guestAndSharedHelper, itinIdentifier);
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinViewReceiptViewModelImpl get() {
        return newInstance(this.itinSubjectProvider.get(), this.webViewLauncherProvider.get(), this.stringProvider.get(), this.tripsTrackingProvider.get(), this.guestAndSharedHelperProvider.get(), this.identifierProvider.get());
    }
}
