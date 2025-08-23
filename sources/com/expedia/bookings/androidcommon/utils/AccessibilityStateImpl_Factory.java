package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AccessibilityStateImpl_Factory implements InterfaceC86007c<AccessibilityStateImpl> {
    private final InterfaceC83974a<Context> contextProvider;

    public AccessibilityStateImpl_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AccessibilityStateImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AccessibilityStateImpl_Factory(interfaceC83974a);
    }

    public static AccessibilityStateImpl newInstance(Context context) {
        return new AccessibilityStateImpl(context);
    }

    @Override // xt3.InterfaceC83974a
    public AccessibilityStateImpl get() {
        return newInstance(this.contextProvider.get());
    }
}
