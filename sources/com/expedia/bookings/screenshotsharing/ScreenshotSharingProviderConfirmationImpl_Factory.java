package com.expedia.bookings.screenshotsharing;

import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.growth.utils.DecryptIdRepo;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.provider.TripInviteProvider;
import uk0.C75877n;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class ScreenshotSharingProviderConfirmationImpl_Factory implements InterfaceC86007c<ScreenshotSharingProviderConfirmationImpl> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<C75877n> confirmationSummaryRepoProvider;
    private final InterfaceC83974a<DecryptIdRepo> decryptIdRepoProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainCoroutineDispatcherProvider;
    private final InterfaceC83974a<ScreenshotDetector> screenshotDetectorProvider;
    private final InterfaceC83974a<IShareUtils> shareUtilProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripInviteProvider> tripInviteProvider;

    public ScreenshotSharingProviderConfirmationImpl_Factory(InterfaceC83974a<IShareUtils> interfaceC83974a, InterfaceC83974a<ScreenshotDetector> interfaceC83974a2, InterfaceC83974a<DecryptIdRepo> interfaceC83974a3, InterfaceC83974a<TripInviteProvider> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5, InterfaceC83974a<AbstractC84087k0> interfaceC83974a6, InterfaceC83974a<BrandNameSource> interfaceC83974a7, InterfaceC83974a<C75877n> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9) {
        this.shareUtilProvider = interfaceC83974a;
        this.screenshotDetectorProvider = interfaceC83974a2;
        this.decryptIdRepoProvider = interfaceC83974a3;
        this.tripInviteProvider = interfaceC83974a4;
        this.systemEventLoggerProvider = interfaceC83974a5;
        this.mainCoroutineDispatcherProvider = interfaceC83974a6;
        this.brandNameSourceProvider = interfaceC83974a7;
        this.confirmationSummaryRepoProvider = interfaceC83974a8;
        this.tnLEvaluatorProvider = interfaceC83974a9;
    }

    public static ScreenshotSharingProviderConfirmationImpl_Factory create(InterfaceC83974a<IShareUtils> interfaceC83974a, InterfaceC83974a<ScreenshotDetector> interfaceC83974a2, InterfaceC83974a<DecryptIdRepo> interfaceC83974a3, InterfaceC83974a<TripInviteProvider> interfaceC83974a4, InterfaceC83974a<SystemEventLogger> interfaceC83974a5, InterfaceC83974a<AbstractC84087k0> interfaceC83974a6, InterfaceC83974a<BrandNameSource> interfaceC83974a7, InterfaceC83974a<C75877n> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9) {
        return new ScreenshotSharingProviderConfirmationImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static ScreenshotSharingProviderConfirmationImpl newInstance(IShareUtils iShareUtils, ScreenshotDetector screenshotDetector, DecryptIdRepo decryptIdRepo, TripInviteProvider tripInviteProvider, SystemEventLogger systemEventLogger, AbstractC84087k0 abstractC84087k0, BrandNameSource brandNameSource, C75877n c75877n, TnLEvaluator tnLEvaluator) {
        return new ScreenshotSharingProviderConfirmationImpl(iShareUtils, screenshotDetector, decryptIdRepo, tripInviteProvider, systemEventLogger, abstractC84087k0, brandNameSource, c75877n, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ScreenshotSharingProviderConfirmationImpl get() {
        return newInstance(this.shareUtilProvider.get(), this.screenshotDetectorProvider.get(), this.decryptIdRepoProvider.get(), this.tripInviteProvider.get(), this.systemEventLoggerProvider.get(), this.mainCoroutineDispatcherProvider.get(), this.brandNameSourceProvider.get(), this.confirmationSummaryRepoProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
