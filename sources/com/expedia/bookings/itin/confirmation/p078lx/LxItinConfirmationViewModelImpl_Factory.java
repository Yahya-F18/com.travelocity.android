package com.expedia.bookings.itin.confirmation.p078lx;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.common.SpacingViewModel;
import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationDividerViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinSlimConfirmationTextViewModel;
import com.expedia.bookings.itin.confirmation.earnedmessaging.ItinConfirmationEarnedMessagingViewModel;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonViewModel;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.utils.DateTimeSource;
import kotlin.jvm.functions.Function1;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LxItinConfirmationViewModelImpl_Factory implements InterfaceC86007c<LxItinConfirmationViewModelImpl> {
    private final InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> adapterViewModelProvider;
    private final InterfaceC83974a<CelebratoryHeaderViewModel> celebratoryHeaderViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<ItinConfirmationDividerViewModel> dividerViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationShareButtonViewModel> itinConfirmationShareButtonViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationEarnedMessagingViewModel> itinEarnedMessagingViewModelProvider;
    private final InterfaceC83974a<ItineraryNumberTextViewModel> lxItineraryNumberTextViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationPricingRewardsLinkViewModel> lxPricingRewardsViewModelProvider;
    private final InterfaceC83974a<ProductTitleViewModel> lxProductTitleViewModelProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<ItinSlimConfirmationTextViewModel> slimConfirmationTextViewModelProvider;
    private final InterfaceC83974a<Function1<Integer, SpacingViewModel>> spacingViewModelFactoryProvider;
    private final InterfaceC83974a<ItinConfirmationTimingInfoViewModel> timingInfoViewModelProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> tripsFeatureEligibilityCheckerProvider;
    private final InterfaceC83974a<ItinConfirmationViewItineraryRouter> viewItineraryRouterProvider;

    public LxItinConfirmationViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<CelebratoryHeaderViewModel> interfaceC83974a3, InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> interfaceC83974a4, InterfaceC83974a<ProductTitleViewModel> interfaceC83974a5, InterfaceC83974a<ItineraryNumberTextViewModel> interfaceC83974a6, InterfaceC83974a<ItinConfirmationPricingRewardsLinkViewModel> interfaceC83974a7, InterfaceC83974a<Function1<Integer, SpacingViewModel>> interfaceC83974a8, InterfaceC83974a<ItinConfirmationTimingInfoViewModel> interfaceC83974a9, InterfaceC83974a<ItinConfirmationDividerViewModel> interfaceC83974a10, InterfaceC83974a<ItinSlimConfirmationTextViewModel> interfaceC83974a11, InterfaceC83974a<DateTimeSource> interfaceC83974a12, InterfaceC83974a<PageUsableData> interfaceC83974a13, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a14, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a15, InterfaceC83974a<ItinConfirmationEarnedMessagingViewModel> interfaceC83974a16, InterfaceC83974a<ItinConfirmationShareButtonViewModel> interfaceC83974a17) {
        this.repositoryProvider = interfaceC83974a;
        this.confirmationTrackingProvider = interfaceC83974a2;
        this.celebratoryHeaderViewModelProvider = interfaceC83974a3;
        this.adapterViewModelProvider = interfaceC83974a4;
        this.lxProductTitleViewModelProvider = interfaceC83974a5;
        this.lxItineraryNumberTextViewModelProvider = interfaceC83974a6;
        this.lxPricingRewardsViewModelProvider = interfaceC83974a7;
        this.spacingViewModelFactoryProvider = interfaceC83974a8;
        this.timingInfoViewModelProvider = interfaceC83974a9;
        this.dividerViewModelProvider = interfaceC83974a10;
        this.slimConfirmationTextViewModelProvider = interfaceC83974a11;
        this.dateTimeSourceProvider = interfaceC83974a12;
        this.pageUsableDataProvider = interfaceC83974a13;
        this.viewItineraryRouterProvider = interfaceC83974a14;
        this.tripsFeatureEligibilityCheckerProvider = interfaceC83974a15;
        this.itinEarnedMessagingViewModelProvider = interfaceC83974a16;
        this.itinConfirmationShareButtonViewModelProvider = interfaceC83974a17;
    }

    public static LxItinConfirmationViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<CelebratoryHeaderViewModel> interfaceC83974a3, InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> interfaceC83974a4, InterfaceC83974a<ProductTitleViewModel> interfaceC83974a5, InterfaceC83974a<ItineraryNumberTextViewModel> interfaceC83974a6, InterfaceC83974a<ItinConfirmationPricingRewardsLinkViewModel> interfaceC83974a7, InterfaceC83974a<Function1<Integer, SpacingViewModel>> interfaceC83974a8, InterfaceC83974a<ItinConfirmationTimingInfoViewModel> interfaceC83974a9, InterfaceC83974a<ItinConfirmationDividerViewModel> interfaceC83974a10, InterfaceC83974a<ItinSlimConfirmationTextViewModel> interfaceC83974a11, InterfaceC83974a<DateTimeSource> interfaceC83974a12, InterfaceC83974a<PageUsableData> interfaceC83974a13, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a14, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a15, InterfaceC83974a<ItinConfirmationEarnedMessagingViewModel> interfaceC83974a16, InterfaceC83974a<ItinConfirmationShareButtonViewModel> interfaceC83974a17) {
        return new LxItinConfirmationViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17);
    }

    public static LxItinConfirmationViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, ItinConfirmationTracking itinConfirmationTracking, CelebratoryHeaderViewModel celebratoryHeaderViewModel, ItinConfirmationRecyclerViewAdapterViewModel itinConfirmationRecyclerViewAdapterViewModel, ProductTitleViewModel productTitleViewModel, ItineraryNumberTextViewModel itineraryNumberTextViewModel, ItinConfirmationPricingRewardsLinkViewModel itinConfirmationPricingRewardsLinkViewModel, Function1<Integer, SpacingViewModel> function1, ItinConfirmationTimingInfoViewModel itinConfirmationTimingInfoViewModel, ItinConfirmationDividerViewModel itinConfirmationDividerViewModel, ItinSlimConfirmationTextViewModel itinSlimConfirmationTextViewModel, DateTimeSource dateTimeSource, PageUsableData pageUsableData, ItinConfirmationViewItineraryRouter itinConfirmationViewItineraryRouter, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, ItinConfirmationEarnedMessagingViewModel itinConfirmationEarnedMessagingViewModel, ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel) {
        return new LxItinConfirmationViewModelImpl(itinConfirmationRepository, itinConfirmationTracking, celebratoryHeaderViewModel, itinConfirmationRecyclerViewAdapterViewModel, productTitleViewModel, itineraryNumberTextViewModel, itinConfirmationPricingRewardsLinkViewModel, function1, itinConfirmationTimingInfoViewModel, itinConfirmationDividerViewModel, itinSlimConfirmationTextViewModel, dateTimeSource, pageUsableData, itinConfirmationViewItineraryRouter, tripsFeatureEligibilityChecker, itinConfirmationEarnedMessagingViewModel, itinConfirmationShareButtonViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public LxItinConfirmationViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.confirmationTrackingProvider.get(), this.celebratoryHeaderViewModelProvider.get(), this.adapterViewModelProvider.get(), this.lxProductTitleViewModelProvider.get(), this.lxItineraryNumberTextViewModelProvider.get(), this.lxPricingRewardsViewModelProvider.get(), this.spacingViewModelFactoryProvider.get(), this.timingInfoViewModelProvider.get(), this.dividerViewModelProvider.get(), this.slimConfirmationTextViewModelProvider.get(), this.dateTimeSourceProvider.get(), this.pageUsableDataProvider.get(), this.viewItineraryRouterProvider.get(), this.tripsFeatureEligibilityCheckerProvider.get(), this.itinEarnedMessagingViewModelProvider.get(), this.itinConfirmationShareButtonViewModelProvider.get());
    }
}
