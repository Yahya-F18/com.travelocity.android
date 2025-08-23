package com.expedia.bookings.dagger;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideStoriesMVTFactory implements InterfaceC86007c<TnLMVTValue> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideStoriesMVTFactory INSTANCE = new AppModule_ProvideStoriesMVTFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideStoriesMVTFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TnLMVTValue provideStoriesMVT() {
        return (TnLMVTValue) C86010f.m270122e(AppModule.INSTANCE.provideStoriesMVT());
    }

    @Override // xt3.InterfaceC83974a
    public TnLMVTValue get() {
        return provideStoriesMVT();
    }
}
