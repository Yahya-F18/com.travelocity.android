package com.expedia.p125lx.searchresults.map;

import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.Coordinates;

/* compiled from: ActivityMapData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JB\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015¨\u0006)"}, m122960d2 = {"Lcom/expedia/lx/searchresults/map/ActivityItem;", "", "", "activityId", "Lzj/n;", "coordinates", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/lx/searchresults/map/PriceSection;", "priceSection", "Lcom/expedia/lx/searchresults/map/DetailSection;", "detailSection", "<init>", "(Ljava/lang/String;Lzj/n;Ljava/lang/String;Lcom/expedia/lx/searchresults/map/PriceSection;Lcom/expedia/lx/searchresults/map/DetailSection;)V", "component1", "()Ljava/lang/String;", "component2", "()Lzj/n;", "component3", "component4", "()Lcom/expedia/lx/searchresults/map/PriceSection;", "component5", "()Lcom/expedia/lx/searchresults/map/DetailSection;", "copy", "(Ljava/lang/String;Lzj/n;Ljava/lang/String;Lcom/expedia/lx/searchresults/map/PriceSection;Lcom/expedia/lx/searchresults/map/DetailSection;)Lcom/expedia/lx/searchresults/map/ActivityItem;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getActivityId", "Lzj/n;", "getCoordinates", "getImage", "Lcom/expedia/lx/searchresults/map/PriceSection;", "getPriceSection", "Lcom/expedia/lx/searchresults/map/DetailSection;", "getDetailSection", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ActivityItem {
    public static final int $stable = 8;

    @NotNull
    private final String activityId;

    @NotNull
    private final Coordinates coordinates;

    @NotNull
    private final DetailSection detailSection;

    @NotNull
    private final String image;

    @NotNull
    private final PriceSection priceSection;

    public ActivityItem(@NotNull String activityId, @NotNull Coordinates coordinates, @NotNull String image, @NotNull PriceSection priceSection, @NotNull DetailSection detailSection) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(priceSection, "priceSection");
        Intrinsics.checkNotNullParameter(detailSection, "detailSection");
        this.activityId = activityId;
        this.coordinates = coordinates;
        this.image = image;
        this.priceSection = priceSection;
        this.detailSection = detailSection;
    }

    public static /* synthetic */ ActivityItem copy$default(ActivityItem activityItem, String str, Coordinates coordinates, String str2, PriceSection priceSection, DetailSection detailSection, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = activityItem.activityId;
        }
        if ((i14 & 2) != 0) {
            coordinates = activityItem.coordinates;
        }
        if ((i14 & 4) != 0) {
            str2 = activityItem.image;
        }
        if ((i14 & 8) != 0) {
            priceSection = activityItem.priceSection;
        }
        if ((i14 & 16) != 0) {
            detailSection = activityItem.detailSection;
        }
        DetailSection detailSection2 = detailSection;
        String str3 = str2;
        return activityItem.copy(str, coordinates, str3, priceSection, detailSection2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final PriceSection getPriceSection() {
        return this.priceSection;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final DetailSection getDetailSection() {
        return this.detailSection;
    }

    @NotNull
    public final ActivityItem copy(@NotNull String activityId, @NotNull Coordinates coordinates, @NotNull String image, @NotNull PriceSection priceSection, @NotNull DetailSection detailSection) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(priceSection, "priceSection");
        Intrinsics.checkNotNullParameter(detailSection, "detailSection");
        return new ActivityItem(activityId, coordinates, image, priceSection, detailSection);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityItem)) {
            return false;
        }
        ActivityItem activityItem = (ActivityItem) other;
        return Intrinsics.m123810e(this.activityId, activityItem.activityId) && Intrinsics.m123810e(this.coordinates, activityItem.coordinates) && Intrinsics.m123810e(this.image, activityItem.image) && Intrinsics.m123810e(this.priceSection, activityItem.priceSection) && Intrinsics.m123810e(this.detailSection, activityItem.detailSection);
    }

    @NotNull
    public final String getActivityId() {
        return this.activityId;
    }

    @NotNull
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    public final DetailSection getDetailSection() {
        return this.detailSection;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final PriceSection getPriceSection() {
        return this.priceSection;
    }

    public int hashCode() {
        return (((((((this.activityId.hashCode() * 31) + this.coordinates.hashCode()) * 31) + this.image.hashCode()) * 31) + this.priceSection.hashCode()) * 31) + this.detailSection.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityItem(activityId=" + this.activityId + ", coordinates=" + this.coordinates + ", image=" + this.image + ", priceSection=" + this.priceSection + ", detailSection=" + this.detailSection + ")";
    }
}
