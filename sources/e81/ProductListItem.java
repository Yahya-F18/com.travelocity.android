package e81;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Le81/g;", "", "Le81/f;", "productLine", "", "productId", "", "searchProductPosition", "<init>", "(Le81/f;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le81/f;", "getProductLine", "()Le81/f;", "setProductLine", "(Le81/f;)V", "b", "Ljava/lang/String;", "getProductId", "setProductId", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "getSearchProductPosition", "setSearchProductPosition", "(I)V", "d", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e81.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductListItem {

    /* renamed from: e */
    public static final int f86435e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_line")
    @NotNull
    public EnumC24328f productLine;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_id")
    @NotNull
    public String productId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_product_position")
    public int searchProductPosition;

    public ProductListItem(@NotNull EnumC24328f productLine, @NotNull String productId, int i14) {
        Intrinsics.checkNotNullParameter(productLine, "productLine");
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.productLine = productLine;
        this.productId = productId;
        this.searchProductPosition = i14;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductListItem)) {
            return false;
        }
        ProductListItem productListItem = (ProductListItem) other;
        return this.productLine == productListItem.productLine && Intrinsics.m123810e(this.productId, productListItem.productId) && this.searchProductPosition == productListItem.searchProductPosition;
    }

    public int hashCode() {
        return (((this.productLine.hashCode() * 31) + this.productId.hashCode()) * 31) + Integer.hashCode(this.searchProductPosition);
    }

    @NotNull
    public String toString() {
        return "ProductListItem(productLine=" + this.productLine + ", productId=" + this.productId + ", searchProductPosition=" + this.searchProductPosition + ")";
    }
}
