package com.expedia.bookings.dagger;

import com.expedia.bookings.universallogin.UniversalLoginExperimentProvider;
import v03.InterfaceC77015u;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideULExperimentProviderFactory implements InterfaceC86007c<InterfaceC77015u> {
    private final InterfaceC83974a<UniversalLoginExperimentProvider> experimentProvider;
    private final UniversalLoginModule module;

    public UniversalLoginModule_ProvideULExperimentProviderFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<UniversalLoginExperimentProvider> interfaceC83974a) {
        this.module = universalLoginModule;
        this.experimentProvider = interfaceC83974a;
    }

    public static UniversalLoginModule_ProvideULExperimentProviderFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<UniversalLoginExperimentProvider> interfaceC83974a) {
        return new UniversalLoginModule_ProvideULExperimentProviderFactory(universalLoginModule, interfaceC83974a);
    }

    public static InterfaceC77015u provideULExperimentProvider(UniversalLoginModule universalLoginModule, UniversalLoginExperimentProvider universalLoginExperimentProvider) {
        return (InterfaceC77015u) C86010f.m270122e(universalLoginModule.provideULExperimentProvider(universalLoginExperimentProvider));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC77015u get() {
        return provideULExperimentProvider(this.module, this.experimentProvider.get());
    }
}
