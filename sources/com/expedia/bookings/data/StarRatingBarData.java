package com.expedia.bookings.data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: StarRatingBarData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/StarRatingBarData;", "", "rating", "", "useCircle", "", "color", "", "<init>", "(FZI)V", "getRating", "()F", "getUseCircle", "()Z", "getColor", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class StarRatingBarData {
    private final int color;
    private final float rating;
    private final boolean useCircle;

    public StarRatingBarData(float f14, boolean z14, int i14) {
        this.rating = f14;
        this.useCircle = z14;
        this.color = i14;
    }

    public static /* synthetic */ StarRatingBarData copy$default(StarRatingBarData starRatingBarData, float f14, boolean z14, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            f14 = starRatingBarData.rating;
        }
        if ((i15 & 2) != 0) {
            z14 = starRatingBarData.useCircle;
        }
        if ((i15 & 4) != 0) {
            i14 = starRatingBarData.color;
        }
        return starRatingBarData.copy(f14, z14, i14);
    }

    /* renamed from: component1, reason: from getter */
    public final float getRating() {
        return this.rating;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getUseCircle() {
        return this.useCircle;
    }

    /* renamed from: component3, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    @NotNull
    public final StarRatingBarData copy(float rating, boolean useCircle, int color) {
        return new StarRatingBarData(rating, useCircle, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StarRatingBarData)) {
            return false;
        }
        StarRatingBarData starRatingBarData = (StarRatingBarData) other;
        return Float.compare(this.rating, starRatingBarData.rating) == 0 && this.useCircle == starRatingBarData.useCircle && this.color == starRatingBarData.color;
    }

    public final int getColor() {
        return this.color;
    }

    public final float getRating() {
        return this.rating;
    }

    public final boolean getUseCircle() {
        return this.useCircle;
    }

    public int hashCode() {
        return (((Float.hashCode(this.rating) * 31) + Boolean.hashCode(this.useCircle)) * 31) + Integer.hashCode(this.color);
    }

    @NotNull
    public String toString() {
        return "StarRatingBarData(rating=" + this.rating + ", useCircle=" + this.useCircle + ", color=" + this.color + ")";
    }
}
