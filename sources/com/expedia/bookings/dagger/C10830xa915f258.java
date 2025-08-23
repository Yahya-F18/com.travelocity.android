package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.bundle.CarsCrossSellCardViewModelImpl;
import com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton.RightChevronButtonViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideCarsCrossSellCardViewModelImpl$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10830xa915f258 implements InterfaceC86007c<RightChevronButtonViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<CarsCrossSellCardViewModelImpl> viewModelProvider;

    public C10830xa915f258(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<CarsCrossSellCardViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10830xa915f258 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<CarsCrossSellCardViewModelImpl> interfaceC83974a) {
        return new C10830xa915f258(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static RightChevronButtonViewModel provideCarsCrossSellCardViewModelImpl$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, CarsCrossSellCardViewModelImpl carsCrossSellCardViewModelImpl) {
        return (RightChevronButtonViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideCarsCrossSellCardViewModelImpl$trips_release(carsCrossSellCardViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public RightChevronButtonViewModel get() {
        return provideCarsCrossSellCardViewModelImpl$trips_release(this.module, this.viewModelProvider.get());
    }
}
