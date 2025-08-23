package com.expedia.packages.hotels.results;

import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking;
import com.expedia.analytics.tracking.stepIndicator.StepIndicatorTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesHotelFragmentModule_ProvideStepIndicatorTrackingFactory implements InterfaceC86007c<StepIndicatorTracking> {
    private final InterfaceC83974a<StepIndicatorTrackingImpl> implProvider;
    private final PackagesHotelFragmentModule module;

    public PackagesHotelFragmentModule_ProvideStepIndicatorTrackingFactory(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<StepIndicatorTrackingImpl> interfaceC83974a) {
        this.module = packagesHotelFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesHotelFragmentModule_ProvideStepIndicatorTrackingFactory create(PackagesHotelFragmentModule packagesHotelFragmentModule, InterfaceC83974a<StepIndicatorTrackingImpl> interfaceC83974a) {
        return new PackagesHotelFragmentModule_ProvideStepIndicatorTrackingFactory(packagesHotelFragmentModule, interfaceC83974a);
    }

    public static StepIndicatorTracking provideStepIndicatorTracking(PackagesHotelFragmentModule packagesHotelFragmentModule, StepIndicatorTrackingImpl stepIndicatorTrackingImpl) {
        return (StepIndicatorTracking) C86010f.m270122e(packagesHotelFragmentModule.provideStepIndicatorTracking(stepIndicatorTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorTracking get() {
        return provideStepIndicatorTracking(this.module, this.implProvider.get());
    }
}
