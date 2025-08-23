package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.universalloginv2.provider.NavigationProvider;
import com.expedia.universalloginv2.provider.UserAuthenticationProvider;
import g82.InterfaceC29132d;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideULNavigationActionHandlerFactory implements InterfaceC86007c<InterfaceC29132d> {
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;
    private final UniversalLoginModule module;
    private final InterfaceC83974a<NavigationProvider> navigationProvider;
    private final InterfaceC83974a<UserAuthenticationProvider> userAuthenticationProvider;

    public UniversalLoginModule_ProvideULNavigationActionHandlerFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<NavigationProvider> interfaceC83974a, InterfaceC83974a<UserAuthenticationProvider> interfaceC83974a2, InterfaceC83974a<CoroutineHelper> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        this.module = universalLoginModule;
        this.navigationProvider = interfaceC83974a;
        this.userAuthenticationProvider = interfaceC83974a2;
        this.coroutineHelperProvider = interfaceC83974a3;
        this.ioCoroutineDispatcherProvider = interfaceC83974a4;
    }

    public static UniversalLoginModule_ProvideULNavigationActionHandlerFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<NavigationProvider> interfaceC83974a, InterfaceC83974a<UserAuthenticationProvider> interfaceC83974a2, InterfaceC83974a<CoroutineHelper> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        return new UniversalLoginModule_ProvideULNavigationActionHandlerFactory(universalLoginModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static InterfaceC29132d provideULNavigationActionHandler(UniversalLoginModule universalLoginModule, NavigationProvider navigationProvider, UserAuthenticationProvider userAuthenticationProvider, CoroutineHelper coroutineHelper, AbstractC84087k0 abstractC84087k0) {
        return (InterfaceC29132d) C86010f.m270122e(universalLoginModule.provideULNavigationActionHandler(navigationProvider, userAuthenticationProvider, coroutineHelper, abstractC84087k0));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC29132d get() {
        return provideULNavigationActionHandler(this.module, this.navigationProvider.get(), this.userAuthenticationProvider.get(), this.coroutineHelperProvider.get(), this.ioCoroutineDispatcherProvider.get());
    }
}
