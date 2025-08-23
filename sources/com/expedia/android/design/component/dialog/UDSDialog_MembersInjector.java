package com.expedia.android.design.component.dialog;

import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class UDSDialog_MembersInjector implements InterfaceC53110b<UDSDialog> {
    private final InterfaceC83974a<UDSDialogHelper> dialogHelperProvider;

    public UDSDialog_MembersInjector(InterfaceC83974a<UDSDialogHelper> interfaceC83974a) {
        this.dialogHelperProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<UDSDialog> create(InterfaceC83974a<UDSDialogHelper> interfaceC83974a) {
        return new UDSDialog_MembersInjector(interfaceC83974a);
    }

    public static void injectDialogHelper(UDSDialog uDSDialog, UDSDialogHelper uDSDialogHelper) {
        uDSDialog.dialogHelper = uDSDialogHelper;
    }

    public void injectMembers(UDSDialog uDSDialog) {
        injectDialogHelper(uDSDialog, this.dialogHelperProvider.get());
    }
}
