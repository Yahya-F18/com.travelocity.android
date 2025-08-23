package com.p063eg.clickstream.dagger.modules;

import com.google.gson.C19427e;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class NetworkingModule_EventManagerRetrofitFactory implements InterfaceC86007c<Retrofit> {
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<OkHttpClient> httpClientProvider;
    private final NetworkingModule module;

    public NetworkingModule_EventManagerRetrofitFactory(NetworkingModule networkingModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        this.module = networkingModule;
        this.httpClientProvider = interfaceC83974a;
        this.gsonProvider = interfaceC83974a2;
    }

    public static NetworkingModule_EventManagerRetrofitFactory create(NetworkingModule networkingModule, InterfaceC83974a<OkHttpClient> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        return new NetworkingModule_EventManagerRetrofitFactory(networkingModule, interfaceC83974a, interfaceC83974a2);
    }

    public static Retrofit eventManagerRetrofit(NetworkingModule networkingModule, OkHttpClient okHttpClient, C19427e c19427e) {
        return (Retrofit) C86010f.m270122e(networkingModule.eventManagerRetrofit(okHttpClient, c19427e));
    }

    @Override // xt3.InterfaceC83974a
    public Retrofit get() {
        return eventManagerRetrofit(this.module, this.httpClientProvider.get(), this.gsonProvider.get());
    }
}
