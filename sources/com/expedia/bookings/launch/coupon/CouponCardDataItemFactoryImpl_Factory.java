package com.expedia.bookings.launch.coupon;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.launch.widget.LaunchListLogic;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CouponCardDataItemFactoryImpl_Factory implements InterfaceC86007c<CouponCardDataItemFactoryImpl> {
    private final InterfaceC83974a<CouponCardOmnitureTracking> couponCardOmnitureTrackingProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<LaunchListLogic> launchListLogicProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<EGWebViewLauncher> webViewLauncherProvider;

    public CouponCardDataItemFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<CouponCardOmnitureTracking> interfaceC83974a3, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a4, InterfaceC83974a<LaunchListLogic> interfaceC83974a5) {
        this.stringSourceProvider = interfaceC83974a;
        this.endpointProvider = interfaceC83974a2;
        this.couponCardOmnitureTrackingProvider = interfaceC83974a3;
        this.webViewLauncherProvider = interfaceC83974a4;
        this.launchListLogicProvider = interfaceC83974a5;
    }

    public static CouponCardDataItemFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<CouponCardOmnitureTracking> interfaceC83974a3, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a4, InterfaceC83974a<LaunchListLogic> interfaceC83974a5) {
        return new CouponCardDataItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CouponCardDataItemFactoryImpl newInstance(StringSource stringSource, EndpointProviderInterface endpointProviderInterface, CouponCardOmnitureTracking couponCardOmnitureTracking, EGWebViewLauncher eGWebViewLauncher, LaunchListLogic launchListLogic) {
        return new CouponCardDataItemFactoryImpl(stringSource, endpointProviderInterface, couponCardOmnitureTracking, eGWebViewLauncher, launchListLogic);
    }

    @Override // xt3.InterfaceC83974a
    public CouponCardDataItemFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.endpointProvider.get(), this.couponCardOmnitureTrackingProvider.get(), this.webViewLauncherProvider.get(), this.launchListLogicProvider.get());
    }
}
