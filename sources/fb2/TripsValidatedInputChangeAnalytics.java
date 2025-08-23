package fb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.ClientSideAnalytics;

/* compiled from: TripsValidatedInputChangeAnalytics.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lfb2/c;", "Lfb2/a;", "", "egdsElementId", "Lza2/a;", "analytics", "referenceValue", "<init>", "(Ljava/lang/String;Lza2/a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lza2/a;", "()Lza2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fb2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsValidatedInputChangeAnalytics implements InterfaceC26722a {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String egdsElementId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referenceValue;

    public TripsValidatedInputChangeAnalytics(@NotNull String egdsElementId, @NotNull ClientSideAnalytics analytics, @NotNull String referenceValue) {
        Intrinsics.checkNotNullParameter(egdsElementId, "egdsElementId");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(referenceValue, "referenceValue");
        this.egdsElementId = egdsElementId;
        this.analytics = analytics;
        this.referenceValue = referenceValue;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getReferenceValue() {
        return this.referenceValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsValidatedInputChangeAnalytics)) {
            return false;
        }
        TripsValidatedInputChangeAnalytics tripsValidatedInputChangeAnalytics = (TripsValidatedInputChangeAnalytics) other;
        return Intrinsics.m123810e(this.egdsElementId, tripsValidatedInputChangeAnalytics.egdsElementId) && Intrinsics.m123810e(this.analytics, tripsValidatedInputChangeAnalytics.analytics) && Intrinsics.m123810e(this.referenceValue, tripsValidatedInputChangeAnalytics.referenceValue);
    }

    public int hashCode() {
        return (((this.egdsElementId.hashCode() * 31) + this.analytics.hashCode()) * 31) + this.referenceValue.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsValidatedInputChangeAnalytics(egdsElementId=" + this.egdsElementId + ", analytics=" + this.analytics + ", referenceValue=" + this.referenceValue + ")";
    }
}
