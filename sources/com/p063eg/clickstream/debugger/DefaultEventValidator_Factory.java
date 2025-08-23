package com.p063eg.clickstream.debugger;

import com.p063eg.clickstream.android.EventManagerApi;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes13.dex */
public final class DefaultEventValidator_Factory implements InterfaceC86007c<DefaultEventValidator> {
    private final InterfaceC83974a<EventManagerApi> apiProvider;

    public DefaultEventValidator_Factory(InterfaceC83974a<EventManagerApi> interfaceC83974a) {
        this.apiProvider = interfaceC83974a;
    }

    public static DefaultEventValidator_Factory create(InterfaceC83974a<EventManagerApi> interfaceC83974a) {
        return new DefaultEventValidator_Factory(interfaceC83974a);
    }

    public static DefaultEventValidator newInstance(EventManagerApi eventManagerApi) {
        return new DefaultEventValidator(eventManagerApi);
    }

    @Override // xt3.InterfaceC83974a
    public DefaultEventValidator get() {
        return newInstance(this.apiProvider.get());
    }
}
