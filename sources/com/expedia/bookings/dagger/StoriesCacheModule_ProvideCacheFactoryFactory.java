package com.expedia.bookings.dagger;

import android.content.Context;
import androidx.media3.datasource.InterfaceC4223a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class StoriesCacheModule_ProvideCacheFactoryFactory implements InterfaceC86007c<InterfaceC4223a.a> {
    private final InterfaceC83974a<Context> contextProvider;
    private final StoriesCacheModule module;

    public StoriesCacheModule_ProvideCacheFactoryFactory(StoriesCacheModule storiesCacheModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = storiesCacheModule;
        this.contextProvider = interfaceC83974a;
    }

    public static StoriesCacheModule_ProvideCacheFactoryFactory create(StoriesCacheModule storiesCacheModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new StoriesCacheModule_ProvideCacheFactoryFactory(storiesCacheModule, interfaceC83974a);
    }

    public static InterfaceC4223a.a provideCacheFactory(StoriesCacheModule storiesCacheModule, Context context) {
        return (InterfaceC4223a.a) C86010f.m270122e(storiesCacheModule.provideCacheFactory(context));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC4223a.a get() {
        return provideCacheFactory(this.module, this.contextProvider.get());
    }
}
