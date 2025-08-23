package yf1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002\u0011\u0016B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lyf1/c;", "", "", "productId", "", "searchSponsoredBool", "", "searchProductPosition", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getProductId", "setProductId", "(Ljava/lang/String;)V", "b", "Ljava/lang/Boolean;", "getSearchSponsoredBool", "()Ljava/lang/Boolean;", "setSearchSponsoredBool", "(Ljava/lang/Boolean;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Integer;", "getSearchProductPosition", "()Ljava/lang/Integer;", "setSearchProductPosition", "(Ljava/lang/Integer;)V", "d", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yf1.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductListItem {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f352185e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_id")
    public String productId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_sponsored_bool")
    public Boolean searchSponsoredBool;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_product_position")
    public Integer searchProductPosition;

    /* compiled from: ProductListItem.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyf1/c$a;", "", "<init>", "()V", "", "productId", "b", "(Ljava/lang/String;)Lyf1/c$a;", "", "searchSponsoredBool", "d", "(Ljava/lang/Boolean;)Lyf1/c$a;", "", "searchProductPosition", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Integer;)Lyf1/c$a;", "Lyf1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lyf1/c;", "Ljava/lang/String;", "Ljava/lang/Boolean;", "Ljava/lang/Integer;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yf1.c$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public String productId;

        /* renamed from: b, reason: from kotlin metadata */
        public Boolean searchSponsoredBool;

        /* renamed from: c, reason: from kotlin metadata */
        public Integer searchProductPosition;

        @NotNull
        /* renamed from: a */
        public final ProductListItem m268158a() {
            return new ProductListItem(this.productId, this.searchSponsoredBool, this.searchProductPosition);
        }

        @NotNull
        /* renamed from: b */
        public final a m268159b(String productId) {
            this.productId = productId;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m268160c(Integer searchProductPosition) {
            this.searchProductPosition = searchProductPosition;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m268161d(Boolean searchSponsoredBool) {
            this.searchSponsoredBool = searchSponsoredBool;
            return this;
        }
    }

    /* compiled from: ProductListItem.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lyf1/c$b;", "", "<init>", "()V", "Lyf1/c$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lyf1/c$a;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yf1.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m268162a() {
            return new a();
        }

        public Companion() {
        }
    }

    public ProductListItem() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductListItem)) {
            return false;
        }
        ProductListItem productListItem = (ProductListItem) other;
        return Intrinsics.m123810e(this.productId, productListItem.productId) && Intrinsics.m123810e(this.searchSponsoredBool, productListItem.searchSponsoredBool) && Intrinsics.m123810e(this.searchProductPosition, productListItem.searchProductPosition);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.searchSponsoredBool;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.searchProductPosition;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductListItem(productId=" + this.productId + ", searchSponsoredBool=" + this.searchSponsoredBool + ", searchProductPosition=" + this.searchProductPosition + ")";
    }

    public ProductListItem(String str, Boolean bool, Integer num) {
        this.productId = str;
        this.searchSponsoredBool = bool;
        this.searchProductPosition = num;
    }

    public /* synthetic */ ProductListItem(String str, Boolean bool, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : bool, (i14 & 4) != 0 ? null : num);
    }
}
