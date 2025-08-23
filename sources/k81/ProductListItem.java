package k81;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001\u0015B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lk81/i;", "", "", "productId", "Lk81/k;", "productUseDates", "Lk81/g;", "pricing", "Lk81/h;", "productLine", "<init>", "(Ljava/lang/String;Lk81/k;Lk81/g;Lk81/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getProductId", "setProductId", "(Ljava/lang/String;)V", "b", "Lk81/k;", "getProductUseDates", "()Lk81/k;", "setProductUseDates", "(Lk81/k;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lk81/g;", "getPricing", "()Lk81/g;", "setPricing", "(Lk81/g;)V", "d", "Lk81/h;", "getProductLine", "()Lk81/h;", "setProductLine", "(Lk81/h;)V", "e", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k81.i, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductListItem {

    /* renamed from: f */
    public static final int f150563f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_id")
    public String productId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_use_dates")
    public ProductUseDates productUseDates;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("pricing")
    public Pricing pricing;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_line")
    public EnumC38869h productLine;

    public ProductListItem() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductListItem)) {
            return false;
        }
        ProductListItem productListItem = (ProductListItem) other;
        return Intrinsics.m123810e(this.productId, productListItem.productId) && Intrinsics.m123810e(this.productUseDates, productListItem.productUseDates) && Intrinsics.m123810e(this.pricing, productListItem.pricing) && this.productLine == productListItem.productLine;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ProductUseDates productUseDates = this.productUseDates;
        int iHashCode2 = (iHashCode + (productUseDates == null ? 0 : productUseDates.hashCode())) * 31;
        Pricing pricing = this.pricing;
        int iHashCode3 = (iHashCode2 + (pricing == null ? 0 : pricing.hashCode())) * 31;
        EnumC38869h enumC38869h = this.productLine;
        return iHashCode3 + (enumC38869h != null ? enumC38869h.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductListItem(productId=" + this.productId + ", productUseDates=" + this.productUseDates + ", pricing=" + this.pricing + ", productLine=" + this.productLine + ")";
    }

    public ProductListItem(String str, ProductUseDates productUseDates, Pricing pricing, EnumC38869h enumC38869h) {
        this.productId = str;
        this.productUseDates = productUseDates;
        this.pricing = pricing;
        this.productLine = enumC38869h;
    }

    public /* synthetic */ ProductListItem(String str, ProductUseDates productUseDates, Pricing pricing, EnumC38869h enumC38869h, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : productUseDates, (i14 & 4) != 0 ? null : pricing, (i14 & 8) != 0 ? null : enumC38869h);
    }
}
