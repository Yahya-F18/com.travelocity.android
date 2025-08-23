package com.expedia.packages.udp.dagger;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideCustomerNotificationTrackingFactory implements InterfaceC86007c<CustomerNotificationTracking> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final PackagesUDPModule module;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public PackagesUDPModule_ProvideCustomerNotificationTrackingFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3) {
        this.module = packagesUDPModule;
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.parentViewProvider = interfaceC83974a2;
        this.extensionProvider = interfaceC83974a3;
    }

    public static PackagesUDPModule_ProvideCustomerNotificationTrackingFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3) {
        return new PackagesUDPModule_ProvideCustomerNotificationTrackingFactory(packagesUDPModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CustomerNotificationTracking provideCustomerNotificationTracking(PackagesUDPModule packagesUDPModule, UISPrimeTracking uISPrimeTracking, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider) {
        return (CustomerNotificationTracking) C86010f.m270122e(packagesUDPModule.provideCustomerNotificationTracking(uISPrimeTracking, parentViewProvider, extensionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public CustomerNotificationTracking get() {
        return provideCustomerNotificationTracking(this.module, this.uisPrimeTrackingProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get());
    }
}
