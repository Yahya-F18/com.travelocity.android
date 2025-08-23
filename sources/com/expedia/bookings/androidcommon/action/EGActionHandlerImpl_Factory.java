package com.expedia.bookings.androidcommon.action;

import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGActionHandlerImpl_Factory implements InterfaceC86007c<EGActionHandlerImpl> {
    private final InterfaceC83974a<Map<String, EGActionHandler>> stringMapProvider;

    public EGActionHandlerImpl_Factory(InterfaceC83974a<Map<String, EGActionHandler>> interfaceC83974a) {
        this.stringMapProvider = interfaceC83974a;
    }

    public static EGActionHandlerImpl_Factory create(InterfaceC83974a<Map<String, EGActionHandler>> interfaceC83974a) {
        return new EGActionHandlerImpl_Factory(interfaceC83974a);
    }

    public static EGActionHandlerImpl newInstance(Map<String, EGActionHandler> map) {
        return new EGActionHandlerImpl(map);
    }

    @Override // xt3.InterfaceC83974a
    public EGActionHandlerImpl get() {
        return newInstance(this.stringMapProvider.get());
    }
}
