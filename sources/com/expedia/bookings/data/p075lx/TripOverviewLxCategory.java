package com.expedia.bookings.data.p075lx;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripOverviewLxCategoriesResult.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/TripOverviewLxCategory;", "", "categoryName", "", "deepLink", "imageDescription", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategoryName", "()Ljava/lang/String;", "getDeepLink", "getImageDescription", "getImageUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripOverviewLxCategory {

    @NotNull
    private final String categoryName;

    @NotNull
    private final String deepLink;
    private final String imageDescription;
    private final String imageUrl;

    public TripOverviewLxCategory(@NotNull String categoryName, @NotNull String deepLink, String str, String str2) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        this.categoryName = categoryName;
        this.deepLink = deepLink;
        this.imageDescription = str;
        this.imageUrl = str2;
    }

    public static /* synthetic */ TripOverviewLxCategory copy$default(TripOverviewLxCategory tripOverviewLxCategory, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripOverviewLxCategory.categoryName;
        }
        if ((i14 & 2) != 0) {
            str2 = tripOverviewLxCategory.deepLink;
        }
        if ((i14 & 4) != 0) {
            str3 = tripOverviewLxCategory.imageDescription;
        }
        if ((i14 & 8) != 0) {
            str4 = tripOverviewLxCategory.imageUrl;
        }
        return tripOverviewLxCategory.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDeepLink() {
        return this.deepLink;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImageDescription() {
        return this.imageDescription;
    }

    /* renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final TripOverviewLxCategory copy(@NotNull String categoryName, @NotNull String deepLink, String imageDescription, String imageUrl) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        return new TripOverviewLxCategory(categoryName, deepLink, imageDescription, imageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripOverviewLxCategory)) {
            return false;
        }
        TripOverviewLxCategory tripOverviewLxCategory = (TripOverviewLxCategory) other;
        return Intrinsics.m123810e(this.categoryName, tripOverviewLxCategory.categoryName) && Intrinsics.m123810e(this.deepLink, tripOverviewLxCategory.deepLink) && Intrinsics.m123810e(this.imageDescription, tripOverviewLxCategory.imageDescription) && Intrinsics.m123810e(this.imageUrl, tripOverviewLxCategory.imageUrl);
    }

    @NotNull
    public final String getCategoryName() {
        return this.categoryName;
    }

    @NotNull
    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getImageDescription() {
        return this.imageDescription;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public int hashCode() {
        int iHashCode = ((this.categoryName.hashCode() * 31) + this.deepLink.hashCode()) * 31;
        String str = this.imageDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripOverviewLxCategory(categoryName=" + this.categoryName + ", deepLink=" + this.deepLink + ", imageDescription=" + this.imageDescription + ", imageUrl=" + this.imageUrl + ")";
    }
}
