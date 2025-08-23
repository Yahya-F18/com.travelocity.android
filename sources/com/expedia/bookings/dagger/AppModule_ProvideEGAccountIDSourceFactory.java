package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.EGAccountIDProvider;
import com.expedia.bookings.utils.EGAccountIDSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideEGAccountIDSourceFactory implements InterfaceC86007c<EGAccountIDSource> {
    private final InterfaceC83974a<EGAccountIDProvider> implProvider;

    public AppModule_ProvideEGAccountIDSourceFactory(InterfaceC83974a<EGAccountIDProvider> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideEGAccountIDSourceFactory create(InterfaceC83974a<EGAccountIDProvider> interfaceC83974a) {
        return new AppModule_ProvideEGAccountIDSourceFactory(interfaceC83974a);
    }

    public static EGAccountIDSource provideEGAccountIDSource(EGAccountIDProvider eGAccountIDProvider) {
        return (EGAccountIDSource) C86010f.m270122e(AppModule.INSTANCE.provideEGAccountIDSource(eGAccountIDProvider));
    }

    @Override // xt3.InterfaceC83974a
    public EGAccountIDSource get() {
        return provideEGAccountIDSource(this.implProvider.get());
    }
}
