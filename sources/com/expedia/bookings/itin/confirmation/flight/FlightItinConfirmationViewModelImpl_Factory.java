package com.expedia.bookings.itin.confirmation.flight;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.common.SpacingViewModel;
import com.expedia.bookings.itin.confirmation.ancillaryError.ItinAncillaryErrorViewModel;
import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationDividerViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinSlimConfirmationTextViewModel;
import com.expedia.bookings.itin.confirmation.earnedmessaging.ItinConfirmationEarnedMessagingViewModel;
import com.expedia.bookings.itin.confirmation.flight.factory.FlightItinConfirmationViewModelFactory;
import com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketViewModel;
import com.expedia.bookings.itin.confirmation.insuranceoptionality.ItinOptionalityViewModel;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.utils.DateTimeSource;
import java.util.List;
import kotlin.jvm.functions.Function1;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightItinConfirmationViewModelImpl_Factory implements InterfaceC86007c<FlightItinConfirmationViewModelImpl> {
    private final InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> adapterViewModelProvider;
    private final InterfaceC83974a<CelebratoryHeaderViewModel> celebratoryHeaderViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<ItinConfirmationDividerViewModel> dividerViewModelProvider;
    private final InterfaceC83974a<FailedSplitTicketViewModel> failedSplitTicketViewModelProvider;
    private final InterfaceC83974a<FlightItinConfirmationViewModelFactory> flightItinConfirmationViewModelFactoryProvider;
    private final InterfaceC83974a<ItinAncillaryErrorViewModel> itinAncillaryViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationShareButtonViewModel> itinConfirmationShareButtonViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationEarnedMessagingViewModel> itinEarnedMessagingViewModelProvider;
    private final InterfaceC83974a<ItinOptionalityViewModel> itinOptionalityViewModelProvider;
    private final InterfaceC83974a<ItineraryNumberTextViewModel> itineraryNumberTextViewModelProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<ItinConfirmationPricingRewardsLinkViewModel> pricingRewardsLinkViewModelProvider;
    private final InterfaceC83974a<ProductTitleViewModel> productTitleViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<ItinSlimConfirmationTextViewModel> slimConfirmationTextViewModelProvider;
    private final InterfaceC83974a<Function1<Integer, SpacingViewModel>> spacingViewModelFactoryProvider;
    private final InterfaceC83974a<List<FlightItinConfirmationTimingInfoViewModelImpl>> timingsViewModelsProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> tripsFeatureEligibilityCheckerProvider;
    private final InterfaceC83974a<ItinConfirmationViewItineraryRouter> viewItineraryRouterProvider;

    public FlightItinConfirmationViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<PageUsableData> interfaceC83974a3, InterfaceC83974a<DateTimeSource> interfaceC83974a4, InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> interfaceC83974a5, InterfaceC83974a<CelebratoryHeaderViewModel> interfaceC83974a6, InterfaceC83974a<ProductTitleViewModel> interfaceC83974a7, InterfaceC83974a<ItineraryNumberTextViewModel> interfaceC83974a8, InterfaceC83974a<ItinConfirmationDividerViewModel> interfaceC83974a9, InterfaceC83974a<List<FlightItinConfirmationTimingInfoViewModelImpl>> interfaceC83974a10, InterfaceC83974a<ItinConfirmationPricingRewardsLinkViewModel> interfaceC83974a11, InterfaceC83974a<ItinSlimConfirmationTextViewModel> interfaceC83974a12, InterfaceC83974a<FailedSplitTicketViewModel> interfaceC83974a13, InterfaceC83974a<Function1<Integer, SpacingViewModel>> interfaceC83974a14, InterfaceC83974a<FlightItinConfirmationViewModelFactory> interfaceC83974a15, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a16, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a17, InterfaceC83974a<ItinConfirmationEarnedMessagingViewModel> interfaceC83974a18, InterfaceC83974a<ItinAncillaryErrorViewModel> interfaceC83974a19, InterfaceC83974a<ItinOptionalityViewModel> interfaceC83974a20, InterfaceC83974a<ItinConfirmationShareButtonViewModel> interfaceC83974a21) {
        this.repositoryProvider = interfaceC83974a;
        this.confirmationTrackingProvider = interfaceC83974a2;
        this.pageUsableDataProvider = interfaceC83974a3;
        this.dateTimeSourceProvider = interfaceC83974a4;
        this.adapterViewModelProvider = interfaceC83974a5;
        this.celebratoryHeaderViewModelProvider = interfaceC83974a6;
        this.productTitleViewModelProvider = interfaceC83974a7;
        this.itineraryNumberTextViewModelProvider = interfaceC83974a8;
        this.dividerViewModelProvider = interfaceC83974a9;
        this.timingsViewModelsProvider = interfaceC83974a10;
        this.pricingRewardsLinkViewModelProvider = interfaceC83974a11;
        this.slimConfirmationTextViewModelProvider = interfaceC83974a12;
        this.failedSplitTicketViewModelProvider = interfaceC83974a13;
        this.spacingViewModelFactoryProvider = interfaceC83974a14;
        this.flightItinConfirmationViewModelFactoryProvider = interfaceC83974a15;
        this.viewItineraryRouterProvider = interfaceC83974a16;
        this.tripsFeatureEligibilityCheckerProvider = interfaceC83974a17;
        this.itinEarnedMessagingViewModelProvider = interfaceC83974a18;
        this.itinAncillaryViewModelProvider = interfaceC83974a19;
        this.itinOptionalityViewModelProvider = interfaceC83974a20;
        this.itinConfirmationShareButtonViewModelProvider = interfaceC83974a21;
    }

    public static FlightItinConfirmationViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<PageUsableData> interfaceC83974a3, InterfaceC83974a<DateTimeSource> interfaceC83974a4, InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> interfaceC83974a5, InterfaceC83974a<CelebratoryHeaderViewModel> interfaceC83974a6, InterfaceC83974a<ProductTitleViewModel> interfaceC83974a7, InterfaceC83974a<ItineraryNumberTextViewModel> interfaceC83974a8, InterfaceC83974a<ItinConfirmationDividerViewModel> interfaceC83974a9, InterfaceC83974a<List<FlightItinConfirmationTimingInfoViewModelImpl>> interfaceC83974a10, InterfaceC83974a<ItinConfirmationPricingRewardsLinkViewModel> interfaceC83974a11, InterfaceC83974a<ItinSlimConfirmationTextViewModel> interfaceC83974a12, InterfaceC83974a<FailedSplitTicketViewModel> interfaceC83974a13, InterfaceC83974a<Function1<Integer, SpacingViewModel>> interfaceC83974a14, InterfaceC83974a<FlightItinConfirmationViewModelFactory> interfaceC83974a15, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a16, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a17, InterfaceC83974a<ItinConfirmationEarnedMessagingViewModel> interfaceC83974a18, InterfaceC83974a<ItinAncillaryErrorViewModel> interfaceC83974a19, InterfaceC83974a<ItinOptionalityViewModel> interfaceC83974a20, InterfaceC83974a<ItinConfirmationShareButtonViewModel> interfaceC83974a21) {
        return new FlightItinConfirmationViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21);
    }

    public static FlightItinConfirmationViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, ItinConfirmationTracking itinConfirmationTracking, PageUsableData pageUsableData, DateTimeSource dateTimeSource, ItinConfirmationRecyclerViewAdapterViewModel itinConfirmationRecyclerViewAdapterViewModel, CelebratoryHeaderViewModel celebratoryHeaderViewModel, ProductTitleViewModel productTitleViewModel, ItineraryNumberTextViewModel itineraryNumberTextViewModel, ItinConfirmationDividerViewModel itinConfirmationDividerViewModel, List<FlightItinConfirmationTimingInfoViewModelImpl> list, ItinConfirmationPricingRewardsLinkViewModel itinConfirmationPricingRewardsLinkViewModel, ItinSlimConfirmationTextViewModel itinSlimConfirmationTextViewModel, FailedSplitTicketViewModel failedSplitTicketViewModel, Function1<Integer, SpacingViewModel> function1, FlightItinConfirmationViewModelFactory flightItinConfirmationViewModelFactory, ItinConfirmationViewItineraryRouter itinConfirmationViewItineraryRouter, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, ItinConfirmationEarnedMessagingViewModel itinConfirmationEarnedMessagingViewModel, ItinAncillaryErrorViewModel itinAncillaryErrorViewModel, ItinOptionalityViewModel itinOptionalityViewModel, ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel) {
        return new FlightItinConfirmationViewModelImpl(itinConfirmationRepository, itinConfirmationTracking, pageUsableData, dateTimeSource, itinConfirmationRecyclerViewAdapterViewModel, celebratoryHeaderViewModel, productTitleViewModel, itineraryNumberTextViewModel, itinConfirmationDividerViewModel, list, itinConfirmationPricingRewardsLinkViewModel, itinSlimConfirmationTextViewModel, failedSplitTicketViewModel, function1, flightItinConfirmationViewModelFactory, itinConfirmationViewItineraryRouter, tripsFeatureEligibilityChecker, itinConfirmationEarnedMessagingViewModel, itinAncillaryErrorViewModel, itinOptionalityViewModel, itinConfirmationShareButtonViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinConfirmationViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.confirmationTrackingProvider.get(), this.pageUsableDataProvider.get(), this.dateTimeSourceProvider.get(), this.adapterViewModelProvider.get(), this.celebratoryHeaderViewModelProvider.get(), this.productTitleViewModelProvider.get(), this.itineraryNumberTextViewModelProvider.get(), this.dividerViewModelProvider.get(), this.timingsViewModelsProvider.get(), this.pricingRewardsLinkViewModelProvider.get(), this.slimConfirmationTextViewModelProvider.get(), this.failedSplitTicketViewModelProvider.get(), this.spacingViewModelFactoryProvider.get(), this.flightItinConfirmationViewModelFactoryProvider.get(), this.viewItineraryRouterProvider.get(), this.tripsFeatureEligibilityCheckerProvider.get(), this.itinEarnedMessagingViewModelProvider.get(), this.itinAncillaryViewModelProvider.get(), this.itinOptionalityViewModelProvider.get(), this.itinConfirmationShareButtonViewModelProvider.get());
    }
}
