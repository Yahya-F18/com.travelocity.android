package wf0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.salesforce.marketingcloud.config.C20116a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilePersistenceConfig.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u0000 \"2\u00020\u0001:\u0001\rBM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJV\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b \u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b!\u0010\u001aR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006#"}, m122960d2 = {"Lwf0/e;", "", "", "recentDelayMs", C20116a.f68533k, "maxItemSize", "", "maxItemsPerBatch", "oldFileThreshold", "maxDiskSpace", "cleanupFrequencyThreshold", "<init>", "(JJJIJJJ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJJIJJJ)Lwf0/e;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "i", "()J", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "I", "g", "e", "h", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: wf0.e, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FilePersistenceConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long recentDelayMs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long maxBatchSize;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long maxItemSize;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int maxItemsPerBatch;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long oldFileThreshold;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final long maxDiskSpace;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final long cleanupFrequencyThreshold;

    public FilePersistenceConfig() {
        this(0L, 0L, 0L, 0, 0L, 0L, 0L, 127, null);
    }

    @NotNull
    /* renamed from: a */
    public final FilePersistenceConfig m250214a(long recentDelayMs, long maxBatchSize, long maxItemSize, int maxItemsPerBatch, long oldFileThreshold, long maxDiskSpace, long cleanupFrequencyThreshold) {
        return new FilePersistenceConfig(recentDelayMs, maxBatchSize, maxItemSize, maxItemsPerBatch, oldFileThreshold, maxDiskSpace, cleanupFrequencyThreshold);
    }

    /* renamed from: c, reason: from getter */
    public final long getCleanupFrequencyThreshold() {
        return this.cleanupFrequencyThreshold;
    }

    /* renamed from: d, reason: from getter */
    public final long getMaxBatchSize() {
        return this.maxBatchSize;
    }

    /* renamed from: e, reason: from getter */
    public final long getMaxDiskSpace() {
        return this.maxDiskSpace;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilePersistenceConfig)) {
            return false;
        }
        FilePersistenceConfig filePersistenceConfig = (FilePersistenceConfig) other;
        return this.recentDelayMs == filePersistenceConfig.recentDelayMs && this.maxBatchSize == filePersistenceConfig.maxBatchSize && this.maxItemSize == filePersistenceConfig.maxItemSize && this.maxItemsPerBatch == filePersistenceConfig.maxItemsPerBatch && this.oldFileThreshold == filePersistenceConfig.oldFileThreshold && this.maxDiskSpace == filePersistenceConfig.maxDiskSpace && this.cleanupFrequencyThreshold == filePersistenceConfig.cleanupFrequencyThreshold;
    }

    /* renamed from: f, reason: from getter */
    public final long getMaxItemSize() {
        return this.maxItemSize;
    }

    /* renamed from: g, reason: from getter */
    public final int getMaxItemsPerBatch() {
        return this.maxItemsPerBatch;
    }

    /* renamed from: h, reason: from getter */
    public final long getOldFileThreshold() {
        return this.oldFileThreshold;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.recentDelayMs) * 31) + Long.hashCode(this.maxBatchSize)) * 31) + Long.hashCode(this.maxItemSize)) * 31) + Integer.hashCode(this.maxItemsPerBatch)) * 31) + Long.hashCode(this.oldFileThreshold)) * 31) + Long.hashCode(this.maxDiskSpace)) * 31) + Long.hashCode(this.cleanupFrequencyThreshold);
    }

    /* renamed from: i, reason: from getter */
    public final long getRecentDelayMs() {
        return this.recentDelayMs;
    }

    @NotNull
    public String toString() {
        return "FilePersistenceConfig(recentDelayMs=" + this.recentDelayMs + ", maxBatchSize=" + this.maxBatchSize + ", maxItemSize=" + this.maxItemSize + ", maxItemsPerBatch=" + this.maxItemsPerBatch + ", oldFileThreshold=" + this.oldFileThreshold + ", maxDiskSpace=" + this.maxDiskSpace + ", cleanupFrequencyThreshold=" + this.cleanupFrequencyThreshold + ")";
    }

    public FilePersistenceConfig(long j14, long j15, long j16, int i14, long j17, long j18, long j19) {
        this.recentDelayMs = j14;
        this.maxBatchSize = j15;
        this.maxItemSize = j16;
        this.maxItemsPerBatch = i14;
        this.oldFileThreshold = j17;
        this.maxDiskSpace = j18;
        this.cleanupFrequencyThreshold = j19;
    }

    public /* synthetic */ FilePersistenceConfig(long j14, long j15, long j16, int i14, long j17, long j18, long j19, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 5000L : j14, (i15 & 2) != 0 ? 4194304L : j15, (i15 & 4) != 0 ? 524288L : j16, (i15 & 8) != 0 ? TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY : i14, (i15 & 16) != 0 ? 64800000L : j17, (i15 & 32) != 0 ? 536870912L : j18, (i15 & 64) != 0 ? 5000L : j19);
    }
}
