package com.expedia.flights.shared.dagger;

import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.data.ShareScreenState;
import kotlin.jvm.functions.Function1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsLibSharedModule_ProvideShareFlightInfoVMFactory implements InterfaceC86007c<GrowthShareViewModel> {
    private final InterfaceC83974a<Function1<? super ShareScreenState, ? extends GrowthShareViewModel>> growthShareViewModelBuilderProvider;
    private final FlightsLibSharedModule module;

    public FlightsLibSharedModule_ProvideShareFlightInfoVMFactory(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<Function1<? super ShareScreenState, ? extends GrowthShareViewModel>> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.growthShareViewModelBuilderProvider = interfaceC83974a;
    }

    public static FlightsLibSharedModule_ProvideShareFlightInfoVMFactory create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<Function1<? super ShareScreenState, ? extends GrowthShareViewModel>> interfaceC83974a) {
        return new FlightsLibSharedModule_ProvideShareFlightInfoVMFactory(flightsLibSharedModule, interfaceC83974a);
    }

    public static GrowthShareViewModel provideShareFlightInfoVM(FlightsLibSharedModule flightsLibSharedModule, Function1<? super ShareScreenState, ? extends GrowthShareViewModel> function1) {
        return (GrowthShareViewModel) C86010f.m270122e(flightsLibSharedModule.provideShareFlightInfoVM(function1));
    }

    @Override // xt3.InterfaceC83974a
    public GrowthShareViewModel get() {
        return provideShareFlightInfoVM(this.module, this.growthShareViewModelBuilderProvider.get());
    }
}
