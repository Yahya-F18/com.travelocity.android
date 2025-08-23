package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.p078lx.LxItinConfirmationTimingInfoViewModelImpl;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideLxItinConfirmationTimingInfoViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10889xc482f8bc implements InterfaceC86007c<ItinConfirmationTimingInfoViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<LxItinConfirmationTimingInfoViewModelImpl> viewModelProvider;

    public C10889xc482f8bc(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<LxItinConfirmationTimingInfoViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10889xc482f8bc create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<LxItinConfirmationTimingInfoViewModelImpl> interfaceC83974a) {
        return new C10889xc482f8bc(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ItinConfirmationTimingInfoViewModel provideLxItinConfirmationTimingInfoViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, LxItinConfirmationTimingInfoViewModelImpl lxItinConfirmationTimingInfoViewModelImpl) {
        return (ItinConfirmationTimingInfoViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideLxItinConfirmationTimingInfoViewModel$trips_release(lxItinConfirmationTimingInfoViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationTimingInfoViewModel get() {
        return provideLxItinConfirmationTimingInfoViewModel$trips_release(this.module, this.viewModelProvider.get());
    }
}
