package com.expedia.communications.util;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DarkModeCheckerImpl_Factory implements InterfaceC86007c<DarkModeCheckerImpl> {
    private final InterfaceC83974a<Context> contextProvider;

    public DarkModeCheckerImpl_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static DarkModeCheckerImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new DarkModeCheckerImpl_Factory(interfaceC83974a);
    }

    public static DarkModeCheckerImpl newInstance(Context context) {
        return new DarkModeCheckerImpl(context);
    }

    @Override // xt3.InterfaceC83974a
    public DarkModeCheckerImpl get() {
        return newInstance(this.contextProvider.get());
    }
}
