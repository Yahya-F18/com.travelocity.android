package a90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIActionGroup.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"La90/a;", "Lma/m0;", "", "__typename", "La90/r;", "tripsUIPillActionGroup", "La90/o;", "tripsUICardActionGroup", "<init>", "(Ljava/lang/String;La90/r;La90/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "La90/r;", "b", "()La90/r;", PhoneLaunchActivity.TAG, "La90/o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()La90/o;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a90.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIActionGroup implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUIPillActionGroup tripsUIPillActionGroup;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUICardActionGroup tripsUICardActionGroup;

    public TripsUIActionGroup(@NotNull String __typename, TripsUIPillActionGroup tripsUIPillActionGroup, TripsUICardActionGroup tripsUICardActionGroup) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUIPillActionGroup = tripsUIPillActionGroup;
        this.tripsUICardActionGroup = tripsUICardActionGroup;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUICardActionGroup getTripsUICardActionGroup() {
        return this.tripsUICardActionGroup;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIPillActionGroup getTripsUIPillActionGroup() {
        return this.tripsUIPillActionGroup;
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
        if (!(other instanceof TripsUIActionGroup)) {
            return false;
        }
        TripsUIActionGroup tripsUIActionGroup = (TripsUIActionGroup) other;
        return Intrinsics.m123810e(this.__typename, tripsUIActionGroup.__typename) && Intrinsics.m123810e(this.tripsUIPillActionGroup, tripsUIActionGroup.tripsUIPillActionGroup) && Intrinsics.m123810e(this.tripsUICardActionGroup, tripsUIActionGroup.tripsUICardActionGroup);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUIPillActionGroup tripsUIPillActionGroup = this.tripsUIPillActionGroup;
        int iHashCode2 = (iHashCode + (tripsUIPillActionGroup == null ? 0 : tripsUIPillActionGroup.hashCode())) * 31;
        TripsUICardActionGroup tripsUICardActionGroup = this.tripsUICardActionGroup;
        return iHashCode2 + (tripsUICardActionGroup != null ? tripsUICardActionGroup.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIActionGroup(__typename=" + this.__typename + ", tripsUIPillActionGroup=" + this.tripsUIPillActionGroup + ", tripsUICardActionGroup=" + this.tripsUICardActionGroup + ")";
    }
}
