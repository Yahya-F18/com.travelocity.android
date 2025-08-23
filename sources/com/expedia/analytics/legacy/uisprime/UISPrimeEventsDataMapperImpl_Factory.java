package com.expedia.analytics.legacy.uisprime;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UISPrimeEventsDataMapperImpl_Factory implements InterfaceC86007c<UISPrimeEventsDataMapperImpl> {

    public static final class InstanceHolder {
        private static final UISPrimeEventsDataMapperImpl_Factory INSTANCE = new UISPrimeEventsDataMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static UISPrimeEventsDataMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UISPrimeEventsDataMapperImpl newInstance() {
        return new UISPrimeEventsDataMapperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeEventsDataMapperImpl get() {
        return newInstance();
    }
}
