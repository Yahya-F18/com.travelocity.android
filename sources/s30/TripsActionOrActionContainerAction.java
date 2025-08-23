package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsActionOrActionContainerAction.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ls30/k2;", "Lma/m0;", "", "__typename", "Ls30/g2;", "tripsActionFields", "Ls30/d2;", "tripsAction", "Ls30/e2;", "tripsActionContainerAction", "<init>", "(Ljava/lang/String;Ls30/g2;Ls30/d2;Ls30/e2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ls30/g2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/g2;", PhoneLaunchActivity.TAG, "Ls30/d2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/d2;", "g", "Ls30/e2;", "b", "()Ls30/e2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.k2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsActionOrActionContainerAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsActionFields tripsActionFields;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsAction tripsAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsActionContainerAction tripsActionContainerAction;

    public TripsActionOrActionContainerAction(@NotNull String __typename, @NotNull TripsActionFields tripsActionFields, @NotNull TripsAction tripsAction, @NotNull TripsActionContainerAction tripsActionContainerAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(tripsActionFields, "tripsActionFields");
        Intrinsics.checkNotNullParameter(tripsAction, "tripsAction");
        Intrinsics.checkNotNullParameter(tripsActionContainerAction, "tripsActionContainerAction");
        this.__typename = __typename;
        this.tripsActionFields = tripsActionFields;
        this.tripsAction = tripsAction;
        this.tripsActionContainerAction = tripsActionContainerAction;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TripsAction getTripsAction() {
        return this.tripsAction;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TripsActionContainerAction getTripsActionContainerAction() {
        return this.tripsActionContainerAction;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TripsActionFields getTripsActionFields() {
        return this.tripsActionFields;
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
        if (!(other instanceof TripsActionOrActionContainerAction)) {
            return false;
        }
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction = (TripsActionOrActionContainerAction) other;
        return Intrinsics.m123810e(this.__typename, tripsActionOrActionContainerAction.__typename) && Intrinsics.m123810e(this.tripsActionFields, tripsActionOrActionContainerAction.tripsActionFields) && Intrinsics.m123810e(this.tripsAction, tripsActionOrActionContainerAction.tripsAction) && Intrinsics.m123810e(this.tripsActionContainerAction, tripsActionOrActionContainerAction.tripsActionContainerAction);
    }

    public int hashCode() {
        return (((((this.__typename.hashCode() * 31) + this.tripsActionFields.hashCode()) * 31) + this.tripsAction.hashCode()) * 31) + this.tripsActionContainerAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsActionOrActionContainerAction(__typename=" + this.__typename + ", tripsActionFields=" + this.tripsActionFields + ", tripsAction=" + this.tripsAction + ", tripsActionContainerAction=" + this.tripsActionContainerAction + ")";
    }
}
