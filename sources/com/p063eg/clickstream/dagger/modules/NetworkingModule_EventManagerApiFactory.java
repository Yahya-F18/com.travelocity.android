package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.android.EventManagerApi;
import retrofit2.Retrofit;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class NetworkingModule_EventManagerApiFactory implements InterfaceC86007c<EventManagerApi> {
    private final NetworkingModule module;
    private final InterfaceC83974a<Retrofit> retrofitProvider;

    public NetworkingModule_EventManagerApiFactory(NetworkingModule networkingModule, InterfaceC83974a<Retrofit> interfaceC83974a) {
        this.module = networkingModule;
        this.retrofitProvider = interfaceC83974a;
    }

    public static NetworkingModule_EventManagerApiFactory create(NetworkingModule networkingModule, InterfaceC83974a<Retrofit> interfaceC83974a) {
        return new NetworkingModule_EventManagerApiFactory(networkingModule, interfaceC83974a);
    }

    public static EventManagerApi eventManagerApi(NetworkingModule networkingModule, Retrofit retrofit) {
        return (EventManagerApi) C86010f.m270122e(networkingModule.eventManagerApi(retrofit));
    }

    @Override // xt3.InterfaceC83974a
    public EventManagerApi get() {
        return eventManagerApi(this.module, this.retrofitProvider.get());
    }
}
