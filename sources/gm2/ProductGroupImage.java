package gm2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p453ns.ProductCategorizedImages;

/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lgm2/t;", "", "Lns/m;", "group", "", "currentIndex", "", "productId", "<init>", "(Lns/m;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lns/m;", "b", "()Lns/m;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.t, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProductGroupImage {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ProductCategorizedImages group;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer currentIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String productId;

    public ProductGroupImage() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final Integer getCurrentIndex() {
        return this.currentIndex;
    }

    /* renamed from: b, reason: from getter */
    public final ProductCategorizedImages getGroup() {
        return this.group;
    }

    /* renamed from: c, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductGroupImage)) {
            return false;
        }
        ProductGroupImage productGroupImage = (ProductGroupImage) other;
        return Intrinsics.m123810e(this.group, productGroupImage.group) && Intrinsics.m123810e(this.currentIndex, productGroupImage.currentIndex) && Intrinsics.m123810e(this.productId, productGroupImage.productId);
    }

    public int hashCode() {
        ProductCategorizedImages productCategorizedImages = this.group;
        int iHashCode = (productCategorizedImages == null ? 0 : productCategorizedImages.hashCode()) * 31;
        Integer num = this.currentIndex;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.productId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductGroupImage(group=" + this.group + ", currentIndex=" + this.currentIndex + ", productId=" + this.productId + ")";
    }

    public ProductGroupImage(ProductCategorizedImages productCategorizedImages, Integer num, String str) {
        this.group = productCategorizedImages;
        this.currentIndex = num;
        this.productId = str;
    }

    public /* synthetic */ ProductGroupImage(ProductCategorizedImages productCategorizedImages, Integer num, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : productCategorizedImages, (i14 & 2) != 0 ? null : num, (i14 & 4) != 0 ? null : str);
    }
}
