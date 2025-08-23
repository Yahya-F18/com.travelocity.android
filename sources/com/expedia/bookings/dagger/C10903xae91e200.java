package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.itin.confirmation.common.TripsAttachSavingsViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvidesTripsAttachSavingsViewModelFactory */
/* loaded from: classes4.dex */
public final class C10903xae91e200 implements InterfaceC86007c<AbstractC4086d1> {
    private final InterfaceC83974a<TripsAttachSavingsViewModel> implProvider;
    private final ItinConfirmationScreenModule module;

    public C10903xae91e200(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<TripsAttachSavingsViewModel> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10903xae91e200 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<TripsAttachSavingsViewModel> interfaceC83974a) {
        return new C10903xae91e200(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static AbstractC4086d1 providesTripsAttachSavingsViewModel(ItinConfirmationScreenModule itinConfirmationScreenModule, TripsAttachSavingsViewModel tripsAttachSavingsViewModel) {
        return (AbstractC4086d1) C86010f.m270122e(itinConfirmationScreenModule.providesTripsAttachSavingsViewModel(tripsAttachSavingsViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return providesTripsAttachSavingsViewModel(this.module, this.implProvider.get());
    }
}
