package com.expedia.bookings.dagger;

import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.profile.WarmStartNameQueryParams;
import com.expedia.profile.WarmStartNameRemoteDataSourceImpl;
import p699wb.LoyaltyAccountSummaryQuery;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_LoyaltyAccountSummaryRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<WarmStartNameQueryParams, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary>> {
    private final InterfaceC83974a<WarmStartNameRemoteDataSourceImpl> remoteDataSourceProvider;

    public RepoModule_LoyaltyAccountSummaryRepoFactory(InterfaceC83974a<WarmStartNameRemoteDataSourceImpl> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_LoyaltyAccountSummaryRepoFactory create(InterfaceC83974a<WarmStartNameRemoteDataSourceImpl> interfaceC83974a) {
        return new RepoModule_LoyaltyAccountSummaryRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<WarmStartNameQueryParams, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary> loyaltyAccountSummaryRepo(WarmStartNameRemoteDataSourceImpl warmStartNameRemoteDataSourceImpl) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.loyaltyAccountSummaryRepo(warmStartNameRemoteDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<WarmStartNameQueryParams, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary> get() {
        return loyaltyAccountSummaryRepo(this.remoteDataSourceProvider.get());
    }
}
