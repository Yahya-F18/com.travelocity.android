package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGResourceFinder_Factory implements InterfaceC86007c<EGResourceFinder> {
    private final InterfaceC83974a<Context> contextProvider;

    public EGResourceFinder_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static EGResourceFinder_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new EGResourceFinder_Factory(interfaceC83974a);
    }

    public static EGResourceFinder newInstance(Context context) {
        return new EGResourceFinder(context);
    }

    @Override // xt3.InterfaceC83974a
    public EGResourceFinder get() {
        return newInstance(this.contextProvider.get());
    }
}
