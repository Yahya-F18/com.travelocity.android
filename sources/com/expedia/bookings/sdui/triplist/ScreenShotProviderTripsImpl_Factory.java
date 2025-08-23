package com.expedia.bookings.sdui.triplist;

import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.provider.TripInviteProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ScreenShotProviderTripsImpl_Factory implements InterfaceC86007c<ScreenShotProviderTripsImpl> {
    private final InterfaceC83974a<ScreenshotDetector> screenshotDetectorProvider;
    private final InterfaceC83974a<IShareUtils> shareUtilProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripInviteProvider> tripInviteProvider;

    public ScreenShotProviderTripsImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<ScreenshotDetector> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<TripInviteProvider> interfaceC83974a4, InterfaceC83974a<IShareUtils> interfaceC83974a5) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.screenshotDetectorProvider = interfaceC83974a2;
        this.systemEventLoggerProvider = interfaceC83974a3;
        this.tripInviteProvider = interfaceC83974a4;
        this.shareUtilProvider = interfaceC83974a5;
    }

    public static ScreenShotProviderTripsImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<ScreenshotDetector> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<TripInviteProvider> interfaceC83974a4, InterfaceC83974a<IShareUtils> interfaceC83974a5) {
        return new ScreenShotProviderTripsImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ScreenShotProviderTripsImpl newInstance(TnLEvaluator tnLEvaluator, ScreenshotDetector screenshotDetector, SystemEventLogger systemEventLogger, TripInviteProvider tripInviteProvider, IShareUtils iShareUtils) {
        return new ScreenShotProviderTripsImpl(tnLEvaluator, screenshotDetector, systemEventLogger, tripInviteProvider, iShareUtils);
    }

    @Override // xt3.InterfaceC83974a
    public ScreenShotProviderTripsImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.screenshotDetectorProvider.get(), this.systemEventLoggerProvider.get(), this.tripInviteProvider.get(), this.shareUtilProvider.get());
    }
}
