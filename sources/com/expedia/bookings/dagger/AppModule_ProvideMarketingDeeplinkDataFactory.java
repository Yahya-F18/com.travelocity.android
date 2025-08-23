package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.MarketingDeepLinkData;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideMarketingDeeplinkDataFactory implements InterfaceC86007c<MarketingDeepLinkData> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideMarketingDeeplinkDataFactory INSTANCE = new AppModule_ProvideMarketingDeeplinkDataFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideMarketingDeeplinkDataFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MarketingDeepLinkData provideMarketingDeeplinkData() {
        return (MarketingDeepLinkData) C86010f.m270122e(AppModule.INSTANCE.provideMarketingDeeplinkData());
    }

    @Override // xt3.InterfaceC83974a
    public MarketingDeepLinkData get() {
        return provideMarketingDeeplinkData();
    }
}
