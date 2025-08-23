package com.p063eg.clickstream.dagger.modules;

import com.google.gson.C19427e;
import com.p063eg.clickstream.CachedWorkerDelegate;
import com.p063eg.clickstream.android.ClickstreamApi;
import com.p063eg.clickstream.storage.Persistence;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamModule_CachedWorkerDelegateFactory implements InterfaceC86007c<CachedWorkerDelegate> {
    private final InterfaceC83974a<ClickstreamApi> apiProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final ClickstreamModule module;
    private final InterfaceC83974a<Persistence<Long, String>> persistentCacheProvider;

    public ClickstreamModule_CachedWorkerDelegateFactory(ClickstreamModule clickstreamModule, InterfaceC83974a<ClickstreamApi> interfaceC83974a, InterfaceC83974a<Persistence<Long, String>> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3) {
        this.module = clickstreamModule;
        this.apiProvider = interfaceC83974a;
        this.persistentCacheProvider = interfaceC83974a2;
        this.gsonProvider = interfaceC83974a3;
    }

    public static CachedWorkerDelegate cachedWorkerDelegate(ClickstreamModule clickstreamModule, ClickstreamApi clickstreamApi, Persistence<Long, String> persistence, C19427e c19427e) {
        return (CachedWorkerDelegate) C86010f.m270122e(clickstreamModule.cachedWorkerDelegate(clickstreamApi, persistence, c19427e));
    }

    public static ClickstreamModule_CachedWorkerDelegateFactory create(ClickstreamModule clickstreamModule, InterfaceC83974a<ClickstreamApi> interfaceC83974a, InterfaceC83974a<Persistence<Long, String>> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3) {
        return new ClickstreamModule_CachedWorkerDelegateFactory(clickstreamModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    @Override // xt3.InterfaceC83974a
    public CachedWorkerDelegate get() {
        return cachedWorkerDelegate(this.module, this.apiProvider.get(), this.persistentCacheProvider.get(), this.gsonProvider.get());
    }
}
