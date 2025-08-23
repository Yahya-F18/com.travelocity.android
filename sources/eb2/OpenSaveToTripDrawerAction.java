package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.ClientSideAnalytics;

/* compiled from: OpenSaveToTripDrawerAction.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Leb2/i;", "Leb2/p;", "Lza2/a;", "analytics", "Leb2/l0;", "data", "<init>", "(Lza2/a;Leb2/l0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "d", "Leb2/l0;", "()Leb2/l0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class OpenSaveToTripDrawerAction extends AbstractC24458p {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics analytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsPlan data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenSaveToTripDrawerAction(@NotNull ClientSideAnalytics analytics, @NotNull TripsPlan data) {
        super(analytics, null, 2, null);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(data, "data");
        this.analytics = analytics;
        this.data = data;
    }

    @Override // eb2.AbstractC24458p
    @NotNull
    /* renamed from: b, reason: from getter */
    public ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TripsPlan getData() {
        return this.data;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenSaveToTripDrawerAction)) {
            return false;
        }
        OpenSaveToTripDrawerAction openSaveToTripDrawerAction = (OpenSaveToTripDrawerAction) other;
        return Intrinsics.m123810e(this.analytics, openSaveToTripDrawerAction.analytics) && Intrinsics.m123810e(this.data, openSaveToTripDrawerAction.data);
    }

    public int hashCode() {
        return (this.analytics.hashCode() * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "OpenSaveToTripDrawerAction(analytics=" + this.analytics + ", data=" + this.data + ")";
    }
}
