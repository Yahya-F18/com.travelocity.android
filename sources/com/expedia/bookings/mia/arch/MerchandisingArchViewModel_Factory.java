package com.expedia.bookings.mia.arch;

import com.expedia.bookings.merchandising.MerchandisingCampaignServices;
import com.expedia.bookings.mia.MerchandisingDataItemFactory;
import com.expedia.bookings.utils.MerchandisingCampaignUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MerchandisingArchViewModel_Factory implements InterfaceC86007c<MerchandisingArchViewModel> {
    private final InterfaceC83974a<MerchandisingCampaignUtil> merchandisingCampaignUtilProvider;
    private final InterfaceC83974a<MerchandisingDataItemFactory> merchandisingDataItemFactoryProvider;
    private final InterfaceC83974a<MerchandisingCampaignServices> serviceProvider;

    public MerchandisingArchViewModel_Factory(InterfaceC83974a<MerchandisingCampaignServices> interfaceC83974a, InterfaceC83974a<MerchandisingDataItemFactory> interfaceC83974a2, InterfaceC83974a<MerchandisingCampaignUtil> interfaceC83974a3) {
        this.serviceProvider = interfaceC83974a;
        this.merchandisingDataItemFactoryProvider = interfaceC83974a2;
        this.merchandisingCampaignUtilProvider = interfaceC83974a3;
    }

    public static MerchandisingArchViewModel_Factory create(InterfaceC83974a<MerchandisingCampaignServices> interfaceC83974a, InterfaceC83974a<MerchandisingDataItemFactory> interfaceC83974a2, InterfaceC83974a<MerchandisingCampaignUtil> interfaceC83974a3) {
        return new MerchandisingArchViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static MerchandisingArchViewModel newInstance(MerchandisingCampaignServices merchandisingCampaignServices, MerchandisingDataItemFactory merchandisingDataItemFactory, MerchandisingCampaignUtil merchandisingCampaignUtil) {
        return new MerchandisingArchViewModel(merchandisingCampaignServices, merchandisingDataItemFactory, merchandisingCampaignUtil);
    }

    @Override // xt3.InterfaceC83974a
    public MerchandisingArchViewModel get() {
        return newInstance(this.serviceProvider.get(), this.merchandisingDataItemFactoryProvider.get(), this.merchandisingCampaignUtilProvider.get());
    }
}
