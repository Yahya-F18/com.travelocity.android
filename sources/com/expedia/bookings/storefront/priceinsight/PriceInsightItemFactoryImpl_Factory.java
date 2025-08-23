package com.expedia.bookings.storefront.priceinsight;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PriceInsightItemFactoryImpl_Factory implements InterfaceC86007c<PriceInsightItemFactoryImpl> {

    public static final class InstanceHolder {
        private static final PriceInsightItemFactoryImpl_Factory INSTANCE = new PriceInsightItemFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PriceInsightItemFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PriceInsightItemFactoryImpl newInstance() {
        return new PriceInsightItemFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PriceInsightItemFactoryImpl get() {
        return newInstance();
    }
}
