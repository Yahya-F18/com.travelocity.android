package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModelFactory;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModelFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationViewModelFactory$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10879x220808ee implements InterfaceC86007c<ItinConfirmationViewModelFactory> {
    private final InterfaceC83974a<ItinConfirmationViewModelFactoryImpl> factoryProvider;
    private final ItinConfirmationScreenModule module;

    public C10879x220808ee(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationViewModelFactoryImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.factoryProvider = interfaceC83974a;
    }

    public static C10879x220808ee create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationViewModelFactoryImpl> interfaceC83974a) {
        return new C10879x220808ee(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItinConfirmationViewModelFactory provideItinConfirmationViewModelFactory$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationViewModelFactoryImpl itinConfirmationViewModelFactoryImpl) {
        return (ItinConfirmationViewModelFactory) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationViewModelFactory$trips_release(itinConfirmationViewModelFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationViewModelFactory get() {
        return provideItinConfirmationViewModelFactory$trips_release(this.module, this.factoryProvider.get());
    }
}
