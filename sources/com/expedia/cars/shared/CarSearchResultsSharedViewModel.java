package com.expedia.cars.shared;

import aw3.InterfaceC5625s0;
import com.expedia.cars.carfeedback.FeedbackResponseStatus;
import kb2.TripsSaveItemVM;
import kotlin.Metadata;
import md0.PrimaryCarCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import s30.TripsSaveItem;

/* compiled from: CarSearchResultsSharedViewModel.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J9\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "", "Lmd0/wv2;", "primaryCarCriteriaInput", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lzj/cb;", "shoppingSortAndFilters", "", "fetchResults", "", "setSearchCriteria", "(Lmd0/wv2;Lmd0/ge3;Lzj/cb;Z)V", "arePointsApplied", "togglePoints", "(Z)V", "Lcom/expedia/cars/carfeedback/FeedbackResponseStatus;", "feedBackResponseStatus", "updateCSRFeedbackState", "(Lcom/expedia/cars/carfeedback/FeedbackResponseStatus;)V", "Ls30/zj;", "tripsSaveItem", "Lkb2/s1;", "getTripsSaveItemVM", "(Ls30/zj;)Lkb2/s1;", "updateTripSaveItemVM", "(Ls30/zj;)V", "Law3/s0;", "Lcom/expedia/cars/shared/CarSearchResultsSharedState;", "getViewState", "()Law3/s0;", "viewState", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CarSearchResultsSharedViewModel {

    /* compiled from: CarSearchResultsSharedViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void setSearchCriteria$default(CarSearchResultsSharedViewModel carSearchResultsSharedViewModel, PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters c87538cb, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSearchCriteria");
            }
            if ((i14 & 1) != 0) {
                primaryCarCriteriaInput = null;
            }
            if ((i14 & 4) != 0) {
                c87538cb = null;
            }
            if ((i14 & 8) != 0) {
                z14 = false;
            }
            carSearchResultsSharedViewModel.setSearchCriteria(primaryCarCriteriaInput, shoppingSearchCriteriaInput, c87538cb, z14);
        }
    }

    @NotNull
    TripsSaveItemVM getTripsSaveItemVM(@NotNull TripsSaveItem tripsSaveItem);

    @NotNull
    InterfaceC5625s0<CarSearchResultsSharedState> getViewState();

    void setSearchCriteria(PrimaryCarCriteriaInput primaryCarCriteriaInput, @NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, boolean fetchResults);

    void togglePoints(boolean arePointsApplied);

    void updateCSRFeedbackState(@NotNull FeedbackResponseStatus feedBackResponseStatus);

    void updateTripSaveItemVM(@NotNull TripsSaveItem tripsSaveItem);
}
