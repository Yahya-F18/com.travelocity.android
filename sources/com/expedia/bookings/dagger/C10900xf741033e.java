package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.common.ItinConfirmationWalletButtonViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationWalletButtonViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideWalletButtonViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10900xf741033e implements InterfaceC86007c<ItinConfirmationWalletButtonViewModel> {
    private final InterfaceC83974a<ItinConfirmationWalletButtonViewModelImpl> implProvider;
    private final ItinConfirmationScreenModule module;

    public C10900xf741033e(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationWalletButtonViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10900xf741033e create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationWalletButtonViewModelImpl> interfaceC83974a) {
        return new C10900xf741033e(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItinConfirmationWalletButtonViewModel provideWalletButtonViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationWalletButtonViewModelImpl itinConfirmationWalletButtonViewModelImpl) {
        return (ItinConfirmationWalletButtonViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideWalletButtonViewModel$trips_release(itinConfirmationWalletButtonViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationWalletButtonViewModel get() {
        return provideWalletButtonViewModel$trips_release(this.module, this.implProvider.get());
    }
}
