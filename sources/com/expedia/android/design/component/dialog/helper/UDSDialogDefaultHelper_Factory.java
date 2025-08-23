package com.expedia.android.design.component.dialog.helper;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UDSDialogDefaultHelper_Factory implements InterfaceC86007c<UDSDialogDefaultHelper> {

    public static final class InstanceHolder {
        private static final UDSDialogDefaultHelper_Factory INSTANCE = new UDSDialogDefaultHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static UDSDialogDefaultHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UDSDialogDefaultHelper newInstance() {
        return new UDSDialogDefaultHelper();
    }

    @Override // xt3.InterfaceC83974a
    public UDSDialogDefaultHelper get() {
        return newInstance();
    }
}
