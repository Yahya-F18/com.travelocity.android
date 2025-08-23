package com.expedia.insurtech.utils;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class InsurtechNavigator_Factory implements InterfaceC86007c<InsurtechNavigator> {
    private final InterfaceC83974a<DeepLinkActionHandler> deeeplinkActionHandlerProvider;
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;

    public InsurtechNavigator_Factory(InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a2) {
        this.deeeplinkActionHandlerProvider = interfaceC83974a;
        this.egWebViewLauncherProvider = interfaceC83974a2;
    }

    public static InsurtechNavigator_Factory create(InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a2) {
        return new InsurtechNavigator_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static InsurtechNavigator newInstance(DeepLinkActionHandler deepLinkActionHandler, EGWebViewLauncher eGWebViewLauncher) {
        return new InsurtechNavigator(deepLinkActionHandler, eGWebViewLauncher);
    }

    @Override // xt3.InterfaceC83974a
    public InsurtechNavigator get() {
        return newInstance(this.deeeplinkActionHandlerProvider.get(), this.egWebViewLauncherProvider.get());
    }
}
