package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.searchentry.GlobalNavActionHandler;
import com.expedia.bookings.storefront.searchentry.GlobalNavActionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesGlobalNavActionHandlerFactory implements InterfaceC86007c<GlobalNavActionHandler> {
    private final InterfaceC83974a<GlobalNavActionHandlerImpl> implProvider;

    public AppModule_ProvidesGlobalNavActionHandlerFactory(InterfaceC83974a<GlobalNavActionHandlerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesGlobalNavActionHandlerFactory create(InterfaceC83974a<GlobalNavActionHandlerImpl> interfaceC83974a) {
        return new AppModule_ProvidesGlobalNavActionHandlerFactory(interfaceC83974a);
    }

    public static GlobalNavActionHandler providesGlobalNavActionHandler(GlobalNavActionHandlerImpl globalNavActionHandlerImpl) {
        return (GlobalNavActionHandler) C86010f.m270122e(AppModule.INSTANCE.providesGlobalNavActionHandler(globalNavActionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public GlobalNavActionHandler get() {
        return providesGlobalNavActionHandler(this.implProvider.get());
    }
}
