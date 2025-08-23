package com.expedia.flights.rateDetails.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.flights.rateDetails.FlightsRateDetailsViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsModule_ProvideFlightsRateDetailsViewModelFactory */
/* loaded from: classes5.dex */
public final class C14733xdd112012 implements InterfaceC86007c<AbstractC4086d1> {
    private final InterfaceC83974a<FlightsRateDetailsViewModelImpl> implProvider;
    private final FlightsRateDetailsModule module;

    public C14733xdd112012(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsViewModelImpl> interfaceC83974a) {
        this.module = flightsRateDetailsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14733xdd112012 create(FlightsRateDetailsModule flightsRateDetailsModule, InterfaceC83974a<FlightsRateDetailsViewModelImpl> interfaceC83974a) {
        return new C14733xdd112012(flightsRateDetailsModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideFlightsRateDetailsViewModel(FlightsRateDetailsModule flightsRateDetailsModule, FlightsRateDetailsViewModelImpl flightsRateDetailsViewModelImpl) {
        return (AbstractC4086d1) C86010f.m270122e(flightsRateDetailsModule.provideFlightsRateDetailsViewModel(flightsRateDetailsViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideFlightsRateDetailsViewModel(this.module, this.implProvider.get());
    }
}
