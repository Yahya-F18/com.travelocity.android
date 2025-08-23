package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImpressionTrackerConfig.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ly12/d0;", "", "Ly12/g;", "impressionAnalytics", "", "trackOnce", "<init>", "(Ly12/g;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly12/g;", "()Ly12/g;", "b", "Z", "()Z", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.d0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ImpressionTrackerConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics impressionAnalytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean trackOnce;

    public ImpressionTrackerConfig(ClientSideAnalytics clientSideAnalytics, boolean z14) {
        this.impressionAnalytics = clientSideAnalytics;
        this.trackOnce = z14;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getTrackOnce() {
        return this.trackOnce;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImpressionTrackerConfig)) {
            return false;
        }
        ImpressionTrackerConfig impressionTrackerConfig = (ImpressionTrackerConfig) other;
        return Intrinsics.m123810e(this.impressionAnalytics, impressionTrackerConfig.impressionAnalytics) && this.trackOnce == impressionTrackerConfig.trackOnce;
    }

    public int hashCode() {
        ClientSideAnalytics clientSideAnalytics = this.impressionAnalytics;
        return ((clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode()) * 31) + Boolean.hashCode(this.trackOnce);
    }

    @NotNull
    public String toString() {
        return "ImpressionTrackerConfig(impressionAnalytics=" + this.impressionAnalytics + ", trackOnce=" + this.trackOnce + ")";
    }
}
