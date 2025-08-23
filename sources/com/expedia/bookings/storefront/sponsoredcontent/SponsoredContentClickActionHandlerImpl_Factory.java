package com.expedia.bookings.storefront.sponsoredcontent;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SponsoredContentClickActionHandlerImpl_Factory implements InterfaceC86007c<SponsoredContentClickActionHandlerImpl> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<EGWebViewLauncher> webViewLauncherProvider;

    public SponsoredContentClickActionHandlerImpl_Factory(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3) {
        this.webViewLauncherProvider = interfaceC83974a;
        this.productFlavourFeatureConfigProvider = interfaceC83974a2;
        this.rumTrackerProvider = interfaceC83974a3;
    }

    public static SponsoredContentClickActionHandlerImpl_Factory create(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3) {
        return new SponsoredContentClickActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SponsoredContentClickActionHandlerImpl newInstance(EGWebViewLauncher eGWebViewLauncher, ProductFlavourFeatureConfig productFlavourFeatureConfig, InterfaceC72640c0 interfaceC72640c0) {
        return new SponsoredContentClickActionHandlerImpl(eGWebViewLauncher, productFlavourFeatureConfig, interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public SponsoredContentClickActionHandlerImpl get() {
        return newInstance(this.webViewLauncherProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.rumTrackerProvider.get());
    }
}
