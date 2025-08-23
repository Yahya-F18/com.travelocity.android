package a62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightListingsDomainModels.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, m122960d2 = {"La62/f;", "", "", "sliceCountHandled", "totalSlices", "errorCount", "<init>", "(III)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getSliceCountHandled", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getErrorCount", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a62.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightListingsLoadedSliceCounts {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int sliceCountHandled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int totalSlices;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int errorCount;

    public FlightListingsLoadedSliceCounts(int i14, int i15, int i16) {
        this.sliceCountHandled = i14;
        this.totalSlices = i15;
        this.errorCount = i16;
    }

    /* renamed from: a */
    public final boolean m863a() {
        return this.sliceCountHandled == this.totalSlices;
    }

    /* renamed from: b, reason: from getter */
    public final int getTotalSlices() {
        return this.totalSlices;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightListingsLoadedSliceCounts)) {
            return false;
        }
        FlightListingsLoadedSliceCounts flightListingsLoadedSliceCounts = (FlightListingsLoadedSliceCounts) other;
        return this.sliceCountHandled == flightListingsLoadedSliceCounts.sliceCountHandled && this.totalSlices == flightListingsLoadedSliceCounts.totalSlices && this.errorCount == flightListingsLoadedSliceCounts.errorCount;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.sliceCountHandled) * 31) + Integer.hashCode(this.totalSlices)) * 31) + Integer.hashCode(this.errorCount);
    }

    @NotNull
    public String toString() {
        return "FlightListingsLoadedSliceCounts(sliceCountHandled=" + this.sliceCountHandled + ", totalSlices=" + this.totalSlices + ", errorCount=" + this.errorCount + ")";
    }
}
