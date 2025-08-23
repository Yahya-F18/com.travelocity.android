package com.expedia.bookings.data.sdui;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIJourneyCriteriaFactoryImpl_Factory implements InterfaceC86007c<SDUIJourneyCriteriaFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIJourneyCriteriaFactoryImpl_Factory INSTANCE = new SDUIJourneyCriteriaFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIJourneyCriteriaFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIJourneyCriteriaFactoryImpl newInstance() {
        return new SDUIJourneyCriteriaFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIJourneyCriteriaFactoryImpl get() {
        return newInstance();
    }
}
