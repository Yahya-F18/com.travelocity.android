package com.expedia.bookings.androidcommon.permissions.sharedUI;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PermissionRequesterHandlerImpl_Factory implements InterfaceC86007c<PermissionRequesterHandlerImpl> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public PermissionRequesterHandlerImpl_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static PermissionRequesterHandlerImpl_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new PermissionRequesterHandlerImpl_Factory(interfaceC83974a);
    }

    public static PermissionRequesterHandlerImpl newInstance(PersistenceProvider persistenceProvider) {
        return new PermissionRequesterHandlerImpl(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PermissionRequesterHandlerImpl get() {
        return newInstance(this.persistenceProvider.get());
    }
}
