package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.common.ItinConfirmationWalletButtonViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationWalletButtonViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationWalletButtonViewModelImpl$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10880x453b3b43 implements InterfaceC86007c<ItinConfirmationWalletButtonViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinConfirmationWalletButtonViewModelImpl> viewModelProvider;

    public C10880x453b3b43(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationWalletButtonViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10880x453b3b43 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationWalletButtonViewModelImpl> interfaceC83974a) {
        return new C10880x453b3b43(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItinConfirmationWalletButtonViewModel provideItinConfirmationWalletButtonViewModelImpl$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationWalletButtonViewModelImpl itinConfirmationWalletButtonViewModelImpl) {
        return (ItinConfirmationWalletButtonViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationWalletButtonViewModelImpl$trips_release(itinConfirmationWalletButtonViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationWalletButtonViewModel get() {
        return provideItinConfirmationWalletButtonViewModelImpl$trips_release(this.module, this.viewModelProvider.get());
    }
}
