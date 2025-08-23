package com.expedia.bookings.universallogin.ulSharedUI;

import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.universalloginv2.provider.NavigationProvider;
import com.expedia.universalloginv2.provider.UserAuthenticationProvider;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ULNavigationActionHandler_Factory implements InterfaceC86007c<ULNavigationActionHandler> {
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;
    private final InterfaceC83974a<NavigationProvider> navigationProvider;
    private final InterfaceC83974a<UserAuthenticationProvider> userAuthenticationProvider;

    public ULNavigationActionHandler_Factory(InterfaceC83974a<NavigationProvider> interfaceC83974a, InterfaceC83974a<UserAuthenticationProvider> interfaceC83974a2, InterfaceC83974a<CoroutineHelper> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        this.navigationProvider = interfaceC83974a;
        this.userAuthenticationProvider = interfaceC83974a2;
        this.coroutineHelperProvider = interfaceC83974a3;
        this.ioCoroutineDispatcherProvider = interfaceC83974a4;
    }

    public static ULNavigationActionHandler_Factory create(InterfaceC83974a<NavigationProvider> interfaceC83974a, InterfaceC83974a<UserAuthenticationProvider> interfaceC83974a2, InterfaceC83974a<CoroutineHelper> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        return new ULNavigationActionHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ULNavigationActionHandler newInstance(NavigationProvider navigationProvider, UserAuthenticationProvider userAuthenticationProvider, CoroutineHelper coroutineHelper, AbstractC84087k0 abstractC84087k0) {
        return new ULNavigationActionHandler(navigationProvider, userAuthenticationProvider, coroutineHelper, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public ULNavigationActionHandler get() {
        return newInstance(this.navigationProvider.get(), this.userAuthenticationProvider.get(), this.coroutineHelperProvider.get(), this.ioCoroutineDispatcherProvider.get());
    }
}
