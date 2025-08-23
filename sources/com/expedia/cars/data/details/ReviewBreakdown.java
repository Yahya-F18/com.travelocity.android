package com.expedia.cars.data.details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/cars/data/details/ReviewBreakdown;", "", "description", "", "heading", "percentage", "", "score", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getHeading", "getPercentage", "()I", "getScore", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ReviewBreakdown {
    public static final int $stable = 0;

    @NotNull
    private final String description;

    @NotNull
    private final String heading;
    private final int percentage;
    private final String score;

    public ReviewBreakdown(@NotNull String description, @NotNull String heading, int i14, String str) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(heading, "heading");
        this.description = description;
        this.heading = heading;
        this.percentage = i14;
        this.score = str;
    }

    public static /* synthetic */ ReviewBreakdown copy$default(ReviewBreakdown reviewBreakdown, String str, String str2, int i14, String str3, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = reviewBreakdown.description;
        }
        if ((i15 & 2) != 0) {
            str2 = reviewBreakdown.heading;
        }
        if ((i15 & 4) != 0) {
            i14 = reviewBreakdown.percentage;
        }
        if ((i15 & 8) != 0) {
            str3 = reviewBreakdown.score;
        }
        return reviewBreakdown.copy(str, str2, i14, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPercentage() {
        return this.percentage;
    }

    /* renamed from: component4, reason: from getter */
    public final String getScore() {
        return this.score;
    }

    @NotNull
    public final ReviewBreakdown copy(@NotNull String description, @NotNull String heading, int percentage, String score) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(heading, "heading");
        return new ReviewBreakdown(description, heading, percentage, score);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewBreakdown)) {
            return false;
        }
        ReviewBreakdown reviewBreakdown = (ReviewBreakdown) other;
        return Intrinsics.m123810e(this.description, reviewBreakdown.description) && Intrinsics.m123810e(this.heading, reviewBreakdown.heading) && this.percentage == reviewBreakdown.percentage && Intrinsics.m123810e(this.score, reviewBreakdown.score);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    public final int getPercentage() {
        return this.percentage;
    }

    public final String getScore() {
        return this.score;
    }

    public int hashCode() {
        int iHashCode = ((((this.description.hashCode() * 31) + this.heading.hashCode()) * 31) + Integer.hashCode(this.percentage)) * 31;
        String str = this.score;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ReviewBreakdown(description=" + this.description + ", heading=" + this.heading + ", percentage=" + this.percentage + ", score=" + this.score + ")";
    }
}
