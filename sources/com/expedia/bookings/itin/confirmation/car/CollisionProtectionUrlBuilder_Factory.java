package com.expedia.bookings.itin.confirmation.car;

import com.expedia.bookings.androidcommon.utils.UriBuilder;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CollisionProtectionUrlBuilder_Factory implements InterfaceC86007c<CollisionProtectionUrlBuilder> {
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<UriBuilder> uriBuilderProvider;

    public CollisionProtectionUrlBuilder_Factory(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<UriBuilder> interfaceC83974a2) {
        this.posInfoProvider = interfaceC83974a;
        this.uriBuilderProvider = interfaceC83974a2;
    }

    public static CollisionProtectionUrlBuilder_Factory create(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<UriBuilder> interfaceC83974a2) {
        return new CollisionProtectionUrlBuilder_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CollisionProtectionUrlBuilder newInstance(IPOSInfoProvider iPOSInfoProvider, UriBuilder uriBuilder) {
        return new CollisionProtectionUrlBuilder(iPOSInfoProvider, uriBuilder);
    }

    @Override // xt3.InterfaceC83974a
    public CollisionProtectionUrlBuilder get() {
        return newInstance(this.posInfoProvider.get(), this.uriBuilderProvider.get());
    }
}
