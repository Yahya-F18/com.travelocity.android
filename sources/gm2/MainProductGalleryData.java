package gm2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gm2.ProductGalleryAnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0015\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lgm2/e;", "", "", "imageSize", "imageIndex", "", "filterSelection", "Lgm2/o;", "listType", "Lgm2/l$a;", "productGalleryInteractionType", "<init>", "(Ljava/lang/Integer;ILjava/lang/String;Lgm2/o;Lgm2/l$a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Integer;", "b", "I", "Ljava/lang/String;", "d", "Lgm2/o;", "()Lgm2/o;", "e", "Lgm2/l$a;", "()Lgm2/l$a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class MainProductGalleryData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Integer imageSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int imageIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String filterSelection;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnumC30361o listType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductGalleryAnalyticsData.a productGalleryInteractionType;

    public MainProductGalleryData(Integer num, int i14, @NotNull String filterSelection, EnumC30361o enumC30361o, @NotNull ProductGalleryAnalyticsData.a productGalleryInteractionType) {
        Intrinsics.checkNotNullParameter(filterSelection, "filterSelection");
        Intrinsics.checkNotNullParameter(productGalleryInteractionType, "productGalleryInteractionType");
        this.imageSize = num;
        this.imageIndex = i14;
        this.filterSelection = filterSelection;
        this.listType = enumC30361o;
        this.productGalleryInteractionType = productGalleryInteractionType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getFilterSelection() {
        return this.filterSelection;
    }

    /* renamed from: b, reason: from getter */
    public final int getImageIndex() {
        return this.imageIndex;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getImageSize() {
        return this.imageSize;
    }

    /* renamed from: d, reason: from getter */
    public final EnumC30361o getListType() {
        return this.listType;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ProductGalleryAnalyticsData.a getProductGalleryInteractionType() {
        return this.productGalleryInteractionType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MainProductGalleryData)) {
            return false;
        }
        MainProductGalleryData mainProductGalleryData = (MainProductGalleryData) other;
        return Intrinsics.m123810e(this.imageSize, mainProductGalleryData.imageSize) && this.imageIndex == mainProductGalleryData.imageIndex && Intrinsics.m123810e(this.filterSelection, mainProductGalleryData.filterSelection) && this.listType == mainProductGalleryData.listType && this.productGalleryInteractionType == mainProductGalleryData.productGalleryInteractionType;
    }

    public int hashCode() {
        Integer num = this.imageSize;
        int iHashCode = (((((num == null ? 0 : num.hashCode()) * 31) + Integer.hashCode(this.imageIndex)) * 31) + this.filterSelection.hashCode()) * 31;
        EnumC30361o enumC30361o = this.listType;
        return ((iHashCode + (enumC30361o != null ? enumC30361o.hashCode() : 0)) * 31) + this.productGalleryInteractionType.hashCode();
    }

    @NotNull
    public String toString() {
        return "MainProductGalleryData(imageSize=" + this.imageSize + ", imageIndex=" + this.imageIndex + ", filterSelection=" + this.filterSelection + ", listType=" + this.listType + ", productGalleryInteractionType=" + this.productGalleryInteractionType + ")";
    }
}
