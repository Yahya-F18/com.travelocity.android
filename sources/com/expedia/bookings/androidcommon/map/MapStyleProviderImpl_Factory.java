package com.expedia.bookings.androidcommon.map;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MapStyleProviderImpl_Factory implements InterfaceC86007c<MapStyleProviderImpl> {
    private final InterfaceC83974a<Context> contextProvider;

    public MapStyleProviderImpl_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static MapStyleProviderImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new MapStyleProviderImpl_Factory(interfaceC83974a);
    }

    public static MapStyleProviderImpl newInstance(Context context) {
        return new MapStyleProviderImpl(context);
    }

    @Override // xt3.InterfaceC83974a
    public MapStyleProviderImpl get() {
        return newInstance(this.contextProvider.get());
    }
}
