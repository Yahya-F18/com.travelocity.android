package q80;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsForOfflineViewFailure.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lq80/f;", "Lma/m0;", "", "error", "", "maxRetryCount", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "I", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q80.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsForOfflineViewFailure implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String error;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int maxRetryCount;

    public TripsForOfflineViewFailure(@NotNull String error, int i14) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
        this.maxRetryCount = i14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* renamed from: b, reason: from getter */
    public final int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsForOfflineViewFailure)) {
            return false;
        }
        TripsForOfflineViewFailure tripsForOfflineViewFailure = (TripsForOfflineViewFailure) other;
        return Intrinsics.m123810e(this.error, tripsForOfflineViewFailure.error) && this.maxRetryCount == tripsForOfflineViewFailure.maxRetryCount;
    }

    public int hashCode() {
        return (this.error.hashCode() * 31) + Integer.hashCode(this.maxRetryCount);
    }

    @NotNull
    public String toString() {
        return "TripsForOfflineViewFailure(error=" + this.error + ", maxRetryCount=" + this.maxRetryCount + ")";
    }
}
