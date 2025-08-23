package com.expedia.bookings.dagger;

import retrofit2.Retrofit;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideRetroFitBuilderFactory implements InterfaceC86007c<Retrofit.Builder> {

    public static final class InstanceHolder {
        private static final NetworkModule_ProvideRetroFitBuilderFactory INSTANCE = new NetworkModule_ProvideRetroFitBuilderFactory();

        private InstanceHolder() {
        }
    }

    public static NetworkModule_ProvideRetroFitBuilderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Retrofit.Builder provideRetroFitBuilder() {
        return (Retrofit.Builder) C86010f.m270122e(NetworkModule.INSTANCE.provideRetroFitBuilder());
    }

    @Override // xt3.InterfaceC83974a
    public Retrofit.Builder get() {
        return provideRetroFitBuilder();
    }
}
