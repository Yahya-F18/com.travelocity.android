package com.expedia.flights.shared.tracking;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class MergeTracesImpl_Factory implements InterfaceC86007c<MergeTracesImpl> {
    private final InterfaceC83974a<ExtensionUtil> extensionUtilProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public MergeTracesImpl_Factory(InterfaceC83974a<ExtensionUtil> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3) {
        this.extensionUtilProvider = interfaceC83974a;
        this.uisPrimeTrackingProvider = interfaceC83974a2;
        this.parentViewProvider = interfaceC83974a3;
    }

    public static MergeTracesImpl_Factory create(InterfaceC83974a<ExtensionUtil> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<ParentViewProvider> interfaceC83974a3) {
        return new MergeTracesImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static MergeTracesImpl newInstance(ExtensionUtil extensionUtil, UISPrimeTracking uISPrimeTracking, ParentViewProvider parentViewProvider) {
        return new MergeTracesImpl(extensionUtil, uISPrimeTracking, parentViewProvider);
    }

    @Override // xt3.InterfaceC83974a
    public MergeTracesImpl get() {
        return newInstance(this.extensionUtilProvider.get(), this.uisPrimeTrackingProvider.get(), this.parentViewProvider.get());
    }
}
