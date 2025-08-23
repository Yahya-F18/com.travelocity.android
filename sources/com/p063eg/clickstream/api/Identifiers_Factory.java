package com.p063eg.clickstream.api;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class Identifiers_Factory implements InterfaceC86007c<Identifiers> {
    private final InterfaceC83974a<String> device_user_agent_idProvider;

    public Identifiers_Factory(InterfaceC83974a<String> interfaceC83974a) {
        this.device_user_agent_idProvider = interfaceC83974a;
    }

    public static Identifiers_Factory create(InterfaceC83974a<String> interfaceC83974a) {
        return new Identifiers_Factory(interfaceC83974a);
    }

    public static Identifiers newInstance(String str) {
        return new Identifiers(str);
    }

    @Override // xt3.InterfaceC83974a
    public Identifiers get() {
        return newInstance(this.device_user_agent_idProvider.get());
    }
}
