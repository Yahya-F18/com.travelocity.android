package com.expedia.analytics.tracking.stepIndicator;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class StepIndicatorTrackingImpl_Factory implements InterfaceC86007c<StepIndicatorTrackingImpl> {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<UISPrimeData.PageIdentity> pageIdentityProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public StepIndicatorTrackingImpl_Factory(InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a4) {
        this.uisPrimeTrackingProvider = interfaceC83974a;
        this.parentViewProvider = interfaceC83974a2;
        this.extensionProvider = interfaceC83974a3;
        this.pageIdentityProvider = interfaceC83974a4;
    }

    public static StepIndicatorTrackingImpl_Factory create(InterfaceC83974a<UISPrimeTracking> interfaceC83974a, InterfaceC83974a<ParentViewProvider> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3, InterfaceC83974a<UISPrimeData.PageIdentity> interfaceC83974a4) {
        return new StepIndicatorTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static StepIndicatorTrackingImpl newInstance(UISPrimeTracking uISPrimeTracking, ParentViewProvider parentViewProvider, ExtensionProvider extensionProvider, UISPrimeData.PageIdentity pageIdentity) {
        return new StepIndicatorTrackingImpl(uISPrimeTracking, parentViewProvider, extensionProvider, pageIdentity);
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorTrackingImpl get() {
        return newInstance(this.uisPrimeTrackingProvider.get(), this.parentViewProvider.get(), this.extensionProvider.get(), this.pageIdentityProvider.get());
    }
}
