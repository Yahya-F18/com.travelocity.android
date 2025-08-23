package com.expedia.packages.udp.performance;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPKeyComponents_Factory implements InterfaceC86007c<PackagesUDPKeyComponents> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PackagesUDPKeyComponents_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static PackagesUDPKeyComponents_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new PackagesUDPKeyComponents_Factory(interfaceC83974a);
    }

    public static PackagesUDPKeyComponents newInstance(TnLEvaluator tnLEvaluator) {
        return new PackagesUDPKeyComponents(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesUDPKeyComponents get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
