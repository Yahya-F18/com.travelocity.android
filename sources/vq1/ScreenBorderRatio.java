package vq1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnShown.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lvq1/u;", "", "", "left", "right", "up", "bottom", "<init>", "(FFFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "b", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vq1.u, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ScreenBorderRatio {

    /* renamed from: e */
    public static final int f320522e = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float left;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float right;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float up;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float bottom;

    public ScreenBorderRatio() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final float getBottom() {
        return this.bottom;
    }

    /* renamed from: b, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    /* renamed from: c, reason: from getter */
    public final float getRight() {
        return this.right;
    }

    /* renamed from: d, reason: from getter */
    public final float getUp() {
        return this.up;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenBorderRatio)) {
            return false;
        }
        ScreenBorderRatio screenBorderRatio = (ScreenBorderRatio) other;
        return Float.compare(this.left, screenBorderRatio.left) == 0 && Float.compare(this.right, screenBorderRatio.right) == 0 && Float.compare(this.up, screenBorderRatio.up) == 0 && Float.compare(this.bottom, screenBorderRatio.bottom) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.left) * 31) + Float.hashCode(this.right)) * 31) + Float.hashCode(this.up)) * 31) + Float.hashCode(this.bottom);
    }

    @NotNull
    public String toString() {
        return "ScreenBorderRatio(left=" + this.left + ", right=" + this.right + ", up=" + this.up + ", bottom=" + this.bottom + ")";
    }

    public ScreenBorderRatio(float f14, float f15, float f16, float f17) {
        this.left = f14;
        this.right = f15;
        this.up = f16;
        this.bottom = f17;
    }

    public /* synthetic */ ScreenBorderRatio(float f14, float f15, float f16, float f17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 0.0f : f14, (i14 & 2) != 0 ? 0.0f : f15, (i14 & 4) != 0 ? 0.0f : f16, (i14 & 8) != 0 ? 0.0f : f17);
    }
}
