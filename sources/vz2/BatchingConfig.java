package vz2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.config.C20116a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BatchingConfig.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u001a"}, m122960d2 = {"Lvz2/f;", "", "", "isEnabled", "", "intervalMillis", "", C20116a.f68533k, "<init>", "(ZJI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "J", "()J", "I", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vz2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class BatchingConfig {

    /* renamed from: d */
    public static final int f322205d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long intervalMillis;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int maxBatchSize;

    public BatchingConfig(boolean z14, long j14, int i14) {
        this.isEnabled = z14;
        this.intervalMillis = j14;
        this.maxBatchSize = i14;
    }

    /* renamed from: a, reason: from getter */
    public final long getIntervalMillis() {
        return this.intervalMillis;
    }

    /* renamed from: b, reason: from getter */
    public final int getMaxBatchSize() {
        return this.maxBatchSize;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatchingConfig)) {
            return false;
        }
        BatchingConfig batchingConfig = (BatchingConfig) other;
        return this.isEnabled == batchingConfig.isEnabled && this.intervalMillis == batchingConfig.intervalMillis && this.maxBatchSize == batchingConfig.maxBatchSize;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isEnabled) * 31) + Long.hashCode(this.intervalMillis)) * 31) + Integer.hashCode(this.maxBatchSize);
    }

    @NotNull
    public String toString() {
        return "BatchingConfig(isEnabled=" + this.isEnabled + ", intervalMillis=" + this.intervalMillis + ", maxBatchSize=" + this.maxBatchSize + ")";
    }
}
