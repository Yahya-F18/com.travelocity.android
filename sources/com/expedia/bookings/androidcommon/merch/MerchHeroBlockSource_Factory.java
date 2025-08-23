package com.expedia.bookings.androidcommon.merch;

import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.services.merch.CampaignRecommendationsQueryParams;
import com.expedia.bookings.services.repo.EGResultRepo;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MerchHeroBlockSource_Factory implements InterfaceC86007c<MerchHeroBlockSource> {
    private final InterfaceC83974a<MerchItemFactory> merchItemFactoryProvider;
    private final InterfaceC83974a<EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>>> repoProvider;

    public MerchHeroBlockSource_Factory(InterfaceC83974a<EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>>> interfaceC83974a, InterfaceC83974a<MerchItemFactory> interfaceC83974a2) {
        this.repoProvider = interfaceC83974a;
        this.merchItemFactoryProvider = interfaceC83974a2;
    }

    public static MerchHeroBlockSource_Factory create(InterfaceC83974a<EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>>> interfaceC83974a, InterfaceC83974a<MerchItemFactory> interfaceC83974a2) {
        return new MerchHeroBlockSource_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static MerchHeroBlockSource newInstance(EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> eGResultRepo, MerchItemFactory merchItemFactory) {
        return new MerchHeroBlockSource(eGResultRepo, merchItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public MerchHeroBlockSource get() {
        return newInstance(this.repoProvider.get(), this.merchItemFactoryProvider.get());
    }
}
