package com.expedia.bookings.dagger;

import com.expedia.bookings.data.sdui.SDUIPageLoadAnalyticsFactory;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAnalyticsExtensionProviderFactory implements InterfaceC86007c<SDUIPageLoadAnalyticsFactory> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideAnalyticsExtensionProviderFactory INSTANCE = new AppModule_ProvideAnalyticsExtensionProviderFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideAnalyticsExtensionProviderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIPageLoadAnalyticsFactory provideAnalyticsExtensionProvider() {
        return (SDUIPageLoadAnalyticsFactory) C86010f.m270122e(AppModule.INSTANCE.provideAnalyticsExtensionProvider());
    }

    @Override // xt3.InterfaceC83974a
    public SDUIPageLoadAnalyticsFactory get() {
        return provideAnalyticsExtensionProvider();
    }
}
