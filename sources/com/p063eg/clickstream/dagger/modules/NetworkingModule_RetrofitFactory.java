package com.p063eg.clickstream.dagger.modules;

import com.google.gson.C19427e;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class NetworkingModule_RetrofitFactory implements InterfaceC86007c<Retrofit> {
    private final InterfaceC83974a<String> baseUrlProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<OkHttpClient> httpClientProvider;
    private final NetworkingModule module;

    public NetworkingModule_RetrofitFactory(NetworkingModule networkingModule, InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3) {
        this.module = networkingModule;
        this.baseUrlProvider = interfaceC83974a;
        this.httpClientProvider = interfaceC83974a2;
        this.gsonProvider = interfaceC83974a3;
    }

    public static NetworkingModule_RetrofitFactory create(NetworkingModule networkingModule, InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3) {
        return new NetworkingModule_RetrofitFactory(networkingModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static Retrofit retrofit(NetworkingModule networkingModule, String str, OkHttpClient okHttpClient, C19427e c19427e) {
        return (Retrofit) C86010f.m270122e(networkingModule.retrofit(str, okHttpClient, c19427e));
    }

    @Override // xt3.InterfaceC83974a
    public Retrofit get() {
        return retrofit(this.module, this.baseUrlProvider.get(), this.httpClientProvider.get(), this.gsonProvider.get());
    }
}
