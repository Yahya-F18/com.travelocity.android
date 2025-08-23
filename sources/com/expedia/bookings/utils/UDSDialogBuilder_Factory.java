package com.expedia.bookings.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UDSDialogBuilder_Factory implements InterfaceC86007c<UDSDialogBuilder> {

    public static final class InstanceHolder {
        private static final UDSDialogBuilder_Factory INSTANCE = new UDSDialogBuilder_Factory();

        private InstanceHolder() {
        }
    }

    public static UDSDialogBuilder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UDSDialogBuilder newInstance() {
        return new UDSDialogBuilder();
    }

    @Override // xt3.InterfaceC83974a
    public UDSDialogBuilder get() {
        return newInstance();
    }
}
