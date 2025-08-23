package com.expedia.cars.shared;

import com.expedia.cars.carfeedback.FeedbackResponseStatus;
import java.util.LinkedHashMap;
import java.util.Map;
import kb2.TripsSaveItemVM;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.PrimaryCarCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;

/* compiled from: CarSearchResultsSharedState.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJh\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b3\u0010\u001cR\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b\f\u0010\u001aR#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0006¢\u0006\f\n\u0004\b\u0010\u00104\u001a\u0004\b5\u0010\u001f¨\u00066"}, m122960d2 = {"Lcom/expedia/cars/shared/CarSearchResultsSharedState;", "", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lmd0/wv2;", "primaryCarCriteriaInput", "Lzj/cb;", "sortAndFilters", "", "fetchResults", "Lcom/expedia/cars/carfeedback/FeedbackResponseStatus;", "feedBackResponseState", "isPointsApplied", "", "", "Lkb2/s1;", "tripsSaveItemVmMap", "<init>", "(Lmd0/ge3;Lmd0/wv2;Lzj/cb;ZLcom/expedia/cars/carfeedback/FeedbackResponseStatus;ZLjava/util/Map;)V", "component1", "()Lmd0/ge3;", "component2", "()Lmd0/wv2;", "component3", "()Lzj/cb;", "component4", "()Z", "component5", "()Lcom/expedia/cars/carfeedback/FeedbackResponseStatus;", "component6", "component7", "()Ljava/util/Map;", "copy", "(Lmd0/ge3;Lmd0/wv2;Lzj/cb;ZLcom/expedia/cars/carfeedback/FeedbackResponseStatus;ZLjava/util/Map;)Lcom/expedia/cars/shared/CarSearchResultsSharedState;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "Lmd0/wv2;", "getPrimaryCarCriteriaInput", "Lzj/cb;", "getSortAndFilters", "Z", "getFetchResults", "Lcom/expedia/cars/carfeedback/FeedbackResponseStatus;", "getFeedBackResponseState", "Ljava/util/Map;", "getTripsSaveItemVmMap", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarSearchResultsSharedState {
    public static final int $stable = 0;

    @NotNull
    private final FeedbackResponseStatus feedBackResponseState;
    private final boolean fetchResults;
    private final boolean isPointsApplied;
    private final PrimaryCarCriteriaInput primaryCarCriteriaInput;
    private final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;
    private final ShoppingSortAndFilters sortAndFilters;

    @NotNull
    private final Map<String, TripsSaveItemVM> tripsSaveItemVmMap;

    public CarSearchResultsSharedState() {
        this(null, null, null, false, null, false, null, 127, null);
    }

    public static /* synthetic */ CarSearchResultsSharedState copy$default(CarSearchResultsSharedState carSearchResultsSharedState, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, boolean z14, FeedbackResponseStatus feedbackResponseStatus, boolean z15, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            shoppingSearchCriteriaInput = carSearchResultsSharedState.shoppingSearchCriteriaInput;
        }
        if ((i14 & 2) != 0) {
            primaryCarCriteriaInput = carSearchResultsSharedState.primaryCarCriteriaInput;
        }
        if ((i14 & 4) != 0) {
            shoppingSortAndFilters = carSearchResultsSharedState.sortAndFilters;
        }
        if ((i14 & 8) != 0) {
            z14 = carSearchResultsSharedState.fetchResults;
        }
        if ((i14 & 16) != 0) {
            feedbackResponseStatus = carSearchResultsSharedState.feedBackResponseState;
        }
        if ((i14 & 32) != 0) {
            z15 = carSearchResultsSharedState.isPointsApplied;
        }
        if ((i14 & 64) != 0) {
            map = carSearchResultsSharedState.tripsSaveItemVmMap;
        }
        boolean z16 = z15;
        Map map2 = map;
        FeedbackResponseStatus feedbackResponseStatus2 = feedbackResponseStatus;
        ShoppingSortAndFilters shoppingSortAndFilters2 = shoppingSortAndFilters;
        return carSearchResultsSharedState.copy(shoppingSearchCriteriaInput, primaryCarCriteriaInput, shoppingSortAndFilters2, z14, feedbackResponseStatus2, z16, map2);
    }

    /* renamed from: component1, reason: from getter */
    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    /* renamed from: component2, reason: from getter */
    public final PrimaryCarCriteriaInput getPrimaryCarCriteriaInput() {
        return this.primaryCarCriteriaInput;
    }

    /* renamed from: component3, reason: from getter */
    public final ShoppingSortAndFilters getSortAndFilters() {
        return this.sortAndFilters;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getFetchResults() {
        return this.fetchResults;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final FeedbackResponseStatus getFeedBackResponseState() {
        return this.feedBackResponseState;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsPointsApplied() {
        return this.isPointsApplied;
    }

    @NotNull
    public final Map<String, TripsSaveItemVM> component7() {
        return this.tripsSaveItemVmMap;
    }

    @NotNull
    public final CarSearchResultsSharedState copy(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSortAndFilters sortAndFilters, boolean fetchResults, @NotNull FeedbackResponseStatus feedBackResponseState, boolean isPointsApplied, @NotNull Map<String, TripsSaveItemVM> tripsSaveItemVmMap) {
        Intrinsics.checkNotNullParameter(feedBackResponseState, "feedBackResponseState");
        Intrinsics.checkNotNullParameter(tripsSaveItemVmMap, "tripsSaveItemVmMap");
        return new CarSearchResultsSharedState(shoppingSearchCriteriaInput, primaryCarCriteriaInput, sortAndFilters, fetchResults, feedBackResponseState, isPointsApplied, tripsSaveItemVmMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarSearchResultsSharedState)) {
            return false;
        }
        CarSearchResultsSharedState carSearchResultsSharedState = (CarSearchResultsSharedState) other;
        return Intrinsics.m123810e(this.shoppingSearchCriteriaInput, carSearchResultsSharedState.shoppingSearchCriteriaInput) && Intrinsics.m123810e(this.primaryCarCriteriaInput, carSearchResultsSharedState.primaryCarCriteriaInput) && Intrinsics.m123810e(this.sortAndFilters, carSearchResultsSharedState.sortAndFilters) && this.fetchResults == carSearchResultsSharedState.fetchResults && this.feedBackResponseState == carSearchResultsSharedState.feedBackResponseState && this.isPointsApplied == carSearchResultsSharedState.isPointsApplied && Intrinsics.m123810e(this.tripsSaveItemVmMap, carSearchResultsSharedState.tripsSaveItemVmMap);
    }

    @NotNull
    public final FeedbackResponseStatus getFeedBackResponseState() {
        return this.feedBackResponseState;
    }

    public final boolean getFetchResults() {
        return this.fetchResults;
    }

    public final PrimaryCarCriteriaInput getPrimaryCarCriteriaInput() {
        return this.primaryCarCriteriaInput;
    }

    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    public final ShoppingSortAndFilters getSortAndFilters() {
        return this.sortAndFilters;
    }

    @NotNull
    public final Map<String, TripsSaveItemVM> getTripsSaveItemVmMap() {
        return this.tripsSaveItemVmMap;
    }

    public int hashCode() {
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.shoppingSearchCriteriaInput;
        int iHashCode = (shoppingSearchCriteriaInput == null ? 0 : shoppingSearchCriteriaInput.hashCode()) * 31;
        PrimaryCarCriteriaInput primaryCarCriteriaInput = this.primaryCarCriteriaInput;
        int iHashCode2 = (iHashCode + (primaryCarCriteriaInput == null ? 0 : primaryCarCriteriaInput.hashCode())) * 31;
        ShoppingSortAndFilters shoppingSortAndFilters = this.sortAndFilters;
        return ((((((((iHashCode2 + (shoppingSortAndFilters != null ? shoppingSortAndFilters.hashCode() : 0)) * 31) + Boolean.hashCode(this.fetchResults)) * 31) + this.feedBackResponseState.hashCode()) * 31) + Boolean.hashCode(this.isPointsApplied)) * 31) + this.tripsSaveItemVmMap.hashCode();
    }

    public final boolean isPointsApplied() {
        return this.isPointsApplied;
    }

    @NotNull
    public String toString() {
        return "CarSearchResultsSharedState(shoppingSearchCriteriaInput=" + this.shoppingSearchCriteriaInput + ", primaryCarCriteriaInput=" + this.primaryCarCriteriaInput + ", sortAndFilters=" + this.sortAndFilters + ", fetchResults=" + this.fetchResults + ", feedBackResponseState=" + this.feedBackResponseState + ", isPointsApplied=" + this.isPointsApplied + ", tripsSaveItemVmMap=" + this.tripsSaveItemVmMap + ")";
    }

    public CarSearchResultsSharedState(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, boolean z14, @NotNull FeedbackResponseStatus feedBackResponseState, boolean z15, @NotNull Map<String, TripsSaveItemVM> tripsSaveItemVmMap) {
        Intrinsics.checkNotNullParameter(feedBackResponseState, "feedBackResponseState");
        Intrinsics.checkNotNullParameter(tripsSaveItemVmMap, "tripsSaveItemVmMap");
        this.shoppingSearchCriteriaInput = shoppingSearchCriteriaInput;
        this.primaryCarCriteriaInput = primaryCarCriteriaInput;
        this.sortAndFilters = shoppingSortAndFilters;
        this.fetchResults = z14;
        this.feedBackResponseState = feedBackResponseState;
        this.isPointsApplied = z15;
        this.tripsSaveItemVmMap = tripsSaveItemVmMap;
    }

    public /* synthetic */ CarSearchResultsSharedState(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, boolean z14, FeedbackResponseStatus feedbackResponseStatus, boolean z15, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : shoppingSearchCriteriaInput, (i14 & 2) != 0 ? null : primaryCarCriteriaInput, (i14 & 4) != 0 ? null : shoppingSortAndFilters, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? FeedbackResponseStatus.START : feedbackResponseStatus, (i14 & 32) != 0 ? true : z15, (i14 & 64) != 0 ? new LinkedHashMap() : map);
    }
}
