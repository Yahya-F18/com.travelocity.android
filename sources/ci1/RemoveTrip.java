package ci1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UITertiaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXOfferComponentResult.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lci1/u;", "", "Lke/d3;", "removeTripButton", "Lci1/o;", "removeOfferTripAction", "<init>", "(Lke/d3;Lci1/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/d3;", "b", "()Lke/d3;", "Lci1/o;", "()Lci1/o;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.u, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class RemoveTrip {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final UITertiaryButton removeTripButton;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final OfferTripAction removeOfferTripAction;

    public RemoveTrip(UITertiaryButton uITertiaryButton, OfferTripAction offerTripAction) {
        this.removeTripButton = uITertiaryButton;
        this.removeOfferTripAction = offerTripAction;
    }

    /* renamed from: a, reason: from getter */
    public final OfferTripAction getRemoveOfferTripAction() {
        return this.removeOfferTripAction;
    }

    /* renamed from: b, reason: from getter */
    public final UITertiaryButton getRemoveTripButton() {
        return this.removeTripButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoveTrip)) {
            return false;
        }
        RemoveTrip removeTrip = (RemoveTrip) other;
        return Intrinsics.m123810e(this.removeTripButton, removeTrip.removeTripButton) && Intrinsics.m123810e(this.removeOfferTripAction, removeTrip.removeOfferTripAction);
    }

    public int hashCode() {
        UITertiaryButton uITertiaryButton = this.removeTripButton;
        int iHashCode = (uITertiaryButton == null ? 0 : uITertiaryButton.hashCode()) * 31;
        OfferTripAction offerTripAction = this.removeOfferTripAction;
        return iHashCode + (offerTripAction != null ? offerTripAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RemoveTrip(removeTripButton=" + this.removeTripButton + ", removeOfferTripAction=" + this.removeOfferTripAction + ")";
    }
}
