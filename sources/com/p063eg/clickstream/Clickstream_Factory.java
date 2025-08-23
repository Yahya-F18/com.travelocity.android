package com.p063eg.clickstream;

import android.content.Context;
import com.p063eg.clickstream.storage.Persistence;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class Clickstream_Factory implements InterfaceC86007c<Clickstream> {
    private final InterfaceC83974a<Context> appContextProvider;
    private final InterfaceC83974a<CachedWorkerDelegate> cachedWorkerDelegateProvider;
    private final InterfaceC83974a<Persistence<Long, String>> persistentCacheProvider;

    public Clickstream_Factory(InterfaceC83974a<Persistence<Long, String>> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<CachedWorkerDelegate> interfaceC83974a3) {
        this.persistentCacheProvider = interfaceC83974a;
        this.appContextProvider = interfaceC83974a2;
        this.cachedWorkerDelegateProvider = interfaceC83974a3;
    }

    public static Clickstream_Factory create(InterfaceC83974a<Persistence<Long, String>> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<CachedWorkerDelegate> interfaceC83974a3) {
        return new Clickstream_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static Clickstream newInstance(Persistence<Long, String> persistence, Context context, CachedWorkerDelegate cachedWorkerDelegate) {
        return new Clickstream(persistence, context, cachedWorkerDelegate);
    }

    @Override // xt3.InterfaceC83974a
    public Clickstream get() {
        return newInstance(this.persistentCacheProvider.get(), this.appContextProvider.get(), this.cachedWorkerDelegateProvider.get());
    }
}
