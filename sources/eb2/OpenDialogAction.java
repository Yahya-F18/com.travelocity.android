package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.ClientSideAnalytics;

/* compiled from: OpenDialogAction.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Leb2/g;", "Leb2/p;", "Lza2/a;", "analytics", "Leb2/k0;", "modalDialog", "<init>", "(Lza2/a;Leb2/k0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "d", "Leb2/k0;", "getModalDialog", "()Leb2/k0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class OpenDialogAction extends AbstractC24458p {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics analytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TripsModalDialogVM modalDialog;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenDialogAction(@NotNull ClientSideAnalytics analytics, TripsModalDialogVM tripsModalDialogVM) {
        super(analytics, null, 2, null);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.analytics = analytics;
        this.modalDialog = tripsModalDialogVM;
    }

    @Override // eb2.AbstractC24458p
    @NotNull
    /* renamed from: b, reason: from getter */
    public ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenDialogAction)) {
            return false;
        }
        OpenDialogAction openDialogAction = (OpenDialogAction) other;
        return Intrinsics.m123810e(this.analytics, openDialogAction.analytics) && Intrinsics.m123810e(this.modalDialog, openDialogAction.modalDialog);
    }

    public int hashCode() {
        int iHashCode = this.analytics.hashCode() * 31;
        TripsModalDialogVM tripsModalDialogVM = this.modalDialog;
        return iHashCode + (tripsModalDialogVM == null ? 0 : tripsModalDialogVM.hashCode());
    }

    @NotNull
    public String toString() {
        return "OpenDialogAction(analytics=" + this.analytics + ", modalDialog=" + this.modalDialog + ")";
    }
}
