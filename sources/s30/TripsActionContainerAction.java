package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsActionContainerAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ls30/e2;", "Lma/m0;", "", "__typename", "Ls30/pg;", "tripsOpenDialogAction", "Ls30/lh;", "tripsOpenMenuAction", "<init>", "(Ljava/lang/String;Ls30/pg;Ls30/lh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ls30/pg;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/pg;", PhoneLaunchActivity.TAG, "Ls30/lh;", "b", "()Ls30/lh;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.e2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsActionContainerAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsOpenDialogAction tripsOpenDialogAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsOpenMenuAction tripsOpenMenuAction;

    public TripsActionContainerAction(@NotNull String __typename, TripsOpenDialogAction tripsOpenDialogAction, TripsOpenMenuAction tripsOpenMenuAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsOpenDialogAction = tripsOpenDialogAction;
        this.tripsOpenMenuAction = tripsOpenMenuAction;
    }

    /* renamed from: a, reason: from getter */
    public final TripsOpenDialogAction getTripsOpenDialogAction() {
        return this.tripsOpenDialogAction;
    }

    /* renamed from: b, reason: from getter */
    public final TripsOpenMenuAction getTripsOpenMenuAction() {
        return this.tripsOpenMenuAction;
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
        if (!(other instanceof TripsActionContainerAction)) {
            return false;
        }
        TripsActionContainerAction tripsActionContainerAction = (TripsActionContainerAction) other;
        return Intrinsics.m123810e(this.__typename, tripsActionContainerAction.__typename) && Intrinsics.m123810e(this.tripsOpenDialogAction, tripsActionContainerAction.tripsOpenDialogAction) && Intrinsics.m123810e(this.tripsOpenMenuAction, tripsActionContainerAction.tripsOpenMenuAction);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsOpenDialogAction tripsOpenDialogAction = this.tripsOpenDialogAction;
        int iHashCode2 = (iHashCode + (tripsOpenDialogAction == null ? 0 : tripsOpenDialogAction.hashCode())) * 31;
        TripsOpenMenuAction tripsOpenMenuAction = this.tripsOpenMenuAction;
        return iHashCode2 + (tripsOpenMenuAction != null ? tripsOpenMenuAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsActionContainerAction(__typename=" + this.__typename + ", tripsOpenDialogAction=" + this.tripsOpenDialogAction + ", tripsOpenMenuAction=" + this.tripsOpenMenuAction + ")";
    }
}
