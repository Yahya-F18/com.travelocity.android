package com.expedia.bookings.dagger;

import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.services.merch.CampaignRecommendationsQueryParams;
import com.expedia.bookings.services.repo.EGResultRepo;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesMerchEGResultRepoFactory implements InterfaceC86007c<EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>>> {
    private final InterfaceC83974a<RefreshableEGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>>> implProvider;

    public RepoModule_ProvidesMerchEGResultRepoFactory(InterfaceC83974a<RefreshableEGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>>> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static RepoModule_ProvidesMerchEGResultRepoFactory create(InterfaceC83974a<RefreshableEGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>>> interfaceC83974a) {
        return new RepoModule_ProvidesMerchEGResultRepoFactory(interfaceC83974a);
    }

    public static EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> providesMerchEGResultRepo(RefreshableEGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> refreshableEGResultRepo) {
        return (EGResultRepo) C86010f.m270122e(RepoModule.INSTANCE.providesMerchEGResultRepo(refreshableEGResultRepo));
    }

    @Override // xt3.InterfaceC83974a
    public EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> get() {
        return providesMerchEGResultRepo(this.implProvider.get());
    }
}
