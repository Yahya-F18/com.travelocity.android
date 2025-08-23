package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class NamedDrawableFinder_Factory implements InterfaceC86007c<NamedDrawableFinder> {
    private final InterfaceC83974a<Context> contextProvider;

    public NamedDrawableFinder_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static NamedDrawableFinder_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new NamedDrawableFinder_Factory(interfaceC83974a);
    }

    public static NamedDrawableFinder newInstance(Context context) {
        return new NamedDrawableFinder(context);
    }

    @Override // xt3.InterfaceC83974a
    public NamedDrawableFinder get() {
        return newInstance(this.contextProvider.get());
    }
}
