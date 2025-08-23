package com.expedia.bookings.androidcommon.util;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ScreenDimensionProvider_Factory implements InterfaceC86007c<ScreenDimensionProvider> {
    private final InterfaceC83974a<Context> contextProvider;

    public ScreenDimensionProvider_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static ScreenDimensionProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new ScreenDimensionProvider_Factory(interfaceC83974a);
    }

    public static ScreenDimensionProvider newInstance(Context context) {
        return new ScreenDimensionProvider(context);
    }

    @Override // xt3.InterfaceC83974a
    public ScreenDimensionProvider get() {
        return newInstance(this.contextProvider.get());
    }
}
