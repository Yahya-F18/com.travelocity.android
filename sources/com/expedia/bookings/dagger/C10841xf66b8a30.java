package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketViewModel;
import com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideFailedSplitTicketViewModelFactory */
/* loaded from: classes4.dex */
public final class C10841xf66b8a30 implements InterfaceC86007c<FailedSplitTicketViewModel> {
    private final InterfaceC83974a<FailedSplitTicketViewModelImpl> implProvider;
    private final ItinConfirmationScreenModule module;

    public C10841xf66b8a30(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<FailedSplitTicketViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10841xf66b8a30 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<FailedSplitTicketViewModelImpl> interfaceC83974a) {
        return new C10841xf66b8a30(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static FailedSplitTicketViewModel provideFailedSplitTicketViewModel(ItinConfirmationScreenModule itinConfirmationScreenModule, FailedSplitTicketViewModelImpl failedSplitTicketViewModelImpl) {
        return (FailedSplitTicketViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideFailedSplitTicketViewModel(failedSplitTicketViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FailedSplitTicketViewModel get() {
        return provideFailedSplitTicketViewModel(this.module, this.implProvider.get());
    }
}
