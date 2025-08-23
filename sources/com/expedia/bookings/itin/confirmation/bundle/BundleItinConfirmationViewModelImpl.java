package com.expedia.bookings.itin.confirmation.bundle;

import android.content.Context;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModelFactory;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.CheckoutHotelUpsellData;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.DateTimeSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BundleItinConfirmationViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010\u0016J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010-R(\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140.8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R&\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020706058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006<"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/bundle/BundleItinConfirmationViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModel;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "adapterViewModel", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "confirmationTracking", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "repository", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModelFactory;", "itinConfirmationViewModelFactory", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "eligibilityChecker", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "viewItineraryRouter", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModelFactory;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;)V", "", "updateAdapter", "()V", "Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "checkoutHotelUpsellData", "trackPageLoadComplete", "(Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;)V", "markPageLoadStarted", "Landroid/content/Context;", "context", "viewItinerary", "(Landroid/content/Context;)V", "trackViewItineraryClick", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "getItinObject", "()Lcom/expedia/bookings/itin/tripstore/data/Itin;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "getAdapterViewModel", "()Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModelFactory;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "Lkotlin/Function0;", "finishActivityCallback", "Lkotlin/jvm/functions/Function0;", "getFinishActivityCallback", "()Lkotlin/jvm/functions/Function0;", "setFinishActivityCallback", "(Lkotlin/jvm/functions/Function0;)V", "Law3/d0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletResponse;", "walletFLow", "Law3/d0;", "getWalletFLow", "()Law3/d0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BundleItinConfirmationViewModelImpl extends ItinConfirmationViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinConfirmationRecyclerViewAdapterViewModel adapterViewModel;

    @NotNull
    private final ItinConfirmationTracking confirmationTracking;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final TripsFeatureEligibilityChecker eligibilityChecker;

    @NotNull
    private Function0<Unit> finishActivityCallback;

    @NotNull
    private final ItinConfirmationViewModelFactory itinConfirmationViewModelFactory;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private final ItinConfirmationViewItineraryRouter viewItineraryRouter;

    @NotNull
    private final InterfaceC5595d0<EGResult<WalletResponse>> walletFLow;

    public BundleItinConfirmationViewModelImpl(@NotNull ItinConfirmationRecyclerViewAdapterViewModel adapterViewModel, @NotNull ItinConfirmationTracking confirmationTracking, @NotNull ItinConfirmationRepository repository, @NotNull ItinConfirmationViewModelFactory itinConfirmationViewModelFactory, @NotNull PageUsableData pageUsableData, @NotNull DateTimeSource dateTimeSource, @NotNull TripsFeatureEligibilityChecker eligibilityChecker, @NotNull ItinConfirmationViewItineraryRouter viewItineraryRouter) {
        Intrinsics.checkNotNullParameter(adapterViewModel, "adapterViewModel");
        Intrinsics.checkNotNullParameter(confirmationTracking, "confirmationTracking");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(itinConfirmationViewModelFactory, "itinConfirmationViewModelFactory");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(eligibilityChecker, "eligibilityChecker");
        Intrinsics.checkNotNullParameter(viewItineraryRouter, "viewItineraryRouter");
        this.adapterViewModel = adapterViewModel;
        this.confirmationTracking = confirmationTracking;
        this.repository = repository;
        this.itinConfirmationViewModelFactory = itinConfirmationViewModelFactory;
        this.pageUsableData = pageUsableData;
        this.dateTimeSource = dateTimeSource;
        this.eligibilityChecker = eligibilityChecker;
        this.viewItineraryRouter = viewItineraryRouter;
        this.finishActivityCallback = new Function0() { // from class: o63.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        this.walletFLow = C5609k0.m25715b(0, 0, null, 7, null);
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
        Itin itin = this.repository.getItin();
        if (itin == null) {
            this.confirmationTracking.trackSlimConfirmationPageLoad(loadTimeInSeconds);
        } else {
            this.confirmationTracking.trackBundleConfirmationPageLoad(itin, loadTimeInSeconds);
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void trackViewItineraryClick() {
        this.confirmationTracking.trackViewItineraryClick();
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void updateAdapter() {
        getAdapterViewModel().getUpdateListItems().invoke(this.itinConfirmationViewModelFactory.createAndGetViewModels());
        Itin itin = this.repository.getItin();
        if (itin == null || !this.eligibilityChecker.shouldShowCarsXSell(itin)) {
            return;
        }
        this.confirmationTracking.trackCarsCrossSellShown();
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
