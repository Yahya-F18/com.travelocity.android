package com.expedia.bookings.data.pos;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PointOfSaleProvider_Factory implements InterfaceC86007c<PointOfSaleProvider> {
    private final InterfaceC83974a<Context> contextProvider;

    public PointOfSaleProvider_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static PointOfSaleProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new PointOfSaleProvider_Factory(interfaceC83974a);
    }

    public static PointOfSaleProvider newInstance(Context context) {
        return new PointOfSaleProvider(context);
    }

    @Override // xt3.InterfaceC83974a
    public PointOfSaleProvider get() {
        return newInstance(this.contextProvider.get());
    }
}
