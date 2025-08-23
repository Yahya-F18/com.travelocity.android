package com.expedia.bookings.dagger;

import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideTripsRepoFactory implements InterfaceC86007c<SDUITripsViewRepo> {
    private final InterfaceC83974a<SDUITripsViewRepoImpl> implProvider;

    public RepoModule_ProvideTripsRepoFactory(InterfaceC83974a<SDUITripsViewRepoImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideTripsRepoFactory create(InterfaceC83974a<SDUITripsViewRepoImpl> interfaceC83974a) {
        return new RepoModule_ProvideTripsRepoFactory(interfaceC83974a);
    }

    public static SDUITripsViewRepo provideTripsRepo(SDUITripsViewRepoImpl sDUITripsViewRepoImpl) {
        return (SDUITripsViewRepo) C86010f.m270122e(RepoModule.INSTANCE.provideTripsRepo(sDUITripsViewRepoImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsViewRepo get() {
        return provideTripsRepo(this.implProvider.get());
    }
}
