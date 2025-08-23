package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsPhrasePart.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lwr/gc;", "Lma/m0;", "", "__typename", "Lwr/ub;", "flightsPhraseDialogNode", "Lwr/bc;", "flightsPhraseLinkNode", "Lwr/ic;", "flightsPhraseTextNode", "<init>", "(Ljava/lang/String;Lwr/ub;Lwr/bc;Lwr/ic;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lwr/ub;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/ub;", PhoneLaunchActivity.TAG, "Lwr/bc;", "b", "()Lwr/bc;", "g", "Lwr/ic;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/ic;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.gc, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsPhrasePart implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsPhraseDialogNode flightsPhraseDialogNode;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlightsPhraseLinkNode flightsPhraseLinkNode;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightsPhraseTextNode flightsPhraseTextNode;

    public FlightsPhrasePart(@NotNull String __typename, FlightsPhraseDialogNode c80687ub, FlightsPhraseLinkNode c80290bc, FlightsPhraseTextNode flightsPhraseTextNode) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.flightsPhraseDialogNode = c80687ub;
        this.flightsPhraseLinkNode = c80290bc;
        this.flightsPhraseTextNode = flightsPhraseTextNode;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsPhraseDialogNode getFlightsPhraseDialogNode() {
        return this.flightsPhraseDialogNode;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsPhraseLinkNode getFlightsPhraseLinkNode() {
        return this.flightsPhraseLinkNode;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsPhraseTextNode getFlightsPhraseTextNode() {
        return this.flightsPhraseTextNode;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsPhrasePart)) {
            return false;
        }
        FlightsPhrasePart flightsPhrasePart = (FlightsPhrasePart) other;
        return Intrinsics.m123810e(this.__typename, flightsPhrasePart.__typename) && Intrinsics.m123810e(this.flightsPhraseDialogNode, flightsPhrasePart.flightsPhraseDialogNode) && Intrinsics.m123810e(this.flightsPhraseLinkNode, flightsPhrasePart.flightsPhraseLinkNode) && Intrinsics.m123810e(this.flightsPhraseTextNode, flightsPhrasePart.flightsPhraseTextNode);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        FlightsPhraseDialogNode c80687ub = this.flightsPhraseDialogNode;
        int iHashCode2 = (iHashCode + (c80687ub == null ? 0 : c80687ub.hashCode())) * 31;
        FlightsPhraseLinkNode c80290bc = this.flightsPhraseLinkNode;
        int iHashCode3 = (iHashCode2 + (c80290bc == null ? 0 : c80290bc.hashCode())) * 31;
        FlightsPhraseTextNode flightsPhraseTextNode = this.flightsPhraseTextNode;
        return iHashCode3 + (flightsPhraseTextNode != null ? flightsPhraseTextNode.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsPhrasePart(__typename=" + this.__typename + ", flightsPhraseDialogNode=" + this.flightsPhraseDialogNode + ", flightsPhraseLinkNode=" + this.flightsPhraseLinkNode + ", flightsPhraseTextNode=" + this.flightsPhraseTextNode + ")";
    }
}
