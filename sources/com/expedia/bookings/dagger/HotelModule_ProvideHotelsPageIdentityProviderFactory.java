package com.expedia.bookings.dagger;

import com.expedia.hotels.tracking.DefaultHotelsPageIdentityProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelsPageIdentityProviderFactory implements InterfaceC86007c<DefaultHotelsPageIdentityProvider> {
    private final HotelModule module;

    public HotelModule_ProvideHotelsPageIdentityProviderFactory(HotelModule hotelModule) {
        this.module = hotelModule;
    }

    public static HotelModule_ProvideHotelsPageIdentityProviderFactory create(HotelModule hotelModule) {
        return new HotelModule_ProvideHotelsPageIdentityProviderFactory(hotelModule);
    }

    public static DefaultHotelsPageIdentityProvider provideHotelsPageIdentityProvider(HotelModule hotelModule) {
        return (DefaultHotelsPageIdentityProvider) C86010f.m270122e(hotelModule.provideHotelsPageIdentityProvider());
    }

    @Override // xt3.InterfaceC83974a
    public DefaultHotelsPageIdentityProvider get() {
        return provideHotelsPageIdentityProvider(this.module);
    }
}
