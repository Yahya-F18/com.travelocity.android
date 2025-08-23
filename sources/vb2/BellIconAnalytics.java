package vb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPriceAlertsState.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lvb2/b;", "", "Lke/n;", "impression", "Lke/l;", "interaction", "<init>", "(Lke/n;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/n;", "()Lke/n;", "b", "Lke/l;", "()Lke/l;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vb2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class BellIconAnalytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionEventAnalytics impression;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics interaction;

    public BellIconAnalytics(ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, ClientSideAnalytics clientSideAnalytics) {
        this.impression = clientSideImpressionEventAnalytics;
        this.interaction = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideImpressionEventAnalytics getImpression() {
        return this.impression;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getInteraction() {
        return this.interaction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BellIconAnalytics)) {
            return false;
        }
        BellIconAnalytics bellIconAnalytics = (BellIconAnalytics) other;
        return Intrinsics.m123810e(this.impression, bellIconAnalytics.impression) && Intrinsics.m123810e(this.interaction, bellIconAnalytics.interaction);
    }

    public int hashCode() {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = this.impression;
        int iHashCode = (clientSideImpressionEventAnalytics == null ? 0 : clientSideImpressionEventAnalytics.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.interaction;
        return iHashCode + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BellIconAnalytics(impression=" + this.impression + ", interaction=" + this.interaction + ")";
    }
}
