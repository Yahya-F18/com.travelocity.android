package com.expedia.bookings.dagger;

import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsDataSource;
import com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutPriceDetailsRepo;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesAbandonedCheckoutPriceDetailRepoFactory implements InterfaceC86007c<AbandonedCheckoutPriceDetailsRepo> {
    private final InterfaceC83974a<AbandonedCheckoutPriceDetailsDataSource> abandonedCheckoutPriceDetailsDataSourceProvider;

    public RepoModule_ProvidesAbandonedCheckoutPriceDetailRepoFactory(InterfaceC83974a<AbandonedCheckoutPriceDetailsDataSource> interfaceC83974a) {
        this.abandonedCheckoutPriceDetailsDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesAbandonedCheckoutPriceDetailRepoFactory create(InterfaceC83974a<AbandonedCheckoutPriceDetailsDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesAbandonedCheckoutPriceDetailRepoFactory(interfaceC83974a);
    }

    public static AbandonedCheckoutPriceDetailsRepo providesAbandonedCheckoutPriceDetailRepo(AbandonedCheckoutPriceDetailsDataSource abandonedCheckoutPriceDetailsDataSource) {
        return (AbandonedCheckoutPriceDetailsRepo) C86010f.m270122e(RepoModule.INSTANCE.providesAbandonedCheckoutPriceDetailRepo(abandonedCheckoutPriceDetailsDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public AbandonedCheckoutPriceDetailsRepo get() {
        return providesAbandonedCheckoutPriceDetailRepo(this.abandonedCheckoutPriceDetailsDataSourceProvider.get());
    }
}
