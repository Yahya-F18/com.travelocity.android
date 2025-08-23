package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import com.expedia.bookings.tracking.AppAnalyticsFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAppAnalyticsFactoryFactory implements InterfaceC86007c<AppAnalyticsFactory> {
    private final InterfaceC83974a<AppAnalyticsFactoryImpl> implProvider;

    public AppModule_ProvideAppAnalyticsFactoryFactory(InterfaceC83974a<AppAnalyticsFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAppAnalyticsFactoryFactory create(InterfaceC83974a<AppAnalyticsFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvideAppAnalyticsFactoryFactory(interfaceC83974a);
    }

    public static AppAnalyticsFactory provideAppAnalyticsFactory(AppAnalyticsFactoryImpl appAnalyticsFactoryImpl) {
        return (AppAnalyticsFactory) C86010f.m270122e(AppModule.INSTANCE.provideAppAnalyticsFactory(appAnalyticsFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AppAnalyticsFactory get() {
        return provideAppAnalyticsFactory(this.implProvider.get());
    }
}
