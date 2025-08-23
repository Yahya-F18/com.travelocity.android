package com.expedia.bookings.dagger;

import com.expedia.profile.flightpreferences.TypeaheadViewModelImpl;
import i33.InterfaceC33619x0;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideTypeaheadViewModelImplFactory implements InterfaceC86007c<InterfaceC33619x0> {
    private final InterfaceC83974a<TypeaheadViewModelImpl> implProvider;

    public AppModule_ProvideTypeaheadViewModelImplFactory(InterfaceC83974a<TypeaheadViewModelImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideTypeaheadViewModelImplFactory create(InterfaceC83974a<TypeaheadViewModelImpl> interfaceC83974a) {
        return new AppModule_ProvideTypeaheadViewModelImplFactory(interfaceC83974a);
    }

    public static InterfaceC33619x0 provideTypeaheadViewModelImpl(TypeaheadViewModelImpl typeaheadViewModelImpl) {
        return (InterfaceC33619x0) C86010f.m270122e(AppModule.INSTANCE.provideTypeaheadViewModelImpl(typeaheadViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC33619x0 get() {
        return provideTypeaheadViewModelImpl(this.implProvider.get());
    }
}
