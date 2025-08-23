package com.expedia.search.p140ui.searchhub;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class GlobalNavWithFocusedSearchEntryBlockFactoryImpl_Factory implements InterfaceC86007c<GlobalNavWithFocusedSearchEntryBlockFactoryImpl> {

    public static final class InstanceHolder {
        private static final GlobalNavWithFocusedSearchEntryBlockFactoryImpl_Factory INSTANCE = new GlobalNavWithFocusedSearchEntryBlockFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static GlobalNavWithFocusedSearchEntryBlockFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GlobalNavWithFocusedSearchEntryBlockFactoryImpl newInstance() {
        return new GlobalNavWithFocusedSearchEntryBlockFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public GlobalNavWithFocusedSearchEntryBlockFactoryImpl get() {
        return newInstance();
    }
}
