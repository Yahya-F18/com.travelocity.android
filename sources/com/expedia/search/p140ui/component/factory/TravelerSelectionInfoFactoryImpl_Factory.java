package com.expedia.search.p140ui.component.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TravelerSelectionInfoFactoryImpl_Factory implements InterfaceC86007c<TravelerSelectionInfoFactoryImpl> {

    public static final class InstanceHolder {
        private static final TravelerSelectionInfoFactoryImpl_Factory INSTANCE = new TravelerSelectionInfoFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TravelerSelectionInfoFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TravelerSelectionInfoFactoryImpl newInstance() {
        return new TravelerSelectionInfoFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TravelerSelectionInfoFactoryImpl get() {
        return newInstance();
    }
}
