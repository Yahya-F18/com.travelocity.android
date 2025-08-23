package com.expedia.flights.results.flexSearch.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import xt3.InterfaceC83974a;

/* renamed from: com.expedia.flights.results.flexSearch.tracking.FlexSearchTrackingImpl_Factory, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C90398FlexSearchTrackingImpl_Factory {
    private final InterfaceC83974a<ExtensionProvider> extensionProvider;
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public C90398FlexSearchTrackingImpl_Factory(InterfaceC83974a<ParentViewProvider> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3) {
        this.parentViewProvider = interfaceC83974a;
        this.uisPrimeTrackingProvider = interfaceC83974a2;
        this.extensionProvider = interfaceC83974a3;
    }

    public static C90398FlexSearchTrackingImpl_Factory create(InterfaceC83974a<ParentViewProvider> interfaceC83974a, InterfaceC83974a<UISPrimeTracking> interfaceC83974a2, InterfaceC83974a<ExtensionProvider> interfaceC83974a3) {
        return new C90398FlexSearchTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlexSearchTrackingImpl newInstance(ParentViewProvider parentViewProvider, UISPrimeTracking uISPrimeTracking, UISPrimeData.PageIdentity pageIdentity, ExtensionProvider extensionProvider) {
        return new FlexSearchTrackingImpl(parentViewProvider, uISPrimeTracking, pageIdentity, extensionProvider);
    }

    public FlexSearchTrackingImpl get(UISPrimeData.PageIdentity pageIdentity) {
        return newInstance(this.parentViewProvider.get(), this.uisPrimeTrackingProvider.get(), pageIdentity, this.extensionProvider.get());
    }
}
