package k90;

import a60.TripsUITabContentEmpty;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIVotesTabContent.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lk90/h2;", "Lma/m0;", "", "__typename", "Lk90/c2;", "tripsUIVotes", "La60/b;", "tripsUITabContentEmpty", "<init>", "(Ljava/lang/String;Lk90/c2;La60/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lk90/c2;", "b", "()Lk90/c2;", PhoneLaunchActivity.TAG, "La60/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()La60/b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k90.h2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIVotesTabContent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsUIVotes tripsUIVotes;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsUITabContentEmpty tripsUITabContentEmpty;

    public TripsUIVotesTabContent(@NotNull String __typename, TripsUIVotes tripsUIVotes, TripsUITabContentEmpty tripsUITabContentEmpty) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsUIVotes = tripsUIVotes;
        this.tripsUITabContentEmpty = tripsUITabContentEmpty;
    }

    /* renamed from: a, reason: from getter */
    public final TripsUITabContentEmpty getTripsUITabContentEmpty() {
        return this.tripsUITabContentEmpty;
    }

    /* renamed from: b, reason: from getter */
    public final TripsUIVotes getTripsUIVotes() {
        return this.tripsUIVotes;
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
        if (!(other instanceof TripsUIVotesTabContent)) {
            return false;
        }
        TripsUIVotesTabContent tripsUIVotesTabContent = (TripsUIVotesTabContent) other;
        return Intrinsics.m123810e(this.__typename, tripsUIVotesTabContent.__typename) && Intrinsics.m123810e(this.tripsUIVotes, tripsUIVotesTabContent.tripsUIVotes) && Intrinsics.m123810e(this.tripsUITabContentEmpty, tripsUIVotesTabContent.tripsUITabContentEmpty);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsUIVotes tripsUIVotes = this.tripsUIVotes;
        int iHashCode2 = (iHashCode + (tripsUIVotes == null ? 0 : tripsUIVotes.hashCode())) * 31;
        TripsUITabContentEmpty tripsUITabContentEmpty = this.tripsUITabContentEmpty;
        return iHashCode2 + (tripsUITabContentEmpty != null ? tripsUITabContentEmpty.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIVotesTabContent(__typename=" + this.__typename + ", tripsUIVotes=" + this.tripsUIVotes + ", tripsUITabContentEmpty=" + this.tripsUITabContentEmpty + ")";
    }
}
