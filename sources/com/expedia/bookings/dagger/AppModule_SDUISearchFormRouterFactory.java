package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.navigation.SDUISearchFormRouter;
import com.expedia.bookings.utils.navigation.SDUISearchFormRouterImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_SDUISearchFormRouterFactory implements InterfaceC86007c<SDUISearchFormRouter> {
    private final InterfaceC83974a<SDUISearchFormRouterImpl> routerProvider;

    public AppModule_SDUISearchFormRouterFactory(InterfaceC83974a<SDUISearchFormRouterImpl> interfaceC83974a) {
        this.routerProvider = interfaceC83974a;
    }

    public static AppModule_SDUISearchFormRouterFactory create(InterfaceC83974a<SDUISearchFormRouterImpl> interfaceC83974a) {
        return new AppModule_SDUISearchFormRouterFactory(interfaceC83974a);
    }

    public static SDUISearchFormRouter sDUISearchFormRouter(SDUISearchFormRouterImpl sDUISearchFormRouterImpl) {
        return (SDUISearchFormRouter) C86010f.m270122e(AppModule.INSTANCE.sDUISearchFormRouter(sDUISearchFormRouterImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SDUISearchFormRouter get() {
        return sDUISearchFormRouter(this.routerProvider.get());
    }
}
