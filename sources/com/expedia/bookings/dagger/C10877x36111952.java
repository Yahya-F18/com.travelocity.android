package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationFactoryUtil;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationFactoryUtilImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationUtil$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10877x36111952 implements InterfaceC86007c<ItinConfirmationFactoryUtil> {
    private final InterfaceC83974a<ItinConfirmationFactoryUtilImpl> implProvider;
    private final ItinConfirmationScreenModule module;

    public C10877x36111952(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationFactoryUtilImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10877x36111952 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationFactoryUtilImpl> interfaceC83974a) {
        return new C10877x36111952(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItinConfirmationFactoryUtil provideItinConfirmationUtil$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationFactoryUtilImpl itinConfirmationFactoryUtilImpl) {
        return (ItinConfirmationFactoryUtil) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationUtil$trips_release(itinConfirmationFactoryUtilImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationFactoryUtil get() {
        return provideItinConfirmationUtil$trips_release(this.module, this.implProvider.get());
    }
}
