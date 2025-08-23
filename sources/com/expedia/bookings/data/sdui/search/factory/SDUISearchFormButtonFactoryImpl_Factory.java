package com.expedia.bookings.data.sdui.search.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUISearchFormButtonFactoryImpl_Factory implements InterfaceC86007c<SDUISearchFormButtonFactoryImpl> {
    private final InterfaceC83974a<SDUISearchFormActionFactory> actionFactoryProvider;

    public SDUISearchFormButtonFactoryImpl_Factory(InterfaceC83974a<SDUISearchFormActionFactory> interfaceC83974a) {
        this.actionFactoryProvider = interfaceC83974a;
    }

    public static SDUISearchFormButtonFactoryImpl_Factory create(InterfaceC83974a<SDUISearchFormActionFactory> interfaceC83974a) {
        return new SDUISearchFormButtonFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUISearchFormButtonFactoryImpl newInstance(SDUISearchFormActionFactory sDUISearchFormActionFactory) {
        return new SDUISearchFormButtonFactoryImpl(sDUISearchFormActionFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUISearchFormButtonFactoryImpl get() {
        return newInstance(this.actionFactoryProvider.get());
    }
}
