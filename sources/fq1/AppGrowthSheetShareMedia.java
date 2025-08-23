package fq1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import ke.HttpURI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.ImageWithDimensions;
import p813zj.Video;

/* compiled from: AppGrowthSheetData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0015\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m122960d2 = {"Lfq1/j0;", "", "", "type", "Lzj/c1;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lke/x1;", "http", "Lzj/qd;", "video", "<init>", "(Ljava/lang/String;Lzj/c1;Lke/x1;Lzj/qd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lzj/c1;", "()Lzj/c1;", "Lke/x1;", "()Lke/x1;", "d", "Lzj/qd;", "()Lzj/qd;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fq1.j0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AppGrowthSheetShareMedia {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ImageWithDimensions image;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final HttpURI http;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Video video;

    public AppGrowthSheetShareMedia(@NotNull String type, ImageWithDimensions imageWithDimensions, HttpURI httpURI, Video video) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.image = imageWithDimensions;
        this.http = httpURI;
        this.video = video;
    }

    /* renamed from: a, reason: from getter */
    public final HttpURI getHttp() {
        return this.http;
    }

    /* renamed from: b, reason: from getter */
    public final ImageWithDimensions getImage() {
        return this.image;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: d, reason: from getter */
    public final Video getVideo() {
        return this.video;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppGrowthSheetShareMedia)) {
            return false;
        }
        AppGrowthSheetShareMedia appGrowthSheetShareMedia = (AppGrowthSheetShareMedia) other;
        return Intrinsics.m123810e(this.type, appGrowthSheetShareMedia.type) && Intrinsics.m123810e(this.image, appGrowthSheetShareMedia.image) && Intrinsics.m123810e(this.http, appGrowthSheetShareMedia.http) && Intrinsics.m123810e(this.video, appGrowthSheetShareMedia.video);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        ImageWithDimensions imageWithDimensions = this.image;
        int iHashCode2 = (iHashCode + (imageWithDimensions == null ? 0 : imageWithDimensions.hashCode())) * 31;
        HttpURI httpURI = this.http;
        int iHashCode3 = (iHashCode2 + (httpURI == null ? 0 : httpURI.hashCode())) * 31;
        Video video = this.video;
        return iHashCode3 + (video != null ? video.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AppGrowthSheetShareMedia(type=" + this.type + ", image=" + this.image + ", http=" + this.http + ", video=" + this.video + ")";
    }

    public /* synthetic */ AppGrowthSheetShareMedia(String str, ImageWithDimensions imageWithDimensions, HttpURI httpURI, Video video, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : imageWithDimensions, (i14 & 4) != 0 ? null : httpURI, (i14 & 8) != 0 ? null : video);
    }
}
