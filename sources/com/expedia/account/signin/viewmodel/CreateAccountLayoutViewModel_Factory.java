package com.expedia.account.signin.viewmodel;

import com.expedia.bookings.features.FeatureSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CreateAccountLayoutViewModel_Factory implements InterfaceC86007c<CreateAccountLayoutViewModel> {
    private final InterfaceC83974a<CreateAccountConsentViewModel> createAccountConsentViewModelProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;

    public CreateAccountLayoutViewModel_Factory(InterfaceC83974a<CreateAccountConsentViewModel> interfaceC83974a, InterfaceC83974a<FeatureSource> interfaceC83974a2) {
        this.createAccountConsentViewModelProvider = interfaceC83974a;
        this.featureSourceProvider = interfaceC83974a2;
    }

    public static CreateAccountLayoutViewModel_Factory create(InterfaceC83974a<CreateAccountConsentViewModel> interfaceC83974a, InterfaceC83974a<FeatureSource> interfaceC83974a2) {
        return new CreateAccountLayoutViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CreateAccountLayoutViewModel newInstance(CreateAccountConsentViewModel createAccountConsentViewModel, FeatureSource featureSource) {
        return new CreateAccountLayoutViewModel(createAccountConsentViewModel, featureSource);
    }

    @Override // xt3.InterfaceC83974a
    public CreateAccountLayoutViewModel get() {
        return newInstance(this.createAccountConsentViewModelProvider.get(), this.featureSourceProvider.get());
    }
}
