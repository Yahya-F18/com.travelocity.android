package com.expedia.insurtech.presentation.composables.viewModel;

import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class InsurtechConfirmationViewModel_Factory implements InterfaceC86007c<InsurtechConfirmationViewModel> {
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;

    public InsurtechConfirmationViewModel_Factory(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a) {
        this.rumTrackerProvider = interfaceC83974a;
    }

    public static InsurtechConfirmationViewModel_Factory create(InterfaceC83974a<InterfaceC72640c0> interfaceC83974a) {
        return new InsurtechConfirmationViewModel_Factory(interfaceC83974a);
    }

    public static InsurtechConfirmationViewModel newInstance(InterfaceC72640c0 interfaceC72640c0) {
        return new InsurtechConfirmationViewModel(interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public InsurtechConfirmationViewModel get() {
        return newInstance(this.rumTrackerProvider.get());
    }
}
