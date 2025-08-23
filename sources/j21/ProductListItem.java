package j21;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001\u0013B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lj21/i;", "", "", "productId", "Lj21/h;", "productLine", "Lj21/j;", "productUseDates", "<init>", "(Ljava/lang/String;Lj21/h;Lj21/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getProductId", "setProductId", "(Ljava/lang/String;)V", "b", "Lj21/h;", "getProductLine", "()Lj21/h;", "setProductLine", "(Lj21/h;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lj21/j;", "getProductUseDates", "()Lj21/j;", "setProductUseDates", "(Lj21/j;)V", "d", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j21.i, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductListItem {

    /* renamed from: e */
    public static final int f137966e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_id")
    @NotNull
    public String productId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_line")
    public EnumC36010h productLine;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_use_dates")
    public ProductUseDates productUseDates;

    public ProductListItem(@NotNull String productId, EnumC36010h enumC36010h, ProductUseDates productUseDates) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.productId = productId;
        this.productLine = enumC36010h;
        this.productUseDates = productUseDates;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductListItem)) {
            return false;
        }
        ProductListItem productListItem = (ProductListItem) other;
        return Intrinsics.m123810e(this.productId, productListItem.productId) && this.productLine == productListItem.productLine && Intrinsics.m123810e(this.productUseDates, productListItem.productUseDates);
    }

    public int hashCode() {
        int iHashCode = this.productId.hashCode() * 31;
        EnumC36010h enumC36010h = this.productLine;
        int iHashCode2 = (iHashCode + (enumC36010h == null ? 0 : enumC36010h.hashCode())) * 31;
        ProductUseDates productUseDates = this.productUseDates;
        return iHashCode2 + (productUseDates != null ? productUseDates.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductListItem(productId=" + this.productId + ", productLine=" + this.productLine + ", productUseDates=" + this.productUseDates + ")";
    }
}
