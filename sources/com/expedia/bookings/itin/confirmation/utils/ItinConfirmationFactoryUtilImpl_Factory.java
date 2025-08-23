package com.expedia.bookings.itin.confirmation.utils;

import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationFactoryUtilImpl_Factory implements InterfaceC86007c<ItinConfirmationFactoryUtilImpl> {
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;

    public ItinConfirmationFactoryUtilImpl_Factory(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a) {
        this.posInfoProvider = interfaceC83974a;
    }

    public static ItinConfirmationFactoryUtilImpl_Factory create(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a) {
        return new ItinConfirmationFactoryUtilImpl_Factory(interfaceC83974a);
    }

    public static ItinConfirmationFactoryUtilImpl newInstance(IPOSInfoProvider iPOSInfoProvider) {
        return new ItinConfirmationFactoryUtilImpl(iPOSInfoProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationFactoryUtilImpl get() {
        return newInstance(this.posInfoProvider.get());
    }
}
