package com.expedia.bookings.itin.confirmation.hotel;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.common.SpacingViewModel;
import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationDividerViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationWalletButtonViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinSlimConfirmationTextViewModel;
import com.expedia.bookings.itin.confirmation.common.WalletListener;
import com.expedia.bookings.itin.confirmation.coupon.ItinConfirmationCouponInfoViewModel;
import com.expedia.bookings.itin.confirmation.earnedmessaging.ItinConfirmationEarnedMessagingViewModel;
import com.expedia.bookings.itin.confirmation.insuranceoptionality.ItinOptionalityViewModel;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonViewModel;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.utils.DateTimeSource;
import kotlin.jvm.functions.Function1;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelItinConfirmationViewModelImpl_Factory implements InterfaceC86007c<HotelItinConfirmationViewModelImpl> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> adapterViewModelProvider;
    private final InterfaceC83974a<CelebratoryHeaderViewModel> celebratoryHeaderViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<ItinConfirmationCouponInfoViewModel> couponInfoViewModelProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<ItinConfirmationDividerViewModel> dividerViewModelProvider;
    private final InterfaceC83974a<ItineraryNumberTextViewModel> hotelItineraryNumberTextViewModelProvider;
    private final InterfaceC83974a<ProductTitleViewModel> hotelProductTitleViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationShareButtonViewModel> itinConfirmationShareButtonViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationEarnedMessagingViewModel> itinEarnedMessagingViewModelProvider;
    private final InterfaceC83974a<ItinOptionalityViewModel> itinOptionalityViewModelProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<ItinConfirmationPricingRewardsLinkViewModel> pricingRewardsViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<ItinSlimConfirmationTextViewModel> slimConfirmationTextViewModelProvider;
    private final InterfaceC83974a<Function1<Integer, SpacingViewModel>> spacingViewModelFactoryProvider;
    private final InterfaceC83974a<ItinConfirmationTimingInfoViewModel> timingInfoViewModelProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> tripsFeatureEligibilityCheckerProvider;
    private final InterfaceC83974a<UserState> userStateManagerProvider;
    private final InterfaceC83974a<ItinConfirmationViewItineraryRouter> viewItineraryRouterProvider;
    private final InterfaceC83974a<ItinConfirmationWalletButtonViewModel> walletButtonViewModelProvider;
    private final InterfaceC83974a<WalletListener> walletListenerProvider;

    public HotelItinConfirmationViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<PageUsableData> interfaceC83974a3, InterfaceC83974a<DateTimeSource> interfaceC83974a4, InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> interfaceC83974a5, InterfaceC83974a<CelebratoryHeaderViewModel> interfaceC83974a6, InterfaceC83974a<ItinSlimConfirmationTextViewModel> interfaceC83974a7, InterfaceC83974a<ProductTitleViewModel> interfaceC83974a8, InterfaceC83974a<ItineraryNumberTextViewModel> interfaceC83974a9, InterfaceC83974a<ItinConfirmationDividerViewModel> interfaceC83974a10, InterfaceC83974a<ItinConfirmationTimingInfoViewModel> interfaceC83974a11, InterfaceC83974a<ItinConfirmationPricingRewardsLinkViewModel> interfaceC83974a12, InterfaceC83974a<ABTestEvaluator> interfaceC83974a13, InterfaceC83974a<Function1<Integer, SpacingViewModel>> interfaceC83974a14, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a15, InterfaceC83974a<ItinConfirmationCouponInfoViewModel> interfaceC83974a16, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a17, InterfaceC83974a<ItinConfirmationEarnedMessagingViewModel> interfaceC83974a18, InterfaceC83974a<ItinConfirmationWalletButtonViewModel> interfaceC83974a19, InterfaceC83974a<WalletListener> interfaceC83974a20, InterfaceC83974a<UserState> interfaceC83974a21, InterfaceC83974a<ItinOptionalityViewModel> interfaceC83974a22, InterfaceC83974a<ItinConfirmationShareButtonViewModel> interfaceC83974a23) {
        this.repositoryProvider = interfaceC83974a;
        this.confirmationTrackingProvider = interfaceC83974a2;
        this.pageUsableDataProvider = interfaceC83974a3;
        this.dateTimeSourceProvider = interfaceC83974a4;
        this.adapterViewModelProvider = interfaceC83974a5;
        this.celebratoryHeaderViewModelProvider = interfaceC83974a6;
        this.slimConfirmationTextViewModelProvider = interfaceC83974a7;
        this.hotelProductTitleViewModelProvider = interfaceC83974a8;
        this.hotelItineraryNumberTextViewModelProvider = interfaceC83974a9;
        this.dividerViewModelProvider = interfaceC83974a10;
        this.timingInfoViewModelProvider = interfaceC83974a11;
        this.pricingRewardsViewModelProvider = interfaceC83974a12;
        this.abTestEvaluatorProvider = interfaceC83974a13;
        this.spacingViewModelFactoryProvider = interfaceC83974a14;
        this.viewItineraryRouterProvider = interfaceC83974a15;
        this.couponInfoViewModelProvider = interfaceC83974a16;
        this.tripsFeatureEligibilityCheckerProvider = interfaceC83974a17;
        this.itinEarnedMessagingViewModelProvider = interfaceC83974a18;
        this.walletButtonViewModelProvider = interfaceC83974a19;
        this.walletListenerProvider = interfaceC83974a20;
        this.userStateManagerProvider = interfaceC83974a21;
        this.itinOptionalityViewModelProvider = interfaceC83974a22;
        this.itinConfirmationShareButtonViewModelProvider = interfaceC83974a23;
    }

    public static HotelItinConfirmationViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<PageUsableData> interfaceC83974a3, InterfaceC83974a<DateTimeSource> interfaceC83974a4, InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> interfaceC83974a5, InterfaceC83974a<CelebratoryHeaderViewModel> interfaceC83974a6, InterfaceC83974a<ItinSlimConfirmationTextViewModel> interfaceC83974a7, InterfaceC83974a<ProductTitleViewModel> interfaceC83974a8, InterfaceC83974a<ItineraryNumberTextViewModel> interfaceC83974a9, InterfaceC83974a<ItinConfirmationDividerViewModel> interfaceC83974a10, InterfaceC83974a<ItinConfirmationTimingInfoViewModel> interfaceC83974a11, InterfaceC83974a<ItinConfirmationPricingRewardsLinkViewModel> interfaceC83974a12, InterfaceC83974a<ABTestEvaluator> interfaceC83974a13, InterfaceC83974a<Function1<Integer, SpacingViewModel>> interfaceC83974a14, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a15, InterfaceC83974a<ItinConfirmationCouponInfoViewModel> interfaceC83974a16, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a17, InterfaceC83974a<ItinConfirmationEarnedMessagingViewModel> interfaceC83974a18, InterfaceC83974a<ItinConfirmationWalletButtonViewModel> interfaceC83974a19, InterfaceC83974a<WalletListener> interfaceC83974a20, InterfaceC83974a<UserState> interfaceC83974a21, InterfaceC83974a<ItinOptionalityViewModel> interfaceC83974a22, InterfaceC83974a<ItinConfirmationShareButtonViewModel> interfaceC83974a23) {
        return new HotelItinConfirmationViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19, interfaceC83974a20, interfaceC83974a21, interfaceC83974a22, interfaceC83974a23);
    }

    public static HotelItinConfirmationViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, ItinConfirmationTracking itinConfirmationTracking, PageUsableData pageUsableData, DateTimeSource dateTimeSource, ItinConfirmationRecyclerViewAdapterViewModel itinConfirmationRecyclerViewAdapterViewModel, CelebratoryHeaderViewModel celebratoryHeaderViewModel, ItinSlimConfirmationTextViewModel itinSlimConfirmationTextViewModel, ProductTitleViewModel productTitleViewModel, ItineraryNumberTextViewModel itineraryNumberTextViewModel, ItinConfirmationDividerViewModel itinConfirmationDividerViewModel, ItinConfirmationTimingInfoViewModel itinConfirmationTimingInfoViewModel, ItinConfirmationPricingRewardsLinkViewModel itinConfirmationPricingRewardsLinkViewModel, ABTestEvaluator aBTestEvaluator, Function1<Integer, SpacingViewModel> function1, ItinConfirmationViewItineraryRouter itinConfirmationViewItineraryRouter, ItinConfirmationCouponInfoViewModel itinConfirmationCouponInfoViewModel, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, ItinConfirmationEarnedMessagingViewModel itinConfirmationEarnedMessagingViewModel, ItinConfirmationWalletButtonViewModel itinConfirmationWalletButtonViewModel, WalletListener walletListener, UserState userState, ItinOptionalityViewModel itinOptionalityViewModel, ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel) {
        return new HotelItinConfirmationViewModelImpl(itinConfirmationRepository, itinConfirmationTracking, pageUsableData, dateTimeSource, itinConfirmationRecyclerViewAdapterViewModel, celebratoryHeaderViewModel, itinSlimConfirmationTextViewModel, productTitleViewModel, itineraryNumberTextViewModel, itinConfirmationDividerViewModel, itinConfirmationTimingInfoViewModel, itinConfirmationPricingRewardsLinkViewModel, aBTestEvaluator, function1, itinConfirmationViewItineraryRouter, itinConfirmationCouponInfoViewModel, tripsFeatureEligibilityChecker, itinConfirmationEarnedMessagingViewModel, itinConfirmationWalletButtonViewModel, walletListener, userState, itinOptionalityViewModel, itinConfirmationShareButtonViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public HotelItinConfirmationViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.confirmationTrackingProvider.get(), this.pageUsableDataProvider.get(), this.dateTimeSourceProvider.get(), this.adapterViewModelProvider.get(), this.celebratoryHeaderViewModelProvider.get(), this.slimConfirmationTextViewModelProvider.get(), this.hotelProductTitleViewModelProvider.get(), this.hotelItineraryNumberTextViewModelProvider.get(), this.dividerViewModelProvider.get(), this.timingInfoViewModelProvider.get(), this.pricingRewardsViewModelProvider.get(), this.abTestEvaluatorProvider.get(), this.spacingViewModelFactoryProvider.get(), this.viewItineraryRouterProvider.get(), this.couponInfoViewModelProvider.get(), this.tripsFeatureEligibilityCheckerProvider.get(), this.itinEarnedMessagingViewModelProvider.get(), this.walletButtonViewModelProvider.get(), this.walletListenerProvider.get(), this.userStateManagerProvider.get(), this.itinOptionalityViewModelProvider.get(), this.itinConfirmationShareButtonViewModelProvider.get());
    }
}
