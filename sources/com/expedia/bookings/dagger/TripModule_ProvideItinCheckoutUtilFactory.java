package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.utils.ItinCheckoutUtilImpl;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripModule_ProvideItinCheckoutUtilFactory implements InterfaceC86007c<ItinCheckoutUtil> {
    private final InterfaceC83974a<ItinCheckoutUtilImpl> implProvider;
    private final TripModule module;

    public TripModule_ProvideItinCheckoutUtilFactory(TripModule tripModule, InterfaceC83974a<ItinCheckoutUtilImpl> interfaceC83974a) {
        this.module = tripModule;
        this.implProvider = interfaceC83974a;
    }

    public static TripModule_ProvideItinCheckoutUtilFactory create(TripModule tripModule, InterfaceC83974a<ItinCheckoutUtilImpl> interfaceC83974a) {
        return new TripModule_ProvideItinCheckoutUtilFactory(tripModule, interfaceC83974a);
    }

    public static ItinCheckoutUtil provideItinCheckoutUtil(TripModule tripModule, ItinCheckoutUtilImpl itinCheckoutUtilImpl) {
        return (ItinCheckoutUtil) C86010f.m270122e(tripModule.provideItinCheckoutUtil(itinCheckoutUtilImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinCheckoutUtil get() {
        return provideItinCheckoutUtil(this.module, this.implProvider.get());
    }
}
