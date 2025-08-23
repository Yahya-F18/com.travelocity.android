package com.expedia.analytics.legacy.uisprime;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UISPrimeReferrerDataMapperImpl_Factory implements InterfaceC86007c<UISPrimeReferrerDataMapperImpl> {

    public static final class InstanceHolder {
        private static final UISPrimeReferrerDataMapperImpl_Factory INSTANCE = new UISPrimeReferrerDataMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static UISPrimeReferrerDataMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UISPrimeReferrerDataMapperImpl newInstance() {
        return new UISPrimeReferrerDataMapperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeReferrerDataMapperImpl get() {
        return newInstance();
    }
}
