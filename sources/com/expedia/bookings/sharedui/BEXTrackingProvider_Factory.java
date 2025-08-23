package com.expedia.bookings.sharedui;

import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BEXTrackingProvider_Factory implements InterfaceC86007c<BEXTrackingProvider> {
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;

    public BEXTrackingProvider_Factory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        this.trackingProvider = interfaceC83974a;
    }

    public static BEXTrackingProvider_Factory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a) {
        return new BEXTrackingProvider_Factory(interfaceC83974a);
    }

    public static BEXTrackingProvider newInstance(InterfaceC74590v interfaceC74590v) {
        return new BEXTrackingProvider(interfaceC74590v);
    }

    @Override // xt3.InterfaceC83974a
    public BEXTrackingProvider get() {
        return newInstance(this.trackingProvider.get());
    }
}
