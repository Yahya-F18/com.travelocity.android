package af2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Laf2/d;", "", "Laf2/c;", "closeAnalytics", "Laf2/e;", "egdsDialogToolbar", "Laf2/x;", "moreDetailsTrigger", "<init>", "(Laf2/c;Laf2/e;Laf2/x;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Laf2/c;", "()Laf2/c;", "b", "Laf2/e;", "()Laf2/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Laf2/x;", "()Laf2/x;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DetailsDialogAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics closeAnalytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EGDSDialogToolbar egdsDialogToolbar;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final MoreDetailsTrigger moreDetailsTrigger;

    public DetailsDialogAction(ClientSideAnalytics clientSideAnalytics, EGDSDialogToolbar eGDSDialogToolbar, MoreDetailsTrigger moreDetailsTrigger) {
        this.closeAnalytics = clientSideAnalytics;
        this.egdsDialogToolbar = eGDSDialogToolbar;
        this.moreDetailsTrigger = moreDetailsTrigger;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final EGDSDialogToolbar getEgdsDialogToolbar() {
        return this.egdsDialogToolbar;
    }

    /* renamed from: c, reason: from getter */
    public final MoreDetailsTrigger getMoreDetailsTrigger() {
        return this.moreDetailsTrigger;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailsDialogAction)) {
            return false;
        }
        DetailsDialogAction detailsDialogAction = (DetailsDialogAction) other;
        return Intrinsics.m123810e(this.closeAnalytics, detailsDialogAction.closeAnalytics) && Intrinsics.m123810e(this.egdsDialogToolbar, detailsDialogAction.egdsDialogToolbar) && Intrinsics.m123810e(this.moreDetailsTrigger, detailsDialogAction.moreDetailsTrigger);
    }

    public int hashCode() {
        ClientSideAnalytics clientSideAnalytics = this.closeAnalytics;
        int iHashCode = (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode()) * 31;
        EGDSDialogToolbar eGDSDialogToolbar = this.egdsDialogToolbar;
        int iHashCode2 = (iHashCode + (eGDSDialogToolbar == null ? 0 : eGDSDialogToolbar.hashCode())) * 31;
        MoreDetailsTrigger moreDetailsTrigger = this.moreDetailsTrigger;
        return iHashCode2 + (moreDetailsTrigger != null ? moreDetailsTrigger.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DetailsDialogAction(closeAnalytics=" + this.closeAnalytics + ", egdsDialogToolbar=" + this.egdsDialogToolbar + ", moreDetailsTrigger=" + this.moreDetailsTrigger + ")";
    }
}
