package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSideEffectAction.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ls30/dm;", "Lma/m0;", "", "__typename", "Ls30/g2;", "tripsActionFields", "Ls30/zf;", "tripsNavigateToViewAction", "Ls30/rh;", "tripsOpenRequestSystemNotificationDialogAction", "<init>", "(Ljava/lang/String;Ls30/g2;Ls30/zf;Ls30/rh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ls30/g2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/g2;", PhoneLaunchActivity.TAG, "Ls30/zf;", "b", "()Ls30/zf;", "g", "Ls30/rh;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/rh;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.dm, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsSideEffectAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsActionFields tripsActionFields;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsNavigateToViewAction tripsNavigateToViewAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsOpenRequestSystemNotificationDialogAction tripsOpenRequestSystemNotificationDialogAction;

    public TripsSideEffectAction(@NotNull String __typename, @NotNull TripsActionFields tripsActionFields, TripsNavigateToViewAction c67872zf, TripsOpenRequestSystemNotificationDialogAction c67658rh) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(tripsActionFields, "tripsActionFields");
        this.__typename = __typename;
        this.tripsActionFields = tripsActionFields;
        this.tripsNavigateToViewAction = c67872zf;
        this.tripsOpenRequestSystemNotificationDialogAction = c67658rh;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TripsActionFields getTripsActionFields() {
        return this.tripsActionFields;
    }

    /* renamed from: b, reason: from getter */
    public final TripsNavigateToViewAction getTripsNavigateToViewAction() {
        return this.tripsNavigateToViewAction;
    }

    /* renamed from: c, reason: from getter */
    public final TripsOpenRequestSystemNotificationDialogAction getTripsOpenRequestSystemNotificationDialogAction() {
        return this.tripsOpenRequestSystemNotificationDialogAction;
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
        if (!(other instanceof TripsSideEffectAction)) {
            return false;
        }
        TripsSideEffectAction tripsSideEffectAction = (TripsSideEffectAction) other;
        return Intrinsics.m123810e(this.__typename, tripsSideEffectAction.__typename) && Intrinsics.m123810e(this.tripsActionFields, tripsSideEffectAction.tripsActionFields) && Intrinsics.m123810e(this.tripsNavigateToViewAction, tripsSideEffectAction.tripsNavigateToViewAction) && Intrinsics.m123810e(this.tripsOpenRequestSystemNotificationDialogAction, tripsSideEffectAction.tripsOpenRequestSystemNotificationDialogAction);
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.tripsActionFields.hashCode()) * 31;
        TripsNavigateToViewAction c67872zf = this.tripsNavigateToViewAction;
        int iHashCode2 = (iHashCode + (c67872zf == null ? 0 : c67872zf.hashCode())) * 31;
        TripsOpenRequestSystemNotificationDialogAction c67658rh = this.tripsOpenRequestSystemNotificationDialogAction;
        return iHashCode2 + (c67658rh != null ? c67658rh.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsSideEffectAction(__typename=" + this.__typename + ", tripsActionFields=" + this.tripsActionFields + ", tripsNavigateToViewAction=" + this.tripsNavigateToViewAction + ", tripsOpenRequestSystemNotificationDialogAction=" + this.tripsOpenRequestSystemNotificationDialogAction + ")";
    }
}
