package com.expedia.hotels.searchresults.helpers;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsIconAnimationUtil.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/TripsIconHeartAnimation;", "", "tripsIconScale", "", "favoriteIconScale", "favoriteIconAlpha", "favoriteIconTranslation", "<init>", "(FFFF)V", "getTripsIconScale", "()F", "getFavoriteIconScale", "getFavoriteIconAlpha", "getFavoriteIconTranslation", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripsIconHeartAnimation {
    public static final int $stable = 0;
    private final float favoriteIconAlpha;
    private final float favoriteIconScale;
    private final float favoriteIconTranslation;
    private final float tripsIconScale;

    public TripsIconHeartAnimation(float f14, float f15, float f16, float f17) {
        this.tripsIconScale = f14;
        this.favoriteIconScale = f15;
        this.favoriteIconAlpha = f16;
        this.favoriteIconTranslation = f17;
    }

    public static /* synthetic */ TripsIconHeartAnimation copy$default(TripsIconHeartAnimation tripsIconHeartAnimation, float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = tripsIconHeartAnimation.tripsIconScale;
        }
        if ((i14 & 2) != 0) {
            f15 = tripsIconHeartAnimation.favoriteIconScale;
        }
        if ((i14 & 4) != 0) {
            f16 = tripsIconHeartAnimation.favoriteIconAlpha;
        }
        if ((i14 & 8) != 0) {
            f17 = tripsIconHeartAnimation.favoriteIconTranslation;
        }
        return tripsIconHeartAnimation.copy(f14, f15, f16, f17);
    }

    /* renamed from: component1, reason: from getter */
    public final float getTripsIconScale() {
        return this.tripsIconScale;
    }

    /* renamed from: component2, reason: from getter */
    public final float getFavoriteIconScale() {
        return this.favoriteIconScale;
    }

    /* renamed from: component3, reason: from getter */
    public final float getFavoriteIconAlpha() {
        return this.favoriteIconAlpha;
    }

    /* renamed from: component4, reason: from getter */
    public final float getFavoriteIconTranslation() {
        return this.favoriteIconTranslation;
    }

    @NotNull
    public final TripsIconHeartAnimation copy(float tripsIconScale, float favoriteIconScale, float favoriteIconAlpha, float favoriteIconTranslation) {
        return new TripsIconHeartAnimation(tripsIconScale, favoriteIconScale, favoriteIconAlpha, favoriteIconTranslation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsIconHeartAnimation)) {
            return false;
        }
        TripsIconHeartAnimation tripsIconHeartAnimation = (TripsIconHeartAnimation) other;
        return Float.compare(this.tripsIconScale, tripsIconHeartAnimation.tripsIconScale) == 0 && Float.compare(this.favoriteIconScale, tripsIconHeartAnimation.favoriteIconScale) == 0 && Float.compare(this.favoriteIconAlpha, tripsIconHeartAnimation.favoriteIconAlpha) == 0 && Float.compare(this.favoriteIconTranslation, tripsIconHeartAnimation.favoriteIconTranslation) == 0;
    }

    public final float getFavoriteIconAlpha() {
        return this.favoriteIconAlpha;
    }

    public final float getFavoriteIconScale() {
        return this.favoriteIconScale;
    }

    public final float getFavoriteIconTranslation() {
        return this.favoriteIconTranslation;
    }

    public final float getTripsIconScale() {
        return this.tripsIconScale;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.tripsIconScale) * 31) + Float.hashCode(this.favoriteIconScale)) * 31) + Float.hashCode(this.favoriteIconAlpha)) * 31) + Float.hashCode(this.favoriteIconTranslation);
    }

    @NotNull
    public String toString() {
        return "TripsIconHeartAnimation(tripsIconScale=" + this.tripsIconScale + ", favoriteIconScale=" + this.favoriteIconScale + ", favoriteIconAlpha=" + this.favoriteIconAlpha + ", favoriteIconTranslation=" + this.favoriteIconTranslation + ")";
    }
}
