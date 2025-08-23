package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.hotel.factory.HotelItinConfirmationViewModelFactory;
import com.expedia.bookings.itin.confirmation.hotel.factory.HotelItinConfirmationViewModelFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideHotelItinConfirmationViewModelFactory$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10853x5dc83778 implements InterfaceC86007c<HotelItinConfirmationViewModelFactory> {
    private final InterfaceC83974a<HotelItinConfirmationViewModelFactoryImpl> factoryProvider;
    private final ItinConfirmationScreenModule module;

    public C10853x5dc83778(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<HotelItinConfirmationViewModelFactoryImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.factoryProvider = interfaceC83974a;
    }

    public static C10853x5dc83778 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<HotelItinConfirmationViewModelFactoryImpl> interfaceC83974a) {
        return new C10853x5dc83778(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static HotelItinConfirmationViewModelFactory provideHotelItinConfirmationViewModelFactory$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, HotelItinConfirmationViewModelFactoryImpl hotelItinConfirmationViewModelFactoryImpl) {
        return (HotelItinConfirmationViewModelFactory) C86010f.m270122e(itinConfirmationScreenModule.provideHotelItinConfirmationViewModelFactory$trips_release(hotelItinConfirmationViewModelFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public HotelItinConfirmationViewModelFactory get() {
        return provideHotelItinConfirmationViewModelFactory$trips_release(this.module, this.factoryProvider.get());
    }
}
