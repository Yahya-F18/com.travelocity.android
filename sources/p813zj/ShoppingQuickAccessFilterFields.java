package p813zj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productsearchresults.utils.ProductSearchResultsIdentifiers;
import ge.EgdsPill;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingQuickAccessFilterFields.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lzj/v5;", "Lma/m0;", "Lzj/v5$a;", ProductSearchResultsIdentifiers.TEST_TAG_FILTER_PILL, "<init>", "(Lzj/v5$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lzj/v5$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lzj/v5$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.v5, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingQuickAccessFilterFields implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FilterPill filterPill;

    /* compiled from: ShoppingQuickAccessFilterFields.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/v5$a;", "", "", "__typename", "Lge/k6;", "egdsPill", "<init>", "(Ljava/lang/String;Lge/k6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/k6;", "()Lge/k6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v5$a, reason: from toString */
    public static final /* data */ class FilterPill {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPill egdsPill;

        public FilterPill(@NotNull String __typename, @NotNull EgdsPill egdsPill) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsPill, "egdsPill");
            this.__typename = __typename;
            this.egdsPill = egdsPill;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsPill getEgdsPill() {
            return this.egdsPill;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FilterPill)) {
                return false;
            }
            FilterPill filterPill = (FilterPill) other;
            return Intrinsics.m123810e(this.__typename, filterPill.__typename) && Intrinsics.m123810e(this.egdsPill, filterPill.egdsPill);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsPill.hashCode();
        }

        @NotNull
        public String toString() {
            return "FilterPill(__typename=" + this.__typename + ", egdsPill=" + this.egdsPill + ")";
        }
    }

    public ShoppingQuickAccessFilterFields(FilterPill filterPill) {
        this.filterPill = filterPill;
    }

    /* renamed from: a, reason: from getter */
    public final FilterPill getFilterPill() {
        return this.filterPill;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ShoppingQuickAccessFilterFields) && Intrinsics.m123810e(this.filterPill, ((ShoppingQuickAccessFilterFields) other).filterPill);
    }

    public int hashCode() {
        FilterPill filterPill = this.filterPill;
        if (filterPill == null) {
            return 0;
        }
        return filterPill.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShoppingQuickAccessFilterFields(filterPill=" + this.filterPill + ")";
    }
}
