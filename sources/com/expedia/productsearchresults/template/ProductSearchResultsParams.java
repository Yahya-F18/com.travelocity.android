package com.expedia.productsearchresults.template;

import androidx.compose.material.C2749h3;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.productsearchresults.data.UniversalPropertiesInputState;
import com.expedia.productsearchresults.data.UniversalPropertiesState;
import com.expedia.productsearchresults.presentation.SortAndFilterState;
import com.expedia.productsearchresults.presentation.ViewType;
import dr2.OnFilterPill;
import kb2.TripsViewData;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.OneKeyLoyaltyBannerInput;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchResultsComponent.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b5\b\u0087\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u0002HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\u0002HÆ\u0003¢\u0006\u0004\b&\u0010!J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002HÆ\u0003¢\u0006\u0004\b'\u0010!J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002HÆ\u0003¢\u0006\u0004\b(\u0010!J\u0018\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0002HÆ\u0003¢\u0006\u0004\b)\u0010!J\u0010\u0010*\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b2\u00101J\u0010\u00103\u001a\u00020\u001cHÆ\u0003¢\u0006\u0004\b3\u00104Jä\u0001\u00105\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u000f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u001cHÆ\u0001¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b7\u00101J\u0010\u00108\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010;\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b;\u0010<R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010=\u001a\u0004\b>\u0010!R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010=\u001a\u0004\b?\u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010=\u001a\u0004\b@\u0010!R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\bA\u0010!R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\bB\u0010!R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\bC\u0010!R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\bD\u0010!R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010=\u001a\u0004\bE\u0010!R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010=\u001a\u0004\bF\u0010!R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010G\u001a\u0004\bH\u0010+R\u0017\u0010\u0016\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010I\u001a\u0004\b\u0016\u0010-R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010J\u001a\u0004\bK\u0010/R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010L\u001a\u0004\bM\u00101R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010L\u001a\u0004\bN\u00101R\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010O\u001a\u0004\bP\u00104¨\u0006Q"}, m122960d2 = {"Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", "", "Ln0/d3;", "Lcom/expedia/productsearchresults/data/UniversalPropertiesInputState;", "searchParamsState", "Lcom/expedia/productsearchresults/data/UniversalPropertiesState;", "propertiesState", "Lcom/expedia/productsearchresults/presentation/ViewType;", "screenState", "Ldr2/d;", "floatingPillAction", "Lcom/expedia/productsearchresults/presentation/SortAndFilterState;", "sortAndFilterState", "", "mapCardHeightState", "", "saveTripLoadingState", "collapsePlaybackState", "Lkb2/k2;", "tripsViewDataState", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "isOneKeyActive", "Ltp1/w0;", "oneKeyInputConfig", "", "mapTitle", "mapSubtitle", "Landroidx/compose/material/h3;", "snackbarHostState", "<init>", "(Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;ZLtp1/w0;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/material/h3;)V", "component1", "()Ln0/d3;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "component11", "()Z", "component12", "()Ltp1/w0;", "component13", "()Ljava/lang/String;", "component14", "component15", "()Landroidx/compose/material/h3;", "copy", "(Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Ln0/d3;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;ZLtp1/w0;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/material/h3;)Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ln0/d3;", "getSearchParamsState", "getPropertiesState", "getScreenState", "getFloatingPillAction", "getSortAndFilterState", "getMapCardHeightState", "getSaveTripLoadingState", "getCollapsePlaybackState", "getTripsViewDataState", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "Z", "Ltp1/w0;", "getOneKeyInputConfig", "Ljava/lang/String;", "getMapTitle", "getMapSubtitle", "Landroidx/compose/material/h3;", "getSnackbarHostState", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ProductSearchResultsParams {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53426d3<Boolean> collapsePlaybackState;

    @NotNull
    private final InterfaceC53426d3<OnFilterPill> floatingPillAction;
    private final boolean isOneKeyActive;

    @NotNull
    private final InterfaceC53426d3<Integer> mapCardHeightState;
    private final String mapSubtitle;
    private final String mapTitle;
    private final OneKeyLoyaltyBannerInput oneKeyInputConfig;

    @NotNull
    private final InterfaceC53426d3<UniversalPropertiesState> propertiesState;

    @NotNull
    private final InterfaceC53426d3<Boolean> saveTripLoadingState;

    @NotNull
    private final InterfaceC53426d3<ViewType> screenState;

    @NotNull
    private final InterfaceC53426d3<UniversalPropertiesInputState> searchParamsState;

    @NotNull
    private final C2749h3 snackbarHostState;

    @NotNull
    private final InterfaceC53426d3<SortAndFilterState> sortAndFilterState;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;

    @NotNull
    private final InterfaceC53426d3<TripsViewData> tripsViewDataState;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductSearchResultsParams(@NotNull InterfaceC53426d3<UniversalPropertiesInputState> searchParamsState, @NotNull InterfaceC53426d3<UniversalPropertiesState> propertiesState, @NotNull InterfaceC53426d3<? extends ViewType> screenState, @NotNull InterfaceC53426d3<OnFilterPill> floatingPillAction, @NotNull InterfaceC53426d3<SortAndFilterState> sortAndFilterState, @NotNull InterfaceC53426d3<Integer> mapCardHeightState, @NotNull InterfaceC53426d3<Boolean> saveTripLoadingState, @NotNull InterfaceC53426d3<Boolean> collapsePlaybackState, @NotNull InterfaceC53426d3<TripsViewData> tripsViewDataState, @NotNull TripsViewDataHandler tripsViewDataHandler, boolean z14, OneKeyLoyaltyBannerInput c73892w0, String str, String str2, @NotNull C2749h3 snackbarHostState) {
        Intrinsics.checkNotNullParameter(searchParamsState, "searchParamsState");
        Intrinsics.checkNotNullParameter(propertiesState, "propertiesState");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(floatingPillAction, "floatingPillAction");
        Intrinsics.checkNotNullParameter(sortAndFilterState, "sortAndFilterState");
        Intrinsics.checkNotNullParameter(mapCardHeightState, "mapCardHeightState");
        Intrinsics.checkNotNullParameter(saveTripLoadingState, "saveTripLoadingState");
        Intrinsics.checkNotNullParameter(collapsePlaybackState, "collapsePlaybackState");
        Intrinsics.checkNotNullParameter(tripsViewDataState, "tripsViewDataState");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        this.searchParamsState = searchParamsState;
        this.propertiesState = propertiesState;
        this.screenState = screenState;
        this.floatingPillAction = floatingPillAction;
        this.sortAndFilterState = sortAndFilterState;
        this.mapCardHeightState = mapCardHeightState;
        this.saveTripLoadingState = saveTripLoadingState;
        this.collapsePlaybackState = collapsePlaybackState;
        this.tripsViewDataState = tripsViewDataState;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.isOneKeyActive = z14;
        this.oneKeyInputConfig = c73892w0;
        this.mapTitle = str;
        this.mapSubtitle = str2;
        this.snackbarHostState = snackbarHostState;
    }

    @NotNull
    public final InterfaceC53426d3<UniversalPropertiesInputState> component1() {
        return this.searchParamsState;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final TripsViewDataHandler getTripsViewDataHandler() {
        return this.tripsViewDataHandler;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getIsOneKeyActive() {
        return this.isOneKeyActive;
    }

    /* renamed from: component12, reason: from getter */
    public final OneKeyLoyaltyBannerInput getOneKeyInputConfig() {
        return this.oneKeyInputConfig;
    }

    /* renamed from: component13, reason: from getter */
    public final String getMapTitle() {
        return this.mapTitle;
    }

    /* renamed from: component14, reason: from getter */
    public final String getMapSubtitle() {
        return this.mapSubtitle;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final C2749h3 getSnackbarHostState() {
        return this.snackbarHostState;
    }

    @NotNull
    public final InterfaceC53426d3<UniversalPropertiesState> component2() {
        return this.propertiesState;
    }

    @NotNull
    public final InterfaceC53426d3<ViewType> component3() {
        return this.screenState;
    }

    @NotNull
    public final InterfaceC53426d3<OnFilterPill> component4() {
        return this.floatingPillAction;
    }

    @NotNull
    public final InterfaceC53426d3<SortAndFilterState> component5() {
        return this.sortAndFilterState;
    }

    @NotNull
    public final InterfaceC53426d3<Integer> component6() {
        return this.mapCardHeightState;
    }

    @NotNull
    public final InterfaceC53426d3<Boolean> component7() {
        return this.saveTripLoadingState;
    }

    @NotNull
    public final InterfaceC53426d3<Boolean> component8() {
        return this.collapsePlaybackState;
    }

    @NotNull
    public final InterfaceC53426d3<TripsViewData> component9() {
        return this.tripsViewDataState;
    }

    @NotNull
    public final ProductSearchResultsParams copy(@NotNull InterfaceC53426d3<UniversalPropertiesInputState> searchParamsState, @NotNull InterfaceC53426d3<UniversalPropertiesState> propertiesState, @NotNull InterfaceC53426d3<? extends ViewType> screenState, @NotNull InterfaceC53426d3<OnFilterPill> floatingPillAction, @NotNull InterfaceC53426d3<SortAndFilterState> sortAndFilterState, @NotNull InterfaceC53426d3<Integer> mapCardHeightState, @NotNull InterfaceC53426d3<Boolean> saveTripLoadingState, @NotNull InterfaceC53426d3<Boolean> collapsePlaybackState, @NotNull InterfaceC53426d3<TripsViewData> tripsViewDataState, @NotNull TripsViewDataHandler tripsViewDataHandler, boolean isOneKeyActive, OneKeyLoyaltyBannerInput oneKeyInputConfig, String mapTitle, String mapSubtitle, @NotNull C2749h3 snackbarHostState) {
        Intrinsics.checkNotNullParameter(searchParamsState, "searchParamsState");
        Intrinsics.checkNotNullParameter(propertiesState, "propertiesState");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(floatingPillAction, "floatingPillAction");
        Intrinsics.checkNotNullParameter(sortAndFilterState, "sortAndFilterState");
        Intrinsics.checkNotNullParameter(mapCardHeightState, "mapCardHeightState");
        Intrinsics.checkNotNullParameter(saveTripLoadingState, "saveTripLoadingState");
        Intrinsics.checkNotNullParameter(collapsePlaybackState, "collapsePlaybackState");
        Intrinsics.checkNotNullParameter(tripsViewDataState, "tripsViewDataState");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        return new ProductSearchResultsParams(searchParamsState, propertiesState, screenState, floatingPillAction, sortAndFilterState, mapCardHeightState, saveTripLoadingState, collapsePlaybackState, tripsViewDataState, tripsViewDataHandler, isOneKeyActive, oneKeyInputConfig, mapTitle, mapSubtitle, snackbarHostState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductSearchResultsParams)) {
            return false;
        }
        ProductSearchResultsParams productSearchResultsParams = (ProductSearchResultsParams) other;
        return Intrinsics.m123810e(this.searchParamsState, productSearchResultsParams.searchParamsState) && Intrinsics.m123810e(this.propertiesState, productSearchResultsParams.propertiesState) && Intrinsics.m123810e(this.screenState, productSearchResultsParams.screenState) && Intrinsics.m123810e(this.floatingPillAction, productSearchResultsParams.floatingPillAction) && Intrinsics.m123810e(this.sortAndFilterState, productSearchResultsParams.sortAndFilterState) && Intrinsics.m123810e(this.mapCardHeightState, productSearchResultsParams.mapCardHeightState) && Intrinsics.m123810e(this.saveTripLoadingState, productSearchResultsParams.saveTripLoadingState) && Intrinsics.m123810e(this.collapsePlaybackState, productSearchResultsParams.collapsePlaybackState) && Intrinsics.m123810e(this.tripsViewDataState, productSearchResultsParams.tripsViewDataState) && Intrinsics.m123810e(this.tripsViewDataHandler, productSearchResultsParams.tripsViewDataHandler) && this.isOneKeyActive == productSearchResultsParams.isOneKeyActive && Intrinsics.m123810e(this.oneKeyInputConfig, productSearchResultsParams.oneKeyInputConfig) && Intrinsics.m123810e(this.mapTitle, productSearchResultsParams.mapTitle) && Intrinsics.m123810e(this.mapSubtitle, productSearchResultsParams.mapSubtitle) && Intrinsics.m123810e(this.snackbarHostState, productSearchResultsParams.snackbarHostState);
    }

    @NotNull
    public final InterfaceC53426d3<Boolean> getCollapsePlaybackState() {
        return this.collapsePlaybackState;
    }

    @NotNull
    public final InterfaceC53426d3<OnFilterPill> getFloatingPillAction() {
        return this.floatingPillAction;
    }

    @NotNull
    public final InterfaceC53426d3<Integer> getMapCardHeightState() {
        return this.mapCardHeightState;
    }

    public final String getMapSubtitle() {
        return this.mapSubtitle;
    }

    public final String getMapTitle() {
        return this.mapTitle;
    }

    public final OneKeyLoyaltyBannerInput getOneKeyInputConfig() {
        return this.oneKeyInputConfig;
    }

    @NotNull
    public final InterfaceC53426d3<UniversalPropertiesState> getPropertiesState() {
        return this.propertiesState;
    }

    @NotNull
    public final InterfaceC53426d3<Boolean> getSaveTripLoadingState() {
        return this.saveTripLoadingState;
    }

    @NotNull
    public final InterfaceC53426d3<ViewType> getScreenState() {
        return this.screenState;
    }

    @NotNull
    public final InterfaceC53426d3<UniversalPropertiesInputState> getSearchParamsState() {
        return this.searchParamsState;
    }

    @NotNull
    public final C2749h3 getSnackbarHostState() {
        return this.snackbarHostState;
    }

    @NotNull
    public final InterfaceC53426d3<SortAndFilterState> getSortAndFilterState() {
        return this.sortAndFilterState;
    }

    @NotNull
    public final TripsViewDataHandler getTripsViewDataHandler() {
        return this.tripsViewDataHandler;
    }

    @NotNull
    public final InterfaceC53426d3<TripsViewData> getTripsViewDataState() {
        return this.tripsViewDataState;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.searchParamsState.hashCode() * 31) + this.propertiesState.hashCode()) * 31) + this.screenState.hashCode()) * 31) + this.floatingPillAction.hashCode()) * 31) + this.sortAndFilterState.hashCode()) * 31) + this.mapCardHeightState.hashCode()) * 31) + this.saveTripLoadingState.hashCode()) * 31) + this.collapsePlaybackState.hashCode()) * 31) + this.tripsViewDataState.hashCode()) * 31) + this.tripsViewDataHandler.hashCode()) * 31) + Boolean.hashCode(this.isOneKeyActive)) * 31;
        OneKeyLoyaltyBannerInput c73892w0 = this.oneKeyInputConfig;
        int iHashCode2 = (iHashCode + (c73892w0 == null ? 0 : c73892w0.hashCode())) * 31;
        String str = this.mapTitle;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mapSubtitle;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.snackbarHostState.hashCode();
    }

    public final boolean isOneKeyActive() {
        return this.isOneKeyActive;
    }

    @NotNull
    public String toString() {
        return "ProductSearchResultsParams(searchParamsState=" + this.searchParamsState + ", propertiesState=" + this.propertiesState + ", screenState=" + this.screenState + ", floatingPillAction=" + this.floatingPillAction + ", sortAndFilterState=" + this.sortAndFilterState + ", mapCardHeightState=" + this.mapCardHeightState + ", saveTripLoadingState=" + this.saveTripLoadingState + ", collapsePlaybackState=" + this.collapsePlaybackState + ", tripsViewDataState=" + this.tripsViewDataState + ", tripsViewDataHandler=" + this.tripsViewDataHandler + ", isOneKeyActive=" + this.isOneKeyActive + ", oneKeyInputConfig=" + this.oneKeyInputConfig + ", mapTitle=" + this.mapTitle + ", mapSubtitle=" + this.mapSubtitle + ", snackbarHostState=" + this.snackbarHostState + ")";
    }

    public /* synthetic */ ProductSearchResultsParams(InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, InterfaceC53426d3 interfaceC53426d33, InterfaceC53426d3 interfaceC53426d34, InterfaceC53426d3 interfaceC53426d35, InterfaceC53426d3 interfaceC53426d36, InterfaceC53426d3 interfaceC53426d37, InterfaceC53426d3 interfaceC53426d38, InterfaceC53426d3 interfaceC53426d39, TripsViewDataHandler tripsViewDataHandler, boolean z14, OneKeyLoyaltyBannerInput c73892w0, String str, String str2, C2749h3 c2749h3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC53426d3, interfaceC53426d32, interfaceC53426d33, interfaceC53426d34, interfaceC53426d35, interfaceC53426d36, interfaceC53426d37, interfaceC53426d38, interfaceC53426d39, tripsViewDataHandler, (i14 & 1024) != 0 ? false : z14, (i14 & 2048) != 0 ? null : c73892w0, (i14 & 4096) != 0 ? null : str, (i14 & Segment.SIZE) != 0 ? null : str2, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? new C2749h3() : c2749h3);
    }
}
