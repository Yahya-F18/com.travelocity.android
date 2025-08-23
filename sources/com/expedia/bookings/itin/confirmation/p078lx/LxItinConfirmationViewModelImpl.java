package com.expedia.bookings.itin.confirmation.p078lx;

import android.content.Context;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.common.SpacingViewModel;
import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationDividerViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinSlimConfirmationTextViewModel;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse;
import com.expedia.bookings.itin.confirmation.earnedmessaging.ItinConfirmationEarnedMessagingViewModel;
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
import com.expedia.bookings.platformfeatures.result.EGResult;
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

/* compiled from: LxItinConfirmationViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B²\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0010\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010-J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u000201H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000201H\u0016¢\u0006\u0004\b6\u00105J\u0017\u00109\u001a\u0002012\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000201H\u0016¢\u0006\u0004\b;\u00105J\u0011\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010AR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010ER\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010FR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010GR/\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010HR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010IR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010JR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010KR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010LR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010MR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010NR\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010OR\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010PR\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010QR(\u0010S\u001a\b\u0012\u0004\u0012\u0002010R8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR&\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0Z0Y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_¨\u0006`"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/lx/LxItinConfirmationViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModel;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "repository", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "confirmationTracking", "Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", "celebratoryHeaderViewModel", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "adapterViewModel", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;", "lxProductTitleViewModel", "Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;", "lxItineraryNumberTextViewModel", "Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;", "lxPricingRewardsViewModel", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "dimenResource", "Lcom/expedia/bookings/itin/common/SpacingViewModel;", "spacingViewModelFactory", "Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;", "timingInfoViewModel", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationDividerViewModel;", "dividerViewModel", "Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;", "slimConfirmationTextViewModel", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "viewItineraryRouter", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "tripsFeatureEligibilityChecker", "Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;", "itinEarnedMessagingViewModel", "Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;", "itinConfirmationShareButtonViewModel", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationDividerViewModel;Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;)V", "", "shouldShowSlimConfirmation", "()Z", "shouldShowEarnedMessaging", "Landroid/content/Context;", "context", "", "viewItinerary", "(Landroid/content/Context;)V", "trackViewItineraryClick", "()V", "updateAdapter", "Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "checkoutHotelUpsellData", "trackPageLoadComplete", "(Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;)V", "markPageLoadStarted", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "getItinObject", "()Lcom/expedia/bookings/itin/tripstore/data/Itin;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "getAdapterViewModel", "()Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;", "Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;", "Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;", "Lkotlin/jvm/functions/Function1;", "Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationDividerViewModel;", "Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "Lcom/expedia/bookings/itin/confirmation/earnedmessaging/ItinConfirmationEarnedMessagingViewModel;", "Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;", "Lkotlin/Function0;", "finishActivityCallback", "Lkotlin/jvm/functions/Function0;", "getFinishActivityCallback", "()Lkotlin/jvm/functions/Function0;", "setFinishActivityCallback", "(Lkotlin/jvm/functions/Function0;)V", "Law3/d0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletResponse;", "walletFLow", "Law3/d0;", "getWalletFLow", "()Law3/d0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
/* loaded from: classes4.dex */
public final class LxItinConfirmationViewModelImpl extends ItinConfirmationViewModel {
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
    private Function0<Unit> finishActivityCallback;

    @NotNull
    private final ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel;

    @NotNull
    private final ItinConfirmationEarnedMessagingViewModel itinEarnedMessagingViewModel;

    @NotNull
    private final ItineraryNumberTextViewModel lxItineraryNumberTextViewModel;

    @NotNull
    private final ItinConfirmationPricingRewardsLinkViewModel lxPricingRewardsViewModel;

    @NotNull
    private final ProductTitleViewModel lxProductTitleViewModel;

    @NotNull
    private final PageUsableData pageUsableData;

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
    private final ItinConfirmationViewItineraryRouter viewItineraryRouter;

    @NotNull
    private final InterfaceC5595d0<EGResult<WalletResponse>> walletFLow;

    public LxItinConfirmationViewModelImpl(@NotNull ItinConfirmationRepository repository, @NotNull ItinConfirmationTracking confirmationTracking, @NotNull CelebratoryHeaderViewModel celebratoryHeaderViewModel, @NotNull ItinConfirmationRecyclerViewAdapterViewModel adapterViewModel, @NotNull ProductTitleViewModel lxProductTitleViewModel, @NotNull ItineraryNumberTextViewModel lxItineraryNumberTextViewModel, @NotNull ItinConfirmationPricingRewardsLinkViewModel lxPricingRewardsViewModel, @NotNull Function1<Integer, SpacingViewModel> spacingViewModelFactory, @NotNull ItinConfirmationTimingInfoViewModel timingInfoViewModel, @NotNull ItinConfirmationDividerViewModel dividerViewModel, @NotNull ItinSlimConfirmationTextViewModel slimConfirmationTextViewModel, @NotNull DateTimeSource dateTimeSource, @NotNull PageUsableData pageUsableData, @NotNull ItinConfirmationViewItineraryRouter viewItineraryRouter, @NotNull TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, @NotNull ItinConfirmationEarnedMessagingViewModel itinEarnedMessagingViewModel, @NotNull ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(confirmationTracking, "confirmationTracking");
        Intrinsics.checkNotNullParameter(celebratoryHeaderViewModel, "celebratoryHeaderViewModel");
        Intrinsics.checkNotNullParameter(adapterViewModel, "adapterViewModel");
        Intrinsics.checkNotNullParameter(lxProductTitleViewModel, "lxProductTitleViewModel");
        Intrinsics.checkNotNullParameter(lxItineraryNumberTextViewModel, "lxItineraryNumberTextViewModel");
        Intrinsics.checkNotNullParameter(lxPricingRewardsViewModel, "lxPricingRewardsViewModel");
        Intrinsics.checkNotNullParameter(spacingViewModelFactory, "spacingViewModelFactory");
        Intrinsics.checkNotNullParameter(timingInfoViewModel, "timingInfoViewModel");
        Intrinsics.checkNotNullParameter(dividerViewModel, "dividerViewModel");
        Intrinsics.checkNotNullParameter(slimConfirmationTextViewModel, "slimConfirmationTextViewModel");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(viewItineraryRouter, "viewItineraryRouter");
        Intrinsics.checkNotNullParameter(tripsFeatureEligibilityChecker, "tripsFeatureEligibilityChecker");
        Intrinsics.checkNotNullParameter(itinEarnedMessagingViewModel, "itinEarnedMessagingViewModel");
        Intrinsics.checkNotNullParameter(itinConfirmationShareButtonViewModel, "itinConfirmationShareButtonViewModel");
        this.repository = repository;
        this.confirmationTracking = confirmationTracking;
        this.celebratoryHeaderViewModel = celebratoryHeaderViewModel;
        this.adapterViewModel = adapterViewModel;
        this.lxProductTitleViewModel = lxProductTitleViewModel;
        this.lxItineraryNumberTextViewModel = lxItineraryNumberTextViewModel;
        this.lxPricingRewardsViewModel = lxPricingRewardsViewModel;
        this.spacingViewModelFactory = spacingViewModelFactory;
        this.timingInfoViewModel = timingInfoViewModel;
        this.dividerViewModel = dividerViewModel;
        this.slimConfirmationTextViewModel = slimConfirmationTextViewModel;
        this.dateTimeSource = dateTimeSource;
        this.pageUsableData = pageUsableData;
        this.viewItineraryRouter = viewItineraryRouter;
        this.tripsFeatureEligibilityChecker = tripsFeatureEligibilityChecker;
        this.itinEarnedMessagingViewModel = itinEarnedMessagingViewModel;
        this.itinConfirmationShareButtonViewModel = itinConfirmationShareButtonViewModel;
        this.finishActivityCallback = new Function0() { // from class: com.expedia.bookings.itin.confirmation.lx.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        this.walletFLow = C5609k0.m25715b(0, 0, null, 7, null);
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
        if (shouldShowSlimConfirmation()) {
            this.confirmationTracking.trackSlimConfirmationPageLoad(this.pageUsableData.getLoadTimeInSeconds());
        } else {
            this.confirmationTracking.trackLxConfirmationPageLoad(this.repository.getItin(), this.pageUsableData.getLoadTimeInSeconds());
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void trackViewItineraryClick() {
        this.confirmationTracking.trackViewItineraryClick();
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void updateAdapter() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.celebratoryHeaderViewModel);
        if (shouldShowSlimConfirmation()) {
            arrayList.add(this.slimConfirmationTextViewModel);
        } else {
            arrayList.add(this.lxProductTitleViewModel);
            arrayList.add(this.lxItineraryNumberTextViewModel);
            arrayList.add(this.dividerViewModel);
            arrayList.add(this.timingInfoViewModel);
            arrayList.add(this.dividerViewModel);
            arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__3x)));
            if (shouldShowEarnedMessaging()) {
                arrayList.add(this.itinEarnedMessagingViewModel);
                arrayList.add(this.spacingViewModelFactory.invoke(Integer.valueOf(C18515R.dimen.spacing__3x)));
            }
            arrayList.add(this.lxPricingRewardsViewModel);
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
