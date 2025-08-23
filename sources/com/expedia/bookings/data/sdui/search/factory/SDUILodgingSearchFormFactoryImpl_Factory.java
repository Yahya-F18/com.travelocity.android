package com.expedia.bookings.data.sdui.search.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUILodgingSearchFormFactoryImpl_Factory implements InterfaceC86007c<SDUILodgingSearchFormFactoryImpl> {
    private final InterfaceC83974a<SDUISearchFormButtonFactory> buttonFactoryProvider;
    private final InterfaceC83974a<SDUISearchFormElementFactory> elementFactoryProvider;

    public SDUILodgingSearchFormFactoryImpl_Factory(InterfaceC83974a<SDUISearchFormElementFactory> interfaceC83974a, InterfaceC83974a<SDUISearchFormButtonFactory> interfaceC83974a2) {
        this.elementFactoryProvider = interfaceC83974a;
        this.buttonFactoryProvider = interfaceC83974a2;
    }

    public static SDUILodgingSearchFormFactoryImpl_Factory create(InterfaceC83974a<SDUISearchFormElementFactory> interfaceC83974a, InterfaceC83974a<SDUISearchFormButtonFactory> interfaceC83974a2) {
        return new SDUILodgingSearchFormFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUILodgingSearchFormFactoryImpl newInstance(SDUISearchFormElementFactory sDUISearchFormElementFactory, SDUISearchFormButtonFactory sDUISearchFormButtonFactory) {
        return new SDUILodgingSearchFormFactoryImpl(sDUISearchFormElementFactory, sDUISearchFormButtonFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUILodgingSearchFormFactoryImpl get() {
        return newInstance(this.elementFactoryProvider.get(), this.buttonFactoryProvider.get());
    }
}
