package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderViewModel;
import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideCelebratoryHeaderViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10832xf0da9e9a implements InterfaceC86007c<CelebratoryHeaderViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<CelebratoryHeaderViewModelImpl> viewModelProvider;

    public C10832xf0da9e9a(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<CelebratoryHeaderViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10832xf0da9e9a create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<CelebratoryHeaderViewModelImpl> interfaceC83974a) {
        return new C10832xf0da9e9a(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static CelebratoryHeaderViewModel provideCelebratoryHeaderViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, CelebratoryHeaderViewModelImpl celebratoryHeaderViewModelImpl) {
        return (CelebratoryHeaderViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideCelebratoryHeaderViewModel$trips_release(celebratoryHeaderViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public CelebratoryHeaderViewModel get() {
        return provideCelebratoryHeaderViewModel$trips_release(this.module, this.viewModelProvider.get());
    }
}
