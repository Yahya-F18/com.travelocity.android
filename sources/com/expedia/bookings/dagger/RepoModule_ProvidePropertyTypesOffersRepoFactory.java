package com.expedia.bookings.dagger;

import com.expedia.bookings.nextclick.PropertyTypesOffersRepo;
import com.expedia.bookings.nextclick.PropertyTypesOffersRepoImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidePropertyTypesOffersRepoFactory implements InterfaceC86007c<PropertyTypesOffersRepo> {
    private final InterfaceC83974a<PropertyTypesOffersRepoImpl> implProvider;

    public RepoModule_ProvidePropertyTypesOffersRepoFactory(InterfaceC83974a<PropertyTypesOffersRepoImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidePropertyTypesOffersRepoFactory create(InterfaceC83974a<PropertyTypesOffersRepoImpl> interfaceC83974a) {
        return new RepoModule_ProvidePropertyTypesOffersRepoFactory(interfaceC83974a);
    }

    public static PropertyTypesOffersRepo providePropertyTypesOffersRepo(PropertyTypesOffersRepoImpl propertyTypesOffersRepoImpl) {
        return (PropertyTypesOffersRepo) C86010f.m270122e(RepoModule.INSTANCE.providePropertyTypesOffersRepo(propertyTypesOffersRepoImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PropertyTypesOffersRepo get() {
        return providePropertyTypesOffersRepo(this.implProvider.get());
    }
}
