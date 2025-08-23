package com.expedia.bookings.shaketoreport.dagger;

import com.expedia.bookings.shaketoreport.service.DirectWordApi;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShakeToReportSingletonModule_ProvideDirectWordApiFactory implements InterfaceC86007c<DirectWordApi> {
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final ShakeToReportSingletonModule module;

    public ShakeToReportSingletonModule_ProvideDirectWordApiFactory(ShakeToReportSingletonModule shakeToReportSingletonModule, InterfaceC83974a<OkHttpClient> interfaceC83974a) {
        this.module = shakeToReportSingletonModule;
        this.clientProvider = interfaceC83974a;
    }

    public static ShakeToReportSingletonModule_ProvideDirectWordApiFactory create(ShakeToReportSingletonModule shakeToReportSingletonModule, InterfaceC83974a<OkHttpClient> interfaceC83974a) {
        return new ShakeToReportSingletonModule_ProvideDirectWordApiFactory(shakeToReportSingletonModule, interfaceC83974a);
    }

    public static DirectWordApi provideDirectWordApi(ShakeToReportSingletonModule shakeToReportSingletonModule, OkHttpClient okHttpClient) {
        return (DirectWordApi) C86010f.m270122e(shakeToReportSingletonModule.provideDirectWordApi(okHttpClient));
    }

    @Override // xt3.InterfaceC83974a
    public DirectWordApi get() {
        return provideDirectWordApi(this.module, this.clientProvider.get());
    }
}
