package com.expedia.bookings.itin.triplist.p079vm;

import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.imageloader.ImageLoader;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookings.utils.DateTimeSource;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripProductItemItinDetailsViewModel_Factory implements InterfaceC86007c<TripProductItemItinDetailsViewModel> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<GuestAndSharedHelper> guestAndSharedHelperProvider;
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<ImageLoader> imageLoaderProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<StringSource> stringsProvider;
    private final InterfaceC83974a<ITripsTracking> tripsTrackingProvider;
    private final InterfaceC83974a<String> typeProvider;
    private final InterfaceC83974a<WebViewLauncher> webViewLauncherProvider;

    public TripProductItemItinDetailsViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ITripsTracking> interfaceC83974a2, InterfaceC83974a<WebViewLauncher> interfaceC83974a3, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a4, InterfaceC83974a<ItinIdentifier> interfaceC83974a5, InterfaceC83974a<C78331a<Itin>> interfaceC83974a6, InterfaceC83974a<DateTimeSource> interfaceC83974a7, InterfaceC83974a<String> interfaceC83974a8, InterfaceC83974a<ImageLoader> interfaceC83974a9) {
        this.stringsProvider = interfaceC83974a;
        this.tripsTrackingProvider = interfaceC83974a2;
        this.webViewLauncherProvider = interfaceC83974a3;
        this.guestAndSharedHelperProvider = interfaceC83974a4;
        this.identifierProvider = interfaceC83974a5;
        this.itinSubjectProvider = interfaceC83974a6;
        this.dateTimeSourceProvider = interfaceC83974a7;
        this.typeProvider = interfaceC83974a8;
        this.imageLoaderProvider = interfaceC83974a9;
    }

    public static TripProductItemItinDetailsViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ITripsTracking> interfaceC83974a2, InterfaceC83974a<WebViewLauncher> interfaceC83974a3, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a4, InterfaceC83974a<ItinIdentifier> interfaceC83974a5, InterfaceC83974a<C78331a<Itin>> interfaceC83974a6, InterfaceC83974a<DateTimeSource> interfaceC83974a7, InterfaceC83974a<String> interfaceC83974a8, InterfaceC83974a<ImageLoader> interfaceC83974a9) {
        return new TripProductItemItinDetailsViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static TripProductItemItinDetailsViewModel newInstance(StringSource stringSource, ITripsTracking iTripsTracking, WebViewLauncher webViewLauncher, GuestAndSharedHelper guestAndSharedHelper, ItinIdentifier itinIdentifier, C78331a<Itin> c78331a, DateTimeSource dateTimeSource, String str, ImageLoader imageLoader) {
        return new TripProductItemItinDetailsViewModel(stringSource, iTripsTracking, webViewLauncher, guestAndSharedHelper, itinIdentifier, c78331a, dateTimeSource, str, imageLoader);
    }

    @Override // xt3.InterfaceC83974a
    public TripProductItemItinDetailsViewModel get() {
        return newInstance(this.stringsProvider.get(), this.tripsTrackingProvider.get(), this.webViewLauncherProvider.get(), this.guestAndSharedHelperProvider.get(), this.identifierProvider.get(), this.itinSubjectProvider.get(), this.dateTimeSourceProvider.get(), this.typeProvider.get(), this.imageLoaderProvider.get());
    }
}
