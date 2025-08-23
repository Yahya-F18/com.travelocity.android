package com.expedia.packages.psr.search.shared;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PSRSortAndFilterSharedStateHandlerImpl_Factory implements InterfaceC86007c<PSRSortAndFilterSharedStateHandlerImpl> {

    public static final class InstanceHolder {
        private static final PSRSortAndFilterSharedStateHandlerImpl_Factory INSTANCE = new PSRSortAndFilterSharedStateHandlerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PSRSortAndFilterSharedStateHandlerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PSRSortAndFilterSharedStateHandlerImpl newInstance() {
        return new PSRSortAndFilterSharedStateHandlerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PSRSortAndFilterSharedStateHandlerImpl get() {
        return newInstance();
    }
}
