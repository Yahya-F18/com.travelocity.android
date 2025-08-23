package com.expedia.bookings.itin.triplist.tripfolderoverview.banner;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.deeplink.DeepLinkHandlerUtil;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ImageChevronBannerDependencySource_Factory implements InterfaceC86007c<ImageChevronBannerDependencySource> {
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> baseFeatureConfigurationInterfaceProvider;
    private final InterfaceC83974a<DeepLinkHandlerUtil> deepLinkHandlerProvider;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;
    private final InterfaceC83974a<IFetchResources> resourceFetcherProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public ImageChevronBannerDependencySource_Factory(InterfaceC83974a<NamedDrawableFinder> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a3, InterfaceC83974a<UriProvider> interfaceC83974a4, InterfaceC83974a<DeepLinkHandlerUtil> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6) {
        this.namedDrawableFinderProvider = interfaceC83974a;
        this.resourceFetcherProvider = interfaceC83974a2;
        this.baseFeatureConfigurationInterfaceProvider = interfaceC83974a3;
        this.uriProvider = interfaceC83974a4;
        this.deepLinkHandlerProvider = interfaceC83974a5;
        this.stringSourceProvider = interfaceC83974a6;
    }

    public static ImageChevronBannerDependencySource_Factory create(InterfaceC83974a<NamedDrawableFinder> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a3, InterfaceC83974a<UriProvider> interfaceC83974a4, InterfaceC83974a<DeepLinkHandlerUtil> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6) {
        return new ImageChevronBannerDependencySource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static ImageChevronBannerDependencySource newInstance(NamedDrawableFinder namedDrawableFinder, IFetchResources iFetchResources, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, UriProvider uriProvider, DeepLinkHandlerUtil deepLinkHandlerUtil, StringSource stringSource) {
        return new ImageChevronBannerDependencySource(namedDrawableFinder, iFetchResources, baseFeatureConfigurationInterface, uriProvider, deepLinkHandlerUtil, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ImageChevronBannerDependencySource get() {
        return newInstance(this.namedDrawableFinderProvider.get(), this.resourceFetcherProvider.get(), this.baseFeatureConfigurationInterfaceProvider.get(), this.uriProvider.get(), this.deepLinkHandlerProvider.get(), this.stringSourceProvider.get());
    }
}
