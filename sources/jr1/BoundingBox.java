package jr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LatLongUtils.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Ljr1/a;", "", "", "west", "south", "east", "north", "<init>", "(DDDD)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "D", "d", "()D", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jr1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BoundingBox {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final double west;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final double south;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final double east;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final double north;

    public BoundingBox(double d14, double d15, double d16, double d17) {
        this.west = d14;
        this.south = d15;
        this.east = d16;
        this.north = d17;
    }

    /* renamed from: a, reason: from getter */
    public final double getEast() {
        return this.east;
    }

    /* renamed from: b, reason: from getter */
    public final double getNorth() {
        return this.north;
    }

    /* renamed from: c, reason: from getter */
    public final double getSouth() {
        return this.south;
    }

    /* renamed from: d, reason: from getter */
    public final double getWest() {
        return this.west;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoundingBox)) {
            return false;
        }
        BoundingBox boundingBox = (BoundingBox) other;
        return Double.compare(this.west, boundingBox.west) == 0 && Double.compare(this.south, boundingBox.south) == 0 && Double.compare(this.east, boundingBox.east) == 0 && Double.compare(this.north, boundingBox.north) == 0;
    }

    public int hashCode() {
        return (((((Double.hashCode(this.west) * 31) + Double.hashCode(this.south)) * 31) + Double.hashCode(this.east)) * 31) + Double.hashCode(this.north);
    }

    @NotNull
    public String toString() {
        return "BoundingBox(west=" + this.west + ", south=" + this.south + ", east=" + this.east + ", north=" + this.north + ")";
    }
}
