package b81;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001\u0012B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lb81/g;", "", "", "productId", "Lb81/f;", "productLine", "", "searchProductPosition", "<init>", "(Ljava/lang/String;Lb81/f;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getProductId", "setProductId", "(Ljava/lang/String;)V", "b", "Lb81/f;", "getProductLine", "()Lb81/f;", "setProductLine", "(Lb81/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Integer;", "getSearchProductPosition", "()Ljava/lang/Integer;", "setSearchProductPosition", "(Ljava/lang/Integer;)V", "d", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b81.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductListItem {

    /* renamed from: e */
    public static final int f32330e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_id")
    @NotNull
    public String productId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_line")
    @NotNull
    public EnumC6176f productLine;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_product_position")
    public Integer searchProductPosition;

    public ProductListItem(@NotNull String productId, @NotNull EnumC6176f productLine, Integer num) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productLine, "productLine");
        this.productId = productId;
        this.productLine = productLine;
        this.searchProductPosition = num;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductListItem)) {
            return false;
        }
        ProductListItem productListItem = (ProductListItem) other;
        return Intrinsics.m123810e(this.productId, productListItem.productId) && this.productLine == productListItem.productLine && Intrinsics.m123810e(this.searchProductPosition, productListItem.searchProductPosition);
    }

    public int hashCode() {
        int iHashCode = ((this.productId.hashCode() * 31) + this.productLine.hashCode()) * 31;
        Integer num = this.searchProductPosition;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProductListItem(productId=" + this.productId + ", productLine=" + this.productLine + ", searchProductPosition=" + this.searchProductPosition + ")";
    }

    public /* synthetic */ ProductListItem(String str, EnumC6176f enumC6176f, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, enumC6176f, (i14 & 4) != 0 ? null : num);
    }
}
