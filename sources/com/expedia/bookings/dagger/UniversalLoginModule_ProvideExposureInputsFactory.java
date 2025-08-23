package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.AppExposureInputs;
import com.expedia.bookings.utils.ExposureInputs;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideExposureInputsFactory implements InterfaceC86007c<ExposureInputs> {
    private final InterfaceC83974a<AppExposureInputs> appExposureInputsProvider;
    private final UniversalLoginModule module;

    public UniversalLoginModule_ProvideExposureInputsFactory(UniversalLoginModule universalLoginModule, InterfaceC83974a<AppExposureInputs> interfaceC83974a) {
        this.module = universalLoginModule;
        this.appExposureInputsProvider = interfaceC83974a;
    }

    public static UniversalLoginModule_ProvideExposureInputsFactory create(UniversalLoginModule universalLoginModule, InterfaceC83974a<AppExposureInputs> interfaceC83974a) {
        return new UniversalLoginModule_ProvideExposureInputsFactory(universalLoginModule, interfaceC83974a);
    }

    public static ExposureInputs provideExposureInputs(UniversalLoginModule universalLoginModule, AppExposureInputs appExposureInputs) {
        return (ExposureInputs) C86010f.m270122e(universalLoginModule.provideExposureInputs(appExposureInputs));
    }

    @Override // xt3.InterfaceC83974a
    public ExposureInputs get() {
        return provideExposureInputs(this.module, this.appExposureInputsProvider.get());
    }
}
