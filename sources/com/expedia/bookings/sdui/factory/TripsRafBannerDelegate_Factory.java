package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.tracking.ReferAFriendTracking;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.raf.ReferFriendHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsRafBannerDelegate_Factory implements InterfaceC86007c<TripsRafBannerDelegate> {
    private final InterfaceC83974a<ReferFriendHelper> referFriendHelperProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ReferAFriendTracking> trackingProvider;
    private final InterfaceC83974a<TripsActionHandler> tripsActionHandlerProvider;

    public TripsRafBannerDelegate_Factory(InterfaceC83974a<ReferFriendHelper> interfaceC83974a, InterfaceC83974a<TripsActionHandler> interfaceC83974a2, InterfaceC83974a<ReferAFriendTracking> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        this.referFriendHelperProvider = interfaceC83974a;
        this.tripsActionHandlerProvider = interfaceC83974a2;
        this.trackingProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
    }

    public static TripsRafBannerDelegate_Factory create(InterfaceC83974a<ReferFriendHelper> interfaceC83974a, InterfaceC83974a<TripsActionHandler> interfaceC83974a2, InterfaceC83974a<ReferAFriendTracking> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        return new TripsRafBannerDelegate_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static TripsRafBannerDelegate newInstance(ReferFriendHelper referFriendHelper, TripsActionHandler tripsActionHandler, ReferAFriendTracking referAFriendTracking, StringSource stringSource, TnLEvaluator tnLEvaluator) {
        return new TripsRafBannerDelegate(referFriendHelper, tripsActionHandler, referAFriendTracking, stringSource, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public TripsRafBannerDelegate get() {
        return newInstance(this.referFriendHelperProvider.get(), this.tripsActionHandlerProvider.get(), this.trackingProvider.get(), this.stringSourceProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
