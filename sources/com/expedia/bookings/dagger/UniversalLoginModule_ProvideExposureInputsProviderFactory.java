package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.ExposureInputs;
import t03.InterfaceC71300b;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideExposureInputsProviderFactory implements InterfaceC86007c<InterfaceC71300b> {
    private final InterfaceC83974a<ExposureInputs> exposureInputsProvider;
    private final UniversalLoginModule module;

    public UniversalLoginModule_ProvideExposureInputsProviderFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<ExposureInputs> interfaceC83974a) {
        this.module = universalLoginModule;
        this.exposureInputsProvider = interfaceC83974a;
    }

    public static UniversalLoginModule_ProvideExposureInputsProviderFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<ExposureInputs> interfaceC83974a) {
        return new UniversalLoginModule_ProvideExposureInputsProviderFactory(universalLoginModule, interfaceC83974a);
    }

    public static InterfaceC71300b provideExposureInputsProvider(UniversalLoginModule universalLoginModule, ExposureInputs exposureInputs) {
        return (InterfaceC71300b) C86010f.m270122e(universalLoginModule.provideExposureInputsProvider(exposureInputs));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC71300b get() {
        return provideExposureInputsProvider(this.module, this.exposureInputsProvider.get());
    }
}
