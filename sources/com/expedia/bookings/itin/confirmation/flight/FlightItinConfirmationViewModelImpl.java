package com.expedia.bookings.itin.confirmation.flight;

import android.content.Context;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.common.SpacingViewModel;
import com.expedia.bookings.itin.confirmation.ancillaryError.ItinAncillaryErrorViewModel;
import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationDividerViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinSlimConfirmationTextViewModel;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse;
import com.expedia.bookings.itin.confirmation.earnedmessaging.ItinConfirmationEarnedMessagingViewModel;
import com.expedia.bookings.itin.confirmation.flight.factory.FlightItinConfirmationViewModelFactory;
import com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketViewModel;
import com.expedia.bookings.itin.confirmation.insuranceoptionality.ItinOptionalityViewModel;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.CheckoutHotelUpsellData;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerViewModel;
import com.expedia.bookings.itin.tripstore.data.AncillaryBookingError;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.DateTimeSource;
import com.expediagroup.egds.tokens.C18515R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightItinConfirmationViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BÖ\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\"0\u001d\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u001d\u00108\u001a\u0002072\f\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020:H\u0002¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020:H\u0002¢\u0006\u0004\b>\u0010<J\u000f\u0010?\u001a\u00020:H\u0002¢\u0006\u0004\b?\u0010<J\u0017\u0010B\u001a\u0002072\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u000207H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u000207H\u0016¢\u0006\u0004\bF\u0010EJ\u0017\u0010I\u001a\u0002072\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u000207H\u0016¢\u0006\u0004\bK\u0010EJ\u0011\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bM\u0010NR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010OR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010PR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010QR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010RR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010S\u001a\u0004\bT\u0010UR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010VR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010WR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010XR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010YR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010ZR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010[R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\\R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010]R/\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\"0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010^R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010_R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010`R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010aR\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010bR\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010cR\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010dR\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010eR(\u0010g\u001a\b\u0012\u0004\u0012\u0002070f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR&\u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020o0n0m8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010s¨\u0006t"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/flight/FlightItinConfirmationViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModel;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "repository", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "confirmationTracking", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "adapterViewModel", "Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", "celebratoryHeaderViewModel", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;", "productTitleViewModel", "Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;", "itineraryNumberTextViewModel", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationDividerViewModel;", "dividerViewModel", "", "Lcom/expedia/bookings/itin/confirmation/flight/FlightItinConfirmationTimingInfoViewModelImpl;", "timingsViewModels", "Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;", "pricingRewardsLinkViewModel", "Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;", "slimConfirmationTextViewModel", "Lcom/expedia/bookings/itin/confirmation/flight/failedSplitTicket/FailedSplitTicketViewModel;", "failedSplitTicketViewModel", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "dimenResource", "Lcom/expedia/bookings/itin/common/SpacingViewModel;", "spacingViewModelFactory", "Lcom/expedia/bookings/itin/confirmation/flight/factory/FlightItinConfirmationViewModelFactory;", "flightItinConfirmationViewModelFactory", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "viewItineraryRouter", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "tripsFeatureEligibilityChecker", "Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;", "itinEarnedMessagingViewModel", "Lcom/expedia/bookings/itin/confirmation/ancillaryError/ItinAncillaryErrorViewModel;", "itinAncillaryViewModel", "Lcom/expedia/bookings/itin/confirmation/insuranceoptionality/ItinOptionalityViewModel;", "itinOptionalityViewModel", "Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;", "itinConfirmationShareButtonViewModel", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationDividerViewModel;Ljava/util/List;Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;Lcom/expedia/bookings/itin/confirmation/flight/failedSplitTicket/FailedSplitTicketViewModel;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookings/itin/confirmation/flight/factory/FlightItinConfirmationViewModelFactory;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;Lcom/expedia/bookings/itin/confirmation/ancillaryError/ItinAncillaryErrorViewModel;Lcom/expedia/bookings/itin/confirmation/insuranceoptionality/ItinOptionalityViewModel;Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;)V", "", "", "viewModels", "", "addTimingViewModels", "(Ljava/util/List;)V", "", "shouldShowSlimConfirmation", "()Z", "isFailedSplitTicket", "isAncillaryErrorExist", "shouldShowEarnedMessaging", "Landroid/content/Context;", "context", "viewItinerary", "(Landroid/content/Context;)V", "trackViewItineraryClick", "()V", "updateAdapter", "Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "checkoutHotelUpsellData", "trackPageLoadComplete", "(Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;)V", "markPageLoadStarted", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "getItinObject", "()Lcom/expedia/bookings/itin/tripstore/data/Itin;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "getAdapterViewModel", "()Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;", "Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationDividerViewModel;", "Ljava/util/List;", "Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;", "Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;", "Lcom/expedia/bookings/itin/confirmation/flight/failedSplitTicket/FailedSplitTicketViewModel;", "Lkotlin/jvm/functions/Function1;", "Lcom/expedia/bookings/itin/confirmation/flight/factory/FlightItinConfirmationViewModelFactory;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;", "Lcom/expedia/bookings/itin/confirmation/ancillaryError/ItinAncillaryErrorViewModel;", "Lcom/expedia/bookings/itin/confirmation/insuranceoptionality/ItinOptionalityViewModel;", "Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;", "Lkotlin/Function0;", "finishActivityCallback", "Lkotlin/jvm/functions/Function0;", "getFinishActivityCallback", "()Lkotlin/jvm/functions/Function0;", "setFinishActivityCallback", "(Lkotlin/jvm/functions/Function0;)V", "Law3/d0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletResponse;", "walletFLow", "Law3/d0;", "getWalletFLow", "()Law3/d0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
/* loaded from: classes4.dex */
public final class FlightItinConfirmationViewModelImpl extends ItinConfirmationViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinConfirmationRecyclerViewAdapterViewModel adapterViewModel;

    @NotNull
    private final CelebratoryHeaderViewModel celebratoryHeaderViewModel;

    @NotNull
    private final ItinConfirmationTracking confirmationTracking;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final ItinConfirmationDividerViewModel dividerViewModel;

    @NotNull
    private final FailedSplitTicketViewModel failedSplitTicketViewModel;

    @NotNull
    private Function0<Unit> finishActivityCallback;

    @NotNull
    private final FlightItinConfirmationViewModelFactory flightItinConfirmationViewModelFactory;

    @NotNull
    private final ItinAncillaryErrorViewModel itinAncillaryViewModel;

    @NotNull
    private final ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel;

    @NotNull
    private final ItinConfirmationEarnedMessagingViewModel itinEarnedMessagingViewModel;

    @NotNull
    private final ItinOptionalityViewModel itinOptionalityViewModel;

    @NotNull
    private final ItineraryNumberTextViewModel itineraryNumberTextViewModel;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final ItinConfirmationPricingRewardsLinkViewModel pricingRewardsLinkViewModel;

    @NotNull
    private final ProductTitleViewModel productTitleViewModel;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private final ItinSlimConfirmationTextViewModel slimConfirmationTextViewModel;

    @NotNull
    private final Function1<Integer, SpacingViewModel> spacingViewModelFactory;

    @NotNull
    private final List<FlightItinConfirmationTimingInfoViewModelImpl> timingsViewModels;

    @NotNull
    private final TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker;

    @NotNull
    private final ItinConfirmationViewItineraryRouter viewItineraryRouter;

    @NotNull
    private final InterfaceC5595d0<EGResult<WalletResponse>> walletFLow;

    public FlightItinConfirmationViewModelImpl(@NotNull ItinConfirmationRepository repository, @NotNull ItinConfirmationTracking confirmationTracking, @NotNull PageUsableData pageUsableData, @NotNull DateTimeSource dateTimeSource, @NotNull ItinConfirmationRecyclerViewAdapterViewModel adapterViewModel, @NotNull CelebratoryHeaderViewModel celebratoryHeaderViewModel, @NotNull ProductTitleViewModel productTitleViewModel, @NotNull ItineraryNumberTextViewModel itineraryNumberTextViewModel, @NotNull ItinConfirmationDividerViewModel dividerViewModel, @NotNull List<FlightItinConfirmationTimingInfoViewModelImpl> timingsViewModels, @NotNull ItinConfirmationPricingRewardsLinkViewModel pricingRewardsLinkViewModel, @NotNull ItinSlimConfirmationTextViewModel slimConfirmationTextViewModel, @NotNull FailedSplitTicketViewModel failedSplitTicketViewModel, @NotNull Function1<Integer, SpacingViewModel> spacingViewModelFactory, @NotNull FlightItinConfirmationViewModelFactory flightItinConfirmationViewModelFactory, @NotNull ItinConfirmationViewItineraryRouter viewItineraryRouter, @NotNull TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, @NotNull ItinConfirmationEarnedMessagingViewModel itinEarnedMessagingViewModel, @NotNull ItinAncillaryErrorViewModel itinAncillaryViewModel, @NotNull ItinOptionalityViewModel itinOptionalityViewModel, @NotNull ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(confirmationTracking, "confirmationTracking");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(adapterViewModel, "adapterViewModel");
        Intrinsics.checkNotNullParameter(celebratoryHeaderViewModel, "celebratoryHeaderViewModel");
        Intrinsics.checkNotNullParameter(productTitleViewModel, "productTitleViewModel");
        Intrinsics.checkNotNullParameter(itineraryNumberTextViewModel, "itineraryNumberTextViewModel");
        Intrinsics.checkNotNullParameter(dividerViewModel, "dividerViewModel");
        Intrinsics.checkNotNullParameter(timingsViewModels, "timingsViewModels");
        Intrinsics.checkNotNullParameter(pricingRewardsLinkViewModel, "pricingRewardsLinkViewModel");
        Intrinsics.checkNotNullParameter(slimConfirmationTextViewModel, "slimConfirmationTextViewModel");
        Intrinsics.checkNotNullParameter(failedSplitTicketViewModel, "failedSplitTicketViewModel");
        Intrinsics.checkNotNullParameter(spacingViewModelFactory, "spacingViewModelFactory");
        Intrinsics.checkNotNullParameter(flightItinConfirmationViewModelFactory, "flightItinConfirmationViewModelFactory");
        Intrinsics.checkNotNullParameter(viewItineraryRouter, "viewItineraryRouter");
        Intrinsics.checkNotNullParameter(tripsFeatureEligibilityChecker, "tripsFeatureEligibilityChecker");
        Intrinsics.checkNotNullParameter(itinEarnedMessagingViewModel, "itinEarnedMessagingViewModel");
        Intrinsics.checkNotNullParameter(itinAncillaryViewModel, "itinAncillaryViewModel");
        Intrinsics.checkNotNullParameter(itinOptionalityViewModel, "itinOptionalityViewModel");
        Intrinsics.checkNotNullParameter(itinConfirmationShareButtonViewModel, "itinConfirmationShareButtonViewModel");
        this.repository = repository;
        this.confirmationTracking = confirmationTracking;
        this.pageUsableData = pageUsableData;
        this.dateTimeSource = dateTimeSource;
        this.adapterViewModel = adapterViewModel;
        this.celebratoryHeaderViewModel = celebratoryHeaderViewModel;
        this.productTitleViewModel = productTitleViewModel;
        this.itineraryNumberTextViewModel = itineraryNumberTextViewModel;
        this.dividerViewModel = dividerViewModel;
        this.timingsViewModels = timingsViewModels;
        this.pricingRewardsLinkViewModel = pricingRewardsLinkViewModel;
        this.slimConfirmationTextViewModel = slimConfirmationTextViewModel;
        this.failedSplitTicketViewModel = failedSplitTicketViewModel;
        this.spacingViewModelFactory = spacingViewModelFactory;
        this.flightItinConfirmationViewModelFactory = flightItinConfirmationViewModelFactory;
        this.viewItineraryRouter = viewItineraryRouter;
        this.tripsFeatureEligibilityChecker = tripsFeatureEligibilityChecker;
        this.itinEarnedMessagingViewModel = itinEarnedMessagingViewModel;
        this.itinAncillaryViewModel = itinAncillaryViewModel;
        this.itinOptionalityViewModel = itinOptionalityViewModel;
        this.itinConfirmationShareButtonViewModel = itinConfirmationShareButtonViewModel;
        this.finishActivityCallback = new Function0() { // from class: p63.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        this.walletFLow = C5609k0.m25715b(0, 0, null, 7, null);
    }

    private final void addTimingViewModels(List<Object> viewModels) {
        if (this.timingsViewModels.isEmpty()) {
            return;
        }
        viewModels.addAll(this.timingsViewModels);
        viewModels.add(this.dividerViewModel);
        viewModels.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__3x)));
    }

    private final boolean isAncillaryErrorExist() {
        Itin itin = this.repository.getItin();
        List<AncillaryBookingError> ancillaryBookingErrors = itin != null ? itin.getAncillaryBookingErrors() : null;
        return !(ancillaryBookingErrors == null || ancillaryBookingErrors.isEmpty());
    }

    private final boolean isFailedSplitTicket() {
        Itin itin = this.repository.getItin();
        return (itin != null ? itin.getBookingStatus() : null) == BookingStatus.PARTIALLY_FAILED;
    }

    private final boolean shouldShowEarnedMessaging() {
        return this.tripsFeatureEligibilityChecker.shouldShowEarnedMessaging(this.repository.getItin());
    }

    private final boolean shouldShowSlimConfirmation() {
        return this.repository.getItin() == null;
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
        String loadTimeInSeconds = this.pageUsableData.getLoadTimeInSeconds();
        if (shouldShowSlimConfirmation()) {
            this.confirmationTracking.trackSlimConfirmationPageLoad(loadTimeInSeconds);
        } else {
            this.confirmationTracking.trackFlightConfirmationPageLoad(this.repository.getFolder(), this.repository.getItin(), loadTimeInSeconds);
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
            if (!isAncillaryErrorExist()) {
                arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__2x)));
            }
        }
        if (isAncillaryErrorExist()) {
            arrayList.add(this.itinAncillaryViewModel);
        }
        arrayList.add(this.celebratoryHeaderViewModel);
        if (shouldShowSlimConfirmation()) {
            arrayList.add(this.slimConfirmationTextViewModel);
        } else {
            if (isFailedSplitTicket()) {
                arrayList.add(this.failedSplitTicketViewModel);
            }
            arrayList.add(this.productTitleViewModel);
            arrayList.add(this.itineraryNumberTextViewModel);
            ImageChevronBannerViewModel airAttachBannerViewModel = this.flightItinConfirmationViewModelFactory.getAirAttachBannerViewModel();
            if (airAttachBannerViewModel != null) {
                arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__3x)));
                arrayList.add(airAttachBannerViewModel);
                arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__3x)));
                this.confirmationTracking.trackAirAttachShown();
            } else {
                arrayList.add(this.dividerViewModel);
            }
            addTimingViewModels(arrayList);
            if (shouldShowEarnedMessaging()) {
                arrayList.add(this.itinEarnedMessagingViewModel);
                arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__3x)));
            }
            arrayList.add(this.pricingRewardsLinkViewModel);
            ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel = this.itinConfirmationShareButtonViewModel;
            Itin itin = this.repository.getItin();
            String tripId = itin != null ? itin.getTripId() : null;
            if (tripId == null) {
                tripId = "";
            }
            if (itinConfirmationShareButtonViewModel.shouldShowShareItineraryButton(tripId)) {
                arrayList.add(this.itinConfirmationShareButtonViewModel);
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

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    @NotNull
    public InterfaceC5595d0<EGResult<WalletResponse>> getWalletFLow() {
        return this.walletFLow;
    }
}
