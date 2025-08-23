package p237fc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesTypeaheadInputFieldSelectionAction.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lfc/s4;", "Lma/m0;", "", "__typename", "Lfc/a0;", "affiliatesDestinationFilterSelectionAction", "Lfc/g1;", "affiliatesLodgingSelectionForCollectionItemAction", "<init>", "(Ljava/lang/String;Lfc/a0;Lfc/g1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lfc/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfc/a0;", PhoneLaunchActivity.TAG, "Lfc/g1;", "b", "()Lfc/g1;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.s4, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesTypeaheadInputFieldSelectionAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AffiliatesDestinationFilterSelectionAction affiliatesDestinationFilterSelectionAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AffiliatesLodgingSelectionForCollectionItemAction affiliatesLodgingSelectionForCollectionItemAction;

    public AffiliatesTypeaheadInputFieldSelectionAction(@NotNull String __typename, AffiliatesDestinationFilterSelectionAction affiliatesDestinationFilterSelectionAction, AffiliatesLodgingSelectionForCollectionItemAction affiliatesLodgingSelectionForCollectionItemAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.affiliatesDestinationFilterSelectionAction = affiliatesDestinationFilterSelectionAction;
        this.affiliatesLodgingSelectionForCollectionItemAction = affiliatesLodgingSelectionForCollectionItemAction;
    }

    /* renamed from: a, reason: from getter */
    public final AffiliatesDestinationFilterSelectionAction getAffiliatesDestinationFilterSelectionAction() {
        return this.affiliatesDestinationFilterSelectionAction;
    }

    /* renamed from: b, reason: from getter */
    public final AffiliatesLodgingSelectionForCollectionItemAction getAffiliatesLodgingSelectionForCollectionItemAction() {
        return this.affiliatesLodgingSelectionForCollectionItemAction;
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
        if (!(other instanceof AffiliatesTypeaheadInputFieldSelectionAction)) {
            return false;
        }
        AffiliatesTypeaheadInputFieldSelectionAction affiliatesTypeaheadInputFieldSelectionAction = (AffiliatesTypeaheadInputFieldSelectionAction) other;
        return Intrinsics.m123810e(this.__typename, affiliatesTypeaheadInputFieldSelectionAction.__typename) && Intrinsics.m123810e(this.affiliatesDestinationFilterSelectionAction, affiliatesTypeaheadInputFieldSelectionAction.affiliatesDestinationFilterSelectionAction) && Intrinsics.m123810e(this.affiliatesLodgingSelectionForCollectionItemAction, affiliatesTypeaheadInputFieldSelectionAction.affiliatesLodgingSelectionForCollectionItemAction);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        AffiliatesDestinationFilterSelectionAction affiliatesDestinationFilterSelectionAction = this.affiliatesDestinationFilterSelectionAction;
        int iHashCode2 = (iHashCode + (affiliatesDestinationFilterSelectionAction == null ? 0 : affiliatesDestinationFilterSelectionAction.hashCode())) * 31;
        AffiliatesLodgingSelectionForCollectionItemAction affiliatesLodgingSelectionForCollectionItemAction = this.affiliatesLodgingSelectionForCollectionItemAction;
        return iHashCode2 + (affiliatesLodgingSelectionForCollectionItemAction != null ? affiliatesLodgingSelectionForCollectionItemAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AffiliatesTypeaheadInputFieldSelectionAction(__typename=" + this.__typename + ", affiliatesDestinationFilterSelectionAction=" + this.affiliatesDestinationFilterSelectionAction + ", affiliatesLodgingSelectionForCollectionItemAction=" + this.affiliatesLodgingSelectionForCollectionItemAction + ")";
    }
}
