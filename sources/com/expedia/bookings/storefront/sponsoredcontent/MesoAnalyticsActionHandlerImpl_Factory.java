package com.expedia.bookings.storefront.sponsoredcontent;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import tz2.InterfaceC74584p;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class MesoAnalyticsActionHandlerImpl_Factory implements InterfaceC86007c<MesoAnalyticsActionHandlerImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<InterfaceC74584p> clientProvider;

    public MesoAnalyticsActionHandlerImpl_Factory(InterfaceC83974a<InterfaceC74584p> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2) {
        this.clientProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
    }

    public static MesoAnalyticsActionHandlerImpl_Factory create(InterfaceC83974a<InterfaceC74584p> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2) {
        return new MesoAnalyticsActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static MesoAnalyticsActionHandlerImpl newInstance(InterfaceC74584p interfaceC74584p, BuildConfigProvider buildConfigProvider) {
        return new MesoAnalyticsActionHandlerImpl(interfaceC74584p, buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public MesoAnalyticsActionHandlerImpl get() {
        return newInstance(this.clientProvider.get(), this.buildConfigProvider.get());
    }
}
