package com.expedia.bookings.dagger;

import com.expedia.bookings.sdui.repo.SDUITripsViewProvider;
import com.expedia.bookings.sdui.repo.SDUITripsViewProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideSDUITripsViewProviderFactory implements InterfaceC86007c<SDUITripsViewProvider> {
    private final InterfaceC83974a<SDUITripsViewProviderImpl> implProvider;

    public AppModule_ProvideSDUITripsViewProviderFactory(InterfaceC83974a<SDUITripsViewProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideSDUITripsViewProviderFactory create(InterfaceC83974a<SDUITripsViewProviderImpl> interfaceC83974a) {
        return new AppModule_ProvideSDUITripsViewProviderFactory(interfaceC83974a);
    }

    public static SDUITripsViewProvider provideSDUITripsViewProvider(SDUITripsViewProviderImpl sDUITripsViewProviderImpl) {
        return (SDUITripsViewProvider) C86010f.m270122e(AppModule.INSTANCE.provideSDUITripsViewProvider(sDUITripsViewProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsViewProvider get() {
        return provideSDUITripsViewProvider(this.implProvider.get());
    }
}
