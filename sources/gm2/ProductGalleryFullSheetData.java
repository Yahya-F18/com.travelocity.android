package gm2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lgm2/n;", "", "Lmd0/jx2;", "productIdentifier", "", "productName", "<init>", "(Lmd0/jx2;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/jx2;", "()Lmd0/jx2;", "b", "Ljava/lang/String;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProductGalleryFullSheetData {

    /* renamed from: c */
    public static final int f113614c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductIdentifierInput productIdentifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String productName;

    public ProductGalleryFullSheetData(@NotNull ProductIdentifierInput productIdentifier, @NotNull String productName) {
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        Intrinsics.checkNotNullParameter(productName, "productName");
        this.productIdentifier = productIdentifier;
        this.productName = productName;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ProductIdentifierInput getProductIdentifier() {
        return this.productIdentifier;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductGalleryFullSheetData)) {
            return false;
        }
        ProductGalleryFullSheetData productGalleryFullSheetData = (ProductGalleryFullSheetData) other;
        return Intrinsics.m123810e(this.productIdentifier, productGalleryFullSheetData.productIdentifier) && Intrinsics.m123810e(this.productName, productGalleryFullSheetData.productName);
    }

    public int hashCode() {
        return (this.productIdentifier.hashCode() * 31) + this.productName.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductGalleryFullSheetData(productIdentifier=" + this.productIdentifier + ", productName=" + this.productName + ")";
    }
}
