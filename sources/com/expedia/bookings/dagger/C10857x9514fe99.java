package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.insuranceoptionality.ItinOptionalityViewModel;
import com.expedia.bookings.itin.confirmation.insuranceoptionality.ItinOptionalityViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideInsuranceOptionalityViewModelFactory */
/* loaded from: classes4.dex */
public final class C10857x9514fe99 implements InterfaceC86007c<ItinOptionalityViewModel> {
    private final InterfaceC83974a<ItinOptionalityViewModelImpl> implProvider;
    private final ItinConfirmationScreenModule module;

    public C10857x9514fe99(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinOptionalityViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10857x9514fe99 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinOptionalityViewModelImpl> interfaceC83974a) {
        return new C10857x9514fe99(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItinOptionalityViewModel provideInsuranceOptionalityViewModel(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinOptionalityViewModelImpl itinOptionalityViewModelImpl) {
        return (ItinOptionalityViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideInsuranceOptionalityViewModel(itinOptionalityViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinOptionalityViewModel get() {
        return provideInsuranceOptionalityViewModel(this.module, this.implProvider.get());
    }
}
