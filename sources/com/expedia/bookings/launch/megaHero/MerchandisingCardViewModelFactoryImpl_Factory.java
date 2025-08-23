package com.expedia.bookings.launch.megaHero;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.launch.LaunchScreenTracking;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MerchandisingCardViewModelFactoryImpl_Factory implements InterfaceC86007c<MerchandisingCardViewModelFactoryImpl> {
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<LaunchScreenTracking> trackingProvider;
    private final InterfaceC83974a<EGWebViewLauncher> webViewLauncherProvider;

    public MerchandisingCardViewModelFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<LaunchScreenTracking> interfaceC83974a2, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a3, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a4) {
        this.stringSourceProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
        this.webViewLauncherProvider = interfaceC83974a3;
        this.navUtilsWrapperProvider = interfaceC83974a4;
    }

    public static MerchandisingCardViewModelFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<LaunchScreenTracking> interfaceC83974a2, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a3, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a4) {
        return new MerchandisingCardViewModelFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static MerchandisingCardViewModelFactoryImpl newInstance(StringSource stringSource, LaunchScreenTracking launchScreenTracking, EGWebViewLauncher eGWebViewLauncher, NavUtilsWrapper navUtilsWrapper) {
        return new MerchandisingCardViewModelFactoryImpl(stringSource, launchScreenTracking, eGWebViewLauncher, navUtilsWrapper);
    }

    @Override // xt3.InterfaceC83974a
    public MerchandisingCardViewModelFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.trackingProvider.get(), this.webViewLauncherProvider.get(), this.navUtilsWrapperProvider.get());
    }
}
