package com.expedia.bookings.itin.confirmation.hotel;

import android.content.Context;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.common.SpacingViewModel;
import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationDividerViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationWalletButtonViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinSlimConfirmationTextViewModel;
import com.expedia.bookings.itin.confirmation.common.WalletListener;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse;
import com.expedia.bookings.itin.confirmation.coupon.ItinConfirmationCouponInfoViewModel;
import com.expedia.bookings.itin.confirmation.earnedmessaging.ItinConfirmationEarnedMessagingViewModel;
import com.expedia.bookings.itin.confirmation.insuranceoptionality.ItinOptionalityViewModel;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonViewModel;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.CheckoutHotelUpsellData;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.utils.DateTimeSource;
import com.expediagroup.egds.tokens.C18515R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelItinConfirmationViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bä\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020!0\u001c\u0012\u0006\u0010$\u001a\u00020#\u0012\b\b\u0001\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000207H\u0002¢\u0006\u0004\b:\u00109J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020;2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020;H\u0016¢\u0006\u0004\bB\u0010=J\u000f\u0010C\u001a\u00020;H\u0016¢\u0006\u0004\bC\u0010=J\u0017\u0010F\u001a\u00020;2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u0011\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bI\u0010JR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010KR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010LR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010MR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010NR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010O\u001a\u0004\bP\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010RR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010SR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010TR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010UR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010VR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010WR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010XR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010Y\u001a\u0004\bZ\u0010[R/\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020!0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\\R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010]R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010^R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010_R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010`R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010aR\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010bR\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010cR\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010dR\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010eR(\u0010g\u001a\b\u0012\u0004\u0012\u00020;0f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR&\u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020o0n0m8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010s¨\u0006t"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/hotel/HotelItinConfirmationViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModel;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "repository", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "confirmationTracking", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "adapterViewModel", "Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", "celebratoryHeaderViewModel", "Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;", "slimConfirmationTextViewModel", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;", "hotelProductTitleViewModel", "Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;", "hotelItineraryNumberTextViewModel", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationDividerViewModel;", "dividerViewModel", "Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;", "timingInfoViewModel", "Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;", "pricingRewardsViewModel", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "dimenResource", "Lcom/expedia/bookings/itin/common/SpacingViewModel;", "spacingViewModelFactory", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "viewItineraryRouter", "Lcom/expedia/bookings/itin/confirmation/coupon/ItinConfirmationCouponInfoViewModel;", "couponInfoViewModel", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "tripsFeatureEligibilityChecker", "Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;", "itinEarnedMessagingViewModel", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationWalletButtonViewModel;", "walletButtonViewModel", "Lcom/expedia/bookings/itin/confirmation/common/WalletListener;", "walletListener", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userStateManager", "Lcom/expedia/bookings/itin/confirmation/insuranceoptionality/ItinOptionalityViewModel;", "itinOptionalityViewModel", "Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;", "itinConfirmationShareButtonViewModel", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationDividerViewModel;Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;Lcom/expedia/bookings/itin/confirmation/coupon/ItinConfirmationCouponInfoViewModel;Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationWalletButtonViewModel;Lcom/expedia/bookings/itin/confirmation/common/WalletListener;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/itin/confirmation/insuranceoptionality/ItinOptionalityViewModel;Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;)V", "", "shouldShowSlimConfirmation", "()Z", "shouldShowEarnedMessaging", "", "updateAdapter", "()V", "Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "checkoutHotelUpsellData", "trackPageLoadComplete", "(Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;)V", "markPageLoadStarted", "trackViewItineraryClick", "Landroid/content/Context;", "context", "viewItinerary", "(Landroid/content/Context;)V", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "getItinObject", "()Lcom/expedia/bookings/itin/tripstore/data/Itin;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "getAdapterViewModel", "()Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", "Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;", "Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationDividerViewModel;", "Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;", "Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lkotlin/jvm/functions/Function1;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "Lcom/expedia/bookings/itin/confirmation/coupon/ItinConfirmationCouponInfoViewModel;", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationWalletButtonViewModel;", "Lcom/expedia/bookings/itin/confirmation/common/WalletListener;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/itin/confirmation/insuranceoptionality/ItinOptionalityViewModel;", "Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;", "Lkotlin/Function0;", "finishActivityCallback", "Lkotlin/jvm/functions/Function0;", "getFinishActivityCallback", "()Lkotlin/jvm/functions/Function0;", "setFinishActivityCallback", "(Lkotlin/jvm/functions/Function0;)V", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletResponse;", "walletFLow", "Law3/i;", "getWalletFLow", "()Law3/i;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
/* loaded from: classes4.dex */
public final class HotelItinConfirmationViewModelImpl extends ItinConfirmationViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final ItinConfirmationRecyclerViewAdapterViewModel adapterViewModel;

    @NotNull
    private final CelebratoryHeaderViewModel celebratoryHeaderViewModel;

    @NotNull
    private final ItinConfirmationTracking confirmationTracking;

    @NotNull
    private final ItinConfirmationCouponInfoViewModel couponInfoViewModel;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final ItinConfirmationDividerViewModel dividerViewModel;

    @NotNull
    private Function0<Unit> finishActivityCallback;

    @NotNull
    private final ItineraryNumberTextViewModel hotelItineraryNumberTextViewModel;

    @NotNull
    private final ProductTitleViewModel hotelProductTitleViewModel;

    @NotNull
    private final ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel;

    @NotNull
    private final ItinConfirmationEarnedMessagingViewModel itinEarnedMessagingViewModel;

    @NotNull
    private final ItinOptionalityViewModel itinOptionalityViewModel;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final ItinConfirmationPricingRewardsLinkViewModel pricingRewardsViewModel;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private final ItinSlimConfirmationTextViewModel slimConfirmationTextViewModel;

    @NotNull
    private final Function1<Integer, SpacingViewModel> spacingViewModelFactory;

    @NotNull
    private final ItinConfirmationTimingInfoViewModel timingInfoViewModel;

    @NotNull
    private final TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker;

    @NotNull
    private final UserState userStateManager;

    @NotNull
    private final ItinConfirmationViewItineraryRouter viewItineraryRouter;

    @NotNull
    private final ItinConfirmationWalletButtonViewModel walletButtonViewModel;

    @NotNull
    private final InterfaceC5604i<EGResult<WalletResponse>> walletFLow;

    @NotNull
    private final WalletListener walletListener;

    public HotelItinConfirmationViewModelImpl(@NotNull ItinConfirmationRepository repository, @NotNull ItinConfirmationTracking confirmationTracking, @NotNull PageUsableData pageUsableData, @NotNull DateTimeSource dateTimeSource, @NotNull ItinConfirmationRecyclerViewAdapterViewModel adapterViewModel, @NotNull CelebratoryHeaderViewModel celebratoryHeaderViewModel, @NotNull ItinSlimConfirmationTextViewModel slimConfirmationTextViewModel, @NotNull ProductTitleViewModel hotelProductTitleViewModel, @NotNull ItineraryNumberTextViewModel hotelItineraryNumberTextViewModel, @NotNull ItinConfirmationDividerViewModel dividerViewModel, @NotNull ItinConfirmationTimingInfoViewModel timingInfoViewModel, @NotNull ItinConfirmationPricingRewardsLinkViewModel pricingRewardsViewModel, @NotNull ABTestEvaluator abTestEvaluator, @NotNull Function1<Integer, SpacingViewModel> spacingViewModelFactory, @NotNull ItinConfirmationViewItineraryRouter viewItineraryRouter, @NotNull ItinConfirmationCouponInfoViewModel couponInfoViewModel, @NotNull TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, @NotNull ItinConfirmationEarnedMessagingViewModel itinEarnedMessagingViewModel, @NotNull ItinConfirmationWalletButtonViewModel walletButtonViewModel, @NotNull WalletListener walletListener, @NotNull UserState userStateManager, @NotNull ItinOptionalityViewModel itinOptionalityViewModel, @NotNull ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(confirmationTracking, "confirmationTracking");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(adapterViewModel, "adapterViewModel");
        Intrinsics.checkNotNullParameter(celebratoryHeaderViewModel, "celebratoryHeaderViewModel");
        Intrinsics.checkNotNullParameter(slimConfirmationTextViewModel, "slimConfirmationTextViewModel");
        Intrinsics.checkNotNullParameter(hotelProductTitleViewModel, "hotelProductTitleViewModel");
        Intrinsics.checkNotNullParameter(hotelItineraryNumberTextViewModel, "hotelItineraryNumberTextViewModel");
        Intrinsics.checkNotNullParameter(dividerViewModel, "dividerViewModel");
        Intrinsics.checkNotNullParameter(timingInfoViewModel, "timingInfoViewModel");
        Intrinsics.checkNotNullParameter(pricingRewardsViewModel, "pricingRewardsViewModel");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(spacingViewModelFactory, "spacingViewModelFactory");
        Intrinsics.checkNotNullParameter(viewItineraryRouter, "viewItineraryRouter");
        Intrinsics.checkNotNullParameter(couponInfoViewModel, "couponInfoViewModel");
        Intrinsics.checkNotNullParameter(tripsFeatureEligibilityChecker, "tripsFeatureEligibilityChecker");
        Intrinsics.checkNotNullParameter(itinEarnedMessagingViewModel, "itinEarnedMessagingViewModel");
        Intrinsics.checkNotNullParameter(walletButtonViewModel, "walletButtonViewModel");
        Intrinsics.checkNotNullParameter(walletListener, "walletListener");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(itinOptionalityViewModel, "itinOptionalityViewModel");
        Intrinsics.checkNotNullParameter(itinConfirmationShareButtonViewModel, "itinConfirmationShareButtonViewModel");
        this.repository = repository;
        this.confirmationTracking = confirmationTracking;
        this.pageUsableData = pageUsableData;
        this.dateTimeSource = dateTimeSource;
        this.adapterViewModel = adapterViewModel;
        this.celebratoryHeaderViewModel = celebratoryHeaderViewModel;
        this.slimConfirmationTextViewModel = slimConfirmationTextViewModel;
        this.hotelProductTitleViewModel = hotelProductTitleViewModel;
        this.hotelItineraryNumberTextViewModel = hotelItineraryNumberTextViewModel;
        this.dividerViewModel = dividerViewModel;
        this.timingInfoViewModel = timingInfoViewModel;
        this.pricingRewardsViewModel = pricingRewardsViewModel;
        this.abTestEvaluator = abTestEvaluator;
        this.spacingViewModelFactory = spacingViewModelFactory;
        this.viewItineraryRouter = viewItineraryRouter;
        this.couponInfoViewModel = couponInfoViewModel;
        this.tripsFeatureEligibilityChecker = tripsFeatureEligibilityChecker;
        this.itinEarnedMessagingViewModel = itinEarnedMessagingViewModel;
        this.walletButtonViewModel = walletButtonViewModel;
        this.walletListener = walletListener;
        this.userStateManager = userStateManager;
        this.itinOptionalityViewModel = itinOptionalityViewModel;
        this.itinConfirmationShareButtonViewModel = itinConfirmationShareButtonViewModel;
        this.finishActivityCallback = new Function0() { // from class: q63.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        this.walletFLow = walletListener.getWalletFLow();
    }

    private final boolean shouldShowEarnedMessaging() {
        return this.tripsFeatureEligibilityChecker.shouldShowEarnedMessaging(this.repository.getItin());
    }

    private final boolean shouldShowSlimConfirmation() {
        return this.repository.getItin() == null;
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    @NotNull
    public ItinConfirmationRecyclerViewAdapterViewModel getAdapterViewModel() {
        return this.adapterViewModel;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    @NotNull
    public Function0<Unit> getFinishActivityCallback() {
        return this.finishActivityCallback;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public Itin getItinObject() {
        return this.repository.getItin();
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    @NotNull
    public InterfaceC5604i<EGResult<WalletResponse>> getWalletFLow() {
        return this.walletFLow;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void markPageLoadStarted() {
        this.pageUsableData.markPageLoadStarted(this.dateTimeSource.now().getMillis());
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void setFinishActivityCallback(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.finishActivityCallback = function0;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void trackPageLoadComplete(@NotNull CheckoutHotelUpsellData checkoutHotelUpsellData) {
        Intrinsics.checkNotNullParameter(checkoutHotelUpsellData, "checkoutHotelUpsellData");
        this.pageUsableData.markAllViewsLoaded(this.dateTimeSource.now().getMillis());
        if (shouldShowSlimConfirmation()) {
            this.confirmationTracking.trackSlimConfirmationPageLoad(this.pageUsableData.getLoadTimeInSeconds());
        } else {
            this.confirmationTracking.trackHotelConfirmationPageLoad(this.repository.getFolder(), this.repository.getItin(), this.pageUsableData.getLoadTimeInSeconds(), checkoutHotelUpsellData);
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void trackViewItineraryClick() {
        this.confirmationTracking.trackViewItineraryClick();
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void updateAdapter() {
        ArrayList arrayList = new ArrayList();
        if (this.itinOptionalityViewModel.getErrorMessage() != null) {
            arrayList.add(this.itinOptionalityViewModel);
            arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__2x)));
        }
        arrayList.add(this.celebratoryHeaderViewModel);
        if (shouldShowSlimConfirmation()) {
            arrayList.add(this.slimConfirmationTextViewModel);
        } else {
            arrayList.add(this.hotelProductTitleViewModel);
            arrayList.add(this.hotelItineraryNumberTextViewModel);
            if (this.tripsFeatureEligibilityChecker.shouldShowCouponInfoFeature(this.repository.getItin())) {
                arrayList.add(this.couponInfoViewModel);
            }
            arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__6x)));
            arrayList.add(this.dividerViewModel);
            arrayList.add(this.timingInfoViewModel);
            arrayList.add(this.dividerViewModel);
            arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__3x)));
            if (shouldShowEarnedMessaging()) {
                arrayList.add(this.itinEarnedMessagingViewModel);
                arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__3x)));
            }
            arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__3x)));
            arrayList.add(this.pricingRewardsViewModel);
            ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel = this.itinConfirmationShareButtonViewModel;
            Itin itin = this.repository.getItin();
            String tripId = itin != null ? itin.getTripId() : null;
            if (tripId == null) {
                tripId = "";
            }
            if (itinConfirmationShareButtonViewModel.shouldShowShareItineraryButton(tripId)) {
                arrayList.add(this.itinConfirmationShareButtonViewModel);
            }
            if (this.userStateManager.isUserAuthenticated() && (this.tripsFeatureEligibilityChecker.shouldShowAddToWalletFeatureVariant1() || this.tripsFeatureEligibilityChecker.shouldShowAddToWalletFeatureVariant2())) {
                this.confirmationTracking.trackAddToWalletShown();
                arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__3x)));
                arrayList.add(this.walletButtonViewModel);
            }
        }
        getAdapterViewModel().getUpdateListItems().invoke(arrayList);
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void viewItinerary(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewItineraryRouter.route(context);
        getFinishActivityCallback().invoke();
    }
}
