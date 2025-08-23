package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b$\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b'\u00100R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b.\u0010;R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b&\u0010<\u001a\u0004\b1\u0010=R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b9\u0010@R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b+\u0010CR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b5\u0010F¨\u0006G"}, m122960d2 = {"Ls30/t8;", "Lma/m0;", "", "__typename", "Ls30/g2;", "tripsActionFields", "Ls30/q3;", "tripsCancelCarAction", "Ls30/t3;", "tripsCancelInsuranceAction", "Ls30/k3;", "tripsCancelActivityAction", "Ls30/n3;", "tripsCancelAssuranceAction", "Ls30/p8;", "tripsDeleteTripAction", "Ls30/oh;", "tripsOpenMoveTripItemDrawerAction", "Ls30/po;", "tripsUnsaveItemFromTripAction", "Ls30/w3;", "tripsCancellationAction", "Ls30/pk;", "tripsSaveItemToTripAction", "<init>", "(Ljava/lang/String;Ls30/g2;Ls30/q3;Ls30/t3;Ls30/k3;Ls30/n3;Ls30/p8;Ls30/oh;Ls30/po;Ls30/w3;Ls30/pk;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "k", "e", "Ls30/g2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/g2;", PhoneLaunchActivity.TAG, "Ls30/q3;", "()Ls30/q3;", "g", "Ls30/t3;", "()Ls30/t3;", "h", "Ls30/k3;", "b", "()Ls30/k3;", "i", "Ls30/n3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/n3;", "j", "Ls30/p8;", "()Ls30/p8;", "Ls30/oh;", "()Ls30/oh;", "l", "Ls30/po;", "()Ls30/po;", "m", "Ls30/w3;", "()Ls30/w3;", "n", "Ls30/pk;", "()Ls30/pk;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.t8, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsDialogButtonAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsActionFields tripsActionFields;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsCancelCarAction tripsCancelCarAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsCancelInsuranceAction tripsCancelInsuranceAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsCancelActivityAction tripsCancelActivityAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final TripsCancelAssuranceAction tripsCancelAssuranceAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TripsDeleteTripAction tripsDeleteTripAction;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final TripsUnsaveItemFromTripAction tripsUnsaveItemFromTripAction;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final TripsCancellationAction tripsCancellationAction;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final TripsSaveItemToTripAction tripsSaveItemToTripAction;

    public TripsDialogButtonAction(@NotNull String __typename, @NotNull TripsActionFields tripsActionFields, TripsCancelCarAction tripsCancelCarAction, TripsCancelInsuranceAction tripsCancelInsuranceAction, TripsCancelActivityAction tripsCancelActivityAction, TripsCancelAssuranceAction tripsCancelAssuranceAction, TripsDeleteTripAction tripsDeleteTripAction, TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction, TripsUnsaveItemFromTripAction c67611po, TripsCancellationAction tripsCancellationAction, TripsSaveItemToTripAction c67607pk) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(tripsActionFields, "tripsActionFields");
        this.__typename = __typename;
        this.tripsActionFields = tripsActionFields;
        this.tripsCancelCarAction = tripsCancelCarAction;
        this.tripsCancelInsuranceAction = tripsCancelInsuranceAction;
        this.tripsCancelActivityAction = tripsCancelActivityAction;
        this.tripsCancelAssuranceAction = tripsCancelAssuranceAction;
        this.tripsDeleteTripAction = tripsDeleteTripAction;
        this.tripsOpenMoveTripItemDrawerAction = tripsOpenMoveTripItemDrawerAction;
        this.tripsUnsaveItemFromTripAction = c67611po;
        this.tripsCancellationAction = tripsCancellationAction;
        this.tripsSaveItemToTripAction = c67607pk;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TripsActionFields getTripsActionFields() {
        return this.tripsActionFields;
    }

    /* renamed from: b, reason: from getter */
    public final TripsCancelActivityAction getTripsCancelActivityAction() {
        return this.tripsCancelActivityAction;
    }

    /* renamed from: c, reason: from getter */
    public final TripsCancelAssuranceAction getTripsCancelAssuranceAction() {
        return this.tripsCancelAssuranceAction;
    }

    /* renamed from: d, reason: from getter */
    public final TripsCancelCarAction getTripsCancelCarAction() {
        return this.tripsCancelCarAction;
    }

    /* renamed from: e, reason: from getter */
    public final TripsCancelInsuranceAction getTripsCancelInsuranceAction() {
        return this.tripsCancelInsuranceAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsDialogButtonAction)) {
            return false;
        }
        TripsDialogButtonAction tripsDialogButtonAction = (TripsDialogButtonAction) other;
        return Intrinsics.m123810e(this.__typename, tripsDialogButtonAction.__typename) && Intrinsics.m123810e(this.tripsActionFields, tripsDialogButtonAction.tripsActionFields) && Intrinsics.m123810e(this.tripsCancelCarAction, tripsDialogButtonAction.tripsCancelCarAction) && Intrinsics.m123810e(this.tripsCancelInsuranceAction, tripsDialogButtonAction.tripsCancelInsuranceAction) && Intrinsics.m123810e(this.tripsCancelActivityAction, tripsDialogButtonAction.tripsCancelActivityAction) && Intrinsics.m123810e(this.tripsCancelAssuranceAction, tripsDialogButtonAction.tripsCancelAssuranceAction) && Intrinsics.m123810e(this.tripsDeleteTripAction, tripsDialogButtonAction.tripsDeleteTripAction) && Intrinsics.m123810e(this.tripsOpenMoveTripItemDrawerAction, tripsDialogButtonAction.tripsOpenMoveTripItemDrawerAction) && Intrinsics.m123810e(this.tripsUnsaveItemFromTripAction, tripsDialogButtonAction.tripsUnsaveItemFromTripAction) && Intrinsics.m123810e(this.tripsCancellationAction, tripsDialogButtonAction.tripsCancellationAction) && Intrinsics.m123810e(this.tripsSaveItemToTripAction, tripsDialogButtonAction.tripsSaveItemToTripAction);
    }

    /* renamed from: f, reason: from getter */
    public final TripsCancellationAction getTripsCancellationAction() {
        return this.tripsCancellationAction;
    }

    /* renamed from: g, reason: from getter */
    public final TripsDeleteTripAction getTripsDeleteTripAction() {
        return this.tripsDeleteTripAction;
    }

    /* renamed from: h, reason: from getter */
    public final TripsOpenMoveTripItemDrawerAction getTripsOpenMoveTripItemDrawerAction() {
        return this.tripsOpenMoveTripItemDrawerAction;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.tripsActionFields.hashCode()) * 31;
        TripsCancelCarAction tripsCancelCarAction = this.tripsCancelCarAction;
        int iHashCode2 = (iHashCode + (tripsCancelCarAction == null ? 0 : tripsCancelCarAction.hashCode())) * 31;
        TripsCancelInsuranceAction tripsCancelInsuranceAction = this.tripsCancelInsuranceAction;
        int iHashCode3 = (iHashCode2 + (tripsCancelInsuranceAction == null ? 0 : tripsCancelInsuranceAction.hashCode())) * 31;
        TripsCancelActivityAction tripsCancelActivityAction = this.tripsCancelActivityAction;
        int iHashCode4 = (iHashCode3 + (tripsCancelActivityAction == null ? 0 : tripsCancelActivityAction.hashCode())) * 31;
        TripsCancelAssuranceAction tripsCancelAssuranceAction = this.tripsCancelAssuranceAction;
        int iHashCode5 = (iHashCode4 + (tripsCancelAssuranceAction == null ? 0 : tripsCancelAssuranceAction.hashCode())) * 31;
        TripsDeleteTripAction tripsDeleteTripAction = this.tripsDeleteTripAction;
        int iHashCode6 = (iHashCode5 + (tripsDeleteTripAction == null ? 0 : tripsDeleteTripAction.hashCode())) * 31;
        TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction = this.tripsOpenMoveTripItemDrawerAction;
        int iHashCode7 = (iHashCode6 + (tripsOpenMoveTripItemDrawerAction == null ? 0 : tripsOpenMoveTripItemDrawerAction.hashCode())) * 31;
        TripsUnsaveItemFromTripAction c67611po = this.tripsUnsaveItemFromTripAction;
        int iHashCode8 = (iHashCode7 + (c67611po == null ? 0 : c67611po.hashCode())) * 31;
        TripsCancellationAction tripsCancellationAction = this.tripsCancellationAction;
        int iHashCode9 = (iHashCode8 + (tripsCancellationAction == null ? 0 : tripsCancellationAction.hashCode())) * 31;
        TripsSaveItemToTripAction c67607pk = this.tripsSaveItemToTripAction;
        return iHashCode9 + (c67607pk != null ? c67607pk.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final TripsSaveItemToTripAction getTripsSaveItemToTripAction() {
        return this.tripsSaveItemToTripAction;
    }

    /* renamed from: j, reason: from getter */
    public final TripsUnsaveItemFromTripAction getTripsUnsaveItemFromTripAction() {
        return this.tripsUnsaveItemFromTripAction;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "TripsDialogButtonAction(__typename=" + this.__typename + ", tripsActionFields=" + this.tripsActionFields + ", tripsCancelCarAction=" + this.tripsCancelCarAction + ", tripsCancelInsuranceAction=" + this.tripsCancelInsuranceAction + ", tripsCancelActivityAction=" + this.tripsCancelActivityAction + ", tripsCancelAssuranceAction=" + this.tripsCancelAssuranceAction + ", tripsDeleteTripAction=" + this.tripsDeleteTripAction + ", tripsOpenMoveTripItemDrawerAction=" + this.tripsOpenMoveTripItemDrawerAction + ", tripsUnsaveItemFromTripAction=" + this.tripsUnsaveItemFromTripAction + ", tripsCancellationAction=" + this.tripsCancellationAction + ", tripsSaveItemToTripAction=" + this.tripsSaveItemToTripAction + ")";
    }
}
