package com.expedia.bookings.dagger;

import okhttp3.Interceptor;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkingClientModule_ProvideQuantumInterceptorFactory implements InterfaceC86007c<Interceptor> {

    public static final class InstanceHolder {
        private static final NetworkingClientModule_ProvideQuantumInterceptorFactory INSTANCE = new NetworkingClientModule_ProvideQuantumInterceptorFactory();

        private InstanceHolder() {
        }
    }

    public static NetworkingClientModule_ProvideQuantumInterceptorFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Interceptor provideQuantumInterceptor() {
        return (Interceptor) C86010f.m270122e(NetworkingClientModule.INSTANCE.provideQuantumInterceptor());
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideQuantumInterceptor();
    }
}
