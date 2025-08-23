package com.expedia.destination.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripCostEstimatorHelperImpl_Factory implements InterfaceC86007c<TripCostEstimatorHelperImpl> {

    public static final class InstanceHolder {
        private static final TripCostEstimatorHelperImpl_Factory INSTANCE = new TripCostEstimatorHelperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripCostEstimatorHelperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripCostEstimatorHelperImpl newInstance() {
        return new TripCostEstimatorHelperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripCostEstimatorHelperImpl get() {
        return newInstance();
    }
}
