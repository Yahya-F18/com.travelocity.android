package com.expedia.bookings.itin.hotel.details.viewreceipt;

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
public final class HotelItinViewReceiptViewModel_Factory implements InterfaceC86007c<HotelItinViewReceiptViewModel> {
    private final InterfaceC83974a<GuestAndSharedHelper> guestAndSharedHelperProvider;
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<StringSource> stringsProvider;
    private final InterfaceC83974a<ITripsTracking> tripsTrackingProvider;
    private final InterfaceC83974a<WebViewLauncher> webViewLauncherProvider;

    public HotelItinViewReceiptViewModel_Factory(InterfaceC83974a<ItinIdentifier> interfaceC83974a, InterfaceC83974a<WebViewLauncher> interfaceC83974a2, InterfaceC83974a<ITripsTracking> interfaceC83974a3, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<C78331a<Itin>> interfaceC83974a6) {
        this.identifierProvider = interfaceC83974a;
        this.webViewLauncherProvider = interfaceC83974a2;
        this.tripsTrackingProvider = interfaceC83974a3;
        this.guestAndSharedHelperProvider = interfaceC83974a4;
        this.stringsProvider = interfaceC83974a5;
        this.itinSubjectProvider = interfaceC83974a6;
    }

    public static HotelItinViewReceiptViewModel_Factory create(InterfaceC83974a<ItinIdentifier> interfaceC83974a, InterfaceC83974a<WebViewLauncher> interfaceC83974a2, InterfaceC83974a<ITripsTracking> interfaceC83974a3, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a4, InterfaceC83974a<StringSource> interfaceC83974a5, InterfaceC83974a<C78331a<Itin>> interfaceC83974a6) {
        return new HotelItinViewReceiptViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static HotelItinViewReceiptViewModel newInstance(ItinIdentifier itinIdentifier, WebViewLauncher webViewLauncher, ITripsTracking iTripsTracking, GuestAndSharedHelper guestAndSharedHelper, StringSource stringSource, C78331a<Itin> c78331a) {
        return new HotelItinViewReceiptViewModel(itinIdentifier, webViewLauncher, iTripsTracking, guestAndSharedHelper, stringSource, c78331a);
    }

    @Override // xt3.InterfaceC83974a
    public HotelItinViewReceiptViewModel get() {
        return newInstance(this.identifierProvider.get(), this.webViewLauncherProvider.get(), this.tripsTrackingProvider.get(), this.guestAndSharedHelperProvider.get(), this.stringsProvider.get(), this.itinSubjectProvider.get());
    }
}
