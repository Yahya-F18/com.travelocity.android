package y40;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIMapDataFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ly40/w;", "Lma/m0;", "Ly40/w$a;", "center", "", "zoom", "<init>", "(Ly40/w$a;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ly40/w$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ly40/w$a;", "e", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y40.w, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIMapDataFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Center center;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer zoom;

    /* compiled from: TripsUIMapDataFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ly40/w$a;", "", "", "__typename", "Ly40/a;", "coordinatesFragment", "<init>", "(Ljava/lang/String;Ly40/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ly40/a;", "()Ly40/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y40.w$a, reason: from toString */
    public static final /* data */ class Center {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CoordinatesFragment coordinatesFragment;

        public Center(@NotNull String __typename, @NotNull CoordinatesFragment coordinatesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinatesFragment, "coordinatesFragment");
            this.__typename = __typename;
            this.coordinatesFragment = coordinatesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CoordinatesFragment getCoordinatesFragment() {
            return this.coordinatesFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Center)) {
                return false;
            }
            Center center = (Center) other;
            return Intrinsics.m123810e(this.__typename, center.__typename) && Intrinsics.m123810e(this.coordinatesFragment, center.coordinatesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.coordinatesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Center(__typename=" + this.__typename + ", coordinatesFragment=" + this.coordinatesFragment + ")";
        }
    }

    public TripsUIMapDataFragment(Center center, Integer num) {
        this.center = center;
        this.zoom = num;
    }

    /* renamed from: a, reason: from getter */
    public final Center getCenter() {
        return this.center;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getZoom() {
        return this.zoom;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIMapDataFragment)) {
            return false;
        }
        TripsUIMapDataFragment tripsUIMapDataFragment = (TripsUIMapDataFragment) other;
        return Intrinsics.m123810e(this.center, tripsUIMapDataFragment.center) && Intrinsics.m123810e(this.zoom, tripsUIMapDataFragment.zoom);
    }

    public int hashCode() {
        Center center = this.center;
        int iHashCode = (center == null ? 0 : center.hashCode()) * 31;
        Integer num = this.zoom;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIMapDataFragment(center=" + this.center + ", zoom=" + this.zoom + ")";
    }
}
