package gm2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p453ns.ProductImageGallery;
import p453ns.ProductScrollToButton;

/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lgm2/k;", "", "", "productId", "productName", "", "Lns/m0$a;", "categorizedImage", "Lns/a1;", "scrollToButtonData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lns/a1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getProductName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "Lns/a1;", "()Lns/a1;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.k, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProductFullGalleryData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String productId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String productName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<ProductImageGallery.CategorizedImage> categorizedImage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ProductScrollToButton scrollToButtonData;

    public ProductFullGalleryData(String str, String str2, List<ProductImageGallery.CategorizedImage> list, ProductScrollToButton productScrollToButton) {
        this.productId = str;
        this.productName = str2;
        this.categorizedImage = list;
        this.scrollToButtonData = productScrollToButton;
    }

    /* renamed from: a */
    public final List<ProductImageGallery.CategorizedImage> m90698a() {
        return this.categorizedImage;
    }

    /* renamed from: b, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* renamed from: c, reason: from getter */
    public final ProductScrollToButton getScrollToButtonData() {
        return this.scrollToButtonData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductFullGalleryData)) {
            return false;
        }
        ProductFullGalleryData productFullGalleryData = (ProductFullGalleryData) other;
        return Intrinsics.m123810e(this.productId, productFullGalleryData.productId) && Intrinsics.m123810e(this.productName, productFullGalleryData.productName) && Intrinsics.m123810e(this.categorizedImage, productFullGalleryData.categorizedImage) && Intrinsics.m123810e(this.scrollToButtonData, productFullGalleryData.scrollToButtonData);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ProductImageGallery.CategorizedImage> list = this.categorizedImage;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ProductScrollToButton productScrollToButton = this.scrollToButtonData;
        return iHashCode3 + (productScrollToButton != null ? productScrollToButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductFullGalleryData(productId=" + this.productId + ", productName=" + this.productName + ", categorizedImage=" + this.categorizedImage + ", scrollToButtonData=" + this.scrollToButtonData + ")";
    }
}
