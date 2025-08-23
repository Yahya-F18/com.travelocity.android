package com.expedia.productsearchforms.presentation;

import com.expedia.data.UniversalSearchParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSearchFormAction.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction;", "", "<init>", "()V", "NavigateToProductSearch", "NavigateBack", "TrackScreenStart", "Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction$NavigateBack;", "Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction$NavigateToProductSearch;", "Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction$TrackScreenStart;", "product-search-forms_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class ProductSearchFormAction {
    public static final int $stable = 0;

    /* compiled from: ProductSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction$NavigateBack;", "Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-forms_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateBack extends ProductSearchFormAction {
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
            return 1933866650;
        }

        @NotNull
        public String toString() {
            return "NavigateBack";
        }
    }

    /* compiled from: ProductSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction$NavigateToProductSearch;", "Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction;", "searchParams", "Lcom/expedia/data/UniversalSearchParams;", "<init>", "(Lcom/expedia/data/UniversalSearchParams;)V", "getSearchParams", "()Lcom/expedia/data/UniversalSearchParams;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-forms_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToProductSearch extends ProductSearchFormAction {
        public static final int $stable = UniversalSearchParams.$stable;

        @NotNull
        private final UniversalSearchParams searchParams;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToProductSearch(@NotNull UniversalSearchParams searchParams) {
            super(null);
            Intrinsics.checkNotNullParameter(searchParams, "searchParams");
            this.searchParams = searchParams;
        }

        public static /* synthetic */ NavigateToProductSearch copy$default(NavigateToProductSearch navigateToProductSearch, UniversalSearchParams universalSearchParams, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                universalSearchParams = navigateToProductSearch.searchParams;
            }
            return navigateToProductSearch.copy(universalSearchParams);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final UniversalSearchParams getSearchParams() {
            return this.searchParams;
        }

        @NotNull
        public final NavigateToProductSearch copy(@NotNull UniversalSearchParams searchParams) {
            Intrinsics.checkNotNullParameter(searchParams, "searchParams");
            return new NavigateToProductSearch(searchParams);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToProductSearch) && Intrinsics.m123810e(this.searchParams, ((NavigateToProductSearch) other).searchParams);
        }

        @NotNull
        public final UniversalSearchParams getSearchParams() {
            return this.searchParams;
        }

        public int hashCode() {
            return this.searchParams.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToProductSearch(searchParams=" + this.searchParams + ")";
        }
    }

    /* compiled from: ProductSearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction$TrackScreenStart;", "Lcom/expedia/productsearchforms/presentation/ProductSearchFormAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-search-forms_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TrackScreenStart extends ProductSearchFormAction {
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
            return 1026980013;
        }

        @NotNull
        public String toString() {
            return "TrackScreenStart";
        }
    }

    public /* synthetic */ ProductSearchFormAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ProductSearchFormAction() {
    }
}
