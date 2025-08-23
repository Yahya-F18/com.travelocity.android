package com.expedia.bookings.itin.confirmation.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationFolderIdFetchEvent_Factory implements InterfaceC86007c<ItinConfirmationFolderIdFetchEvent> {

    public static final class InstanceHolder {
        private static final ItinConfirmationFolderIdFetchEvent_Factory INSTANCE = new ItinConfirmationFolderIdFetchEvent_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinConfirmationFolderIdFetchEvent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinConfirmationFolderIdFetchEvent newInstance() {
        return new ItinConfirmationFolderIdFetchEvent();
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationFolderIdFetchEvent get() {
        return newInstance();
    }
}
