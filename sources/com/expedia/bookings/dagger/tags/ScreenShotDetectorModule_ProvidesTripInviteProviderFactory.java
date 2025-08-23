package com.expedia.bookings.dagger.tags;

import com.expedia.trips.provider.TripInviteProvider;
import com.expedia.trips.provider.TripInviteProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenShotDetectorModule_ProvidesTripInviteProviderFactory implements InterfaceC86007c<TripInviteProvider> {
    private final InterfaceC83974a<TripInviteProviderImpl> implProvider;
    private final ScreenShotDetectorModule module;

    public ScreenShotDetectorModule_ProvidesTripInviteProviderFactory(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<TripInviteProviderImpl> interfaceC83974a) {
        this.module = screenShotDetectorModule;
        this.implProvider = interfaceC83974a;
    }

    public static ScreenShotDetectorModule_ProvidesTripInviteProviderFactory create(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<TripInviteProviderImpl> interfaceC83974a) {
        return new ScreenShotDetectorModule_ProvidesTripInviteProviderFactory(screenShotDetectorModule, interfaceC83974a);
    }

    public static TripInviteProvider providesTripInviteProvider(ScreenShotDetectorModule screenShotDetectorModule, TripInviteProviderImpl tripInviteProviderImpl) {
        return (TripInviteProvider) C86010f.m270122e(screenShotDetectorModule.providesTripInviteProvider(tripInviteProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TripInviteProvider get() {
        return providesTripInviteProvider(this.module, this.implProvider.get());
    }
}
