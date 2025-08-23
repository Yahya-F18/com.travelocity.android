package com.expedia.bookings.itin.common.pricing.rewards;

import com.expedia.bookings.androidcommon.utils.IDialogLauncher;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.BrandConfigProvider;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.server.EndpointProviderInterface;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinPricingRewardsViewModelImpl_Factory implements InterfaceC86007c<ItinPricingRewardsViewModelImpl> {
    private final InterfaceC83974a<BrandConfigProvider> brandConfigurationProvider;
    private final InterfaceC83974a<IDialogLauncher> dialogLauncherProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<GuestAndSharedHelper> guestAndSharedHelperProvider;
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<StringSource> stringsProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> tripsFeatureEligibilityCheckerProvider;
    private final InterfaceC83974a<ITripsTracking> tripsTrackingProvider;
    private final InterfaceC83974a<String> typeProvider;
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<WebViewLauncher> webViewLauncherProvider;

    public ItinPricingRewardsViewModelImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ITripsTracking> interfaceC83974a2, InterfaceC83974a<WebViewLauncher> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<String> interfaceC83974a5, InterfaceC83974a<C78331a<Itin>> interfaceC83974a6, InterfaceC83974a<IDialogLauncher> interfaceC83974a7, InterfaceC83974a<BrandConfigProvider> interfaceC83974a8, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a9, InterfaceC83974a<ItinIdentifier> interfaceC83974a10, InterfaceC83974a<UserState> interfaceC83974a11, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a12) {
        this.stringsProvider = interfaceC83974a;
        this.tripsTrackingProvider = interfaceC83974a2;
        this.webViewLauncherProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
        this.typeProvider = interfaceC83974a5;
        this.itinSubjectProvider = interfaceC83974a6;
        this.dialogLauncherProvider = interfaceC83974a7;
        this.brandConfigurationProvider = interfaceC83974a8;
        this.guestAndSharedHelperProvider = interfaceC83974a9;
        this.identifierProvider = interfaceC83974a10;
        this.userStateProvider = interfaceC83974a11;
        this.tripsFeatureEligibilityCheckerProvider = interfaceC83974a12;
    }

    public static ItinPricingRewardsViewModelImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ITripsTracking> interfaceC83974a2, InterfaceC83974a<WebViewLauncher> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<String> interfaceC83974a5, InterfaceC83974a<C78331a<Itin>> interfaceC83974a6, InterfaceC83974a<IDialogLauncher> interfaceC83974a7, InterfaceC83974a<BrandConfigProvider> interfaceC83974a8, InterfaceC83974a<GuestAndSharedHelper> interfaceC83974a9, InterfaceC83974a<ItinIdentifier> interfaceC83974a10, InterfaceC83974a<UserState> interfaceC83974a11, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a12) {
        return new ItinPricingRewardsViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12);
    }

    public static ItinPricingRewardsViewModelImpl newInstance(StringSource stringSource, ITripsTracking iTripsTracking, WebViewLauncher webViewLauncher, EndpointProviderInterface endpointProviderInterface, String str, C78331a<Itin> c78331a, IDialogLauncher iDialogLauncher, BrandConfigProvider brandConfigProvider, GuestAndSharedHelper guestAndSharedHelper, ItinIdentifier itinIdentifier, UserState userState, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker) {
        return new ItinPricingRewardsViewModelImpl(stringSource, iTripsTracking, webViewLauncher, endpointProviderInterface, str, c78331a, iDialogLauncher, brandConfigProvider, guestAndSharedHelper, itinIdentifier, userState, tripsFeatureEligibilityChecker);
    }

    @Override // xt3.InterfaceC83974a
    public ItinPricingRewardsViewModelImpl get() {
        return newInstance(this.stringsProvider.get(), this.tripsTrackingProvider.get(), this.webViewLauncherProvider.get(), this.endpointProvider.get(), this.typeProvider.get(), this.itinSubjectProvider.get(), this.dialogLauncherProvider.get(), this.brandConfigurationProvider.get(), this.guestAndSharedHelperProvider.get(), this.identifierProvider.get(), this.userStateProvider.get(), this.tripsFeatureEligibilityCheckerProvider.get());
    }
}
