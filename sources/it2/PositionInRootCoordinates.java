package it2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoachmarkSignals.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lit2/f;", "", "", "xCoordinate", "yCoordinate", "<init>", "(FF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: it2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PositionInRootCoordinates {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float xCoordinate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float yCoordinate;

    public PositionInRootCoordinates(float f14, float f15) {
        this.xCoordinate = f14;
        this.yCoordinate = f15;
    }

    /* renamed from: a, reason: from getter */
    public final float getXCoordinate() {
        return this.xCoordinate;
    }

    /* renamed from: b, reason: from getter */
    public final float getYCoordinate() {
        return this.yCoordinate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PositionInRootCoordinates)) {
            return false;
        }
        PositionInRootCoordinates positionInRootCoordinates = (PositionInRootCoordinates) other;
        return Float.compare(this.xCoordinate, positionInRootCoordinates.xCoordinate) == 0 && Float.compare(this.yCoordinate, positionInRootCoordinates.yCoordinate) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.xCoordinate) * 31) + Float.hashCode(this.yCoordinate);
    }

    @NotNull
    public String toString() {
        return "PositionInRootCoordinates(xCoordinate=" + this.xCoordinate + ", yCoordinate=" + this.yCoordinate + ")";
    }
}
