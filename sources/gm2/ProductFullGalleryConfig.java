package gm2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b!\u0010\u0019R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b\u001a\u0010#¨\u0006$"}, m122960d2 = {"Lgm2/j;", "", "", "isPinchToZoomEnabled", "", "currentIndex", "Lgm2/o;", "productGalleryListType", "", "selectedLabel", "showSeeAllReviewsButton", "Lgm2/f;", "navigationIconData", "<init>", "(ZILgm2/o;Ljava/lang/String;ZLgm2/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PhoneLaunchActivity.TAG, "()Z", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lgm2/o;", "()Lgm2/o;", "d", "Ljava/lang/String;", "e", "Lgm2/f;", "()Lgm2/f;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.j, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProductFullGalleryConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isPinchToZoomEnabled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int currentIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC30361o productGalleryListType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String selectedLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean showSeeAllReviewsButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final NavigationIconData navigationIconData;

    public ProductFullGalleryConfig() {
        this(false, 0, null, null, false, null, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final NavigationIconData getNavigationIconData() {
        return this.navigationIconData;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC30361o getProductGalleryListType() {
        return this.productGalleryListType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSelectedLabel() {
        return this.selectedLabel;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowSeeAllReviewsButton() {
        return this.showSeeAllReviewsButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductFullGalleryConfig)) {
            return false;
        }
        ProductFullGalleryConfig productFullGalleryConfig = (ProductFullGalleryConfig) other;
        return this.isPinchToZoomEnabled == productFullGalleryConfig.isPinchToZoomEnabled && this.currentIndex == productFullGalleryConfig.currentIndex && this.productGalleryListType == productFullGalleryConfig.productGalleryListType && Intrinsics.m123810e(this.selectedLabel, productFullGalleryConfig.selectedLabel) && this.showSeeAllReviewsButton == productFullGalleryConfig.showSeeAllReviewsButton && Intrinsics.m123810e(this.navigationIconData, productFullGalleryConfig.navigationIconData);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsPinchToZoomEnabled() {
        return this.isPinchToZoomEnabled;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.isPinchToZoomEnabled) * 31) + Integer.hashCode(this.currentIndex)) * 31) + this.productGalleryListType.hashCode()) * 31) + this.selectedLabel.hashCode()) * 31) + Boolean.hashCode(this.showSeeAllReviewsButton)) * 31) + this.navigationIconData.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductFullGalleryConfig(isPinchToZoomEnabled=" + this.isPinchToZoomEnabled + ", currentIndex=" + this.currentIndex + ", productGalleryListType=" + this.productGalleryListType + ", selectedLabel=" + this.selectedLabel + ", showSeeAllReviewsButton=" + this.showSeeAllReviewsButton + ", navigationIconData=" + this.navigationIconData + ")";
    }

    public ProductFullGalleryConfig(boolean z14, int i14, @NotNull EnumC30361o productGalleryListType, @NotNull String selectedLabel, boolean z15, @NotNull NavigationIconData navigationIconData) {
        Intrinsics.checkNotNullParameter(productGalleryListType, "productGalleryListType");
        Intrinsics.checkNotNullParameter(selectedLabel, "selectedLabel");
        Intrinsics.checkNotNullParameter(navigationIconData, "navigationIconData");
        this.isPinchToZoomEnabled = z14;
        this.currentIndex = i14;
        this.productGalleryListType = productGalleryListType;
        this.selectedLabel = selectedLabel;
        this.showSeeAllReviewsButton = z15;
        this.navigationIconData = navigationIconData;
    }

    public /* synthetic */ ProductFullGalleryConfig(boolean z14, int i14, EnumC30361o enumC30361o, String str, boolean z15, NavigationIconData navigationIconData, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? false : z14, (i15 & 2) != 0 ? 0 : i14, (i15 & 4) != 0 ? EnumC30361o.f113618e : enumC30361o, (i15 & 8) != 0 ? "" : str, (i15 & 16) != 0 ? true : z15, (i15 & 32) != 0 ? new NavigationIconData(null, null, 3, null) : navigationIconData);
    }
}
