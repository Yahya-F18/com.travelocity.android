package com.expedia.bookings.growth.p077vm;

import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.androidcommon.growth.ShareLogHelper;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.growth.utils.ShareLinkResolver;
import com.expedia.bookings.growth.utils.ShareRepo;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NewGrowthViewModelImpl_Factory implements InterfaceC86007c<NewGrowthViewModelImpl> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<GrowthTracking> growthTrackingProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainCoroutineDispatcherProvider;
    private final InterfaceC83974a<ShareLinkResolver> shareLinkHelperProvider;
    private final InterfaceC83974a<ShareLogHelper> shareLogHelperProvider;
    private final InterfaceC83974a<ShareRepo> shareRepoProvider;
    private final InterfaceC83974a<IShareUtils> shareUtilProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public NewGrowthViewModelImpl_Factory(InterfaceC83974a<IShareUtils> interfaceC83974a, InterfaceC83974a<GrowthTracking> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ShareLinkResolver> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<ShareRepo> interfaceC83974a6, InterfaceC83974a<ShareLogHelper> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a9) {
        this.shareUtilProvider = interfaceC83974a;
        this.growthTrackingProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.shareLinkHelperProvider = interfaceC83974a4;
        this.mainCoroutineDispatcherProvider = interfaceC83974a5;
        this.shareRepoProvider = interfaceC83974a6;
        this.shareLogHelperProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
        this.endpointProvider = interfaceC83974a9;
    }

    public static NewGrowthViewModelImpl_Factory create(InterfaceC83974a<IShareUtils> interfaceC83974a, InterfaceC83974a<GrowthTracking> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ShareLinkResolver> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<ShareRepo> interfaceC83974a6, InterfaceC83974a<ShareLogHelper> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a9) {
        return new NewGrowthViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static NewGrowthViewModelImpl newInstance(IShareUtils iShareUtils, GrowthTracking growthTracking, StringSource stringSource, ShareLinkResolver shareLinkResolver, AbstractC84087k0 abstractC84087k0, ShareRepo shareRepo, ShareLogHelper shareLogHelper, TnLEvaluator tnLEvaluator, EndpointProviderInterface endpointProviderInterface) {
        return new NewGrowthViewModelImpl(iShareUtils, growthTracking, stringSource, shareLinkResolver, abstractC84087k0, shareRepo, shareLogHelper, tnLEvaluator, endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public NewGrowthViewModelImpl get() {
        return newInstance(this.shareUtilProvider.get(), this.growthTrackingProvider.get(), this.stringSourceProvider.get(), this.shareLinkHelperProvider.get(), this.mainCoroutineDispatcherProvider.get(), this.shareRepoProvider.get(), this.shareLogHelperProvider.get(), this.tnLEvaluatorProvider.get(), this.endpointProvider.get());
    }
}
