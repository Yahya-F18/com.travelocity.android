package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationRouterActivityViewModelImpl_Factory implements InterfaceC86007c<ItinConfirmationRouterActivityViewModelImpl> {
    private final InterfaceC83974a<ItinCheckoutUtil> itinCheckoutUtilProvider;

    public ItinConfirmationRouterActivityViewModelImpl_Factory(InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a) {
        this.itinCheckoutUtilProvider = interfaceC83974a;
    }

    public static ItinConfirmationRouterActivityViewModelImpl_Factory create(InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a) {
        return new ItinConfirmationRouterActivityViewModelImpl_Factory(interfaceC83974a);
    }

    public static ItinConfirmationRouterActivityViewModelImpl newInstance(ItinCheckoutUtil itinCheckoutUtil) {
        return new ItinConfirmationRouterActivityViewModelImpl(itinCheckoutUtil);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationRouterActivityViewModelImpl get() {
        return newInstance(this.itinCheckoutUtilProvider.get());
    }
}
