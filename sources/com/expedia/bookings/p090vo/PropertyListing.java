package com.expedia.bookings.p090vo;

import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.expedia.bookings.data.Coords;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyListing.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003Jw\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u000fHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 ¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/vo/PropertyListing;", "", "id", "", "name", "gaiaId", "coords", "Lcom/expedia/bookings/data/Coords;", "rating", "Lcom/expedia/bookings/vo/Rating;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "regionName", "regionShortName", "totalReviews", "", "scoreDenominator", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/Coords;Lcom/expedia/bookings/vo/Rating;Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;Ljava/lang/String;Ljava/lang/String;II)V", "getId", "()Ljava/lang/String;", "getName", "getGaiaId", "getCoords", "()Lcom/expedia/bookings/data/Coords;", "getRating", "()Lcom/expedia/bookings/vo/Rating;", "getImage", "()Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "getRegionName", "getRegionShortName", "getTotalReviews", "()I", "getScoreDenominator", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PropertyListing {
    public static final int $stable = 8;
    private final Coords coords;

    @NotNull
    private final String gaiaId;

    @NotNull
    private final String id;
    private final DrawableProvider image;

    @NotNull
    private final String name;
    private final Rating rating;
    private final String regionName;
    private final String regionShortName;
    private final int scoreDenominator;
    private final int totalReviews;

    public PropertyListing(@NotNull String id4, @NotNull String name, @NotNull String gaiaId, Coords coords, Rating rating, DrawableProvider drawableProvider, String str, String str2, int i14, int i15) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        this.id = id4;
        this.name = name;
        this.gaiaId = gaiaId;
        this.coords = coords;
        this.rating = rating;
        this.image = drawableProvider;
        this.regionName = str;
        this.regionShortName = str2;
        this.totalReviews = i14;
        this.scoreDenominator = i15;
    }

    public static /* synthetic */ PropertyListing copy$default(PropertyListing propertyListing, String str, String str2, String str3, Coords coords, Rating rating, DrawableProvider drawableProvider, String str4, String str5, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = propertyListing.id;
        }
        if ((i16 & 2) != 0) {
            str2 = propertyListing.name;
        }
        if ((i16 & 4) != 0) {
            str3 = propertyListing.gaiaId;
        }
        if ((i16 & 8) != 0) {
            coords = propertyListing.coords;
        }
        if ((i16 & 16) != 0) {
            rating = propertyListing.rating;
        }
        if ((i16 & 32) != 0) {
            drawableProvider = propertyListing.image;
        }
        if ((i16 & 64) != 0) {
            str4 = propertyListing.regionName;
        }
        if ((i16 & 128) != 0) {
            str5 = propertyListing.regionShortName;
        }
        if ((i16 & 256) != 0) {
            i14 = propertyListing.totalReviews;
        }
        if ((i16 & 512) != 0) {
            i15 = propertyListing.scoreDenominator;
        }
        int i17 = i14;
        int i18 = i15;
        String str6 = str4;
        String str7 = str5;
        Rating rating2 = rating;
        DrawableProvider drawableProvider2 = drawableProvider;
        return propertyListing.copy(str, str2, str3, coords, rating2, drawableProvider2, str6, str7, i17, i18);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final int getScoreDenominator() {
        return this.scoreDenominator;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    /* renamed from: component4, reason: from getter */
    public final Coords getCoords() {
        return this.coords;
    }

    /* renamed from: component5, reason: from getter */
    public final Rating getRating() {
        return this.rating;
    }

    /* renamed from: component6, reason: from getter */
    public final DrawableProvider getImage() {
        return this.image;
    }

    /* renamed from: component7, reason: from getter */
    public final String getRegionName() {
        return this.regionName;
    }

    /* renamed from: component8, reason: from getter */
    public final String getRegionShortName() {
        return this.regionShortName;
    }

    /* renamed from: component9, reason: from getter */
    public final int getTotalReviews() {
        return this.totalReviews;
    }

    @NotNull
    public final PropertyListing copy(@NotNull String id4, @NotNull String name, @NotNull String gaiaId, Coords coords, Rating rating, DrawableProvider image, String regionName, String regionShortName, int totalReviews, int scoreDenominator) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        return new PropertyListing(id4, name, gaiaId, coords, rating, image, regionName, regionShortName, totalReviews, scoreDenominator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyListing)) {
            return false;
        }
        PropertyListing propertyListing = (PropertyListing) other;
        return Intrinsics.m123810e(this.id, propertyListing.id) && Intrinsics.m123810e(this.name, propertyListing.name) && Intrinsics.m123810e(this.gaiaId, propertyListing.gaiaId) && Intrinsics.m123810e(this.coords, propertyListing.coords) && Intrinsics.m123810e(this.rating, propertyListing.rating) && Intrinsics.m123810e(this.image, propertyListing.image) && Intrinsics.m123810e(this.regionName, propertyListing.regionName) && Intrinsics.m123810e(this.regionShortName, propertyListing.regionShortName) && this.totalReviews == propertyListing.totalReviews && this.scoreDenominator == propertyListing.scoreDenominator;
    }

    public final Coords getCoords() {
        return this.coords;
    }

    @NotNull
    public final String getGaiaId() {
        return this.gaiaId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final DrawableProvider getImage() {
        return this.image;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final Rating getRating() {
        return this.rating;
    }

    public final String getRegionName() {
        return this.regionName;
    }

    public final String getRegionShortName() {
        return this.regionShortName;
    }

    public final int getScoreDenominator() {
        return this.scoreDenominator;
    }

    public final int getTotalReviews() {
        return this.totalReviews;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.gaiaId.hashCode()) * 31;
        Coords coords = this.coords;
        int iHashCode2 = (iHashCode + (coords == null ? 0 : coords.hashCode())) * 31;
        Rating rating = this.rating;
        int iHashCode3 = (iHashCode2 + (rating == null ? 0 : rating.hashCode())) * 31;
        DrawableProvider drawableProvider = this.image;
        int iHashCode4 = (iHashCode3 + (drawableProvider == null ? 0 : drawableProvider.hashCode())) * 31;
        String str = this.regionName;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.regionShortName;
        return ((((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.totalReviews)) * 31) + Integer.hashCode(this.scoreDenominator);
    }

    @NotNull
    public String toString() {
        return "PropertyListing(id=" + this.id + ", name=" + this.name + ", gaiaId=" + this.gaiaId + ", coords=" + this.coords + ", rating=" + this.rating + ", image=" + this.image + ", regionName=" + this.regionName + ", regionShortName=" + this.regionShortName + ", totalReviews=" + this.totalReviews + ", scoreDenominator=" + this.scoreDenominator + ")";
    }
}
