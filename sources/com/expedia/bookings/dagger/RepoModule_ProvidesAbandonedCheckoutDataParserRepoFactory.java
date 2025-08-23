package com.expedia.bookings.dagger;

import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutDataSource;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepo;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesAbandonedCheckoutDataParserRepoFactory implements InterfaceC86007c<AbandonedCheckoutRepo> {
    private final InterfaceC83974a<AbandonedCheckoutDataSource> abandonedCheckoutDataSourceProvider;

    public RepoModule_ProvidesAbandonedCheckoutDataParserRepoFactory(InterfaceC83974a<AbandonedCheckoutDataSource> interfaceC83974a) {
        this.abandonedCheckoutDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesAbandonedCheckoutDataParserRepoFactory create(InterfaceC83974a<AbandonedCheckoutDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesAbandonedCheckoutDataParserRepoFactory(interfaceC83974a);
    }

    public static AbandonedCheckoutRepo providesAbandonedCheckoutDataParserRepo(AbandonedCheckoutDataSource abandonedCheckoutDataSource) {
        return (AbandonedCheckoutRepo) C86010f.m270122e(RepoModule.INSTANCE.providesAbandonedCheckoutDataParserRepo(abandonedCheckoutDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public AbandonedCheckoutRepo get() {
        return providesAbandonedCheckoutDataParserRepo(this.abandonedCheckoutDataSourceProvider.get());
    }
}
