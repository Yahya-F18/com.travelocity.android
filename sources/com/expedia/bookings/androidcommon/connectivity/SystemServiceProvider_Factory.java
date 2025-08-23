package com.expedia.bookings.androidcommon.connectivity;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SystemServiceProvider_Factory implements InterfaceC86007c<SystemServiceProvider> {
    private final InterfaceC83974a<Context> contextProvider;

    public SystemServiceProvider_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SystemServiceProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SystemServiceProvider_Factory(interfaceC83974a);
    }

    public static SystemServiceProvider newInstance(Context context) {
        return new SystemServiceProvider(context);
    }

    @Override // xt3.InterfaceC83974a
    public SystemServiceProvider get() {
        return newInstance(this.contextProvider.get());
    }
}
