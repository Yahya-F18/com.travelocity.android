package vb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPriceAlertsState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lvb2/a;", "", "Lke/n;", "impression", "<init>", "(Lke/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/n;", "()Lke/n;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vb2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AlertMessageAnalytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionEventAnalytics impression;

    public AlertMessageAnalytics(ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
        this.impression = clientSideImpressionEventAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideImpressionEventAnalytics getImpression() {
        return this.impression;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AlertMessageAnalytics) && Intrinsics.m123810e(this.impression, ((AlertMessageAnalytics) other).impression);
    }

    public int hashCode() {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = this.impression;
        if (clientSideImpressionEventAnalytics == null) {
            return 0;
        }
        return clientSideImpressionEventAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "AlertMessageAnalytics(impression=" + this.impression + ")";
    }
}
