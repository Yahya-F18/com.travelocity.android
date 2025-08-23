package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Analytics.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ly12/n;", "", "", "appendToReferrerId", "Ly12/g;", "client", "<init>", "(Ljava/lang/String;Ly12/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAppendToReferrerId", "b", "Ly12/g;", "()Ly12/g;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.n, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ExperimentalAnalytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appendToReferrerId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics client;

    public ExperimentalAnalytics(@NotNull String appendToReferrerId, @NotNull ClientSideAnalytics client) {
        Intrinsics.checkNotNullParameter(appendToReferrerId, "appendToReferrerId");
        Intrinsics.checkNotNullParameter(client, "client");
        this.appendToReferrerId = appendToReferrerId;
        this.client = client;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getClient() {
        return this.client;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentalAnalytics)) {
            return false;
        }
        ExperimentalAnalytics experimentalAnalytics = (ExperimentalAnalytics) other;
        return Intrinsics.m123810e(this.appendToReferrerId, experimentalAnalytics.appendToReferrerId) && Intrinsics.m123810e(this.client, experimentalAnalytics.client);
    }

    public int hashCode() {
        return (this.appendToReferrerId.hashCode() * 31) + this.client.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExperimentalAnalytics(appendToReferrerId=" + this.appendToReferrerId + ", client=" + this.client + ")";
    }
}
