package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.searchentry.GlobalNavLobProvider;
import com.expedia.bookings.storefront.searchentry.GlobalNavLobProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesGlobalNavLobProviderFactory implements InterfaceC86007c<GlobalNavLobProvider> {
    private final InterfaceC83974a<GlobalNavLobProviderImpl> implProvider;

    public AppModule_ProvidesGlobalNavLobProviderFactory(InterfaceC83974a<GlobalNavLobProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesGlobalNavLobProviderFactory create(InterfaceC83974a<GlobalNavLobProviderImpl> interfaceC83974a) {
        return new AppModule_ProvidesGlobalNavLobProviderFactory(interfaceC83974a);
    }

    public static GlobalNavLobProvider providesGlobalNavLobProvider(GlobalNavLobProviderImpl globalNavLobProviderImpl) {
        return (GlobalNavLobProvider) C86010f.m270122e(AppModule.INSTANCE.providesGlobalNavLobProvider(globalNavLobProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public GlobalNavLobProvider get() {
        return providesGlobalNavLobProvider(this.implProvider.get());
    }
}
