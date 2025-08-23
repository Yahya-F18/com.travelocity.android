package xe3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChartLineData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lxe3/i;", "", "", "radius", "", "filled", "<init>", "(FZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "b", "()F", "Z", "()Z", "price-tracking-and-predictions_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xe3.i, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class TimeSeriesGraphMarker {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float radius;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean filled;

    public TimeSeriesGraphMarker(float f14, boolean z14) {
        this.radius = f14;
        this.filled = z14;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getFilled() {
        return this.filled;
    }

    /* renamed from: b, reason: from getter */
    public final float getRadius() {
        return this.radius;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeSeriesGraphMarker)) {
            return false;
        }
        TimeSeriesGraphMarker timeSeriesGraphMarker = (TimeSeriesGraphMarker) other;
        return Float.compare(this.radius, timeSeriesGraphMarker.radius) == 0 && this.filled == timeSeriesGraphMarker.filled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = Float.hashCode(this.radius) * 31;
        boolean z14 = this.filled;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        return iHashCode + i14;
    }

    @NotNull
    public String toString() {
        return "TimeSeriesGraphMarker(radius=" + this.radius + ", filled=" + this.filled + ")";
    }
}
