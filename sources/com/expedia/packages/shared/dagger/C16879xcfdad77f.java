package com.expedia.packages.shared.dagger;

import com.expedia.bookings.services.stepIndicator.StepIndicatorNetworkDataSource;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.shared.dagger.PackagesSharedLibModule_ProvideFlightsStepIndicatorRepositoryFactory */
/* loaded from: classes6.dex */
public final class C16879xcfdad77f implements InterfaceC86007c<StepIndicatorRepository> {
    private final PackagesSharedLibModule module;
    private final InterfaceC83974a<StepIndicatorNetworkDataSource> networkDataSourceProvider;

    public C16879xcfdad77f(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<StepIndicatorNetworkDataSource> interfaceC83974a) {
        this.module = packagesSharedLibModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C16879xcfdad77f create(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<StepIndicatorNetworkDataSource> interfaceC83974a) {
        return new C16879xcfdad77f(packagesSharedLibModule, interfaceC83974a);
    }

    public static StepIndicatorRepository provideFlightsStepIndicatorRepository(PackagesSharedLibModule packagesSharedLibModule, StepIndicatorNetworkDataSource stepIndicatorNetworkDataSource) {
        return (StepIndicatorRepository) C86010f.m270122e(packagesSharedLibModule.provideFlightsStepIndicatorRepository(stepIndicatorNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorRepository get() {
        return provideFlightsStepIndicatorRepository(this.module, this.networkDataSourceProvider.get());
    }
}
