package com.expedia.shopping.flights.dagger;

import com.expedia.shopping.flights.rateDetails.p142vm.FlightWebcheckoutFragmentViewModel;
import com.expedia.shopping.flights.rateDetails.p142vm.FlightWebcheckoutFragmentViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideFlightWebcheckoutFragmentViewModel$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17893xa086716e implements InterfaceC86007c<FlightWebcheckoutFragmentViewModel> {
    private final InterfaceC83974a<FlightWebcheckoutFragmentViewModelImpl> flightWebcheckoutFragmentViewModelImplProvider;

    public C17893xa086716e(InterfaceC83974a<FlightWebcheckoutFragmentViewModelImpl> interfaceC83974a) {
        this.flightWebcheckoutFragmentViewModelImplProvider = interfaceC83974a;
    }

    public static C17893xa086716e create(InterfaceC83974a<FlightWebcheckoutFragmentViewModelImpl> interfaceC83974a) {
        return new C17893xa086716e(interfaceC83974a);
    }

    /* renamed from: provideFlightWebcheckoutFragmentViewModel$project_travelocityRelease */
    public static FlightWebcheckoutFragmentViewModel m45290xb84f3ae6(FlightWebcheckoutFragmentViewModelImpl flightWebcheckoutFragmentViewModelImpl) {
        return (FlightWebcheckoutFragmentViewModel) C86010f.m270122e(FlightModule.INSTANCE.m45282xb84f3ae6(flightWebcheckoutFragmentViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FlightWebcheckoutFragmentViewModel get() {
        return m45290xb84f3ae6(this.flightWebcheckoutFragmentViewModelImplProvider.get());
    }
}
