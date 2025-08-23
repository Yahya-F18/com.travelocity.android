package com.expedia.hotels.searchresults.helpers;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsIconAnimationUtil.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/TripsIconRingAnimation;", "", "iconScale", "", "iconRotation", "<init>", "(FF)V", "getIconScale", "()F", "getIconRotation", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripsIconRingAnimation {
    public static final int $stable = 0;
    private final float iconRotation;
    private final float iconScale;

    public TripsIconRingAnimation(float f14, float f15) {
        this.iconScale = f14;
        this.iconRotation = f15;
    }

    public static /* synthetic */ TripsIconRingAnimation copy$default(TripsIconRingAnimation tripsIconRingAnimation, float f14, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = tripsIconRingAnimation.iconScale;
        }
        if ((i14 & 2) != 0) {
            f15 = tripsIconRingAnimation.iconRotation;
        }
        return tripsIconRingAnimation.copy(f14, f15);
    }

    /* renamed from: component1, reason: from getter */
    public final float getIconScale() {
        return this.iconScale;
    }

    /* renamed from: component2, reason: from getter */
    public final float getIconRotation() {
        return this.iconRotation;
    }

    @NotNull
    public final TripsIconRingAnimation copy(float iconScale, float iconRotation) {
        return new TripsIconRingAnimation(iconScale, iconRotation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsIconRingAnimation)) {
            return false;
        }
        TripsIconRingAnimation tripsIconRingAnimation = (TripsIconRingAnimation) other;
        return Float.compare(this.iconScale, tripsIconRingAnimation.iconScale) == 0 && Float.compare(this.iconRotation, tripsIconRingAnimation.iconRotation) == 0;
    }

    public final float getIconRotation() {
        return this.iconRotation;
    }

    public final float getIconScale() {
        return this.iconScale;
    }

    public int hashCode() {
        return (Float.hashCode(this.iconScale) * 31) + Float.hashCode(this.iconRotation);
    }

    @NotNull
    public String toString() {
        return "TripsIconRingAnimation(iconScale=" + this.iconScale + ", iconRotation=" + this.iconRotation + ")";
    }
}
