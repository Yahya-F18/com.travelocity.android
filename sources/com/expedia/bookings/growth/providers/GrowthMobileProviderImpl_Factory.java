package com.expedia.bookings.growth.providers;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.growth.utils.ShareLinkResolver;
import com.expedia.bookings.growth.utils.ShareRepo;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GrowthMobileProviderImpl_Factory implements InterfaceC86007c<GrowthMobileProviderImpl> {
    private final InterfaceC83974a<InterfaceC84103o0> coroutineScopeProvider;
    private final InterfaceC83974a<ShareLinkResolver> shareLinkHelperProvider;
    private final InterfaceC83974a<ShareRepo> shareRepoGrowthMobileProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public GrowthMobileProviderImpl_Factory(InterfaceC83974a<ShareRepo> interfaceC83974a, InterfaceC83974a<ShareLinkResolver> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4) {
        this.shareRepoGrowthMobileProvider = interfaceC83974a;
        this.shareLinkHelperProvider = interfaceC83974a2;
        this.coroutineScopeProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
    }

    public static GrowthMobileProviderImpl_Factory create(InterfaceC83974a<ShareRepo> interfaceC83974a, InterfaceC83974a<ShareLinkResolver> interfaceC83974a2, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4) {
        return new GrowthMobileProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static GrowthMobileProviderImpl newInstance(ShareRepo shareRepo, ShareLinkResolver shareLinkResolver, InterfaceC84103o0 interfaceC84103o0, StringSource stringSource) {
        return new GrowthMobileProviderImpl(shareRepo, shareLinkResolver, interfaceC84103o0, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public GrowthMobileProviderImpl get() {
        return newInstance(this.shareRepoGrowthMobileProvider.get(), this.shareLinkHelperProvider.get(), this.coroutineScopeProvider.get(), this.stringSourceProvider.get());
    }
}
