package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideViewModelFactoryFactory implements InterfaceC86007c<ViewModelFactory> {
    private final InterfaceC83974a<ViewModelFactoryImpl> implProvider;

    public AppModule_ProvideViewModelFactoryFactory(InterfaceC83974a<ViewModelFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideViewModelFactoryFactory create(InterfaceC83974a<ViewModelFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvideViewModelFactoryFactory(interfaceC83974a);
    }

    public static ViewModelFactory provideViewModelFactory(ViewModelFactoryImpl viewModelFactoryImpl) {
        return (ViewModelFactory) C86010f.m270122e(AppModule.INSTANCE.provideViewModelFactory(viewModelFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ViewModelFactory get() {
        return provideViewModelFactory(this.implProvider.get());
    }
}
