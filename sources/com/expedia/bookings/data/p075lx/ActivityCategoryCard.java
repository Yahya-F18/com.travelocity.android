package com.expedia.bookings.data.p075lx;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityCategoryCard.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/ActivityCategoryCard;", "", "categoryName", "", "categoryFilter", "imageDescription", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategoryName", "()Ljava/lang/String;", "getCategoryFilter", "getImageDescription", "getImageUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ActivityCategoryCard {

    @NotNull
    private final String categoryFilter;
    private final String categoryName;
    private final String imageDescription;
    private final String imageUrl;

    public ActivityCategoryCard(String str, @NotNull String categoryFilter, String str2, String str3) {
        Intrinsics.checkNotNullParameter(categoryFilter, "categoryFilter");
        this.categoryName = str;
        this.categoryFilter = categoryFilter;
        this.imageDescription = str2;
        this.imageUrl = str3;
    }

    public static /* synthetic */ ActivityCategoryCard copy$default(ActivityCategoryCard activityCategoryCard, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = activityCategoryCard.categoryName;
        }
        if ((i14 & 2) != 0) {
            str2 = activityCategoryCard.categoryFilter;
        }
        if ((i14 & 4) != 0) {
            str3 = activityCategoryCard.imageDescription;
        }
        if ((i14 & 8) != 0) {
            str4 = activityCategoryCard.imageUrl;
        }
        return activityCategoryCard.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCategoryFilter() {
        return this.categoryFilter;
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
    public final ActivityCategoryCard copy(String categoryName, @NotNull String categoryFilter, String imageDescription, String imageUrl) {
        Intrinsics.checkNotNullParameter(categoryFilter, "categoryFilter");
        return new ActivityCategoryCard(categoryName, categoryFilter, imageDescription, imageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityCategoryCard)) {
            return false;
        }
        ActivityCategoryCard activityCategoryCard = (ActivityCategoryCard) other;
        return Intrinsics.m123810e(this.categoryName, activityCategoryCard.categoryName) && Intrinsics.m123810e(this.categoryFilter, activityCategoryCard.categoryFilter) && Intrinsics.m123810e(this.imageDescription, activityCategoryCard.imageDescription) && Intrinsics.m123810e(this.imageUrl, activityCategoryCard.imageUrl);
    }

    @NotNull
    public final String getCategoryFilter() {
        return this.categoryFilter;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getImageDescription() {
        return this.imageDescription;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public int hashCode() {
        String str = this.categoryName;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.categoryFilter.hashCode()) * 31;
        String str2 = this.imageDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityCategoryCard(categoryName=" + this.categoryName + ", categoryFilter=" + this.categoryFilter + ", imageDescription=" + this.imageDescription + ", imageUrl=" + this.imageUrl + ")";
    }
}
