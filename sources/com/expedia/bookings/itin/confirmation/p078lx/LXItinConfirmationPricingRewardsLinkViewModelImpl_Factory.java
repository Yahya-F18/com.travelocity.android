package com.expedia.bookings.itin.confirmation.p078lx;

import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXItinConfirmationPricingRewardsLinkViewModelImpl_Factory implements InterfaceC86007c<LXItinConfirmationPricingRewardsLinkViewModelImpl> {
    private final InterfaceC83974a<GuestAndSharedHelper> guestAndSharedHelperProvider;
    private final InterfaceC83974a<ItinConfirmationTracking> itinConfirmationTrackingProvider;
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<SystemEvent> rewardsLinkAvailabilityEventProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<String> urlAnchorProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateSourceProvider;
    private final InterfaceC83974a<WebViewLauncher> webviewLauncherProvider;

    public LXItinConfirmationPricingRewardsLinkViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ItinIdentifier> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5, InterfaceC83974a<SystemEvent> interfaceC83974a6, InterfaceC83974a<SystemEventLogger> interfaceC83974a7, InterfaceC83974a<WebViewLauncher> interfaceC83974a8, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a9, InterfaceC83974a<String> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11) {
        this.repositoryProvider = interfaceC83974a;
        this.userStateSourceProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.itinIdentifierProvider = interfaceC83974a4;
        this.itinConfirmationTrackingProvider = interfaceC83974a5;
        this.rewardsLinkAvailabilityEventProvider = interfaceC83974a6;
        this.systemEventLoggerProvider = interfaceC83974a7;
        this.webviewLauncherProvider = interfaceC83974a8;
        this.guestAndSharedHelperProvider = interfaceC83974a9;
        this.urlAnchorProvider = interfaceC83974a10;
        this.tnLEvaluatorProvider = interfaceC83974a11;
    }

    public static LXItinConfirmationPricingRewardsLinkViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ItinIdentifier> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5, InterfaceC83974a<SystemEvent> interfaceC83974a6, InterfaceC83974a<SystemEventLogger> interfaceC83974a7, InterfaceC83974a<WebViewLauncher> interfaceC83974a8, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a9, InterfaceC83974a<String> interfaceC83974a10, InterfaceC83974a<TnLEvaluator> interfaceC83974a11) {
        return new LXItinConfirmationPricingRewardsLinkViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static LXItinConfirmationPricingRewardsLinkViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, IBaseUserStateManager iBaseUserStateManager, StringSource stringSource, ItinIdentifier itinIdentifier, ItinConfirmationTracking itinConfirmationTracking, SystemEvent systemEvent, SystemEventLogger systemEventLogger, WebViewLauncher webViewLauncher, GuestAndSharedHelper guestAndSharedHelper, String str, TnLEvaluator tnLEvaluator) {
        return new LXItinConfirmationPricingRewardsLinkViewModelImpl(itinConfirmationRepository, iBaseUserStateManager, stringSource, itinIdentifier, itinConfirmationTracking, systemEvent, systemEventLogger, webViewLauncher, guestAndSharedHelper, str, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public LXItinConfirmationPricingRewardsLinkViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.userStateSourceProvider.get(), this.stringSourceProvider.get(), this.itinIdentifierProvider.get(), this.itinConfirmationTrackingProvider.get(), this.rewardsLinkAvailabilityEventProvider.get(), this.systemEventLoggerProvider.get(), this.webviewLauncherProvider.get(), this.guestAndSharedHelperProvider.get(), this.urlAnchorProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
