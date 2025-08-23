package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.sdui.signal.TripsSignalProvider;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import md0.TripItemInput;
import o33.InterfaceC56960g;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsImageSlimCardFactoryImpl_Factory implements InterfaceC86007c<TripsImageSlimCardFactoryImpl> {
    private final InterfaceC83974a<DrawableResIdHolderFactory> drawableResIdHolderFactoryProvider;
    private final InterfaceC83974a<ResourceFinder> resourceFinderProvider;
    private final InterfaceC83974a<TripsSignalProvider> signalProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;
    private final InterfaceC83974a<TripsActionFactory> tripsActionFactoryProvider;
    private final InterfaceC83974a<TripsActionHandler> tripsActionHandlerProvider;
    private final InterfaceC83974a<InterfaceC56960g<TripItemInput>> tripsItemPriceCacheProvider;

    public TripsImageSlimCardFactoryImpl_Factory(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<TripsActionFactory> interfaceC83974a2, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<ResourceFinder> interfaceC83974a5, InterfaceC83974a<TripsSignalProvider> interfaceC83974a6, InterfaceC83974a<InterfaceC56960g<TripItemInput>> interfaceC83974a7, InterfaceC83974a<InterfaceC74590v> interfaceC83974a8) {
        this.tripsActionHandlerProvider = interfaceC83974a;
        this.tripsActionFactoryProvider = interfaceC83974a2;
        this.drawableResIdHolderFactoryProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.resourceFinderProvider = interfaceC83974a5;
        this.signalProvider = interfaceC83974a6;
        this.tripsItemPriceCacheProvider = interfaceC83974a7;
        this.trackingProvider = interfaceC83974a8;
    }

    public static TripsImageSlimCardFactoryImpl_Factory create(InterfaceC83974a<TripsActionHandler> interfaceC83974a, InterfaceC83974a<TripsActionFactory> interfaceC83974a2, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<ResourceFinder> interfaceC83974a5, InterfaceC83974a<TripsSignalProvider> interfaceC83974a6, InterfaceC83974a<InterfaceC56960g<TripItemInput>> interfaceC83974a7, InterfaceC83974a<InterfaceC74590v> interfaceC83974a8) {
        return new TripsImageSlimCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static TripsImageSlimCardFactoryImpl newInstance(TripsActionHandler tripsActionHandler, TripsActionFactory tripsActionFactory, DrawableResIdHolderFactory drawableResIdHolderFactory, StringSource stringSource, ResourceFinder resourceFinder, TripsSignalProvider tripsSignalProvider, InterfaceC56960g<TripItemInput> interfaceC56960g, InterfaceC74590v interfaceC74590v) {
        return new TripsImageSlimCardFactoryImpl(tripsActionHandler, tripsActionFactory, drawableResIdHolderFactory, stringSource, resourceFinder, tripsSignalProvider, interfaceC56960g, interfaceC74590v);
    }

    @Override // xt3.InterfaceC83974a
    public TripsImageSlimCardFactoryImpl get() {
        return newInstance(this.tripsActionHandlerProvider.get(), this.tripsActionFactoryProvider.get(), this.drawableResIdHolderFactoryProvider.get(), this.stringSourceProvider.get(), this.resourceFinderProvider.get(), this.signalProvider.get(), this.tripsItemPriceCacheProvider.get(), this.trackingProvider.get());
    }
}
