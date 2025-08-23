package com.expedia.creditcard.wallet.data.remote.service;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DigitalWalletServiceImpl_Factory implements InterfaceC86007c<DigitalWalletServiceImpl> {
    private final InterfaceC83974a<String> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;

    public DigitalWalletServiceImpl_Factory(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3) {
        this.endpointProvider = interfaceC83974a;
        this.okHttpClientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
    }

    public static DigitalWalletServiceImpl_Factory create(InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3) {
        return new DigitalWalletServiceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static DigitalWalletServiceImpl newInstance(String str, OkHttpClient okHttpClient, Interceptor interceptor) {
        return new DigitalWalletServiceImpl(str, okHttpClient, interceptor);
    }

    @Override // xt3.InterfaceC83974a
    public DigitalWalletServiceImpl get() {
        return newInstance(this.endpointProvider.get(), this.okHttpClientProvider.get(), this.interceptorProvider.get());
    }
}
