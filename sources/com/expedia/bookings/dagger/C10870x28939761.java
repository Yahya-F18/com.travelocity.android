package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonViewModel;
import com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationShareButtonViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10870x28939761 implements InterfaceC86007c<ItinConfirmationShareButtonViewModel> {
    private final InterfaceC83974a<ItinConfirmationShareButtonViewModelImpl> implProvider;
    private final ItinConfirmationScreenModule module;

    public C10870x28939761(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationShareButtonViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10870x28939761 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationShareButtonViewModelImpl> interfaceC83974a) {
        return new C10870x28939761(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItinConfirmationShareButtonViewModel provideItinConfirmationShareButtonViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationShareButtonViewModelImpl itinConfirmationShareButtonViewModelImpl) {
        return (ItinConfirmationShareButtonViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationShareButtonViewModel$trips_release(itinConfirmationShareButtonViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationShareButtonViewModel get() {
        return provideItinConfirmationShareButtonViewModel$trips_release(this.module, this.implProvider.get());
    }
}
