package com.expedia.dealdiscovery.p112di;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import tz2.InterfaceC74575g;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DealDiscoveryModule_Companion_ProvideContextInputProviderFactory implements InterfaceC86007c<InterfaceC74575g> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public DealDiscoveryModule_Companion_ProvideContextInputProviderFactory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a) {
        this.contextInputProvider = interfaceC83974a;
    }

    public static DealDiscoveryModule_Companion_ProvideContextInputProviderFactory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a) {
        return new DealDiscoveryModule_Companion_ProvideContextInputProviderFactory(interfaceC83974a);
    }

    public static InterfaceC74575g provideContextInputProvider(BexApiContextInputProvider bexApiContextInputProvider) {
        return (InterfaceC74575g) C86010f.m270122e(DealDiscoveryModule.INSTANCE.provideContextInputProvider(bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC74575g get() {
        return provideContextInputProvider(this.contextInputProvider.get());
    }
}
