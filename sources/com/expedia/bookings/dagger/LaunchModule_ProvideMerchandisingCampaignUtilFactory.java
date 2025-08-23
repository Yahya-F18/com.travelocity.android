package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.MerchandisingCampaignUtil;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchModule_ProvideMerchandisingCampaignUtilFactory implements InterfaceC86007c<MerchandisingCampaignUtil> {
    private final LaunchModule module;

    public LaunchModule_ProvideMerchandisingCampaignUtilFactory(LaunchModule launchModule) {
        this.module = launchModule;
    }

    public static LaunchModule_ProvideMerchandisingCampaignUtilFactory create(LaunchModule launchModule) {
        return new LaunchModule_ProvideMerchandisingCampaignUtilFactory(launchModule);
    }

    public static MerchandisingCampaignUtil provideMerchandisingCampaignUtil(LaunchModule launchModule) {
        return (MerchandisingCampaignUtil) C86010f.m270122e(launchModule.provideMerchandisingCampaignUtil());
    }

    @Override // xt3.InterfaceC83974a
    public MerchandisingCampaignUtil get() {
        return provideMerchandisingCampaignUtil(this.module);
    }
}
