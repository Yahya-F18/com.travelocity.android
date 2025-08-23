package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J_\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/Destination;", "", "destinationName", "", "images", "", "Lcom/expedia/bookings/itin/tripstore/data/DestinationImages;", "regionId", "Lcom/expedia/bookings/itin/tripstore/data/RegionId;", "destinationURL", "exploreText", "guideTitleText", "guideSubtitleText", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/data/RegionId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDestinationName", "()Ljava/lang/String;", "getImages", "()Ljava/util/List;", "getRegionId", "()Lcom/expedia/bookings/itin/tripstore/data/RegionId;", "getDestinationURL", "getExploreText", "getGuideTitleText", "getGuideSubtitleText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Destination {
    private final String destinationName;
    private final String destinationURL;
    private final String exploreText;
    private final String guideSubtitleText;
    private final String guideTitleText;

    @NotNull
    private final List<DestinationImages> images;

    @NotNull
    private final RegionId regionId;

    public Destination(String str, @NotNull List<DestinationImages> images, @NotNull RegionId regionId, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        this.destinationName = str;
        this.images = images;
        this.regionId = regionId;
        this.destinationURL = str2;
        this.exploreText = str3;
        this.guideTitleText = str4;
        this.guideSubtitleText = str5;
    }

    public static /* synthetic */ Destination copy$default(Destination destination, String str, List list, RegionId regionId, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = destination.destinationName;
        }
        if ((i14 & 2) != 0) {
            list = destination.images;
        }
        if ((i14 & 4) != 0) {
            regionId = destination.regionId;
        }
        if ((i14 & 8) != 0) {
            str2 = destination.destinationURL;
        }
        if ((i14 & 16) != 0) {
            str3 = destination.exploreText;
        }
        if ((i14 & 32) != 0) {
            str4 = destination.guideTitleText;
        }
        if ((i14 & 64) != 0) {
            str5 = destination.guideSubtitleText;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        RegionId regionId2 = regionId;
        return destination.copy(str, list, regionId2, str2, str8, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDestinationName() {
        return this.destinationName;
    }

    @NotNull
    public final List<DestinationImages> component2() {
        return this.images;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final RegionId getRegionId() {
        return this.regionId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDestinationURL() {
        return this.destinationURL;
    }

    /* renamed from: component5, reason: from getter */
    public final String getExploreText() {
        return this.exploreText;
    }

    /* renamed from: component6, reason: from getter */
    public final String getGuideTitleText() {
        return this.guideTitleText;
    }

    /* renamed from: component7, reason: from getter */
    public final String getGuideSubtitleText() {
        return this.guideSubtitleText;
    }

    @NotNull
    public final Destination copy(String destinationName, @NotNull List<DestinationImages> images, @NotNull RegionId regionId, String destinationURL, String exploreText, String guideTitleText, String guideSubtitleText) {
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        return new Destination(destinationName, images, regionId, destinationURL, exploreText, guideTitleText, guideSubtitleText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Destination)) {
            return false;
        }
        Destination destination = (Destination) other;
        return Intrinsics.m123810e(this.destinationName, destination.destinationName) && Intrinsics.m123810e(this.images, destination.images) && Intrinsics.m123810e(this.regionId, destination.regionId) && Intrinsics.m123810e(this.destinationURL, destination.destinationURL) && Intrinsics.m123810e(this.exploreText, destination.exploreText) && Intrinsics.m123810e(this.guideTitleText, destination.guideTitleText) && Intrinsics.m123810e(this.guideSubtitleText, destination.guideSubtitleText);
    }

    public final String getDestinationName() {
        return this.destinationName;
    }

    public final String getDestinationURL() {
        return this.destinationURL;
    }

    public final String getExploreText() {
        return this.exploreText;
    }

    public final String getGuideSubtitleText() {
        return this.guideSubtitleText;
    }

    public final String getGuideTitleText() {
        return this.guideTitleText;
    }

    @NotNull
    public final List<DestinationImages> getImages() {
        return this.images;
    }

    @NotNull
    public final RegionId getRegionId() {
        return this.regionId;
    }

    public int hashCode() {
        String str = this.destinationName;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.images.hashCode()) * 31) + this.regionId.hashCode()) * 31;
        String str2 = this.destinationURL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.exploreText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.guideTitleText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.guideSubtitleText;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Destination(destinationName=" + this.destinationName + ", images=" + this.images + ", regionId=" + this.regionId + ", destinationURL=" + this.destinationURL + ", exploreText=" + this.exploreText + ", guideTitleText=" + this.guideTitleText + ", guideSubtitleText=" + this.guideSubtitleText + ")";
    }
}
