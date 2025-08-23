package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class HardwareKeyboardStateImpl_Factory implements InterfaceC86007c<HardwareKeyboardStateImpl> {
    private final InterfaceC83974a<Context> contextProvider;

    public HardwareKeyboardStateImpl_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static HardwareKeyboardStateImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new HardwareKeyboardStateImpl_Factory(interfaceC83974a);
    }

    public static HardwareKeyboardStateImpl newInstance(Context context) {
        return new HardwareKeyboardStateImpl(context);
    }

    @Override // xt3.InterfaceC83974a
    public HardwareKeyboardStateImpl get() {
        return newInstance(this.contextProvider.get());
    }
}
