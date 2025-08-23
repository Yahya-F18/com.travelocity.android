package p60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIExternalRating.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lp60/p0;", "Lma/m0;", "", "__typename", "Lp60/i0;", "tripsUIExternalItemImageRating", "Lp60/f0;", "tripsUIExternalItemIconRating", "<init>", "(Ljava/lang/String;Lp60/i0;Lp60/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lp60/i0;", "b", "()Lp60/i0;", PhoneLaunchActivity.TAG, "Lp60/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lp60/f0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.p0, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIExternalRating implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUIExternalItemImageRating tripsUIExternalItemImageRating;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUIExternalItemIconRating tripsUIExternalItemIconRating;

    public TripsUIExternalRating(@NotNull String __typename, TripsUIExternalItemImageRating tripsUIExternalItemImageRating, TripsUIExternalItemIconRating tripsUIExternalItemIconRating) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUIExternalItemImageRating = tripsUIExternalItemImageRating;
        this.tripsUIExternalItemIconRating = tripsUIExternalItemIconRating;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUIExternalItemIconRating getTripsUIExternalItemIconRating() {
        return this.tripsUIExternalItemIconRating;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIExternalItemImageRating getTripsUIExternalItemImageRating() {
        return this.tripsUIExternalItemImageRating;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIExternalRating)) {
            return false;
        }
        TripsUIExternalRating tripsUIExternalRating = (TripsUIExternalRating) other;
        return Intrinsics.m123810e(this.__typename, tripsUIExternalRating.__typename) && Intrinsics.m123810e(this.tripsUIExternalItemImageRating, tripsUIExternalRating.tripsUIExternalItemImageRating) && Intrinsics.m123810e(this.tripsUIExternalItemIconRating, tripsUIExternalRating.tripsUIExternalItemIconRating);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUIExternalItemImageRating tripsUIExternalItemImageRating = this.tripsUIExternalItemImageRating;
        int iHashCode2 = (iHashCode + (tripsUIExternalItemImageRating == null ? 0 : tripsUIExternalItemImageRating.hashCode())) * 31;
        TripsUIExternalItemIconRating tripsUIExternalItemIconRating = this.tripsUIExternalItemIconRating;
        return iHashCode2 + (tripsUIExternalItemIconRating != null ? tripsUIExternalItemIconRating.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIExternalRating(__typename=" + this.__typename + ", tripsUIExternalItemImageRating=" + this.tripsUIExternalItemImageRating + ", tripsUIExternalItemIconRating=" + this.tripsUIExternalItemIconRating + ")";
    }
}
