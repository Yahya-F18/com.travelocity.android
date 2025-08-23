package com.p063eg.clickstream.dagger.modules;

import android.content.Context;
import com.p063eg.clickstream.CachedWorkerDelegate;
import com.p063eg.clickstream.Clickstream;
import com.p063eg.clickstream.storage.Persistence;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamModule_ClickstreamFactory implements InterfaceC86007c<Clickstream> {
    private final InterfaceC83974a<Context> appContextProvider;
    private final InterfaceC83974a<CachedWorkerDelegate> cachedWorkerDelegateProvider;
    private final ClickstreamModule module;
    private final InterfaceC83974a<Persistence<Long, String>> persistentCacheProvider;

    public ClickstreamModule_ClickstreamFactory(ClickstreamModule clickstreamModule, InterfaceC83974a<Persistence<Long, String>> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<CachedWorkerDelegate> interfaceC83974a3) {
        this.module = clickstreamModule;
        this.persistentCacheProvider = interfaceC83974a;
        this.appContextProvider = interfaceC83974a2;
        this.cachedWorkerDelegateProvider = interfaceC83974a3;
    }

    public static Clickstream clickstream(ClickstreamModule clickstreamModule, Persistence<Long, String> persistence, Context context, CachedWorkerDelegate cachedWorkerDelegate) {
        return (Clickstream) C86010f.m270122e(clickstreamModule.clickstream(persistence, context, cachedWorkerDelegate));
    }

    public static ClickstreamModule_ClickstreamFactory create(ClickstreamModule clickstreamModule, InterfaceC83974a<Persistence<Long, String>> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<CachedWorkerDelegate> interfaceC83974a3) {
        return new ClickstreamModule_ClickstreamFactory(clickstreamModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    @Override // xt3.InterfaceC83974a
    public Clickstream get() {
        return clickstream(this.module, this.persistentCacheProvider.get(), this.appContextProvider.get(), this.cachedWorkerDelegateProvider.get());
    }
}
