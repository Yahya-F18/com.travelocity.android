package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.android.ClickstreamApi;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class NetworkingModule_ClickstreamApiFactory implements InterfaceC86007c<ClickstreamApi> {
    private final NetworkingModule module;
    private final InterfaceC83974a<Retrofit> retrofitProvider;

    public NetworkingModule_ClickstreamApiFactory(NetworkingModule networkingModule, InterfaceC83974a<Retrofit> interfaceC83974a) {
        this.module = networkingModule;
        this.retrofitProvider = interfaceC83974a;
    }

    public static ClickstreamApi clickstreamApi(NetworkingModule networkingModule, Retrofit retrofit) {
        return (ClickstreamApi) C86010f.m270122e(networkingModule.clickstreamApi(retrofit));
    }

    public static NetworkingModule_ClickstreamApiFactory create(NetworkingModule networkingModule, InterfaceC83974a<Retrofit> interfaceC83974a) {
        return new NetworkingModule_ClickstreamApiFactory(networkingModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamApi get() {
        return clickstreamApi(this.module, this.retrofitProvider.get());
    }
}
