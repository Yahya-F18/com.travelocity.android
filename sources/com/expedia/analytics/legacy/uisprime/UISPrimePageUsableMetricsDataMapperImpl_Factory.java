package com.expedia.analytics.legacy.uisprime;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UISPrimePageUsableMetricsDataMapperImpl_Factory implements InterfaceC86007c<UISPrimePageUsableMetricsDataMapperImpl> {

    public static final class InstanceHolder {
        private static final UISPrimePageUsableMetricsDataMapperImpl_Factory INSTANCE = new UISPrimePageUsableMetricsDataMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static UISPrimePageUsableMetricsDataMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UISPrimePageUsableMetricsDataMapperImpl newInstance() {
        return new UISPrimePageUsableMetricsDataMapperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimePageUsableMetricsDataMapperImpl get() {
        return newInstance();
    }
}
