package com.expedia.p125lx.searchresults.map;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p475of.Activity;

/* compiled from: ActivityMapData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0015¨\u0006'"}, m122960d2 = {"Lcom/expedia/lx/searchresults/map/DetailSection;", "", "", "title", "Lof/a$r;", "reviewSummary", "description", "", "approvedReviewCount", "", "rating", "<init>", "(Ljava/lang/String;Lof/a$r;Ljava/lang/String;ID)V", "component1", "()Ljava/lang/String;", "component2", "()Lof/a$r;", "component3", "component4", "()I", "component5", "()D", "copy", "(Ljava/lang/String;Lof/a$r;Ljava/lang/String;ID)Lcom/expedia/lx/searchresults/map/DetailSection;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lof/a$r;", "getReviewSummary", "getDescription", "I", "getApprovedReviewCount", "D", "getRating", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class DetailSection {
    public static final int $stable = 8;
    private final int approvedReviewCount;

    @NotNull
    private final String description;
    private final double rating;
    private final Activity.ReviewSummary reviewSummary;

    @NotNull
    private final String title;

    public DetailSection(@NotNull String title, Activity.ReviewSummary rVar, @NotNull String description, int i14, double d14) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        this.title = title;
        this.reviewSummary = rVar;
        this.description = description;
        this.approvedReviewCount = i14;
        this.rating = d14;
    }

    public static /* synthetic */ DetailSection copy$default(DetailSection detailSection, String str, Activity.ReviewSummary rVar, String str2, int i14, double d14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = detailSection.title;
        }
        if ((i15 & 2) != 0) {
            rVar = detailSection.reviewSummary;
        }
        if ((i15 & 4) != 0) {
            str2 = detailSection.description;
        }
        if ((i15 & 8) != 0) {
            i14 = detailSection.approvedReviewCount;
        }
        if ((i15 & 16) != 0) {
            d14 = detailSection.rating;
        }
        double d15 = d14;
        return detailSection.copy(str, rVar, str2, i14, d15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final Activity.ReviewSummary getReviewSummary() {
        return this.reviewSummary;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component4, reason: from getter */
    public final int getApprovedReviewCount() {
        return this.approvedReviewCount;
    }

    /* renamed from: component5, reason: from getter */
    public final double getRating() {
        return this.rating;
    }

    @NotNull
    public final DetailSection copy(@NotNull String title, Activity.ReviewSummary reviewSummary, @NotNull String description, int approvedReviewCount, double rating) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        return new DetailSection(title, reviewSummary, description, approvedReviewCount, rating);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailSection)) {
            return false;
        }
        DetailSection detailSection = (DetailSection) other;
        return Intrinsics.m123810e(this.title, detailSection.title) && Intrinsics.m123810e(this.reviewSummary, detailSection.reviewSummary) && Intrinsics.m123810e(this.description, detailSection.description) && this.approvedReviewCount == detailSection.approvedReviewCount && Double.compare(this.rating, detailSection.rating) == 0;
    }

    public final int getApprovedReviewCount() {
        return this.approvedReviewCount;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final double getRating() {
        return this.rating;
    }

    public final Activity.ReviewSummary getReviewSummary() {
        return this.reviewSummary;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        Activity.ReviewSummary rVar = this.reviewSummary;
        return ((((((iHashCode + (rVar == null ? 0 : rVar.hashCode())) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.approvedReviewCount)) * 31) + Double.hashCode(this.rating);
    }

    @NotNull
    public String toString() {
        return "DetailSection(title=" + this.title + ", reviewSummary=" + this.reviewSummary + ", description=" + this.description + ", approvedReviewCount=" + this.approvedReviewCount + ", rating=" + this.rating + ")";
    }
}
