package com.expedia.flights.results.priceInsights.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PriceInsightHSTrackingImpl_Factory implements InterfaceC86007c<PriceInsightHSTrackingImpl> {

    public static final class InstanceHolder {
        private static final PriceInsightHSTrackingImpl_Factory INSTANCE = new PriceInsightHSTrackingImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PriceInsightHSTrackingImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PriceInsightHSTrackingImpl newInstance() {
        return new PriceInsightHSTrackingImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PriceInsightHSTrackingImpl get() {
        return newInstance();
    }
}
