package com.p063eg.clickstream.dagger.modules;

import com.google.gson.C19427e;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class NetworkingModule_GsonFactory implements InterfaceC86007c<C19427e> {
    private final NetworkingModule module;

    public NetworkingModule_GsonFactory(NetworkingModule networkingModule) {
        this.module = networkingModule;
    }

    public static NetworkingModule_GsonFactory create(NetworkingModule networkingModule) {
        return new NetworkingModule_GsonFactory(networkingModule);
    }

    public static C19427e gson(NetworkingModule networkingModule) {
        return (C19427e) C86010f.m270122e(networkingModule.gson());
    }

    @Override // xt3.InterfaceC83974a
    public C19427e get() {
        return gson(this.module);
    }
}
