package com.expedia.bookings.p090vo;

import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXSearchDetails.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000fHÆ\u0003Ji\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\t\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\n\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/vo/LXSearchDetails;", "Lcom/expedia/bookings/vo/SearchHistoryItem;", "activityDetailsId", "", "name", "", "startDate", "", "endDate", "lastViewed", "gaiaId", "searchId", "region", "Lcom/expedia/bookings/vo/Region;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "<init>", "(ILjava/lang/String;JJJLjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/vo/Region;Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;)V", "getActivityDetailsId", "()I", "getName", "()Ljava/lang/String;", "getStartDate", "()J", "getEndDate", "getLastViewed", "getGaiaId", "getSearchId", "getRegion", "()Lcom/expedia/bookings/vo/Region;", "getImage", "()Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LXSearchDetails implements SearchHistoryItem {
    public static final int $stable = 8;
    private final int activityDetailsId;
    private final long endDate;

    @NotNull
    private final String gaiaId;
    private final DrawableProvider image;
    private final long lastViewed;

    @NotNull
    private final String name;
    private final Region region;
    private final String searchId;
    private final long startDate;

    public LXSearchDetails(int i14, @NotNull String name, long j14, long j15, long j16, @NotNull String gaiaId, String str, Region region, DrawableProvider drawableProvider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        this.activityDetailsId = i14;
        this.name = name;
        this.startDate = j14;
        this.endDate = j15;
        this.lastViewed = j16;
        this.gaiaId = gaiaId;
        this.searchId = str;
        this.region = region;
        this.image = drawableProvider;
    }

    public static /* synthetic */ LXSearchDetails copy$default(LXSearchDetails lXSearchDetails, int i14, String str, long j14, long j15, long j16, String str2, String str3, Region region, DrawableProvider drawableProvider, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = lXSearchDetails.activityDetailsId;
        }
        if ((i15 & 2) != 0) {
            str = lXSearchDetails.name;
        }
        if ((i15 & 4) != 0) {
            j14 = lXSearchDetails.startDate;
        }
        if ((i15 & 8) != 0) {
            j15 = lXSearchDetails.endDate;
        }
        if ((i15 & 16) != 0) {
            j16 = lXSearchDetails.lastViewed;
        }
        if ((i15 & 32) != 0) {
            str2 = lXSearchDetails.gaiaId;
        }
        if ((i15 & 64) != 0) {
            str3 = lXSearchDetails.searchId;
        }
        if ((i15 & 128) != 0) {
            region = lXSearchDetails.region;
        }
        if ((i15 & 256) != 0) {
            drawableProvider = lXSearchDetails.image;
        }
        long j17 = j16;
        long j18 = j15;
        long j19 = j14;
        return lXSearchDetails.copy(i14, str, j19, j18, j17, str2, str3, region, drawableProvider);
    }

    /* renamed from: component1, reason: from getter */
    public final int getActivityDetailsId() {
        return this.activityDetailsId;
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
    public final Region getRegion() {
        return this.region;
    }

    /* renamed from: component9, reason: from getter */
    public final DrawableProvider getImage() {
        return this.image;
    }

    @NotNull
    public final LXSearchDetails copy(int activityDetailsId, @NotNull String name, long startDate, long endDate, long lastViewed, @NotNull String gaiaId, String searchId, Region region, DrawableProvider image) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        return new LXSearchDetails(activityDetailsId, name, startDate, endDate, lastViewed, gaiaId, searchId, region, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXSearchDetails)) {
            return false;
        }
        LXSearchDetails lXSearchDetails = (LXSearchDetails) other;
        return this.activityDetailsId == lXSearchDetails.activityDetailsId && Intrinsics.m123810e(this.name, lXSearchDetails.name) && this.startDate == lXSearchDetails.startDate && this.endDate == lXSearchDetails.endDate && this.lastViewed == lXSearchDetails.lastViewed && Intrinsics.m123810e(this.gaiaId, lXSearchDetails.gaiaId) && Intrinsics.m123810e(this.searchId, lXSearchDetails.searchId) && Intrinsics.m123810e(this.region, lXSearchDetails.region) && Intrinsics.m123810e(this.image, lXSearchDetails.image);
    }

    public final int getActivityDetailsId() {
        return this.activityDetailsId;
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

    public final Region getRegion() {
        return this.region;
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
        int iHashCode = ((((((((((Integer.hashCode(this.activityDetailsId) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.startDate)) * 31) + Long.hashCode(this.endDate)) * 31) + Long.hashCode(this.lastViewed)) * 31) + this.gaiaId.hashCode()) * 31;
        String str = this.searchId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Region region = this.region;
        int iHashCode3 = (iHashCode2 + (region == null ? 0 : region.hashCode())) * 31;
        DrawableProvider drawableProvider = this.image;
        return iHashCode3 + (drawableProvider != null ? drawableProvider.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXSearchDetails(activityDetailsId=" + this.activityDetailsId + ", name=" + this.name + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", lastViewed=" + this.lastViewed + ", gaiaId=" + this.gaiaId + ", searchId=" + this.searchId + ", region=" + this.region + ", image=" + this.image + ")";
    }
}
