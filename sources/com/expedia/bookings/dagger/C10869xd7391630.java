package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRouterActivityViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRouterActivityViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationRouterActivityViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10869xd7391630 implements InterfaceC86007c<ItinConfirmationRouterActivityViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinConfirmationRouterActivityViewModelImpl> viewModelProvider;

    public C10869xd7391630(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRouterActivityViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10869xd7391630 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRouterActivityViewModelImpl> interfaceC83974a) {
        return new C10869xd7391630(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItinConfirmationRouterActivityViewModel provideItinConfirmationRouterActivityViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationRouterActivityViewModelImpl itinConfirmationRouterActivityViewModelImpl) {
        return (ItinConfirmationRouterActivityViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationRouterActivityViewModel$trips_release(itinConfirmationRouterActivityViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationRouterActivityViewModel get() {
        return provideItinConfirmationRouterActivityViewModel$trips_release(this.module, this.viewModelProvider.get());
    }
}
