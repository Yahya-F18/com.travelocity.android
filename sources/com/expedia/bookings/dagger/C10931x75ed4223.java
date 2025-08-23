package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceViewModel;
import com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideItinActiveInsuranceViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10931x75ed4223 implements InterfaceC86007c<ItinActiveInsuranceViewModel> {
    private final InterfaceC83974a<ItinActiveInsuranceViewModelImpl> implProvider;
    private final ItinScreenModule module;

    public C10931x75ed4223(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinActiveInsuranceViewModelImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10931x75ed4223 create(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinActiveInsuranceViewModelImpl> interfaceC83974a) {
        return new C10931x75ed4223(itinScreenModule, interfaceC83974a);
    }

    public static ItinActiveInsuranceViewModel provideItinActiveInsuranceViewModel$project_travelocityRelease(ItinScreenModule itinScreenModule, ItinActiveInsuranceViewModelImpl itinActiveInsuranceViewModelImpl) {
        return (ItinActiveInsuranceViewModel) C86010f.m270122e(itinScreenModule.provideItinActiveInsuranceViewModel$project_travelocityRelease(itinActiveInsuranceViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ItinActiveInsuranceViewModel get() {
        return provideItinActiveInsuranceViewModel$project_travelocityRelease(this.module, this.implProvider.get());
    }
}
