package com.expedia.bookings.dagger;

import okhttp3.ResponseBody;
import retrofit2.Callback;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvideNoOpCallbackFactory implements InterfaceC86007c<Callback<ResponseBody>> {

    public static final class InstanceHolder {
        private static final NetworkModule_ProvideNoOpCallbackFactory INSTANCE = new NetworkModule_ProvideNoOpCallbackFactory();

        private InstanceHolder() {
        }
    }

    public static NetworkModule_ProvideNoOpCallbackFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Callback<ResponseBody> provideNoOpCallback() {
        return (Callback) C86010f.m270122e(NetworkModule.INSTANCE.provideNoOpCallback());
    }

    @Override // xt3.InterfaceC83974a
    public Callback<ResponseBody> get() {
        return provideNoOpCallback();
    }
}
