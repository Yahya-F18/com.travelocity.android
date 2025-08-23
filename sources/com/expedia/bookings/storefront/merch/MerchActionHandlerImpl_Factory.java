package com.expedia.bookings.storefront.merch;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.launch.LaunchScreenTracking;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class MerchActionHandlerImpl_Factory implements InterfaceC86007c<MerchActionHandlerImpl> {
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<LaunchScreenTracking> trackingProvider;
    private final InterfaceC83974a<EGWebViewLauncher> webViewLauncherProvider;

    public MerchActionHandlerImpl_Factory(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a2, InterfaceC83974a<LaunchScreenTracking> interfaceC83974a3) {
        this.webViewLauncherProvider = interfaceC83974a;
        this.navUtilsWrapperProvider = interfaceC83974a2;
        this.trackingProvider = interfaceC83974a3;
    }

    public static MerchActionHandlerImpl_Factory create(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a2, InterfaceC83974a<LaunchScreenTracking> interfaceC83974a3) {
        return new MerchActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static MerchActionHandlerImpl newInstance(EGWebViewLauncher eGWebViewLauncher, INavUtilsWrapper iNavUtilsWrapper, LaunchScreenTracking launchScreenTracking) {
        return new MerchActionHandlerImpl(eGWebViewLauncher, iNavUtilsWrapper, launchScreenTracking);
    }

    @Override // xt3.InterfaceC83974a
    public MerchActionHandlerImpl get() {
        return newInstance(this.webViewLauncherProvider.get(), this.navUtilsWrapperProvider.get(), this.trackingProvider.get());
    }
}
