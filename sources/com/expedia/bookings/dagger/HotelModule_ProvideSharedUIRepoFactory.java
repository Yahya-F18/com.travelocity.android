package com.expedia.bookings.dagger;

import uz2.C76874o;
import uz2.InterfaceC76873n;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideSharedUIRepoFactory implements InterfaceC86007c<InterfaceC76873n> {
    private final HotelModule module;
    private final InterfaceC83974a<C76874o> repoProvider;

    public HotelModule_ProvideSharedUIRepoFactory(HotelModule hotelModule, InterfaceC83974a<C76874o> interfaceC83974a) {
        this.module = hotelModule;
        this.repoProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideSharedUIRepoFactory create(HotelModule hotelModule, InterfaceC83974a<C76874o> interfaceC83974a) {
        return new HotelModule_ProvideSharedUIRepoFactory(hotelModule, interfaceC83974a);
    }

    public static InterfaceC76873n provideSharedUIRepo(HotelModule hotelModule, C76874o c76874o) {
        return (InterfaceC76873n) C86010f.m270122e(hotelModule.provideSharedUIRepo(c76874o));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC76873n get() {
        return provideSharedUIRepo(this.module, this.repoProvider.get());
    }
}
