package com.expedia.bookings.itin.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinRouterImpl_Factory implements InterfaceC86007c<ItinRouterImpl> {
    private final InterfaceC83974a<Context> contextProvider;

    public ItinRouterImpl_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static ItinRouterImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new ItinRouterImpl_Factory(interfaceC83974a);
    }

    public static ItinRouterImpl newInstance(Context context) {
        return new ItinRouterImpl(context);
    }

    @Override // xt3.InterfaceC83974a
    public ItinRouterImpl get() {
        return newInstance(this.contextProvider.get());
    }
}
