package com.expedia.bookings.itin.confirmation.common;

import android.content.Context;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderViewModel;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.CheckoutHotelUpsellData;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.DateTimeSource;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinSlimConfirmationViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u0018J\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010)R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010*R(\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140+8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R&\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020403028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationViewModel;", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "confirmationTracking", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "adapterViewModel", "Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", "celebratoryHeaderViewModel", "Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;", "slimConfirmationTextViewModel", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "viewItineraryRouter", "<init>", "(Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;)V", "Landroid/content/Context;", "context", "", "viewItinerary", "(Landroid/content/Context;)V", "trackViewItineraryClick", "()V", "updateAdapter", "Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "checkoutHotelUpsellData", "trackPageLoadComplete", "(Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;)V", "markPageLoadStarted", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "getItinObject", "()Lcom/expedia/bookings/itin/tripstore/data/Itin;", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "getAdapterViewModel", "()Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", "Lcom/expedia/bookings/itin/confirmation/common/ItinSlimConfirmationTextViewModel;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationViewItineraryRouter;", "Lkotlin/Function0;", "finishActivityCallback", "Lkotlin/jvm/functions/Function0;", "getFinishActivityCallback", "()Lkotlin/jvm/functions/Function0;", "setFinishActivityCallback", "(Lkotlin/jvm/functions/Function0;)V", "Law3/d0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletResponse;", "walletFLow", "Law3/d0;", "getWalletFLow", "()Law3/d0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinSlimConfirmationViewModelImpl extends ItinConfirmationViewModel {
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
    private Function0<Unit> finishActivityCallback;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final ItinSlimConfirmationTextViewModel slimConfirmationTextViewModel;

    @NotNull
    private final ItinConfirmationViewItineraryRouter viewItineraryRouter;

    @NotNull
    private final InterfaceC5595d0<EGResult<WalletResponse>> walletFLow;

    public ItinSlimConfirmationViewModelImpl(@NotNull ItinConfirmationTracking confirmationTracking, @NotNull PageUsableData pageUsableData, @NotNull DateTimeSource dateTimeSource, @NotNull ItinConfirmationRecyclerViewAdapterViewModel adapterViewModel, @NotNull CelebratoryHeaderViewModel celebratoryHeaderViewModel, @NotNull ItinSlimConfirmationTextViewModel slimConfirmationTextViewModel, @NotNull ItinConfirmationViewItineraryRouter viewItineraryRouter) {
        Intrinsics.checkNotNullParameter(confirmationTracking, "confirmationTracking");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(adapterViewModel, "adapterViewModel");
        Intrinsics.checkNotNullParameter(celebratoryHeaderViewModel, "celebratoryHeaderViewModel");
        Intrinsics.checkNotNullParameter(slimConfirmationTextViewModel, "slimConfirmationTextViewModel");
        Intrinsics.checkNotNullParameter(viewItineraryRouter, "viewItineraryRouter");
        this.confirmationTracking = confirmationTracking;
        this.pageUsableData = pageUsableData;
        this.dateTimeSource = dateTimeSource;
        this.adapterViewModel = adapterViewModel;
        this.celebratoryHeaderViewModel = celebratoryHeaderViewModel;
        this.slimConfirmationTextViewModel = slimConfirmationTextViewModel;
        this.viewItineraryRouter = viewItineraryRouter;
        this.finishActivityCallback = new Function0() { // from class: com.expedia.bookings.itin.confirmation.common.x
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
        return null;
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
        this.confirmationTracking.trackSlimConfirmationPageLoad(this.pageUsableData.getLoadTimeInSeconds());
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void trackViewItineraryClick() {
        this.confirmationTracking.trackViewItineraryClick();
    }

    @Override // com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModel
    public void updateAdapter() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.celebratoryHeaderViewModel);
        arrayList.add(this.slimConfirmationTextViewModel);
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
