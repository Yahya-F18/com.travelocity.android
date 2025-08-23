package com.expedia.bookings.itin.confirmation.ancillaryError;

import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AncillaryErrorViewModelImpl_Factory implements InterfaceC86007c<AncillaryErrorViewModelImpl> {
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;

    public AncillaryErrorViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a) {
        this.repositoryProvider = interfaceC83974a;
    }

    public static AncillaryErrorViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a) {
        return new AncillaryErrorViewModelImpl_Factory(interfaceC83974a);
    }

    public static AncillaryErrorViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository) {
        return new AncillaryErrorViewModelImpl(itinConfirmationRepository);
    }

    @Override // xt3.InterfaceC83974a
    public AncillaryErrorViewModelImpl get() {
        return newInstance(this.repositoryProvider.get());
    }
}
