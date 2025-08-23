package com.expedia.flights.results.flexSearch.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.flights.results.flexSearch.tracking.FlexSearchTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86008d;
import yr3.InterfaceC86011g;

/* loaded from: classes5.dex */
public final class FlexSearchTrackingImpl_Factory_Impl implements FlexSearchTrackingImpl.Factory {
    private final C90398FlexSearchTrackingImpl_Factory delegateFactory;

    public FlexSearchTrackingImpl_Factory_Impl(C90398FlexSearchTrackingImpl_Factory c90398FlexSearchTrackingImpl_Factory) {
        this.delegateFactory = c90398FlexSearchTrackingImpl_Factory;
    }

    public static InterfaceC86011g<FlexSearchTrackingImpl.Factory> createFactoryProvider(C90398FlexSearchTrackingImpl_Factory c90398FlexSearchTrackingImpl_Factory) {
        return C86008d.m270113a(new FlexSearchTrackingImpl_Factory_Impl(c90398FlexSearchTrackingImpl_Factory));
    }

    @Override // com.expedia.flights.results.flexSearch.tracking.FlexSearchTrackingImpl.Factory
    public FlexSearchTrackingImpl create(UISPrimeData.PageIdentity pageIdentity) {
        return this.delegateFactory.get(pageIdentity);
    }

    public static InterfaceC83974a<FlexSearchTrackingImpl.Factory> create(C90398FlexSearchTrackingImpl_Factory c90398FlexSearchTrackingImpl_Factory) {
        return C86008d.m270113a(new FlexSearchTrackingImpl_Factory_Impl(c90398FlexSearchTrackingImpl_Factory));
    }
}
