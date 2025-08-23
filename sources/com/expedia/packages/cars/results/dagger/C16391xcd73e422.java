package com.expedia.packages.cars.results.dagger;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.shared.CarSearchResultsSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.cars.results.dagger.PackagesCarResultsModule_ProvideCarSearchResultsSharedViewModelFactory */
/* loaded from: classes6.dex */
public final class C16391xcd73e422 implements InterfaceC86007c<CarSearchResultsSharedViewModel> {
    private final PackagesCarResultsModule module;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public C16391xcd73e422(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.module = packagesCarResultsModule;
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static C16391xcd73e422 create(PackagesCarResultsModule packagesCarResultsModule, InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new C16391xcd73e422(packagesCarResultsModule, interfaceC83974a);
    }

    public static CarSearchResultsSharedViewModel provideCarSearchResultsSharedViewModel(PackagesCarResultsModule packagesCarResultsModule, TnLEvaluator tnLEvaluator) {
        return (CarSearchResultsSharedViewModel) C86010f.m270122e(packagesCarResultsModule.provideCarSearchResultsSharedViewModel(tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public CarSearchResultsSharedViewModel get() {
        return provideCarSearchResultsSharedViewModel(this.module, this.tnLEvaluatorProvider.get());
    }
}
