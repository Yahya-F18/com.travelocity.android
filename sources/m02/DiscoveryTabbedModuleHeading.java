package m02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import jo.DiscoveryHeading;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p189du.CollectionResultSummary;

/* compiled from: DiscoveryTabbedModule.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lm02/d2;", "", "Ljo/a5;", "discoveryHeading", "Ldu/i0;", OTUXParamsKeys.OT_UX_SUMMARY, "<init>", "(Ljo/a5;Ldu/i0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljo/a5;", "()Ljo/a5;", "b", "Ldu/i0;", "()Ldu/i0;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m02.d2, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DiscoveryTabbedModuleHeading {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final DiscoveryHeading discoveryHeading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final CollectionResultSummary summary;

    public DiscoveryTabbedModuleHeading(DiscoveryHeading discoveryHeading, CollectionResultSummary collectionResultSummary) {
        this.discoveryHeading = discoveryHeading;
        this.summary = collectionResultSummary;
    }

    /* renamed from: a, reason: from getter */
    public final DiscoveryHeading getDiscoveryHeading() {
        return this.discoveryHeading;
    }

    /* renamed from: b, reason: from getter */
    public final CollectionResultSummary getSummary() {
        return this.summary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryTabbedModuleHeading)) {
            return false;
        }
        DiscoveryTabbedModuleHeading discoveryTabbedModuleHeading = (DiscoveryTabbedModuleHeading) other;
        return Intrinsics.m123810e(this.discoveryHeading, discoveryTabbedModuleHeading.discoveryHeading) && Intrinsics.m123810e(this.summary, discoveryTabbedModuleHeading.summary);
    }

    public int hashCode() {
        DiscoveryHeading discoveryHeading = this.discoveryHeading;
        int iHashCode = (discoveryHeading == null ? 0 : discoveryHeading.hashCode()) * 31;
        CollectionResultSummary collectionResultSummary = this.summary;
        return iHashCode + (collectionResultSummary != null ? collectionResultSummary.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DiscoveryTabbedModuleHeading(discoveryHeading=" + this.discoveryHeading + ", summary=" + this.summary + ")";
    }
}
