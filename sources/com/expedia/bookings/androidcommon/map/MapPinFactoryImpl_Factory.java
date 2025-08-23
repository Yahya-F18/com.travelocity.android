package com.expedia.bookings.androidcommon.map;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MapPinFactoryImpl_Factory implements InterfaceC86007c<MapPinFactoryImpl> {
    private final InterfaceC83974a<Context> contextProvider;

    public MapPinFactoryImpl_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static MapPinFactoryImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new MapPinFactoryImpl_Factory(interfaceC83974a);
    }

    public static MapPinFactoryImpl newInstance(Context context) {
        return new MapPinFactoryImpl(context);
    }

    @Override // xt3.InterfaceC83974a
    public MapPinFactoryImpl get() {
        return newInstance(this.contextProvider.get());
    }
}
