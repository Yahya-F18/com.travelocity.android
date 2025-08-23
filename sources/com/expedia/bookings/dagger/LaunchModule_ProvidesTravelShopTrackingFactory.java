package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.tracking.TravelShopTracking;
import com.expedia.bookings.tracking.TravelShopTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchModule_ProvidesTravelShopTrackingFactory implements InterfaceC86007c<TravelShopTracking> {
    private final InterfaceC83974a<TravelShopTrackingImpl> implProvider;
    private final LaunchModule module;

    public LaunchModule_ProvidesTravelShopTrackingFactory(LaunchModule launchModule, InterfaceC83974a<TravelShopTrackingImpl> interfaceC83974a) {
        this.module = launchModule;
        this.implProvider = interfaceC83974a;
    }

    public static LaunchModule_ProvidesTravelShopTrackingFactory create(LaunchModule launchModule, InterfaceC83974a<TravelShopTrackingImpl> interfaceC83974a) {
        return new LaunchModule_ProvidesTravelShopTrackingFactory(launchModule, interfaceC83974a);
    }

    public static TravelShopTracking providesTravelShopTracking(LaunchModule launchModule, TravelShopTrackingImpl travelShopTrackingImpl) {
        return (TravelShopTracking) C86010f.m270122e(launchModule.providesTravelShopTracking(travelShopTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TravelShopTracking get() {
        return providesTravelShopTracking(this.module, this.implProvider.get());
    }
}
