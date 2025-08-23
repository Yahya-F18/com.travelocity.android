package p497oy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingProductCardSheetSection.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0016B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/ye;", "Lma/m0;", "", "Loy/ye$a;", "lineItems", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.ye, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ShoppingProductCardSheetSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<LineItem> lineItems;

    /* compiled from: ShoppingProductCardSheetSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/ye$a;", "", "", "__typename", "Loy/ye$b;", "onShoppingProductCardSheetSectionLineItem", "<init>", "(Ljava/lang/String;Loy/ye$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/ye$b;", "()Loy/ye$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.ye$a, reason: from toString */
    public static final /* data */ class LineItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnShoppingProductCardSheetSectionLineItem onShoppingProductCardSheetSectionLineItem;

        public LineItem(@NotNull String __typename, @NotNull OnShoppingProductCardSheetSectionLineItem onShoppingProductCardSheetSectionLineItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onShoppingProductCardSheetSectionLineItem, "onShoppingProductCardSheetSectionLineItem");
            this.__typename = __typename;
            this.onShoppingProductCardSheetSectionLineItem = onShoppingProductCardSheetSectionLineItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnShoppingProductCardSheetSectionLineItem getOnShoppingProductCardSheetSectionLineItem() {
            return this.onShoppingProductCardSheetSectionLineItem;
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
            if (!(other instanceof LineItem)) {
                return false;
            }
            LineItem lineItem = (LineItem) other;
            return Intrinsics.m123810e(this.__typename, lineItem.__typename) && Intrinsics.m123810e(this.onShoppingProductCardSheetSectionLineItem, lineItem.onShoppingProductCardSheetSectionLineItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onShoppingProductCardSheetSectionLineItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "LineItem(__typename=" + this.__typename + ", onShoppingProductCardSheetSectionLineItem=" + this.onShoppingProductCardSheetSectionLineItem + ")";
        }
    }

    /* compiled from: ShoppingProductCardSheetSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/ye$b;", "", "", "__typename", "Loy/cf;", "shoppingProductCardSheetSectionLineItem", "<init>", "(Ljava/lang/String;Loy/cf;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/cf;", "()Loy/cf;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.ye$b, reason: from toString */
    public static final /* data */ class OnShoppingProductCardSheetSectionLineItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingProductCardSheetSectionLineItem shoppingProductCardSheetSectionLineItem;

        public OnShoppingProductCardSheetSectionLineItem(@NotNull String __typename, @NotNull ShoppingProductCardSheetSectionLineItem shoppingProductCardSheetSectionLineItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingProductCardSheetSectionLineItem, "shoppingProductCardSheetSectionLineItem");
            this.__typename = __typename;
            this.shoppingProductCardSheetSectionLineItem = shoppingProductCardSheetSectionLineItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingProductCardSheetSectionLineItem getShoppingProductCardSheetSectionLineItem() {
            return this.shoppingProductCardSheetSectionLineItem;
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
            if (!(other instanceof OnShoppingProductCardSheetSectionLineItem)) {
                return false;
            }
            OnShoppingProductCardSheetSectionLineItem onShoppingProductCardSheetSectionLineItem = (OnShoppingProductCardSheetSectionLineItem) other;
            return Intrinsics.m123810e(this.__typename, onShoppingProductCardSheetSectionLineItem.__typename) && Intrinsics.m123810e(this.shoppingProductCardSheetSectionLineItem, onShoppingProductCardSheetSectionLineItem.shoppingProductCardSheetSectionLineItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingProductCardSheetSectionLineItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingProductCardSheetSectionLineItem(__typename=" + this.__typename + ", shoppingProductCardSheetSectionLineItem=" + this.shoppingProductCardSheetSectionLineItem + ")";
        }
    }

    public ShoppingProductCardSheetSection(List<LineItem> list) {
        this.lineItems = list;
    }

    /* renamed from: a */
    public final List<LineItem> m184511a() {
        return this.lineItems;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ShoppingProductCardSheetSection) && Intrinsics.m123810e(this.lineItems, ((ShoppingProductCardSheetSection) other).lineItems);
    }

    public int hashCode() {
        List<LineItem> list = this.lineItems;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShoppingProductCardSheetSection(lineItems=" + this.lineItems + ")";
    }
}
