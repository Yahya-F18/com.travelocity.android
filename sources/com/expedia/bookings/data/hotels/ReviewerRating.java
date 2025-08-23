package com.expedia.bookings.data.hotels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewsScreenResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/ReviewerRating;", "", "ratingWithDescription", "", "ratingScore", "ratingAccessibilityText", "superlative", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRatingWithDescription", "()Ljava/lang/String;", "getRatingScore", "getRatingAccessibilityText", "getSuperlative", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReviewerRating {
    private final String ratingAccessibilityText;

    @NotNull
    private final String ratingScore;
    private final String ratingWithDescription;
    private final String superlative;

    public ReviewerRating(String str, @NotNull String ratingScore, String str2, String str3) {
        Intrinsics.checkNotNullParameter(ratingScore, "ratingScore");
        this.ratingWithDescription = str;
        this.ratingScore = ratingScore;
        this.ratingAccessibilityText = str2;
        this.superlative = str3;
    }

    public static /* synthetic */ ReviewerRating copy$default(ReviewerRating reviewerRating, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = reviewerRating.ratingWithDescription;
        }
        if ((i14 & 2) != 0) {
            str2 = reviewerRating.ratingScore;
        }
        if ((i14 & 4) != 0) {
            str3 = reviewerRating.ratingAccessibilityText;
        }
        if ((i14 & 8) != 0) {
            str4 = reviewerRating.superlative;
        }
        return reviewerRating.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRatingWithDescription() {
        return this.ratingWithDescription;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getRatingScore() {
        return this.ratingScore;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRatingAccessibilityText() {
        return this.ratingAccessibilityText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSuperlative() {
        return this.superlative;
    }

    @NotNull
    public final ReviewerRating copy(String ratingWithDescription, @NotNull String ratingScore, String ratingAccessibilityText, String superlative) {
        Intrinsics.checkNotNullParameter(ratingScore, "ratingScore");
        return new ReviewerRating(ratingWithDescription, ratingScore, ratingAccessibilityText, superlative);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewerRating)) {
            return false;
        }
        ReviewerRating reviewerRating = (ReviewerRating) other;
        return Intrinsics.m123810e(this.ratingWithDescription, reviewerRating.ratingWithDescription) && Intrinsics.m123810e(this.ratingScore, reviewerRating.ratingScore) && Intrinsics.m123810e(this.ratingAccessibilityText, reviewerRating.ratingAccessibilityText) && Intrinsics.m123810e(this.superlative, reviewerRating.superlative);
    }

    public final String getRatingAccessibilityText() {
        return this.ratingAccessibilityText;
    }

    @NotNull
    public final String getRatingScore() {
        return this.ratingScore;
    }

    public final String getRatingWithDescription() {
        return this.ratingWithDescription;
    }

    public final String getSuperlative() {
        return this.superlative;
    }

    public int hashCode() {
        String str = this.ratingWithDescription;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.ratingScore.hashCode()) * 31;
        String str2 = this.ratingAccessibilityText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.superlative;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReviewerRating(ratingWithDescription=" + this.ratingWithDescription + ", ratingScore=" + this.ratingScore + ", ratingAccessibilityText=" + this.ratingAccessibilityText + ", superlative=" + this.superlative + ")";
    }
}
