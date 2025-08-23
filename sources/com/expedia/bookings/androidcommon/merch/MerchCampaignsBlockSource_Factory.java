package com.expedia.bookings.androidcommon.merch;

import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.services.merch.CampaignRecommendationsQueryParams;
import com.expedia.bookings.services.repo.EGResultRepo;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MerchCampaignsBlockSource_Factory implements InterfaceC86007c<MerchCampaignsBlockSource> {
    private final InterfaceC83974a<MerchItemFactory> merchItemFactoryProvider;
    private final InterfaceC83974a<MerchStorefrontHelper> merchStorefrontHelperProvider;
    private final InterfaceC83974a<EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>>> repoProvider;

    public MerchCampaignsBlockSource_Factory(InterfaceC83974a<EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>>> interfaceC83974a, InterfaceC83974a<MerchItemFactory> interfaceC83974a2, InterfaceC83974a<MerchStorefrontHelper> interfaceC83974a3) {
        this.repoProvider = interfaceC83974a;
        this.merchItemFactoryProvider = interfaceC83974a2;
        this.merchStorefrontHelperProvider = interfaceC83974a3;
    }

    public static MerchCampaignsBlockSource_Factory create(InterfaceC83974a<EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>>> interfaceC83974a, InterfaceC83974a<MerchItemFactory> interfaceC83974a2, InterfaceC83974a<MerchStorefrontHelper> interfaceC83974a3) {
        return new MerchCampaignsBlockSource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static MerchCampaignsBlockSource newInstance(EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> eGResultRepo, MerchItemFactory merchItemFactory, MerchStorefrontHelper merchStorefrontHelper) {
        return new MerchCampaignsBlockSource(eGResultRepo, merchItemFactory, merchStorefrontHelper);
    }

    @Override // xt3.InterfaceC83974a
    public MerchCampaignsBlockSource get() {
        return newInstance(this.repoProvider.get(), this.merchItemFactoryProvider.get(), this.merchStorefrontHelperProvider.get());
    }
}
