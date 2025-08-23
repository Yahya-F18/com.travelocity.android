package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.ancillaryError.AncillaryErrorViewModelImpl;
import com.expedia.bookings.itin.confirmation.ancillaryError.ItinAncillaryErrorViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationScreenModule_ProvideAncillaryViewModelFactory implements InterfaceC86007c<ItinAncillaryErrorViewModel> {
    private final InterfaceC83974a<AncillaryErrorViewModelImpl> implProvider;
    private final ItinConfirmationScreenModule module;

    public ItinConfirmationScreenModule_ProvideAncillaryViewModelFactory(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<AncillaryErrorViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static ItinConfirmationScreenModule_ProvideAncillaryViewModelFactory create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<AncillaryErrorViewModelImpl> interfaceC83974a) {
        return new ItinConfirmationScreenModule_ProvideAncillaryViewModelFactory(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItinAncillaryErrorViewModel provideAncillaryViewModel(ItinConfirmationScreenModule itinConfirmationScreenModule, AncillaryErrorViewModelImpl ancillaryErrorViewModelImpl) {
        return (ItinAncillaryErrorViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideAncillaryViewModel(ancillaryErrorViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinAncillaryErrorViewModel get() {
        return provideAncillaryViewModel(this.module, this.implProvider.get());
    }
}
