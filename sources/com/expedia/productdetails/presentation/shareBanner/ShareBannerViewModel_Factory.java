package com.expedia.productdetails.presentation.shareBanner;

import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ShareBannerViewModel_Factory implements InterfaceC86007c<ShareBannerViewModel> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<ScreenshotDetector> screenshotDetectorProvider;
    private final InterfaceC83974a<ShareBannerProvider> shareBannerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ShareBannerViewModel_Factory(InterfaceC83974a<ScreenshotDetector> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<ShareBannerProvider> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        this.screenshotDetectorProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.shareBannerProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
    }

    public static ShareBannerViewModel_Factory create(InterfaceC83974a<ScreenshotDetector> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<ShareBannerProvider> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        return new ShareBannerViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ShareBannerViewModel newInstance(ScreenshotDetector screenshotDetector, TnLEvaluator tnLEvaluator, ShareBannerProvider shareBannerProvider, EndpointProviderInterface endpointProviderInterface) {
        return new ShareBannerViewModel(screenshotDetector, tnLEvaluator, shareBannerProvider, endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public ShareBannerViewModel get() {
        return newInstance(this.screenshotDetectorProvider.get(), this.tnLEvaluatorProvider.get(), this.shareBannerProvider.get(), this.endpointProvider.get());
    }
}
