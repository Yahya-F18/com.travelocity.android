package com.expedia.flights.results.priceInsights.presentation.viewmodel;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PriceInsightsToggleViewModelImpl_Factory implements InterfaceC86007c<PriceInsightsToggleViewModelImpl> {

    public static final class InstanceHolder {
        private static final PriceInsightsToggleViewModelImpl_Factory INSTANCE = new PriceInsightsToggleViewModelImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PriceInsightsToggleViewModelImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PriceInsightsToggleViewModelImpl newInstance() {
        return new PriceInsightsToggleViewModelImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PriceInsightsToggleViewModelImpl get() {
        return newInstance();
    }
}
