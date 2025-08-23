package com.expedia.bookings.growth.providers;

import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsShareBannerProvider_Factory implements InterfaceC86007c<TripsShareBannerProvider> {
    private final InterfaceC83974a<ShareBannerViewModel> shareBannerViewModelProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public TripsShareBannerProvider_Factory(InterfaceC83974a<ShareBannerViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.shareBannerViewModelProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static TripsShareBannerProvider_Factory create(InterfaceC83974a<ShareBannerViewModel> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new TripsShareBannerProvider_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsShareBannerProvider newInstance(ShareBannerViewModel shareBannerViewModel, StringSource stringSource) {
        return new TripsShareBannerProvider(shareBannerViewModel, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripsShareBannerProvider get() {
        return newInstance(this.shareBannerViewModelProvider.get(), this.stringSourceProvider.get());
    }
}
