package com.expedia.bookings.itin.confirmation.flight.factory;

import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerViewModel;
import com.expedia.bookings.itin.tripstore.data.AttachCardAction;
import com.expedia.bookings.itin.tripstore.data.AttachCardContent;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.jvm.functions.Function2;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightItinConfirmationViewModelFactoryImpl_Factory implements InterfaceC86007c<FlightItinConfirmationViewModelFactoryImpl> {
    private final InterfaceC83974a<Function2<AttachCardContent, AttachCardAction, ImageChevronBannerViewModel>> airAttachBannerViewModelFactoryProvider;
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> eligibilityCheckerProvider;
    private final InterfaceC83974a<Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel>> pricingRewardsLinkViewModelFactoryProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<Function2<ItinFlight, Integer, ItinConfirmationTimingInfoViewModel>> timingInfoViewModelFactoryProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public FlightItinConfirmationViewModelFactoryImpl_Factory(InterfaceC83974a<Function2<ItinFlight, Integer, ItinConfirmationTimingInfoViewModel>> interfaceC83974a, InterfaceC83974a<Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel>> interfaceC83974a2, InterfaceC83974a<Function2<AttachCardContent, AttachCardAction, ImageChevronBannerViewModel>> interfaceC83974a3, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7) {
        this.timingInfoViewModelFactoryProvider = interfaceC83974a;
        this.pricingRewardsLinkViewModelFactoryProvider = interfaceC83974a2;
        this.airAttachBannerViewModelFactoryProvider = interfaceC83974a3;
        this.eligibilityCheckerProvider = interfaceC83974a4;
        this.confirmationTrackingProvider = interfaceC83974a5;
        this.repositoryProvider = interfaceC83974a6;
        this.tnlEvaluatorProvider = interfaceC83974a7;
    }

    public static FlightItinConfirmationViewModelFactoryImpl_Factory create(InterfaceC83974a<Function2<ItinFlight, Integer, ItinConfirmationTimingInfoViewModel>> interfaceC83974a, InterfaceC83974a<Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel>> interfaceC83974a2, InterfaceC83974a<Function2<AttachCardContent, AttachCardAction, ImageChevronBannerViewModel>> interfaceC83974a3, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7) {
        return new FlightItinConfirmationViewModelFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static FlightItinConfirmationViewModelFactoryImpl newInstance(Function2<ItinFlight, Integer, ItinConfirmationTimingInfoViewModel> function2, Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel> function22, Function2<AttachCardContent, AttachCardAction, ImageChevronBannerViewModel> function23, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, ItinConfirmationTracking itinConfirmationTracking, ItinConfirmationRepository itinConfirmationRepository, TnLEvaluator tnLEvaluator) {
        return new FlightItinConfirmationViewModelFactoryImpl(function2, function22, function23, tripsFeatureEligibilityChecker, itinConfirmationTracking, itinConfirmationRepository, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinConfirmationViewModelFactoryImpl get() {
        return newInstance(this.timingInfoViewModelFactoryProvider.get(), this.pricingRewardsLinkViewModelFactoryProvider.get(), this.airAttachBannerViewModelFactoryProvider.get(), this.eligibilityCheckerProvider.get(), this.confirmationTrackingProvider.get(), this.repositoryProvider.get(), this.tnlEvaluatorProvider.get());
    }
}
