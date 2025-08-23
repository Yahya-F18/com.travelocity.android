package com.expedia.bookings.dagger;

import com.expedia.bookings.data.sdui.SDUIPageInfoFactory;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideSDUIPageInfoFactoryFactory implements InterfaceC86007c<SDUIPageInfoFactory> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideSDUIPageInfoFactoryFactory INSTANCE = new AppModule_ProvideSDUIPageInfoFactoryFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideSDUIPageInfoFactoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIPageInfoFactory provideSDUIPageInfoFactory() {
        return (SDUIPageInfoFactory) C86010f.m270122e(AppModule.INSTANCE.provideSDUIPageInfoFactory());
    }

    @Override // xt3.InterfaceC83974a
    public SDUIPageInfoFactory get() {
        return provideSDUIPageInfoFactory();
    }
}
