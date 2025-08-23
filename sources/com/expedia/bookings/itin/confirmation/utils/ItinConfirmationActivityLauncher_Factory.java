package com.expedia.bookings.itin.confirmation.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationActivityLauncher_Factory implements InterfaceC86007c<ItinConfirmationActivityLauncher> {
    private final InterfaceC83974a<Context> contextProvider;

    public ItinConfirmationActivityLauncher_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static ItinConfirmationActivityLauncher_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new ItinConfirmationActivityLauncher_Factory(interfaceC83974a);
    }

    public static ItinConfirmationActivityLauncher newInstance(Context context) {
        return new ItinConfirmationActivityLauncher(context);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationActivityLauncher get() {
        return newInstance(this.contextProvider.get());
    }
}
