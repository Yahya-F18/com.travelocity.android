package com.expedia.trips.template.block.catalog;

import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.provider.TripInviteProvider;
import com.expedia.trips.template.block.catalog.TripShareBannerBlock;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripShareBannerBlock_TripShareBannerBlockVM_Factory implements InterfaceC86007c<TripShareBannerBlock.TripShareBannerBlockVM> {
    private final InterfaceC83974a<ScreenshotDetector> screenshotDetectorProvider;
    private final InterfaceC83974a<ShareBannerProvider> shareBannerProvider;
    private final InterfaceC83974a<IShareUtils> shareUtilProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripInviteProvider> tripInviteProvider;

    public TripShareBannerBlock_TripShareBannerBlockVM_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<ScreenshotDetector> interfaceC83974a2, InterfaceC83974a<ShareBannerProvider> interfaceC83974a3, InterfaceC83974a<TripInviteProvider> interfaceC83974a4, InterfaceC83974a<IShareUtils> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.screenshotDetectorProvider = interfaceC83974a2;
        this.shareBannerProvider = interfaceC83974a3;
        this.tripInviteProvider = interfaceC83974a4;
        this.shareUtilProvider = interfaceC83974a5;
        this.systemEventLoggerProvider = interfaceC83974a6;
    }

    public static TripShareBannerBlock_TripShareBannerBlockVM_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<ScreenshotDetector> interfaceC83974a2, InterfaceC83974a<ShareBannerProvider> interfaceC83974a3, InterfaceC83974a<TripInviteProvider> interfaceC83974a4, InterfaceC83974a<IShareUtils> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6) {
        return new TripShareBannerBlock_TripShareBannerBlockVM_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static TripShareBannerBlock.TripShareBannerBlockVM newInstance(TnLEvaluator tnLEvaluator, ScreenshotDetector screenshotDetector, ShareBannerProvider shareBannerProvider, TripInviteProvider tripInviteProvider, IShareUtils iShareUtils, SystemEventLogger systemEventLogger) {
        return new TripShareBannerBlock.TripShareBannerBlockVM(tnLEvaluator, screenshotDetector, shareBannerProvider, tripInviteProvider, iShareUtils, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public TripShareBannerBlock.TripShareBannerBlockVM get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.screenshotDetectorProvider.get(), this.shareBannerProvider.get(), this.tripInviteProvider.get(), this.shareUtilProvider.get(), this.systemEventLoggerProvider.get());
    }
}
