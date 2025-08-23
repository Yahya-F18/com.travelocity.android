package com.p063eg.clickstream;

import com.google.gson.C19427e;
import com.p063eg.clickstream.android.ClickstreamApi;
import com.p063eg.clickstream.storage.Persistence;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class CachedWorkerDelegate_Factory implements InterfaceC86007c<CachedWorkerDelegate> {
    private final InterfaceC83974a<ClickstreamApi> apiProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<Persistence<Long, String>> persistentCacheProvider;

    public CachedWorkerDelegate_Factory(InterfaceC83974a<ClickstreamApi> interfaceC83974a, InterfaceC83974a<Persistence<Long, String>> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3) {
        this.apiProvider = interfaceC83974a;
        this.persistentCacheProvider = interfaceC83974a2;
        this.gsonProvider = interfaceC83974a3;
    }

    public static CachedWorkerDelegate_Factory create(InterfaceC83974a<ClickstreamApi> interfaceC83974a, InterfaceC83974a<Persistence<Long, String>> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3) {
        return new CachedWorkerDelegate_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CachedWorkerDelegate newInstance(ClickstreamApi clickstreamApi, Persistence<Long, String> persistence, C19427e c19427e) {
        return new CachedWorkerDelegate(clickstreamApi, persistence, c19427e);
    }

    @Override // xt3.InterfaceC83974a
    public CachedWorkerDelegate get() {
        return newInstance(this.apiProvider.get(), this.persistentCacheProvider.get(), this.gsonProvider.get());
    }
}
