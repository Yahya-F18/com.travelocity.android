package com.expedia.bookings.p090vo;

import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertySearchDetails.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b+\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0006HÆ\u0003J\t\u00106\u001a\u00020\u0006HÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003J\t\u0010@\u001a\u00020\u0017HÆ\u0003J£\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020\u0017HÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0014\u0010\b\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010/\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u0010.R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014¢\u0006\b\n\u0000\u001a\u0004\b2\u0010,¨\u0006H"}, m122960d2 = {"Lcom/expedia/bookings/vo/PropertySearchDetails;", "Lcom/expedia/bookings/vo/SearchHistoryItem;", "propertyId", "", "name", "startDate", "", "endDate", "lastViewed", "gaiaId", "searchId", "checkIn", "checkOut", "region", "Lcom/expedia/bookings/vo/Region;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "rating", "Lcom/expedia/bookings/vo/Rating;", ShareLogConstants.ROOMS, "", "Lcom/expedia/bookings/vo/RoomGuestInfo;", "reviewCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;Ljava/lang/String;JJLcom/expedia/bookings/vo/Region;Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;Lcom/expedia/bookings/vo/Rating;Ljava/util/List;I)V", "getPropertyId", "()Ljava/lang/String;", "getName", "getStartDate", "()J", "getEndDate", "getLastViewed", "getGaiaId", "getSearchId", "getCheckIn", "getCheckOut", "getRegion", "()Lcom/expedia/bookings/vo/Region;", "getImage", "()Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "getRating", "()Lcom/expedia/bookings/vo/Rating;", "getRooms", "()Ljava/util/List;", "getReviewCount", "()I", "adults", "getAdults", "children", "getChildren", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "", "hashCode", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final /* data */ class PropertySearchDetails implements SearchHistoryItem {
    public static final int $stable = 8;
    private final int adults;
    private final long checkIn;
    private final long checkOut;

    @NotNull
    private final List<Integer> children;
    private final long endDate;

    @NotNull
    private final String gaiaId;
    private final DrawableProvider image;
    private final long lastViewed;

    @NotNull
    private final String name;

    @NotNull
    private final String propertyId;
    private final Rating rating;
    private final Region region;
    private final int reviewCount;

    @NotNull
    private final List<RoomGuestInfo> rooms;
    private final String searchId;
    private final long startDate;

    public PropertySearchDetails(@NotNull String propertyId, @NotNull String name, long j14, long j15, long j16, @NotNull String gaiaId, String str, long j17, long j18, Region region, DrawableProvider drawableProvider, Rating rating, @NotNull List<RoomGuestInfo> rooms, int i14) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.propertyId = propertyId;
        this.name = name;
        this.startDate = j14;
        this.endDate = j15;
        this.lastViewed = j16;
        this.gaiaId = gaiaId;
        this.searchId = str;
        this.checkIn = j17;
        this.checkOut = j18;
        this.region = region;
        this.image = drawableProvider;
        this.rating = rating;
        this.rooms = rooms;
        this.reviewCount = i14;
        Iterator<T> it = rooms.iterator();
        int adults = 0;
        while (it.hasNext()) {
            adults += ((RoomGuestInfo) it.next()).getAdults();
        }
        this.adults = adults;
        List<RoomGuestInfo> list = this.rooms;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            C41068k.m123544E(arrayList, ((RoomGuestInfo) it4.next()).getAgesOfChildren());
        }
        this.children = arrayList;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    /* renamed from: component10, reason: from getter */
    public final Region getRegion() {
        return this.region;
    }

    /* renamed from: component11, reason: from getter */
    public final DrawableProvider getImage() {
        return this.image;
    }

    /* renamed from: component12, reason: from getter */
    public final Rating getRating() {
        return this.rating;
    }

    @NotNull
    public final List<RoomGuestInfo> component13() {
        return this.rooms;
    }

    /* renamed from: component14, reason: from getter */
    public final int getReviewCount() {
        return this.reviewCount;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final long getStartDate() {
        return this.startDate;
    }

    /* renamed from: component4, reason: from getter */
    public final long getEndDate() {
        return this.endDate;
    }

    /* renamed from: component5, reason: from getter */
    public final long getLastViewed() {
        return this.lastViewed;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    /* renamed from: component7, reason: from getter */
    public final String getSearchId() {
        return this.searchId;
    }

    /* renamed from: component8, reason: from getter */
    public final long getCheckIn() {
        return this.checkIn;
    }

    /* renamed from: component9, reason: from getter */
    public final long getCheckOut() {
        return this.checkOut;
    }

    @NotNull
    public final PropertySearchDetails copy(@NotNull String propertyId, @NotNull String name, long startDate, long endDate, long lastViewed, @NotNull String gaiaId, String searchId, long checkIn, long checkOut, Region region, DrawableProvider image, Rating rating, @NotNull List<RoomGuestInfo> rooms, int reviewCount) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        return new PropertySearchDetails(propertyId, name, startDate, endDate, lastViewed, gaiaId, searchId, checkIn, checkOut, region, image, rating, rooms, reviewCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertySearchDetails)) {
            return false;
        }
        PropertySearchDetails propertySearchDetails = (PropertySearchDetails) other;
        return Intrinsics.m123810e(this.propertyId, propertySearchDetails.propertyId) && Intrinsics.m123810e(this.name, propertySearchDetails.name) && this.startDate == propertySearchDetails.startDate && this.endDate == propertySearchDetails.endDate && this.lastViewed == propertySearchDetails.lastViewed && Intrinsics.m123810e(this.gaiaId, propertySearchDetails.gaiaId) && Intrinsics.m123810e(this.searchId, propertySearchDetails.searchId) && this.checkIn == propertySearchDetails.checkIn && this.checkOut == propertySearchDetails.checkOut && Intrinsics.m123810e(this.region, propertySearchDetails.region) && Intrinsics.m123810e(this.image, propertySearchDetails.image) && Intrinsics.m123810e(this.rating, propertySearchDetails.rating) && Intrinsics.m123810e(this.rooms, propertySearchDetails.rooms) && this.reviewCount == propertySearchDetails.reviewCount;
    }

    public final int getAdults() {
        return this.adults;
    }

    public final long getCheckIn() {
        return this.checkIn;
    }

    public final long getCheckOut() {
        return this.checkOut;
    }

    @NotNull
    public final List<Integer> getChildren() {
        return this.children;
    }

    @Override // com.expedia.bookings.p090vo.SearchHistoryItem
    public long getEndDate() {
        return this.endDate;
    }

    @Override // com.expedia.bookings.p090vo.SearchHistoryItem
    @NotNull
    public String getGaiaId() {
        return this.gaiaId;
    }

    public final DrawableProvider getImage() {
        return this.image;
    }

    @Override // com.expedia.bookings.p090vo.SearchHistoryItem
    public long getLastViewed() {
        return this.lastViewed;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPropertyId() {
        return this.propertyId;
    }

    public final Rating getRating() {
        return this.rating;
    }

    public final Region getRegion() {
        return this.region;
    }

    public final int getReviewCount() {
        return this.reviewCount;
    }

    @NotNull
    public final List<RoomGuestInfo> getRooms() {
        return this.rooms;
    }

    @Override // com.expedia.bookings.p090vo.SearchHistoryItem
    public String getSearchId() {
        return this.searchId;
    }

    @Override // com.expedia.bookings.p090vo.SearchHistoryItem
    public long getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.propertyId.hashCode() * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.startDate)) * 31) + Long.hashCode(this.endDate)) * 31) + Long.hashCode(this.lastViewed)) * 31) + this.gaiaId.hashCode()) * 31;
        String str = this.searchId;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.checkIn)) * 31) + Long.hashCode(this.checkOut)) * 31;
        Region region = this.region;
        int iHashCode3 = (iHashCode2 + (region == null ? 0 : region.hashCode())) * 31;
        DrawableProvider drawableProvider = this.image;
        int iHashCode4 = (iHashCode3 + (drawableProvider == null ? 0 : drawableProvider.hashCode())) * 31;
        Rating rating = this.rating;
        return ((((iHashCode4 + (rating != null ? rating.hashCode() : 0)) * 31) + this.rooms.hashCode()) * 31) + Integer.hashCode(this.reviewCount);
    }

    @NotNull
    public String toString() {
        return "PropertySearchDetails(propertyId=" + this.propertyId + ", name=" + this.name + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", lastViewed=" + this.lastViewed + ", gaiaId=" + this.gaiaId + ", searchId=" + this.searchId + ", checkIn=" + this.checkIn + ", checkOut=" + this.checkOut + ", region=" + this.region + ", image=" + this.image + ", rating=" + this.rating + ", rooms=" + this.rooms + ", reviewCount=" + this.reviewCount + ")";
    }
}
