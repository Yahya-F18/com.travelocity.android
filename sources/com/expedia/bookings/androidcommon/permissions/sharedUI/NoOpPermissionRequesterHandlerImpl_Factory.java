package com.expedia.bookings.androidcommon.permissions.sharedUI;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class NoOpPermissionRequesterHandlerImpl_Factory implements InterfaceC86007c<NoOpPermissionRequesterHandlerImpl> {

    public static final class InstanceHolder {
        private static final NoOpPermissionRequesterHandlerImpl_Factory INSTANCE = new NoOpPermissionRequesterHandlerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static NoOpPermissionRequesterHandlerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoOpPermissionRequesterHandlerImpl newInstance() {
        return new NoOpPermissionRequesterHandlerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public NoOpPermissionRequesterHandlerImpl get() {
        return newInstance();
    }
}
