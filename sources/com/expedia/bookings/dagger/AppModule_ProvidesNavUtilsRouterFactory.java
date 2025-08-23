package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesNavUtilsRouterFactory implements InterfaceC86007c<INavUtilsWrapper> {
    private final InterfaceC83974a<NavUtilsWrapper> implProvider;

    public AppModule_ProvidesNavUtilsRouterFactory(InterfaceC83974a<NavUtilsWrapper> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesNavUtilsRouterFactory create(InterfaceC83974a<NavUtilsWrapper> interfaceC83974a) {
        return new AppModule_ProvidesNavUtilsRouterFactory(interfaceC83974a);
    }

    public static INavUtilsWrapper providesNavUtilsRouter(NavUtilsWrapper navUtilsWrapper) {
        return (INavUtilsWrapper) C86010f.m270122e(AppModule.INSTANCE.providesNavUtilsRouter(navUtilsWrapper));
    }

    @Override // xt3.InterfaceC83974a
    public INavUtilsWrapper get() {
        return providesNavUtilsRouter(this.implProvider.get());
    }
}
