package com.expedia.bookings.analyticsServiceUtils;

import android.content.Context;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AdvertisingIdClientHelper_Factory implements InterfaceC86007c<AdvertisingIdClientHelper> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;

    public AdvertisingIdClientHelper_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.dispatcherProvider = interfaceC83974a2;
    }

    public static AdvertisingIdClientHelper_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2) {
        return new AdvertisingIdClientHelper_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AdvertisingIdClientHelper newInstance(Context context, AbstractC84087k0 abstractC84087k0) {
        return new AdvertisingIdClientHelper(context, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public AdvertisingIdClientHelper get() {
        return newInstance(this.contextProvider.get(), this.dispatcherProvider.get());
    }
}
