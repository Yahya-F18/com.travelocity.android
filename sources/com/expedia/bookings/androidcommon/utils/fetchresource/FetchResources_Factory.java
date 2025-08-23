package com.expedia.bookings.androidcommon.utils.fetchresource;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FetchResources_Factory implements InterfaceC86007c<FetchResources> {
    private final InterfaceC83974a<Context> contextProvider;

    public FetchResources_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static FetchResources_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new FetchResources_Factory(interfaceC83974a);
    }

    public static FetchResources newInstance(Context context) {
        return new FetchResources(context);
    }

    @Override // xt3.InterfaceC83974a
    public FetchResources get() {
        return newInstance(this.contextProvider.get());
    }
}
