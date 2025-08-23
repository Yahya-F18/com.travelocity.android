package com.expedia.bookings.dagger;

import uz2.C76871l;
import uz2.InterfaceC76870k;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideSharedUIRemoteDataSourceFactory implements InterfaceC86007c<InterfaceC76870k> {
    private final InterfaceC83974a<C76871l> dataSourceProvider;
    private final HotelModule module;

    public HotelModule_ProvideSharedUIRemoteDataSourceFactory(HotelModule hotelModule, InterfaceC83974a<C76871l> interfaceC83974a) {
        this.module = hotelModule;
        this.dataSourceProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideSharedUIRemoteDataSourceFactory create(HotelModule hotelModule, InterfaceC83974a<C76871l> interfaceC83974a) {
        return new HotelModule_ProvideSharedUIRemoteDataSourceFactory(hotelModule, interfaceC83974a);
    }

    public static InterfaceC76870k provideSharedUIRemoteDataSource(HotelModule hotelModule, C76871l c76871l) {
        return (InterfaceC76870k) C86010f.m270122e(hotelModule.provideSharedUIRemoteDataSource(c76871l));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC76870k get() {
        return provideSharedUIRemoteDataSource(this.module, this.dataSourceProvider.get());
    }
}
