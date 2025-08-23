package com.expedia.bookings.data.sdui.search.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUISearchFormElementFactoryImpl_Factory implements InterfaceC86007c<SDUISearchFormElementFactoryImpl> {
    private final InterfaceC83974a<SDUISearchFormInputFieldFactory> inputFieldFactoryProvider;

    public SDUISearchFormElementFactoryImpl_Factory(InterfaceC83974a<SDUISearchFormInputFieldFactory> interfaceC83974a) {
        this.inputFieldFactoryProvider = interfaceC83974a;
    }

    public static SDUISearchFormElementFactoryImpl_Factory create(InterfaceC83974a<SDUISearchFormInputFieldFactory> interfaceC83974a) {
        return new SDUISearchFormElementFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUISearchFormElementFactoryImpl newInstance(SDUISearchFormInputFieldFactory sDUISearchFormInputFieldFactory) {
        return new SDUISearchFormElementFactoryImpl(sDUISearchFormInputFieldFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUISearchFormElementFactoryImpl get() {
        return newInstance(this.inputFieldFactoryProvider.get());
    }
}
