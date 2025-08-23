package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightShareModule_ProvideNewGrowthViewModelBuilderFactory implements InterfaceC86007c<NewGrowthViewModel> {
    private final InterfaceC83974a<NewGrowthViewModelImpl> implProvider;
    private final FlightShareModule module;

    public FlightShareModule_ProvideNewGrowthViewModelBuilderFactory(FlightShareModule flightShareModule, InterfaceC83974a<NewGrowthViewModelImpl> interfaceC83974a) {
        this.module = flightShareModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightShareModule_ProvideNewGrowthViewModelBuilderFactory create(FlightShareModule flightShareModule, InterfaceC83974a<NewGrowthViewModelImpl> interfaceC83974a) {
        return new FlightShareModule_ProvideNewGrowthViewModelBuilderFactory(flightShareModule, interfaceC83974a);
    }

    public static NewGrowthViewModel provideNewGrowthViewModelBuilder(FlightShareModule flightShareModule, NewGrowthViewModelImpl newGrowthViewModelImpl) {
        return (NewGrowthViewModel) C86010f.m270122e(flightShareModule.provideNewGrowthViewModelBuilder(newGrowthViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public NewGrowthViewModel get() {
        return provideNewGrowthViewModelBuilder(this.module, this.implProvider.get());
    }
}
