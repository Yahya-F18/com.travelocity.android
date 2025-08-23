package com.expedia.bookings.dagger;

import android.content.Context;
import okhttp3.Cache;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideOkHttpDiskCacheFactory implements InterfaceC86007c<Cache> {
    private final InterfaceC83974a<Context> contextProvider;

    public NetworkModule_ProvideOkHttpDiskCacheFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static NetworkModule_ProvideOkHttpDiskCacheFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new NetworkModule_ProvideOkHttpDiskCacheFactory(interfaceC83974a);
    }

    public static Cache provideOkHttpDiskCache(Context context) {
        return (Cache) C86010f.m270122e(NetworkModule.INSTANCE.provideOkHttpDiskCache(context));
    }

    @Override // xt3.InterfaceC83974a
    public Cache get() {
        return provideOkHttpDiskCache(this.contextProvider.get());
    }
}
