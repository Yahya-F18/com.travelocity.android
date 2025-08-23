package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.searchentry.AppGlobalNavItemFactory;
import com.expedia.bookings.storefront.searchentry.AppGlobalNavItemFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesAppGlobalNavItemFactoryFactory implements InterfaceC86007c<AppGlobalNavItemFactory> {
    private final InterfaceC83974a<AppGlobalNavItemFactoryImpl> implProvider;

    public AppModule_ProvidesAppGlobalNavItemFactoryFactory(InterfaceC83974a<AppGlobalNavItemFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesAppGlobalNavItemFactoryFactory create(InterfaceC83974a<AppGlobalNavItemFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvidesAppGlobalNavItemFactoryFactory(interfaceC83974a);
    }

    public static AppGlobalNavItemFactory providesAppGlobalNavItemFactory(AppGlobalNavItemFactoryImpl appGlobalNavItemFactoryImpl) {
        return (AppGlobalNavItemFactory) C86010f.m270122e(AppModule.INSTANCE.providesAppGlobalNavItemFactory(appGlobalNavItemFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AppGlobalNavItemFactory get() {
        return providesAppGlobalNavItemFactory(this.implProvider.get());
    }
}
