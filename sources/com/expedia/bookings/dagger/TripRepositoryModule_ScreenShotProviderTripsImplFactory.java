package com.expedia.bookings.dagger;

import com.expedia.bookings.sdui.triplist.ScreenShotProviderTripsImpl;
import com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripRepositoryModule_ScreenShotProviderTripsImplFactory implements InterfaceC86007c<ScreenShotTripsProvider> {
    private final InterfaceC83974a<ScreenShotProviderTripsImpl> implProvider;
    private final TripRepositoryModule module;

    public TripRepositoryModule_ScreenShotProviderTripsImplFactory(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<ScreenShotProviderTripsImpl> interfaceC83974a) {
        this.module = tripRepositoryModule;
        this.implProvider = interfaceC83974a;
    }

    public static TripRepositoryModule_ScreenShotProviderTripsImplFactory create(TripRepositoryModule tripRepositoryModule, InterfaceC83974a<ScreenShotProviderTripsImpl> interfaceC83974a) {
        return new TripRepositoryModule_ScreenShotProviderTripsImplFactory(tripRepositoryModule, interfaceC83974a);
    }

    public static ScreenShotTripsProvider screenShotProviderTripsImpl(TripRepositoryModule tripRepositoryModule, ScreenShotProviderTripsImpl screenShotProviderTripsImpl) {
        return (ScreenShotTripsProvider) C86010f.m270122e(tripRepositoryModule.screenShotProviderTripsImpl(screenShotProviderTripsImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ScreenShotTripsProvider get() {
        return screenShotProviderTripsImpl(this.module, this.implProvider.get());
    }
}
