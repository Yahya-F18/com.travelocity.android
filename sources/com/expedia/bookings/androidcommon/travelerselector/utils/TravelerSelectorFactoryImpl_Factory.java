package com.expedia.bookings.androidcommon.travelerselector.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TravelerSelectorFactoryImpl_Factory implements InterfaceC86007c<TravelerSelectorFactoryImpl> {

    public static final class InstanceHolder {
        private static final TravelerSelectorFactoryImpl_Factory INSTANCE = new TravelerSelectorFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TravelerSelectorFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TravelerSelectorFactoryImpl newInstance() {
        return new TravelerSelectorFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TravelerSelectorFactoryImpl get() {
        return newInstance();
    }
}
