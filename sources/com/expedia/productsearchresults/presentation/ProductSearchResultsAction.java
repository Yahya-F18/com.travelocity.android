package com.expedia.productsearchresults.presentation;

import ae2.InterfaceC0701h;
import cd2.AbstractC7918j1;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.cars.utils.Navigation;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalSearchParams;
import dr2.OnFilterPill;
import java.util.List;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import uz2.EGError;

/* compiled from: ProductSearchResultsAction.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0014\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0014\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+¨\u0006,"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "<init>", "()V", "NavigateBack", "ServerUpdatedFilterCriteria", "SearchWithAreaBounds", "UpdateSearchParameters", "UpdateFilterParameters", "ErrorEvent", "RetryQueries", "TrackScreenStart", "NavigateToSearchFilters", "CleanTripsData", "NavigateMapOrList", "UpdateFilterPill", "QuickFilterAvailableForMap", "MapPinClicked", "DismissMapCardClicked", "CollapsePlayback", "SaveTripLoading", "SaveTripResponse", "ProductMapAction", "ProductSearchAction", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$CleanTripsData;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$CollapsePlayback;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$DismissMapCardClicked;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ErrorEvent;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$MapPinClicked;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$NavigateBack;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$NavigateMapOrList;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$NavigateToSearchFilters;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ProductMapAction;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ProductSearchAction;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$QuickFilterAvailableForMap;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$RetryQueries;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$SaveTripLoading;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$SaveTripResponse;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$SearchWithAreaBounds;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ServerUpdatedFilterCriteria;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$TrackScreenStart;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$UpdateFilterParameters;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$UpdateFilterPill;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$UpdateSearchParameters;", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class ProductSearchResultsAction {
    public static final int $stable = 0;

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$CleanTripsData;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CleanTripsData extends ProductSearchResultsAction {
        public static final int $stable = 0;

        @NotNull
        public static final CleanTripsData INSTANCE = new CleanTripsData();

        private CleanTripsData() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CleanTripsData);
        }

        public int hashCode() {
            return -1150060580;
        }

        @NotNull
        public String toString() {
            return "CleanTripsData";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$CollapsePlayback;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CollapsePlayback extends ProductSearchResultsAction {
        public static final int $stable = 0;
        private final boolean value;

        public CollapsePlayback(boolean z14) {
            super(null);
            this.value = z14;
        }

        public static /* synthetic */ CollapsePlayback copy$default(CollapsePlayback collapsePlayback, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = collapsePlayback.value;
            }
            return collapsePlayback.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        @NotNull
        public final CollapsePlayback copy(boolean value) {
            return new CollapsePlayback(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CollapsePlayback) && this.value == ((CollapsePlayback) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        @NotNull
        public String toString() {
            return "CollapsePlayback(value=" + this.value + ")";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$DismissMapCardClicked;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DismissMapCardClicked extends ProductSearchResultsAction {
        public static final int $stable = 0;

        @NotNull
        public static final DismissMapCardClicked INSTANCE = new DismissMapCardClicked();

        private DismissMapCardClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DismissMapCardClicked);
        }

        public int hashCode() {
            return 760172056;
        }

        @NotNull
        public String toString() {
            return "DismissMapCardClicked";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ErrorEvent;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "throwable", "", "Luz2/b;", "errors", "<init>", "(Ljava/lang/Throwable;Ljava/util/List;)V", "component1", "()Ljava/lang/Throwable;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/Throwable;Ljava/util/List;)Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ErrorEvent;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Throwable;", "getThrowable", "Ljava/util/List;", "getErrors", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ErrorEvent extends ProductSearchResultsAction {
        public static final int $stable = 8;
        private final List<EGError> errors;

        @NotNull
        private final Throwable throwable;

        public /* synthetic */ ErrorEvent(Throwable th4, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(th4, (i14 & 2) != 0 ? null : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ErrorEvent copy$default(ErrorEvent errorEvent, Throwable th4, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                th4 = errorEvent.throwable;
            }
            if ((i14 & 2) != 0) {
                list = errorEvent.errors;
            }
            return errorEvent.copy(th4, list);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final List<EGError> component2() {
            return this.errors;
        }

        @NotNull
        public final ErrorEvent copy(@NotNull Throwable throwable, List<EGError> errors) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new ErrorEvent(throwable, errors);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorEvent)) {
                return false;
            }
            ErrorEvent errorEvent = (ErrorEvent) other;
            return Intrinsics.m123810e(this.throwable, errorEvent.throwable) && Intrinsics.m123810e(this.errors, errorEvent.errors);
        }

        public final List<EGError> getErrors() {
            return this.errors;
        }

        @NotNull
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            int iHashCode = this.throwable.hashCode() * 31;
            List<EGError> list = this.errors;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "ErrorEvent(throwable=" + this.throwable + ", errors=" + this.errors + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorEvent(@NotNull Throwable throwable, List<EGError> list) {
            super(null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
            this.errors = list;
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$MapPinClicked;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "mapCardHeight", "", "<init>", "(I)V", "getMapCardHeight", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class MapPinClicked extends ProductSearchResultsAction {
        public static final int $stable = 0;
        private final int mapCardHeight;

        public MapPinClicked(int i14) {
            super(null);
            this.mapCardHeight = i14;
        }

        public static /* synthetic */ MapPinClicked copy$default(MapPinClicked mapPinClicked, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = mapPinClicked.mapCardHeight;
            }
            return mapPinClicked.copy(i14);
        }

        /* renamed from: component1, reason: from getter */
        public final int getMapCardHeight() {
            return this.mapCardHeight;
        }

        @NotNull
        public final MapPinClicked copy(int mapCardHeight) {
            return new MapPinClicked(mapCardHeight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MapPinClicked) && this.mapCardHeight == ((MapPinClicked) other).mapCardHeight;
        }

        public final int getMapCardHeight() {
            return this.mapCardHeight;
        }

        public int hashCode() {
            return Integer.hashCode(this.mapCardHeight);
        }

        @NotNull
        public String toString() {
            return "MapPinClicked(mapCardHeight=" + this.mapCardHeight + ")";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$NavigateBack;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateBack extends ProductSearchResultsAction {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateBack INSTANCE = new NavigateBack();

        private NavigateBack() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigateBack);
        }

        public int hashCode() {
            return -532393051;
        }

        @NotNull
        public String toString() {
            return "NavigateBack";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$NavigateMapOrList;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "showMap", "", "<init>", "(Z)V", "getShowMap", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateMapOrList extends ProductSearchResultsAction {
        public static final int $stable = 0;
        private final boolean showMap;

        public NavigateMapOrList(boolean z14) {
            super(null);
            this.showMap = z14;
        }

        public static /* synthetic */ NavigateMapOrList copy$default(NavigateMapOrList navigateMapOrList, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = navigateMapOrList.showMap;
            }
            return navigateMapOrList.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowMap() {
            return this.showMap;
        }

        @NotNull
        public final NavigateMapOrList copy(boolean showMap) {
            return new NavigateMapOrList(showMap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateMapOrList) && this.showMap == ((NavigateMapOrList) other).showMap;
        }

        public final boolean getShowMap() {
            return this.showMap;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showMap);
        }

        @NotNull
        public String toString() {
            return "NavigateMapOrList(showMap=" + this.showMap + ")";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$NavigateToSearchFilters;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToSearchFilters extends ProductSearchResultsAction {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateToSearchFilters INSTANCE = new NavigateToSearchFilters();

        private NavigateToSearchFilters() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigateToSearchFilters);
        }

        public int hashCode() {
            return 505682170;
        }

        @NotNull
        public String toString() {
            return "NavigateToSearchFilters";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ProductMapAction;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "Lae2/h;", "interaction", "<init>", "(Lae2/h;)V", "component1", "()Lae2/h;", "copy", "(Lae2/h;)Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ProductMapAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lae2/h;", "getInteraction", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ProductMapAction extends ProductSearchResultsAction {
        public static final int $stable = 8;

        @NotNull
        private final InterfaceC0701h interaction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductMapAction(@NotNull InterfaceC0701h interaction) {
            super(null);
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            this.interaction = interaction;
        }

        public static /* synthetic */ ProductMapAction copy$default(ProductMapAction productMapAction, InterfaceC0701h interfaceC0701h, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                interfaceC0701h = productMapAction.interaction;
            }
            return productMapAction.copy(interfaceC0701h);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final InterfaceC0701h getInteraction() {
            return this.interaction;
        }

        @NotNull
        public final ProductMapAction copy(@NotNull InterfaceC0701h interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            return new ProductMapAction(interaction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProductMapAction) && Intrinsics.m123810e(this.interaction, ((ProductMapAction) other).interaction);
        }

        @NotNull
        public final InterfaceC0701h getInteraction() {
            return this.interaction;
        }

        public int hashCode() {
            return this.interaction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductMapAction(interaction=" + this.interaction + ")";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ProductSearchAction;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "Lcd2/j1;", "interaction", "<init>", "(Lcd2/j1;)V", "component1", "()Lcd2/j1;", "copy", "(Lcd2/j1;)Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ProductSearchAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcd2/j1;", "getInteraction", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ProductSearchAction extends ProductSearchResultsAction {
        public static final int $stable = AbstractC7918j1.f40572b;

        @NotNull
        private final AbstractC7918j1 interaction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductSearchAction(@NotNull AbstractC7918j1 interaction) {
            super(null);
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            this.interaction = interaction;
        }

        public static /* synthetic */ ProductSearchAction copy$default(ProductSearchAction productSearchAction, AbstractC7918j1 abstractC7918j1, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                abstractC7918j1 = productSearchAction.interaction;
            }
            return productSearchAction.copy(abstractC7918j1);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final AbstractC7918j1 getInteraction() {
            return this.interaction;
        }

        @NotNull
        public final ProductSearchAction copy(@NotNull AbstractC7918j1 interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            return new ProductSearchAction(interaction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProductSearchAction) && Intrinsics.m123810e(this.interaction, ((ProductSearchAction) other).interaction);
        }

        @NotNull
        public final AbstractC7918j1 getInteraction() {
            return this.interaction;
        }

        public int hashCode() {
            return this.interaction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductSearchAction(interaction=" + this.interaction + ")";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$QuickFilterAvailableForMap;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class QuickFilterAvailableForMap extends ProductSearchResultsAction {
        public static final int $stable = 0;

        @NotNull
        public static final QuickFilterAvailableForMap INSTANCE = new QuickFilterAvailableForMap();

        private QuickFilterAvailableForMap() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof QuickFilterAvailableForMap);
        }

        public int hashCode() {
            return 2137660516;
        }

        @NotNull
        public String toString() {
            return "QuickFilterAvailableForMap";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$RetryQueries;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class RetryQueries extends ProductSearchResultsAction {
        public static final int $stable = 0;

        @NotNull
        public static final RetryQueries INSTANCE = new RetryQueries();

        private RetryQueries() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RetryQueries);
        }

        public int hashCode() {
            return -1582369461;
        }

        @NotNull
        public String toString() {
            return "RetryQueries";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$SaveTripLoading;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "isLoading", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SaveTripLoading extends ProductSearchResultsAction {
        public static final int $stable = 0;
        private final boolean isLoading;

        public SaveTripLoading(boolean z14) {
            super(null);
            this.isLoading = z14;
        }

        public static /* synthetic */ SaveTripLoading copy$default(SaveTripLoading saveTripLoading, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = saveTripLoading.isLoading;
            }
            return saveTripLoading.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        @NotNull
        public final SaveTripLoading copy(boolean isLoading) {
            return new SaveTripLoading(isLoading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaveTripLoading) && this.isLoading == ((SaveTripLoading) other).isLoading;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isLoading);
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        @NotNull
        public String toString() {
            return "SaveTripLoading(isLoading=" + this.isLoading + ")";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$SaveTripResponse;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "Lkb2/k2;", "tripsViewData", "<init>", "(Lkb2/k2;)V", "component1", "()Lkb2/k2;", "copy", "(Lkb2/k2;)Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$SaveTripResponse;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkb2/k2;", "getTripsViewData", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SaveTripResponse extends ProductSearchResultsAction {
        public static final int $stable = TripsViewData.f151558e;

        @NotNull
        private final TripsViewData tripsViewData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SaveTripResponse(@NotNull TripsViewData tripsViewData) {
            super(null);
            Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
            this.tripsViewData = tripsViewData;
        }

        public static /* synthetic */ SaveTripResponse copy$default(SaveTripResponse saveTripResponse, TripsViewData tripsViewData, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                tripsViewData = saveTripResponse.tripsViewData;
            }
            return saveTripResponse.copy(tripsViewData);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final TripsViewData getTripsViewData() {
            return this.tripsViewData;
        }

        @NotNull
        public final SaveTripResponse copy(@NotNull TripsViewData tripsViewData) {
            Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
            return new SaveTripResponse(tripsViewData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaveTripResponse) && Intrinsics.m123810e(this.tripsViewData, ((SaveTripResponse) other).tripsViewData);
        }

        @NotNull
        public final TripsViewData getTripsViewData() {
            return this.tripsViewData;
        }

        public int hashCode() {
            return this.tripsViewData.hashCode();
        }

        @NotNull
        public String toString() {
            return "SaveTripResponse(tripsViewData=" + this.tripsViewData + ")";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$SearchWithAreaBounds;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "Lcom/expedia/android/maps/api/EGLatLng;", "mapCenter", "Lcom/expedia/android/maps/api/Bounds;", "mapBounds", "Lmd0/ge3;", "newFilterCriteria", "<init>", "(Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/Bounds;Lmd0/ge3;)V", "component1", "()Lcom/expedia/android/maps/api/EGLatLng;", "component2", "()Lcom/expedia/android/maps/api/Bounds;", "component3", "()Lmd0/ge3;", "copy", "(Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/Bounds;Lmd0/ge3;)Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$SearchWithAreaBounds;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/android/maps/api/EGLatLng;", "getMapCenter", "Lcom/expedia/android/maps/api/Bounds;", "getMapBounds", "Lmd0/ge3;", "getNewFilterCriteria", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SearchWithAreaBounds extends ProductSearchResultsAction {
        public static final int $stable = 8;
        private final Bounds mapBounds;

        @NotNull
        private final EGLatLng mapCenter;

        @NotNull
        private final ShoppingSearchCriteriaInput newFilterCriteria;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchWithAreaBounds(@NotNull EGLatLng mapCenter, Bounds bounds, @NotNull ShoppingSearchCriteriaInput newFilterCriteria) {
            super(null);
            Intrinsics.checkNotNullParameter(mapCenter, "mapCenter");
            Intrinsics.checkNotNullParameter(newFilterCriteria, "newFilterCriteria");
            this.mapCenter = mapCenter;
            this.mapBounds = bounds;
            this.newFilterCriteria = newFilterCriteria;
        }

        public static /* synthetic */ SearchWithAreaBounds copy$default(SearchWithAreaBounds searchWithAreaBounds, EGLatLng eGLatLng, Bounds bounds, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                eGLatLng = searchWithAreaBounds.mapCenter;
            }
            if ((i14 & 2) != 0) {
                bounds = searchWithAreaBounds.mapBounds;
            }
            if ((i14 & 4) != 0) {
                shoppingSearchCriteriaInput = searchWithAreaBounds.newFilterCriteria;
            }
            return searchWithAreaBounds.copy(eGLatLng, bounds, shoppingSearchCriteriaInput);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final EGLatLng getMapCenter() {
            return this.mapCenter;
        }

        /* renamed from: component2, reason: from getter */
        public final Bounds getMapBounds() {
            return this.mapBounds;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final ShoppingSearchCriteriaInput getNewFilterCriteria() {
            return this.newFilterCriteria;
        }

        @NotNull
        public final SearchWithAreaBounds copy(@NotNull EGLatLng mapCenter, Bounds mapBounds, @NotNull ShoppingSearchCriteriaInput newFilterCriteria) {
            Intrinsics.checkNotNullParameter(mapCenter, "mapCenter");
            Intrinsics.checkNotNullParameter(newFilterCriteria, "newFilterCriteria");
            return new SearchWithAreaBounds(mapCenter, mapBounds, newFilterCriteria);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchWithAreaBounds)) {
                return false;
            }
            SearchWithAreaBounds searchWithAreaBounds = (SearchWithAreaBounds) other;
            return Intrinsics.m123810e(this.mapCenter, searchWithAreaBounds.mapCenter) && Intrinsics.m123810e(this.mapBounds, searchWithAreaBounds.mapBounds) && Intrinsics.m123810e(this.newFilterCriteria, searchWithAreaBounds.newFilterCriteria);
        }

        public final Bounds getMapBounds() {
            return this.mapBounds;
        }

        @NotNull
        public final EGLatLng getMapCenter() {
            return this.mapCenter;
        }

        @NotNull
        public final ShoppingSearchCriteriaInput getNewFilterCriteria() {
            return this.newFilterCriteria;
        }

        public int hashCode() {
            int iHashCode = this.mapCenter.hashCode() * 31;
            Bounds bounds = this.mapBounds;
            return ((iHashCode + (bounds == null ? 0 : bounds.hashCode())) * 31) + this.newFilterCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchWithAreaBounds(mapCenter=" + this.mapCenter + ", mapBounds=" + this.mapBounds + ", newFilterCriteria=" + this.newFilterCriteria + ")";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ServerUpdatedFilterCriteria;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "Lmd0/ge3;", "serverFilterCriteria", "<init>", "(Lmd0/ge3;)V", "component1", "()Lmd0/ge3;", "copy", "(Lmd0/ge3;)Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$ServerUpdatedFilterCriteria;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/ge3;", "getServerFilterCriteria", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ServerUpdatedFilterCriteria extends ProductSearchResultsAction {
        public static final int $stable = 8;

        @NotNull
        private final ShoppingSearchCriteriaInput serverFilterCriteria;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServerUpdatedFilterCriteria(@NotNull ShoppingSearchCriteriaInput serverFilterCriteria) {
            super(null);
            Intrinsics.checkNotNullParameter(serverFilterCriteria, "serverFilterCriteria");
            this.serverFilterCriteria = serverFilterCriteria;
        }

        public static /* synthetic */ ServerUpdatedFilterCriteria copy$default(ServerUpdatedFilterCriteria serverUpdatedFilterCriteria, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                shoppingSearchCriteriaInput = serverUpdatedFilterCriteria.serverFilterCriteria;
            }
            return serverUpdatedFilterCriteria.copy(shoppingSearchCriteriaInput);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final ShoppingSearchCriteriaInput getServerFilterCriteria() {
            return this.serverFilterCriteria;
        }

        @NotNull
        public final ServerUpdatedFilterCriteria copy(@NotNull ShoppingSearchCriteriaInput serverFilterCriteria) {
            Intrinsics.checkNotNullParameter(serverFilterCriteria, "serverFilterCriteria");
            return new ServerUpdatedFilterCriteria(serverFilterCriteria);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ServerUpdatedFilterCriteria) && Intrinsics.m123810e(this.serverFilterCriteria, ((ServerUpdatedFilterCriteria) other).serverFilterCriteria);
        }

        @NotNull
        public final ShoppingSearchCriteriaInput getServerFilterCriteria() {
            return this.serverFilterCriteria;
        }

        public int hashCode() {
            return this.serverFilterCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "ServerUpdatedFilterCriteria(serverFilterCriteria=" + this.serverFilterCriteria + ")";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$TrackScreenStart;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TrackScreenStart extends ProductSearchResultsAction {
        public static final int $stable = 0;

        @NotNull
        public static final TrackScreenStart INSTANCE = new TrackScreenStart();

        private TrackScreenStart() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TrackScreenStart);
        }

        public int hashCode() {
            return 1033558072;
        }

        @NotNull
        public String toString() {
            return "TrackScreenStart";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$UpdateFilterParameters;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "filters", "Lcom/expedia/data/UniversalFilterParams;", "<init>", "(Lcom/expedia/data/UniversalFilterParams;)V", "getFilters", "()Lcom/expedia/data/UniversalFilterParams;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UpdateFilterParameters extends ProductSearchResultsAction {
        public static final int $stable = UniversalFilterParams.$stable;

        @NotNull
        private final UniversalFilterParams filters;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateFilterParameters(@NotNull UniversalFilterParams filters) {
            super(null);
            Intrinsics.checkNotNullParameter(filters, "filters");
            this.filters = filters;
        }

        public static /* synthetic */ UpdateFilterParameters copy$default(UpdateFilterParameters updateFilterParameters, UniversalFilterParams universalFilterParams, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                universalFilterParams = updateFilterParameters.filters;
            }
            return updateFilterParameters.copy(universalFilterParams);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final UniversalFilterParams getFilters() {
            return this.filters;
        }

        @NotNull
        public final UpdateFilterParameters copy(@NotNull UniversalFilterParams filters) {
            Intrinsics.checkNotNullParameter(filters, "filters");
            return new UpdateFilterParameters(filters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateFilterParameters) && Intrinsics.m123810e(this.filters, ((UpdateFilterParameters) other).filters);
        }

        @NotNull
        public final UniversalFilterParams getFilters() {
            return this.filters;
        }

        public int hashCode() {
            return this.filters.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateFilterParameters(filters=" + this.filters + ")";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$UpdateFilterPill;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "Ldr2/d;", "onFilterPill", "<init>", "(Ldr2/d;)V", "component1", "()Ldr2/d;", "copy", "(Ldr2/d;)Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$UpdateFilterPill;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ldr2/d;", "getOnFilterPill", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UpdateFilterPill extends ProductSearchResultsAction {
        public static final int $stable = OnFilterPill.f79768d;

        @NotNull
        private final OnFilterPill onFilterPill;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateFilterPill(@NotNull OnFilterPill onFilterPill) {
            super(null);
            Intrinsics.checkNotNullParameter(onFilterPill, "onFilterPill");
            this.onFilterPill = onFilterPill;
        }

        public static /* synthetic */ UpdateFilterPill copy$default(UpdateFilterPill updateFilterPill, OnFilterPill onFilterPill, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                onFilterPill = updateFilterPill.onFilterPill;
            }
            return updateFilterPill.copy(onFilterPill);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final OnFilterPill getOnFilterPill() {
            return this.onFilterPill;
        }

        @NotNull
        public final UpdateFilterPill copy(@NotNull OnFilterPill onFilterPill) {
            Intrinsics.checkNotNullParameter(onFilterPill, "onFilterPill");
            return new UpdateFilterPill(onFilterPill);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateFilterPill) && Intrinsics.m123810e(this.onFilterPill, ((UpdateFilterPill) other).onFilterPill);
        }

        @NotNull
        public final OnFilterPill getOnFilterPill() {
            return this.onFilterPill;
        }

        public int hashCode() {
            return this.onFilterPill.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateFilterPill(onFilterPill=" + this.onFilterPill + ")";
        }
    }

    /* compiled from: ProductSearchResultsAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction$UpdateSearchParameters;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/data/UniversalSearchParams;", "<init>", "(Lcom/expedia/data/UniversalSearchParams;)V", "getParams", "()Lcom/expedia/data/UniversalSearchParams;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UpdateSearchParameters extends ProductSearchResultsAction {
        public static final int $stable = UniversalSearchParams.$stable;

        @NotNull
        private final UniversalSearchParams params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateSearchParameters(@NotNull UniversalSearchParams params) {
            super(null);
            Intrinsics.checkNotNullParameter(params, "params");
            this.params = params;
        }

        public static /* synthetic */ UpdateSearchParameters copy$default(UpdateSearchParameters updateSearchParameters, UniversalSearchParams universalSearchParams, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                universalSearchParams = updateSearchParameters.params;
            }
            return updateSearchParameters.copy(universalSearchParams);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final UniversalSearchParams getParams() {
            return this.params;
        }

        @NotNull
        public final UpdateSearchParameters copy(@NotNull UniversalSearchParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return new UpdateSearchParameters(params);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateSearchParameters) && Intrinsics.m123810e(this.params, ((UpdateSearchParameters) other).params);
        }

        @NotNull
        public final UniversalSearchParams getParams() {
            return this.params;
        }

        public int hashCode() {
            return this.params.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateSearchParameters(params=" + this.params + ")";
        }
    }

    public /* synthetic */ ProductSearchResultsAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ProductSearchResultsAction() {
    }
}
