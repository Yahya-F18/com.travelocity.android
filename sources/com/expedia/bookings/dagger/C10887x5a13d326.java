package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.p078lx.LxConfirmationCrossSellViewModel;
import com.expedia.bookings.itin.confirmation.p078lx.LxConfirmationCrossSellViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideLxConfirmationCrossSellViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10887x5a13d326 implements InterfaceC86007c<LxConfirmationCrossSellViewModel> {
    private final InterfaceC83974a<LxConfirmationCrossSellViewModelImpl> implProvider;
    private final ItinConfirmationScreenModule module;

    public C10887x5a13d326(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<LxConfirmationCrossSellViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10887x5a13d326 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<LxConfirmationCrossSellViewModelImpl> interfaceC83974a) {
        return new C10887x5a13d326(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static LxConfirmationCrossSellViewModel provideLxConfirmationCrossSellViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, LxConfirmationCrossSellViewModelImpl lxConfirmationCrossSellViewModelImpl) {
        return (LxConfirmationCrossSellViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideLxConfirmationCrossSellViewModel$trips_release(lxConfirmationCrossSellViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LxConfirmationCrossSellViewModel get() {
        return provideLxConfirmationCrossSellViewModel$trips_release(this.module, this.implProvider.get());
    }
}
