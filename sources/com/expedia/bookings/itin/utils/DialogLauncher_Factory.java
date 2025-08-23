package com.expedia.bookings.itin.utils;

import androidx.fragment.app.FragmentManager;
import com.expedia.android.design.component.dialog.helper.UDSDialogHelper;
import java.lang.ref.WeakReference;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DialogLauncher_Factory implements InterfaceC86007c<DialogLauncher> {
    private final InterfaceC83974a<WeakReference<FragmentManager>> fragmentManagerProvider;
    private final InterfaceC83974a<UDSDialogHelper> udsDialogHelperProvider;

    public DialogLauncher_Factory(InterfaceC83974a<WeakReference<FragmentManager>> interfaceC83974a, InterfaceC83974a<UDSDialogHelper> interfaceC83974a2) {
        this.fragmentManagerProvider = interfaceC83974a;
        this.udsDialogHelperProvider = interfaceC83974a2;
    }

    public static DialogLauncher_Factory create(InterfaceC83974a<WeakReference<FragmentManager>> interfaceC83974a, InterfaceC83974a<UDSDialogHelper> interfaceC83974a2) {
        return new DialogLauncher_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DialogLauncher newInstance(WeakReference<FragmentManager> weakReference, UDSDialogHelper uDSDialogHelper) {
        return new DialogLauncher(weakReference, uDSDialogHelper);
    }

    @Override // xt3.InterfaceC83974a
    public DialogLauncher get() {
        return newInstance(this.fragmentManagerProvider.get(), this.udsDialogHelperProvider.get());
    }
}
