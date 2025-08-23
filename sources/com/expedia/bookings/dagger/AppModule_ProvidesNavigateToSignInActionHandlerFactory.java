package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.signin.NavigateToSignInActionHandler;
import com.expedia.bookings.storefront.signin.NavigateToSignInActionHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesNavigateToSignInActionHandlerFactory implements InterfaceC86007c<NavigateToSignInActionHandler> {
    private final InterfaceC83974a<NavigateToSignInActionHandlerImpl> implProvider;

    public AppModule_ProvidesNavigateToSignInActionHandlerFactory(InterfaceC83974a<NavigateToSignInActionHandlerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesNavigateToSignInActionHandlerFactory create(InterfaceC83974a<NavigateToSignInActionHandlerImpl> interfaceC83974a) {
        return new AppModule_ProvidesNavigateToSignInActionHandlerFactory(interfaceC83974a);
    }

    public static NavigateToSignInActionHandler providesNavigateToSignInActionHandler(NavigateToSignInActionHandlerImpl navigateToSignInActionHandlerImpl) {
        return (NavigateToSignInActionHandler) C86010f.m270122e(AppModule.INSTANCE.providesNavigateToSignInActionHandler(navigateToSignInActionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public NavigateToSignInActionHandler get() {
        return providesNavigateToSignInActionHandler(this.implProvider.get());
    }
}
