package com.expedia.packages.psr.search.p132vm.results;

import com.expedia.flights.shared.ToolbarData;
import com.expedia.packages.common.ViewState;
import com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.MultiItemSearchContextInput;
import md0.ShoppingSearchCriteriaInput;
import oj2.PackagesError;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageSearchResultsQuery;
import p813zj.QuickAccessFiltersOnShoppingSortAndFilters;
import p813zj.ShoppingSortAndFilters;

/* compiled from: PackagesSearchResultsState.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u0000 N2\u00020\u0001:\u0001NB\u008f\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0010\u0010 \u001a\u00020\bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001bJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0098\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00105\u001a\u000204HÖ\u0001¢\u0006\u0004\b5\u00106J\u001a\u00109\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b\u0003\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010;\u001a\u0004\b<\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010=\u001a\u0004\b>\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b?\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010@\u001a\u0004\bA\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010B\u001a\u0004\bC\u0010#R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010D\u001a\u0004\bE\u0010%R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010F\u001a\u0004\bG\u0010'R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010;\u001a\u0004\b\u0011\u0010\u001bR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010H\u001a\u0004\bI\u0010*R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010J\u001a\u0004\bK\u0010,R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010L\u001a\u0004\bM\u0010.¨\u0006O"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsState;", "Lcom/expedia/packages/common/ViewState;", "", "isLoading", "showLoadingSpinner", "Loj2/i;", "error", "forceRefresh", "Lcom/expedia/flights/shared/ToolbarData;", "toolbarData", "Lzj/cb;", "sortAndFilters", "", "Lzj/v3$d;", "quickFilters", "Lwb/t0$e;", "listingData", "isMapEnabled", "Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;", "mapData", "Lmd0/nd2;", "multiItemSearchContextInput", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "<init>", "(ZZLoj2/i;ZLcom/expedia/flights/shared/ToolbarData;Lzj/cb;Ljava/util/List;Lwb/t0$e;ZLcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;Lmd0/nd2;Lmd0/ge3;)V", "component1", "()Z", "component2", "component3", "()Loj2/i;", "component4", "component5", "()Lcom/expedia/flights/shared/ToolbarData;", "component6", "()Lzj/cb;", "component7", "()Ljava/util/List;", "component8", "()Lwb/t0$e;", "component9", "component10", "()Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;", "component11", "()Lmd0/nd2;", "component12", "()Lmd0/ge3;", "copy", "(ZZLoj2/i;ZLcom/expedia/flights/shared/ToolbarData;Lzj/cb;Ljava/util/List;Lwb/t0$e;ZLcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;Lmd0/nd2;Lmd0/ge3;)Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getShowLoadingSpinner", "Loj2/i;", "getError", "getForceRefresh", "Lcom/expedia/flights/shared/ToolbarData;", "getToolbarData", "Lzj/cb;", "getSortAndFilters", "Ljava/util/List;", "getQuickFilters", "Lwb/t0$e;", "getListingData", "Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;", "getMapData", "Lmd0/nd2;", "getMultiItemSearchContextInput", "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "Companion", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PackagesSearchResultsState implements ViewState {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final PackagesSearchResultsState Empty = new PackagesSearchResultsState(false, false, null, false, null, null, null, null, false, null, null, null, 4095, null);
    private final PackagesError error;
    private final boolean forceRefresh;
    private final boolean isLoading;
    private final boolean isMapEnabled;
    private final PackageSearchResultsQuery.Data listingData;
    private final PackagesMapData mapData;

    @NotNull
    private final MultiItemSearchContextInput multiItemSearchContextInput;
    private final List<QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter> quickFilters;

    @NotNull
    private final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;
    private final boolean showLoadingSpinner;
    private final ShoppingSortAndFilters sortAndFilters;

    @NotNull
    private final ToolbarData toolbarData;

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsState$Companion;", "", "<init>", "()V", "Empty", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsState;", "getEmpty", "()Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsState;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PackagesSearchResultsState getEmpty() {
            return PackagesSearchResultsState.Empty;
        }

        private Companion() {
        }
    }

    public PackagesSearchResultsState() {
        this(false, false, null, false, null, null, null, null, false, null, null, null, 4095, null);
    }

    public static /* synthetic */ PackagesSearchResultsState copy$default(PackagesSearchResultsState packagesSearchResultsState, boolean z14, boolean z15, PackagesError packagesError, boolean z16, ToolbarData toolbarData, ShoppingSortAndFilters shoppingSortAndFilters, List list, PackageSearchResultsQuery.Data data, boolean z17, PackagesMapData packagesMapData, MultiItemSearchContextInput multiItemSearchContextInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = packagesSearchResultsState.isLoading;
        }
        if ((i14 & 2) != 0) {
            z15 = packagesSearchResultsState.showLoadingSpinner;
        }
        if ((i14 & 4) != 0) {
            packagesError = packagesSearchResultsState.error;
        }
        if ((i14 & 8) != 0) {
            z16 = packagesSearchResultsState.forceRefresh;
        }
        if ((i14 & 16) != 0) {
            toolbarData = packagesSearchResultsState.toolbarData;
        }
        if ((i14 & 32) != 0) {
            shoppingSortAndFilters = packagesSearchResultsState.sortAndFilters;
        }
        if ((i14 & 64) != 0) {
            list = packagesSearchResultsState.quickFilters;
        }
        if ((i14 & 128) != 0) {
            data = packagesSearchResultsState.listingData;
        }
        if ((i14 & 256) != 0) {
            z17 = packagesSearchResultsState.isMapEnabled;
        }
        if ((i14 & 512) != 0) {
            packagesMapData = packagesSearchResultsState.mapData;
        }
        if ((i14 & 1024) != 0) {
            multiItemSearchContextInput = packagesSearchResultsState.multiItemSearchContextInput;
        }
        if ((i14 & 2048) != 0) {
            shoppingSearchCriteriaInput = packagesSearchResultsState.shoppingSearchCriteriaInput;
        }
        MultiItemSearchContextInput multiItemSearchContextInput2 = multiItemSearchContextInput;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = shoppingSearchCriteriaInput;
        boolean z18 = z17;
        PackagesMapData packagesMapData2 = packagesMapData;
        List list2 = list;
        PackageSearchResultsQuery.Data data2 = data;
        ToolbarData toolbarData2 = toolbarData;
        ShoppingSortAndFilters shoppingSortAndFilters2 = shoppingSortAndFilters;
        return packagesSearchResultsState.copy(z14, z15, packagesError, z16, toolbarData2, shoppingSortAndFilters2, list2, data2, z18, packagesMapData2, multiItemSearchContextInput2, shoppingSearchCriteriaInput2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component10, reason: from getter */
    public final PackagesMapData getMapData() {
        return this.mapData;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final MultiItemSearchContextInput getMultiItemSearchContextInput() {
        return this.multiItemSearchContextInput;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getShowLoadingSpinner() {
        return this.showLoadingSpinner;
    }

    /* renamed from: component3, reason: from getter */
    public final PackagesError getError() {
        return this.error;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getForceRefresh() {
        return this.forceRefresh;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final ToolbarData getToolbarData() {
        return this.toolbarData;
    }

    /* renamed from: component6, reason: from getter */
    public final ShoppingSortAndFilters getSortAndFilters() {
        return this.sortAndFilters;
    }

    public final List<QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter> component7() {
        return this.quickFilters;
    }

    /* renamed from: component8, reason: from getter */
    public final PackageSearchResultsQuery.Data getListingData() {
        return this.listingData;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsMapEnabled() {
        return this.isMapEnabled;
    }

    @NotNull
    public final PackagesSearchResultsState copy(boolean isLoading, boolean showLoadingSpinner, PackagesError error, boolean forceRefresh, @NotNull ToolbarData toolbarData, ShoppingSortAndFilters sortAndFilters, List<QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter> quickFilters, PackageSearchResultsQuery.Data listingData, boolean isMapEnabled, PackagesMapData mapData, @NotNull MultiItemSearchContextInput multiItemSearchContextInput, @NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
        Intrinsics.checkNotNullParameter(multiItemSearchContextInput, "multiItemSearchContextInput");
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
        return new PackagesSearchResultsState(isLoading, showLoadingSpinner, error, forceRefresh, toolbarData, sortAndFilters, quickFilters, listingData, isMapEnabled, mapData, multiItemSearchContextInput, shoppingSearchCriteriaInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesSearchResultsState)) {
            return false;
        }
        PackagesSearchResultsState packagesSearchResultsState = (PackagesSearchResultsState) other;
        return this.isLoading == packagesSearchResultsState.isLoading && this.showLoadingSpinner == packagesSearchResultsState.showLoadingSpinner && Intrinsics.m123810e(this.error, packagesSearchResultsState.error) && this.forceRefresh == packagesSearchResultsState.forceRefresh && Intrinsics.m123810e(this.toolbarData, packagesSearchResultsState.toolbarData) && Intrinsics.m123810e(this.sortAndFilters, packagesSearchResultsState.sortAndFilters) && Intrinsics.m123810e(this.quickFilters, packagesSearchResultsState.quickFilters) && Intrinsics.m123810e(this.listingData, packagesSearchResultsState.listingData) && this.isMapEnabled == packagesSearchResultsState.isMapEnabled && Intrinsics.m123810e(this.mapData, packagesSearchResultsState.mapData) && Intrinsics.m123810e(this.multiItemSearchContextInput, packagesSearchResultsState.multiItemSearchContextInput) && Intrinsics.m123810e(this.shoppingSearchCriteriaInput, packagesSearchResultsState.shoppingSearchCriteriaInput);
    }

    public final PackagesError getError() {
        return this.error;
    }

    public final boolean getForceRefresh() {
        return this.forceRefresh;
    }

    public final PackageSearchResultsQuery.Data getListingData() {
        return this.listingData;
    }

    public final PackagesMapData getMapData() {
        return this.mapData;
    }

    @NotNull
    public final MultiItemSearchContextInput getMultiItemSearchContextInput() {
        return this.multiItemSearchContextInput;
    }

    public final List<QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter> getQuickFilters() {
        return this.quickFilters;
    }

    @NotNull
    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    public final boolean getShowLoadingSpinner() {
        return this.showLoadingSpinner;
    }

    public final ShoppingSortAndFilters getSortAndFilters() {
        return this.sortAndFilters;
    }

    @NotNull
    public final ToolbarData getToolbarData() {
        return this.toolbarData;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isLoading) * 31) + Boolean.hashCode(this.showLoadingSpinner)) * 31;
        PackagesError packagesError = this.error;
        int iHashCode2 = (((((iHashCode + (packagesError == null ? 0 : packagesError.hashCode())) * 31) + Boolean.hashCode(this.forceRefresh)) * 31) + this.toolbarData.hashCode()) * 31;
        ShoppingSortAndFilters shoppingSortAndFilters = this.sortAndFilters;
        int iHashCode3 = (iHashCode2 + (shoppingSortAndFilters == null ? 0 : shoppingSortAndFilters.hashCode())) * 31;
        List<QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter> list = this.quickFilters;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        PackageSearchResultsQuery.Data data = this.listingData;
        int iHashCode5 = (((iHashCode4 + (data == null ? 0 : data.hashCode())) * 31) + Boolean.hashCode(this.isMapEnabled)) * 31;
        PackagesMapData packagesMapData = this.mapData;
        return ((((iHashCode5 + (packagesMapData != null ? packagesMapData.hashCode() : 0)) * 31) + this.multiItemSearchContextInput.hashCode()) * 31) + this.shoppingSearchCriteriaInput.hashCode();
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isMapEnabled() {
        return this.isMapEnabled;
    }

    @NotNull
    public String toString() {
        return "PackagesSearchResultsState(isLoading=" + this.isLoading + ", showLoadingSpinner=" + this.showLoadingSpinner + ", error=" + this.error + ", forceRefresh=" + this.forceRefresh + ", toolbarData=" + this.toolbarData + ", sortAndFilters=" + this.sortAndFilters + ", quickFilters=" + this.quickFilters + ", listingData=" + this.listingData + ", isMapEnabled=" + this.isMapEnabled + ", mapData=" + this.mapData + ", multiItemSearchContextInput=" + this.multiItemSearchContextInput + ", shoppingSearchCriteriaInput=" + this.shoppingSearchCriteriaInput + ")";
    }

    public PackagesSearchResultsState(boolean z14, boolean z15, PackagesError packagesError, boolean z16, @NotNull ToolbarData toolbarData, ShoppingSortAndFilters shoppingSortAndFilters, List<QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter> list, PackageSearchResultsQuery.Data data, boolean z17, PackagesMapData packagesMapData, @NotNull MultiItemSearchContextInput multiItemSearchContextInput, @NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
        Intrinsics.checkNotNullParameter(multiItemSearchContextInput, "multiItemSearchContextInput");
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
        this.isLoading = z14;
        this.showLoadingSpinner = z15;
        this.error = packagesError;
        this.forceRefresh = z16;
        this.toolbarData = toolbarData;
        this.sortAndFilters = shoppingSortAndFilters;
        this.quickFilters = list;
        this.listingData = data;
        this.isMapEnabled = z17;
        this.mapData = packagesMapData;
        this.multiItemSearchContextInput = multiItemSearchContextInput;
        this.shoppingSearchCriteriaInput = shoppingSearchCriteriaInput;
    }

    public /* synthetic */ PackagesSearchResultsState(boolean z14, boolean z15, PackagesError packagesError, boolean z16, ToolbarData toolbarData, ShoppingSortAndFilters shoppingSortAndFilters, List list, PackageSearchResultsQuery.Data data, boolean z17, PackagesMapData packagesMapData, MultiItemSearchContextInput multiItemSearchContextInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? null : packagesError, (i14 & 8) == 0 ? z16 : false, (i14 & 16) != 0 ? new ToolbarData("", "") : toolbarData, (i14 & 32) != 0 ? null : shoppingSortAndFilters, (i14 & 64) != 0 ? null : list, (i14 & 128) != 0 ? null : data, (i14 & 256) != 0 ? true : z17, (i14 & 512) == 0 ? packagesMapData : null, (i14 & 1024) != 0 ? new MultiItemSearchContextInput(null, null, null, null, 15, null) : multiItemSearchContextInput, (i14 & 2048) != 0 ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : shoppingSearchCriteriaInput);
    }
}
