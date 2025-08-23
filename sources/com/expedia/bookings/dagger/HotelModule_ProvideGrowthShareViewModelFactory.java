package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.utils.IScreenshotUtil;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.growth.utils.ShareLogHelperImpl;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.GrowthShareInterface;
import com.expedia.util.AppShareableLink;
import com.expedia.util.SaveOnShareHelper;
import com.expedia.util.SocialShareSheetActionHelper;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideGrowthShareViewModelFactory implements InterfaceC86007c<GrowthShareViewModel> {
    private final InterfaceC83974a<AppShareableLink> appShareableLinkProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<GrowthShareInterface> growthSharingServiceProvider;
    private final HotelModule module;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<SaveOnShareHelper> saveOnShareHelperProvider;
    private final InterfaceC83974a<IScreenshotUtil> screenshotUtilProvider;
    private final InterfaceC83974a<ShareLogHelperImpl> shareLogHelperProvider;
    private final InterfaceC83974a<SocialShareSheetActionHelper> socialShareSheetActionHelperProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public HotelModule_ProvideGrowthShareViewModelFactory(HotelModule hotelModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a2, InterfaceC83974a<GrowthShareInterface> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<IScreenshotUtil> interfaceC83974a5, InterfaceC83974a<AppShareableLink> interfaceC83974a6, InterfaceC83974a<ShareLogHelperImpl> interfaceC83974a7, InterfaceC83974a<SaveOnShareHelper> interfaceC83974a8, InterfaceC83974a<SocialShareSheetActionHelper> interfaceC83974a9) {
        this.module = hotelModule;
        this.endpointProvider = interfaceC83974a;
        this.posInfoProvider = interfaceC83974a2;
        this.growthSharingServiceProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.screenshotUtilProvider = interfaceC83974a5;
        this.appShareableLinkProvider = interfaceC83974a6;
        this.shareLogHelperProvider = interfaceC83974a7;
        this.saveOnShareHelperProvider = interfaceC83974a8;
        this.socialShareSheetActionHelperProvider = interfaceC83974a9;
    }

    public static HotelModule_ProvideGrowthShareViewModelFactory create(HotelModule hotelModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a2, InterfaceC83974a<GrowthShareInterface> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<IScreenshotUtil> interfaceC83974a5, InterfaceC83974a<AppShareableLink> interfaceC83974a6, InterfaceC83974a<ShareLogHelperImpl> interfaceC83974a7, InterfaceC83974a<SaveOnShareHelper> interfaceC83974a8, InterfaceC83974a<SocialShareSheetActionHelper> interfaceC83974a9) {
        return new HotelModule_ProvideGrowthShareViewModelFactory(hotelModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static GrowthShareViewModel provideGrowthShareViewModel(HotelModule hotelModule, EndpointProviderInterface endpointProviderInterface, IPOSInfoProvider iPOSInfoProvider, GrowthShareInterface growthShareInterface, StringSource stringSource, IScreenshotUtil iScreenshotUtil, AppShareableLink appShareableLink, ShareLogHelperImpl shareLogHelperImpl, SaveOnShareHelper saveOnShareHelper, SocialShareSheetActionHelper socialShareSheetActionHelper) {
        return (GrowthShareViewModel) C86010f.m270122e(hotelModule.provideGrowthShareViewModel(endpointProviderInterface, iPOSInfoProvider, growthShareInterface, stringSource, iScreenshotUtil, appShareableLink, shareLogHelperImpl, saveOnShareHelper, socialShareSheetActionHelper));
    }

    @Override // xt3.InterfaceC83974a
    public GrowthShareViewModel get() {
        return provideGrowthShareViewModel(this.module, this.endpointProvider.get(), this.posInfoProvider.get(), this.growthSharingServiceProvider.get(), this.stringSourceProvider.get(), this.screenshotUtilProvider.get(), this.appShareableLinkProvider.get(), this.shareLogHelperProvider.get(), this.saveOnShareHelperProvider.get(), this.socialShareSheetActionHelperProvider.get());
    }
}
