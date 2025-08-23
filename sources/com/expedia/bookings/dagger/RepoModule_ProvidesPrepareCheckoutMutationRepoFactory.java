package com.expedia.bookings.dagger;

import com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutDataSource;
import com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepo;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesPrepareCheckoutMutationRepoFactory implements InterfaceC86007c<PrepareCheckoutRepo> {
    private final InterfaceC83974a<PrepareCheckoutDataSource> prepareCheckoutDataSourceProvider;

    public RepoModule_ProvidesPrepareCheckoutMutationRepoFactory(InterfaceC83974a<PrepareCheckoutDataSource> interfaceC83974a) {
        this.prepareCheckoutDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesPrepareCheckoutMutationRepoFactory create(InterfaceC83974a<PrepareCheckoutDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesPrepareCheckoutMutationRepoFactory(interfaceC83974a);
    }

    public static PrepareCheckoutRepo providesPrepareCheckoutMutationRepo(PrepareCheckoutDataSource prepareCheckoutDataSource) {
        return (PrepareCheckoutRepo) C86010f.m270122e(RepoModule.INSTANCE.providesPrepareCheckoutMutationRepo(prepareCheckoutDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PrepareCheckoutRepo get() {
        return providesPrepareCheckoutMutationRepo(this.prepareCheckoutDataSourceProvider.get());
    }
}
