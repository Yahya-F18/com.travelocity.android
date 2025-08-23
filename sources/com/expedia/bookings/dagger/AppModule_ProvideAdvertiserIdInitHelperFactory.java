package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.ads.AdvertisingIdInitHelper;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAdvertiserIdInitHelperFactory implements InterfaceC86007c<AdvertisingIdInitHelper> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideAdvertiserIdInitHelperFactory INSTANCE = new AppModule_ProvideAdvertiserIdInitHelperFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideAdvertiserIdInitHelperFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AdvertisingIdInitHelper provideAdvertiserIdInitHelper() {
        return (AdvertisingIdInitHelper) C86010f.m270122e(AppModule.INSTANCE.provideAdvertiserIdInitHelper());
    }

    @Override // xt3.InterfaceC83974a
    public AdvertisingIdInitHelper get() {
        return provideAdvertiserIdInitHelper();
    }
}
