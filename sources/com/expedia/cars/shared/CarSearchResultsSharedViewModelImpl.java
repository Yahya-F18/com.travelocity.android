package com.expedia.cars.shared;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.carfeedback.FeedbackResponseStatus;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.Map;
import kb2.C39129y1;
import kb2.TripsSaveItemVM;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PrimaryCarCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import md0.mt0;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import s30.TripsSaveItem;

/* compiled from: CarSearchResultsSharedViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020 0#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lcom/expedia/cars/shared/CarSearchResultsSharedViewModelImpl;", "Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lmd0/wv2;", "primaryCarCriteriaInput", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lzj/cb;", "shoppingSortAndFilters", "", "fetchResults", "", "setSearchCriteria", "(Lmd0/wv2;Lmd0/ge3;Lzj/cb;Z)V", "Lcom/expedia/cars/carfeedback/FeedbackResponseStatus;", "feedBackResponseStatus", "updateCSRFeedbackState", "(Lcom/expedia/cars/carfeedback/FeedbackResponseStatus;)V", "Ls30/zj;", "tripsSaveItem", "Lkb2/s1;", "getTripsSaveItemVM", "(Ls30/zj;)Lkb2/s1;", "updateTripSaveItemVM", "(Ls30/zj;)V", "arePointsApplied", "togglePoints", "(Z)V", "Law3/e0;", "Lcom/expedia/cars/shared/CarSearchResultsSharedState;", "_viewState", "Law3/e0;", "Law3/s0;", "getViewState", "()Law3/s0;", "viewState", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarSearchResultsSharedViewModelImpl implements CarSearchResultsSharedViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<CarSearchResultsSharedState> _viewState;

    public CarSearchResultsSharedViewModelImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this._viewState = C5629u0.m25784a(new CarSearchResultsSharedState(null, null, null, false, null, !TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.CAR_ONE_KEY_SRP_DEFAULT_TOGGLE_OFF, false, 2, null), null, 95, null));
    }

    @Override // com.expedia.cars.shared.CarSearchResultsSharedViewModel
    @NotNull
    public TripsSaveItemVM getTripsSaveItemVM(@NotNull TripsSaveItem tripsSaveItem) {
        Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
        Map<String, TripsSaveItemVM> tripsSaveItemVmMap = this._viewState.getValue().getTripsSaveItemVmMap();
        String itemId = tripsSaveItem.getItemId();
        TripsSaveItemVM tripsSaveItemVMM116910n = tripsSaveItemVmMap.get(itemId);
        if (tripsSaveItemVMM116910n == null) {
            tripsSaveItemVMM116910n = C39129y1.m116910n(tripsSaveItem, mt0.f195966h);
            tripsSaveItemVmMap.put(itemId, tripsSaveItemVMM116910n);
        }
        return tripsSaveItemVMM116910n;
    }

    @Override // com.expedia.cars.shared.CarSearchResultsSharedViewModel
    @NotNull
    public InterfaceC5625s0<CarSearchResultsSharedState> getViewState() {
        return this._viewState;
    }

    @Override // com.expedia.cars.shared.CarSearchResultsSharedViewModel
    public void setSearchCriteria(PrimaryCarCriteriaInput primaryCarCriteriaInput, @NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, boolean fetchResults) {
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
        InterfaceC5597e0<CarSearchResultsSharedState> interfaceC5597e0 = this._viewState;
        CarSearchResultsSharedState value = getViewState().getValue();
        if (primaryCarCriteriaInput == null) {
            primaryCarCriteriaInput = getViewState().getValue().getPrimaryCarCriteriaInput();
        }
        PrimaryCarCriteriaInput primaryCarCriteriaInput2 = primaryCarCriteriaInput;
        if (shoppingSortAndFilters == null) {
            shoppingSortAndFilters = getViewState().getValue().getSortAndFilters();
        }
        interfaceC5597e0.setValue(CarSearchResultsSharedState.copy$default(value, shoppingSearchCriteriaInput, primaryCarCriteriaInput2, shoppingSortAndFilters, fetchResults, FeedbackResponseStatus.START, false, null, 96, null));
    }

    @Override // com.expedia.cars.shared.CarSearchResultsSharedViewModel
    public void togglePoints(boolean arePointsApplied) {
        this._viewState.setValue(CarSearchResultsSharedState.copy$default(getViewState().getValue(), null, null, null, false, null, arePointsApplied, null, 95, null));
    }

    @Override // com.expedia.cars.shared.CarSearchResultsSharedViewModel
    public void updateCSRFeedbackState(@NotNull FeedbackResponseStatus feedBackResponseStatus) {
        Intrinsics.checkNotNullParameter(feedBackResponseStatus, "feedBackResponseStatus");
        this._viewState.setValue(CarSearchResultsSharedState.copy$default(getViewState().getValue(), null, null, null, false, feedBackResponseStatus, false, null, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, null));
    }

    @Override // com.expedia.cars.shared.CarSearchResultsSharedViewModel
    public void updateTripSaveItemVM(@NotNull TripsSaveItem tripsSaveItem) {
        Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
        this._viewState.getValue().getTripsSaveItemVmMap().put(tripsSaveItem.getItemId(), C39129y1.m116910n(tripsSaveItem, mt0.f195966h));
    }
}
