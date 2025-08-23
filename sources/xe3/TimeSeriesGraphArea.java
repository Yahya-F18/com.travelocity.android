package xe3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChartLineData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\r\u0010\u0010¨\u0006\u0018"}, m122960d2 = {"Lxe3/f;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lxe3/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxe3/j;", "b", "()Lxe3/j;", "topLeft", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "topRight", "getBottomLeft", "bottomLeft", "d", "bottomRight", "price-tracking-and-predictions_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xe3.f, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class TimeSeriesGraphArea {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeSeriesGraphPoint topLeft;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeSeriesGraphPoint topRight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeSeriesGraphPoint bottomLeft;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeSeriesGraphPoint bottomRight;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TimeSeriesGraphPoint getBottomRight() {
        return this.bottomRight;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TimeSeriesGraphPoint getTopLeft() {
        return this.topLeft;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TimeSeriesGraphPoint getTopRight() {
        return this.topRight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeSeriesGraphArea)) {
            return false;
        }
        TimeSeriesGraphArea timeSeriesGraphArea = (TimeSeriesGraphArea) other;
        return Intrinsics.m123810e(this.topLeft, timeSeriesGraphArea.topLeft) && Intrinsics.m123810e(this.topRight, timeSeriesGraphArea.topRight) && Intrinsics.m123810e(this.bottomLeft, timeSeriesGraphArea.bottomLeft) && Intrinsics.m123810e(this.bottomRight, timeSeriesGraphArea.bottomRight);
    }

    public int hashCode() {
        return (((((this.topLeft.hashCode() * 31) + this.topRight.hashCode()) * 31) + this.bottomLeft.hashCode()) * 31) + this.bottomRight.hashCode();
    }

    @NotNull
    public String toString() {
        return "TimeSeriesGraphArea(topLeft=" + this.topLeft + ", topRight=" + this.topRight + ", bottomLeft=" + this.bottomLeft + ", bottomRight=" + this.bottomRight + ")";
    }
}
