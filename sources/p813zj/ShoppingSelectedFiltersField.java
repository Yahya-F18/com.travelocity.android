package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSelectedFiltersField.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u000e%BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJZ\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u001fR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010$¨\u0006&"}, m122960d2 = {"Lzj/x7;", "Lma/m0;", "", "__typename", "", "selectedFiltersOrdering", "Lzj/x7$a;", "receivers", "Lzj/x7$b;", "shoppingSelectedFilters", "Lzj/d9;", "shoppingSortAndFilterCommonFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lzj/d9;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lzj/d9;)Lzj/x7;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Lzj/d9;", "()Lzj/d9;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.x7, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingSelectedFiltersField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> selectedFiltersOrdering;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Receiver> receivers;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<ShoppingSelectedFilter> shoppingSelectedFilters;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields;

    /* compiled from: ShoppingSelectedFiltersField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/x7$a;", "", "", "__typename", "Lzj/vc;", "sortAndFilterSignalReceiver", "<init>", "(Ljava/lang/String;Lzj/vc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/vc;", "()Lzj/vc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.x7$a, reason: from toString */
    public static final /* data */ class Receiver {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SortAndFilterSignalReceiver sortAndFilterSignalReceiver;

        public Receiver(@NotNull String __typename, @NotNull SortAndFilterSignalReceiver sortAndFilterSignalReceiver) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sortAndFilterSignalReceiver, "sortAndFilterSignalReceiver");
            this.__typename = __typename;
            this.sortAndFilterSignalReceiver = sortAndFilterSignalReceiver;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SortAndFilterSignalReceiver getSortAndFilterSignalReceiver() {
            return this.sortAndFilterSignalReceiver;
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
            if (!(other instanceof Receiver)) {
                return false;
            }
            Receiver receiver = (Receiver) other;
            return Intrinsics.m123810e(this.__typename, receiver.__typename) && Intrinsics.m123810e(this.sortAndFilterSignalReceiver, receiver.sortAndFilterSignalReceiver);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sortAndFilterSignalReceiver.hashCode();
        }

        @NotNull
        public String toString() {
            return "Receiver(__typename=" + this.__typename + ", sortAndFilterSignalReceiver=" + this.sortAndFilterSignalReceiver + ")";
        }
    }

    /* compiled from: ShoppingSelectedFiltersField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/x7$b;", "", "", "__typename", "Lzj/m7;", "shoppingSelectedFilter", "<init>", "(Ljava/lang/String;Lzj/m7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/m7;", "()Lzj/m7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.x7$b, reason: from toString */
    public static final /* data */ class ShoppingSelectedFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingSelectedFilter shoppingSelectedFilter;

        public ShoppingSelectedFilter(@NotNull String __typename, @NotNull p813zj.ShoppingSelectedFilter shoppingSelectedFilter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSelectedFilter, "shoppingSelectedFilter");
            this.__typename = __typename;
            this.shoppingSelectedFilter = shoppingSelectedFilter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingSelectedFilter getShoppingSelectedFilter() {
            return this.shoppingSelectedFilter;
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
            if (!(other instanceof ShoppingSelectedFilter)) {
                return false;
            }
            ShoppingSelectedFilter shoppingSelectedFilter = (ShoppingSelectedFilter) other;
            return Intrinsics.m123810e(this.__typename, shoppingSelectedFilter.__typename) && Intrinsics.m123810e(this.shoppingSelectedFilter, shoppingSelectedFilter.shoppingSelectedFilter);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSelectedFilter.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingSelectedFilter(__typename=" + this.__typename + ", shoppingSelectedFilter=" + this.shoppingSelectedFilter + ")";
        }
    }

    public ShoppingSelectedFiltersField(@NotNull String __typename, List<String> list, List<Receiver> list2, List<ShoppingSelectedFilter> list3, @NotNull ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterCommonFields, "shoppingSortAndFilterCommonFields");
        this.__typename = __typename;
        this.selectedFiltersOrdering = list;
        this.receivers = list2;
        this.shoppingSelectedFilters = list3;
        this.shoppingSortAndFilterCommonFields = shoppingSortAndFilterCommonFields;
    }

    /* renamed from: b */
    public static /* synthetic */ ShoppingSelectedFiltersField m276328b(ShoppingSelectedFiltersField shoppingSelectedFiltersField, String str, List list, List list2, List list3, ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shoppingSelectedFiltersField.__typename;
        }
        if ((i14 & 2) != 0) {
            list = shoppingSelectedFiltersField.selectedFiltersOrdering;
        }
        if ((i14 & 4) != 0) {
            list2 = shoppingSelectedFiltersField.receivers;
        }
        if ((i14 & 8) != 0) {
            list3 = shoppingSelectedFiltersField.shoppingSelectedFilters;
        }
        if ((i14 & 16) != 0) {
            shoppingSortAndFilterCommonFields = shoppingSelectedFiltersField.shoppingSortAndFilterCommonFields;
        }
        ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields2 = shoppingSortAndFilterCommonFields;
        List list4 = list2;
        return shoppingSelectedFiltersField.m276329a(str, list, list4, list3, shoppingSortAndFilterCommonFields2);
    }

    @NotNull
    /* renamed from: a */
    public final ShoppingSelectedFiltersField m276329a(@NotNull String __typename, List<String> selectedFiltersOrdering, List<Receiver> receivers, List<ShoppingSelectedFilter> shoppingSelectedFilters, @NotNull ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterCommonFields, "shoppingSortAndFilterCommonFields");
        return new ShoppingSelectedFiltersField(__typename, selectedFiltersOrdering, receivers, shoppingSelectedFilters, shoppingSortAndFilterCommonFields);
    }

    /* renamed from: c */
    public final List<Receiver> m276330c() {
        return this.receivers;
    }

    /* renamed from: d */
    public final List<String> m276331d() {
        return this.selectedFiltersOrdering;
    }

    /* renamed from: e */
    public final List<ShoppingSelectedFilter> m276332e() {
        return this.shoppingSelectedFilters;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingSelectedFiltersField)) {
            return false;
        }
        ShoppingSelectedFiltersField shoppingSelectedFiltersField = (ShoppingSelectedFiltersField) other;
        return Intrinsics.m123810e(this.__typename, shoppingSelectedFiltersField.__typename) && Intrinsics.m123810e(this.selectedFiltersOrdering, shoppingSelectedFiltersField.selectedFiltersOrdering) && Intrinsics.m123810e(this.receivers, shoppingSelectedFiltersField.receivers) && Intrinsics.m123810e(this.shoppingSelectedFilters, shoppingSelectedFiltersField.shoppingSelectedFilters) && Intrinsics.m123810e(this.shoppingSortAndFilterCommonFields, shoppingSelectedFiltersField.shoppingSortAndFilterCommonFields);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final ShoppingSortAndFilterCommonFields getShoppingSortAndFilterCommonFields() {
        return this.shoppingSortAndFilterCommonFields;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        List<String> list = this.selectedFiltersOrdering;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Receiver> list2 = this.receivers;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ShoppingSelectedFilter> list3 = this.shoppingSelectedFilters;
        return ((iHashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31) + this.shoppingSortAndFilterCommonFields.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShoppingSelectedFiltersField(__typename=" + this.__typename + ", selectedFiltersOrdering=" + this.selectedFiltersOrdering + ", receivers=" + this.receivers + ", shoppingSelectedFilters=" + this.shoppingSelectedFilters + ", shoppingSortAndFilterCommonFields=" + this.shoppingSortAndFilterCommonFields + ")";
    }
}
