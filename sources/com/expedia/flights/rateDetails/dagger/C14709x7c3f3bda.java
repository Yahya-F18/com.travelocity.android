package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.rateDetails.detailsView.ChangeFlightManager;
import com.expedia.flights.rateDetails.detailsView.ChangeFlightManagerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideChangeFlightPopUpViewModelFactory */
/* loaded from: classes5.dex */
public final class C14709x7c3f3bda implements InterfaceC86007c<ChangeFlightManager> {
    private final InterfaceC83974a<ChangeFlightManagerImpl> changeFlightPopUpViewModelImplProvider;
    private final FlightsRateDetailsCommonModule module;

    public C14709x7c3f3bda(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<ChangeFlightManagerImpl> interfaceC83974a) {
        this.module = flightsRateDetailsCommonModule;
        this.changeFlightPopUpViewModelImplProvider = interfaceC83974a;
    }

    public static C14709x7c3f3bda create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<ChangeFlightManagerImpl> interfaceC83974a) {
        return new C14709x7c3f3bda(flightsRateDetailsCommonModule, interfaceC83974a);
    }

    public static ChangeFlightManager provideChangeFlightPopUpViewModel(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, ChangeFlightManagerImpl changeFlightManagerImpl) {
        return (ChangeFlightManager) C86010f.m270122e(flightsRateDetailsCommonModule.provideChangeFlightPopUpViewModel(changeFlightManagerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ChangeFlightManager get() {
        return provideChangeFlightPopUpViewModel(this.module, this.changeFlightPopUpViewModelImplProvider.get());
    }
}
