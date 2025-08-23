package com.expedia.bookings.dagger;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.hotels.utils.IHotelSWPAvailabilityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideHotelSWPAvailabilityProviderFactory implements InterfaceC86007c<IHotelSWPAvailabilityProvider> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public AppModule_ProvideHotelSWPAvailabilityProviderFactory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        this.userStateManagerProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
    }

    public static AppModule_ProvideHotelSWPAvailabilityProviderFactory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        return new AppModule_ProvideHotelSWPAvailabilityProviderFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static IHotelSWPAvailabilityProvider provideHotelSWPAvailabilityProvider(IUserStateManager iUserStateManager, PointOfSaleSource pointOfSaleSource) {
        return (IHotelSWPAvailabilityProvider) C86010f.m270122e(AppModule.INSTANCE.provideHotelSWPAvailabilityProvider(iUserStateManager, pointOfSaleSource));
    }

    @Override // xt3.InterfaceC83974a
    public IHotelSWPAvailabilityProvider get() {
        return provideHotelSWPAvailabilityProvider(this.userStateManagerProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
