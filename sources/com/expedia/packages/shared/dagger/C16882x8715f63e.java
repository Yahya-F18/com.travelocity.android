package com.expedia.packages.shared.dagger;

import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.shared.dagger.PackagesSharedLibModule_ProvideStepIndicatorResponseAdapterFactory */
/* loaded from: classes6.dex */
public final class C16882x8715f63e implements InterfaceC86007c<StepIndicatorResponseAdapter> {
    private final InterfaceC83974a<NamedDrawableFinder> drawableFinderProvider;
    private final PackagesSharedLibModule module;

    public C16882x8715f63e(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a) {
        this.module = packagesSharedLibModule;
        this.drawableFinderProvider = interfaceC83974a;
    }

    public static C16882x8715f63e create(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a) {
        return new C16882x8715f63e(packagesSharedLibModule, interfaceC83974a);
    }

    public static StepIndicatorResponseAdapter provideStepIndicatorResponseAdapter(PackagesSharedLibModule packagesSharedLibModule, NamedDrawableFinder namedDrawableFinder) {
        return (StepIndicatorResponseAdapter) C86010f.m270122e(packagesSharedLibModule.provideStepIndicatorResponseAdapter(namedDrawableFinder));
    }

    @Override // xt3.InterfaceC83974a
    public StepIndicatorResponseAdapter get() {
        return provideStepIndicatorResponseAdapter(this.module, this.drawableFinderProvider.get());
    }
}
