package com.p063eg.clickstream;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class CachedWorkRequester_Factory implements InterfaceC86007c<CachedWorkRequester> {
    private final InterfaceC83974a<Context> contextProvider;

    public CachedWorkRequester_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static CachedWorkRequester_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new CachedWorkRequester_Factory(interfaceC83974a);
    }

    public static CachedWorkRequester newInstance(Context context) {
        return new CachedWorkRequester(context);
    }

    @Override // xt3.InterfaceC83974a
    public CachedWorkRequester get() {
        return newInstance(this.contextProvider.get());
    }
}
