package com.expedia.bookings.dagger;

import v03.InterfaceC77010p;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginModule_ProvideULPageLocationProviderFactory implements InterfaceC86007c<InterfaceC77010p> {
    private final UniversalLoginModule module;

    public UniversalLoginModule_ProvideULPageLocationProviderFactory(UniversalLoginModule universalLoginModule) {
        this.module = universalLoginModule;
    }

    public static UniversalLoginModule_ProvideULPageLocationProviderFactory create(UniversalLoginModule universalLoginModule) {
        return new UniversalLoginModule_ProvideULPageLocationProviderFactory(universalLoginModule);
    }

    public static InterfaceC77010p provideULPageLocationProvider(UniversalLoginModule universalLoginModule) {
        return (InterfaceC77010p) C86010f.m270122e(universalLoginModule.provideULPageLocationProvider());
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC77010p get() {
        return provideULPageLocationProvider(this.module);
    }
}
