package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class LinearLayoutManagerFactory_Factory implements InterfaceC86007c<LinearLayoutManagerFactory> {
    private final InterfaceC83974a<Context> contextProvider;

    public LinearLayoutManagerFactory_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static LinearLayoutManagerFactory_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new LinearLayoutManagerFactory_Factory(interfaceC83974a);
    }

    public static LinearLayoutManagerFactory newInstance(Context context) {
        return new LinearLayoutManagerFactory(context);
    }

    @Override // xt3.InterfaceC83974a
    public LinearLayoutManagerFactory get() {
        return newInstance(this.contextProvider.get());
    }
}
