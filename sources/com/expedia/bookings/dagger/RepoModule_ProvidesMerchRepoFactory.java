package com.expedia.bookings.dagger;

import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.services.merch.CampaignRecommendationsQueryParams;
import com.expedia.bookings.services.merch.MerchRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesMerchRepoFactory implements InterfaceC86007c<RefreshableEGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>>> {
    private final InterfaceC83974a<MerchRemoteDataSource> remoteDataSourceProvider;

    public RepoModule_ProvidesMerchRepoFactory(InterfaceC83974a<MerchRemoteDataSource> interfaceC83974a) {
        this.remoteDataSourceProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesMerchRepoFactory create(InterfaceC83974a<MerchRemoteDataSource> interfaceC83974a) {
        return new RepoModule_ProvidesMerchRepoFactory(interfaceC83974a);
    }

    public static RefreshableEGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> providesMerchRepo(MerchRemoteDataSource merchRemoteDataSource) {
        return (RefreshableEGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesMerchRepo(merchRemoteDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public RefreshableEGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> get() {
        return providesMerchRepo(this.remoteDataSourceProvider.get());
    }
}
