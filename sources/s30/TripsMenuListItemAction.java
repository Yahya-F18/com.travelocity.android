package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMenuListItemAction.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b2\b\u0086\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b,\u00105R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u00108R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b/\u0010;R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b<\u0010BR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b9\u0010ER\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bC\u0010HR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b>\u0010I\u001a\u0004\bF\u0010JR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b3\u0010MR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b.\u0010N\u001a\u0004\bK\u0010OR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\b@\u0010Z¨\u0006["}, m122960d2 = {"Ls30/ef;", "Lma/m0;", "", "__typename", "Ls30/g2;", "tripsActionFields", "Ls30/td;", "tripsLinkAction", "Ls30/pg;", "tripsOpenDialogAction", "Ls30/zf;", "tripsNavigateToViewAction", "Ls30/pk;", "tripsSaveItemToTripAction", "Ls30/zg;", "tripsOpenEmailDrawerAction", "Ls30/wg;", "tripsOpenEditTripDrawerAction", "Ls30/oh;", "tripsOpenMoveTripItemDrawerAction", "Ls30/uh;", "tripsOpenSaveToTripDrawerAction", "Ls30/eg;", "tripsOpenChangeDatesDatePickerAction", "Ls30/fq;", "tripsVirtualAgentInitAction", "Ls30/r2;", "tripsAddToWalletAction", "Ls30/m2;", "tripsAddToCalendarAction", "Ls30/ih;", "tripsOpenInviteTripItemDrawerAction", "<init>", "(Ljava/lang/String;Ls30/g2;Ls30/td;Ls30/pg;Ls30/zf;Ls30/pk;Ls30/zg;Ls30/wg;Ls30/oh;Ls30/uh;Ls30/eg;Ls30/fq;Ls30/r2;Ls30/m2;Ls30/ih;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "o", "e", "Ls30/g2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/g2;", PhoneLaunchActivity.TAG, "Ls30/td;", "()Ls30/td;", "g", "Ls30/pg;", "()Ls30/pg;", "h", "Ls30/zf;", "()Ls30/zf;", "i", "Ls30/pk;", "m", "()Ls30/pk;", "j", "Ls30/zg;", "()Ls30/zg;", "k", "Ls30/wg;", "()Ls30/wg;", "l", "Ls30/oh;", "()Ls30/oh;", "Ls30/uh;", "()Ls30/uh;", "n", "Ls30/eg;", "()Ls30/eg;", "Ls30/fq;", "()Ls30/fq;", "p", "Ls30/r2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/r2;", "q", "Ls30/m2;", "b", "()Ls30/m2;", "r", "Ls30/ih;", "()Ls30/ih;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.ef, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsMenuListItemAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsActionFields tripsActionFields;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsLinkAction tripsLinkAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsOpenDialogAction tripsOpenDialogAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsNavigateToViewAction tripsNavigateToViewAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final TripsSaveItemToTripAction tripsSaveItemToTripAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TripsOpenEmailDrawerAction tripsOpenEmailDrawerAction;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerAction;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final TripsOpenSaveToTripDrawerAction tripsOpenSaveToTripDrawerAction;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final TripsOpenChangeDatesDatePickerAction tripsOpenChangeDatesDatePickerAction;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final TripsVirtualAgentInitAction tripsVirtualAgentInitAction;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final TripsAddToWalletAction tripsAddToWalletAction;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final TripsAddToCalendarAction tripsAddToCalendarAction;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerAction;

    public TripsMenuListItemAction(@NotNull String __typename, @NotNull TripsActionFields tripsActionFields, TripsLinkAction tripsLinkAction, TripsOpenDialogAction tripsOpenDialogAction, TripsNavigateToViewAction tripsNavigateToViewAction, TripsSaveItemToTripAction c67607pk, TripsOpenEmailDrawerAction tripsOpenEmailDrawerAction, TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerAction, TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction, TripsOpenSaveToTripDrawerAction c67739uh, TripsOpenChangeDatesDatePickerAction tripsOpenChangeDatesDatePickerAction, TripsVirtualAgentInitAction tripsVirtualAgentInitAction, TripsAddToWalletAction tripsAddToWalletAction, TripsAddToCalendarAction tripsAddToCalendarAction, TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(tripsActionFields, "tripsActionFields");
        this.__typename = __typename;
        this.tripsActionFields = tripsActionFields;
        this.tripsLinkAction = tripsLinkAction;
        this.tripsOpenDialogAction = tripsOpenDialogAction;
        this.tripsNavigateToViewAction = tripsNavigateToViewAction;
        this.tripsSaveItemToTripAction = c67607pk;
        this.tripsOpenEmailDrawerAction = tripsOpenEmailDrawerAction;
        this.tripsOpenEditTripDrawerAction = tripsOpenEditTripDrawerAction;
        this.tripsOpenMoveTripItemDrawerAction = tripsOpenMoveTripItemDrawerAction;
        this.tripsOpenSaveToTripDrawerAction = c67739uh;
        this.tripsOpenChangeDatesDatePickerAction = tripsOpenChangeDatesDatePickerAction;
        this.tripsVirtualAgentInitAction = tripsVirtualAgentInitAction;
        this.tripsAddToWalletAction = tripsAddToWalletAction;
        this.tripsAddToCalendarAction = tripsAddToCalendarAction;
        this.tripsOpenInviteTripItemDrawerAction = tripsOpenInviteTripItemDrawerAction;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TripsActionFields getTripsActionFields() {
        return this.tripsActionFields;
    }

    /* renamed from: b, reason: from getter */
    public final TripsAddToCalendarAction getTripsAddToCalendarAction() {
        return this.tripsAddToCalendarAction;
    }

    /* renamed from: c, reason: from getter */
    public final TripsAddToWalletAction getTripsAddToWalletAction() {
        return this.tripsAddToWalletAction;
    }

    /* renamed from: d, reason: from getter */
    public final TripsLinkAction getTripsLinkAction() {
        return this.tripsLinkAction;
    }

    /* renamed from: e, reason: from getter */
    public final TripsNavigateToViewAction getTripsNavigateToViewAction() {
        return this.tripsNavigateToViewAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsMenuListItemAction)) {
            return false;
        }
        TripsMenuListItemAction tripsMenuListItemAction = (TripsMenuListItemAction) other;
        return Intrinsics.m123810e(this.__typename, tripsMenuListItemAction.__typename) && Intrinsics.m123810e(this.tripsActionFields, tripsMenuListItemAction.tripsActionFields) && Intrinsics.m123810e(this.tripsLinkAction, tripsMenuListItemAction.tripsLinkAction) && Intrinsics.m123810e(this.tripsOpenDialogAction, tripsMenuListItemAction.tripsOpenDialogAction) && Intrinsics.m123810e(this.tripsNavigateToViewAction, tripsMenuListItemAction.tripsNavigateToViewAction) && Intrinsics.m123810e(this.tripsSaveItemToTripAction, tripsMenuListItemAction.tripsSaveItemToTripAction) && Intrinsics.m123810e(this.tripsOpenEmailDrawerAction, tripsMenuListItemAction.tripsOpenEmailDrawerAction) && Intrinsics.m123810e(this.tripsOpenEditTripDrawerAction, tripsMenuListItemAction.tripsOpenEditTripDrawerAction) && Intrinsics.m123810e(this.tripsOpenMoveTripItemDrawerAction, tripsMenuListItemAction.tripsOpenMoveTripItemDrawerAction) && Intrinsics.m123810e(this.tripsOpenSaveToTripDrawerAction, tripsMenuListItemAction.tripsOpenSaveToTripDrawerAction) && Intrinsics.m123810e(this.tripsOpenChangeDatesDatePickerAction, tripsMenuListItemAction.tripsOpenChangeDatesDatePickerAction) && Intrinsics.m123810e(this.tripsVirtualAgentInitAction, tripsMenuListItemAction.tripsVirtualAgentInitAction) && Intrinsics.m123810e(this.tripsAddToWalletAction, tripsMenuListItemAction.tripsAddToWalletAction) && Intrinsics.m123810e(this.tripsAddToCalendarAction, tripsMenuListItemAction.tripsAddToCalendarAction) && Intrinsics.m123810e(this.tripsOpenInviteTripItemDrawerAction, tripsMenuListItemAction.tripsOpenInviteTripItemDrawerAction);
    }

    /* renamed from: f, reason: from getter */
    public final TripsOpenChangeDatesDatePickerAction getTripsOpenChangeDatesDatePickerAction() {
        return this.tripsOpenChangeDatesDatePickerAction;
    }

    /* renamed from: g, reason: from getter */
    public final TripsOpenDialogAction getTripsOpenDialogAction() {
        return this.tripsOpenDialogAction;
    }

    /* renamed from: h, reason: from getter */
    public final TripsOpenEditTripDrawerAction getTripsOpenEditTripDrawerAction() {
        return this.tripsOpenEditTripDrawerAction;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.tripsActionFields.hashCode()) * 31;
        TripsLinkAction tripsLinkAction = this.tripsLinkAction;
        int iHashCode2 = (iHashCode + (tripsLinkAction == null ? 0 : tripsLinkAction.hashCode())) * 31;
        TripsOpenDialogAction tripsOpenDialogAction = this.tripsOpenDialogAction;
        int iHashCode3 = (iHashCode2 + (tripsOpenDialogAction == null ? 0 : tripsOpenDialogAction.hashCode())) * 31;
        TripsNavigateToViewAction tripsNavigateToViewAction = this.tripsNavigateToViewAction;
        int iHashCode4 = (iHashCode3 + (tripsNavigateToViewAction == null ? 0 : tripsNavigateToViewAction.hashCode())) * 31;
        TripsSaveItemToTripAction c67607pk = this.tripsSaveItemToTripAction;
        int iHashCode5 = (iHashCode4 + (c67607pk == null ? 0 : c67607pk.hashCode())) * 31;
        TripsOpenEmailDrawerAction tripsOpenEmailDrawerAction = this.tripsOpenEmailDrawerAction;
        int iHashCode6 = (iHashCode5 + (tripsOpenEmailDrawerAction == null ? 0 : tripsOpenEmailDrawerAction.hashCode())) * 31;
        TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerAction = this.tripsOpenEditTripDrawerAction;
        int iHashCode7 = (iHashCode6 + (tripsOpenEditTripDrawerAction == null ? 0 : tripsOpenEditTripDrawerAction.hashCode())) * 31;
        TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction = this.tripsOpenMoveTripItemDrawerAction;
        int iHashCode8 = (iHashCode7 + (tripsOpenMoveTripItemDrawerAction == null ? 0 : tripsOpenMoveTripItemDrawerAction.hashCode())) * 31;
        TripsOpenSaveToTripDrawerAction c67739uh = this.tripsOpenSaveToTripDrawerAction;
        int iHashCode9 = (iHashCode8 + (c67739uh == null ? 0 : c67739uh.hashCode())) * 31;
        TripsOpenChangeDatesDatePickerAction tripsOpenChangeDatesDatePickerAction = this.tripsOpenChangeDatesDatePickerAction;
        int iHashCode10 = (iHashCode9 + (tripsOpenChangeDatesDatePickerAction == null ? 0 : tripsOpenChangeDatesDatePickerAction.hashCode())) * 31;
        TripsVirtualAgentInitAction tripsVirtualAgentInitAction = this.tripsVirtualAgentInitAction;
        int iHashCode11 = (iHashCode10 + (tripsVirtualAgentInitAction == null ? 0 : tripsVirtualAgentInitAction.hashCode())) * 31;
        TripsAddToWalletAction tripsAddToWalletAction = this.tripsAddToWalletAction;
        int iHashCode12 = (iHashCode11 + (tripsAddToWalletAction == null ? 0 : tripsAddToWalletAction.hashCode())) * 31;
        TripsAddToCalendarAction tripsAddToCalendarAction = this.tripsAddToCalendarAction;
        int iHashCode13 = (iHashCode12 + (tripsAddToCalendarAction == null ? 0 : tripsAddToCalendarAction.hashCode())) * 31;
        TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerAction = this.tripsOpenInviteTripItemDrawerAction;
        return iHashCode13 + (tripsOpenInviteTripItemDrawerAction != null ? tripsOpenInviteTripItemDrawerAction.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final TripsOpenEmailDrawerAction getTripsOpenEmailDrawerAction() {
        return this.tripsOpenEmailDrawerAction;
    }

    /* renamed from: j, reason: from getter */
    public final TripsOpenInviteTripItemDrawerAction getTripsOpenInviteTripItemDrawerAction() {
        return this.tripsOpenInviteTripItemDrawerAction;
    }

    /* renamed from: k, reason: from getter */
    public final TripsOpenMoveTripItemDrawerAction getTripsOpenMoveTripItemDrawerAction() {
        return this.tripsOpenMoveTripItemDrawerAction;
    }

    /* renamed from: l, reason: from getter */
    public final TripsOpenSaveToTripDrawerAction getTripsOpenSaveToTripDrawerAction() {
        return this.tripsOpenSaveToTripDrawerAction;
    }

    /* renamed from: m, reason: from getter */
    public final TripsSaveItemToTripAction getTripsSaveItemToTripAction() {
        return this.tripsSaveItemToTripAction;
    }

    /* renamed from: n, reason: from getter */
    public final TripsVirtualAgentInitAction getTripsVirtualAgentInitAction() {
        return this.tripsVirtualAgentInitAction;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "TripsMenuListItemAction(__typename=" + this.__typename + ", tripsActionFields=" + this.tripsActionFields + ", tripsLinkAction=" + this.tripsLinkAction + ", tripsOpenDialogAction=" + this.tripsOpenDialogAction + ", tripsNavigateToViewAction=" + this.tripsNavigateToViewAction + ", tripsSaveItemToTripAction=" + this.tripsSaveItemToTripAction + ", tripsOpenEmailDrawerAction=" + this.tripsOpenEmailDrawerAction + ", tripsOpenEditTripDrawerAction=" + this.tripsOpenEditTripDrawerAction + ", tripsOpenMoveTripItemDrawerAction=" + this.tripsOpenMoveTripItemDrawerAction + ", tripsOpenSaveToTripDrawerAction=" + this.tripsOpenSaveToTripDrawerAction + ", tripsOpenChangeDatesDatePickerAction=" + this.tripsOpenChangeDatesDatePickerAction + ", tripsVirtualAgentInitAction=" + this.tripsVirtualAgentInitAction + ", tripsAddToWalletAction=" + this.tripsAddToWalletAction + ", tripsAddToCalendarAction=" + this.tripsAddToCalendarAction + ", tripsOpenInviteTripItemDrawerAction=" + this.tripsOpenInviteTripItemDrawerAction + ")";
    }
}
