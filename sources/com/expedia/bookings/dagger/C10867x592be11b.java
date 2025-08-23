package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationRecyclerViewAdapterViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10867x592be11b implements InterfaceC86007c<ItinConfirmationRecyclerViewAdapterViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModelImpl> viewModelProvider;

    public C10867x592be11b(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10867x592be11b create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModelImpl> interfaceC83974a) {
        return new C10867x592be11b(itinConfirmationScreenModule, interfaceC83974a);
    }

    /* renamed from: provideItinConfirmationRecyclerViewAdapterViewModel$trips_release */
    public static ItinConfirmationRecyclerViewAdapterViewModel m40743xc318d631(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationRecyclerViewAdapterViewModelImpl itinConfirmationRecyclerViewAdapterViewModelImpl) {
        return (ItinConfirmationRecyclerViewAdapterViewModel) C86010f.m270122e(itinConfirmationScreenModule.m40732xc318d631(itinConfirmationRecyclerViewAdapterViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationRecyclerViewAdapterViewModel get() {
        return m40743xc318d631(this.module, this.viewModelProvider.get());
    }
}
