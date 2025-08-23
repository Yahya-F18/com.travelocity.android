package xe3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChartLineData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lxe3/j;", "", "", "normalizedValue", "", "offsetHorizontal", "<init>", "(FI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "b", "I", "price-tracking-and-predictions_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xe3.j, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class TimeSeriesGraphPoint {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float normalizedValue;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int offsetHorizontal;

    public TimeSeriesGraphPoint(float f14, int i14) {
        this.normalizedValue = f14;
        this.offsetHorizontal = i14;
    }

    /* renamed from: a, reason: from getter */
    public final float getNormalizedValue() {
        return this.normalizedValue;
    }

    /* renamed from: b, reason: from getter */
    public final int getOffsetHorizontal() {
        return this.offsetHorizontal;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeSeriesGraphPoint)) {
            return false;
        }
        TimeSeriesGraphPoint timeSeriesGraphPoint = (TimeSeriesGraphPoint) other;
        return Float.compare(this.normalizedValue, timeSeriesGraphPoint.normalizedValue) == 0 && this.offsetHorizontal == timeSeriesGraphPoint.offsetHorizontal;
    }

    public int hashCode() {
        return (Float.hashCode(this.normalizedValue) * 31) + Integer.hashCode(this.offsetHorizontal);
    }

    @NotNull
    public String toString() {
        return "TimeSeriesGraphPoint(normalizedValue=" + this.normalizedValue + ", offsetHorizontal=" + this.offsetHorizontal + ")";
    }
}
