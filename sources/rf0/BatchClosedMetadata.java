package rf0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BatchClosedMetadata.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0019"}, m122960d2 = {"Lrf0/a;", "", "", "lastTimeWasUsedInMs", "", "forcedNew", "eventsCount", "<init>", "(JZJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "b", "Z", "()Z", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: rf0.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BatchClosedMetadata {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long lastTimeWasUsedInMs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean forcedNew;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long eventsCount;

    public BatchClosedMetadata(long j14, boolean z14, long j15) {
        this.lastTimeWasUsedInMs = j14;
        this.forcedNew = z14;
        this.eventsCount = j15;
    }

    /* renamed from: a, reason: from getter */
    public final long getEventsCount() {
        return this.eventsCount;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getForcedNew() {
        return this.forcedNew;
    }

    /* renamed from: c, reason: from getter */
    public final long getLastTimeWasUsedInMs() {
        return this.lastTimeWasUsedInMs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatchClosedMetadata)) {
            return false;
        }
        BatchClosedMetadata batchClosedMetadata = (BatchClosedMetadata) other;
        return this.lastTimeWasUsedInMs == batchClosedMetadata.lastTimeWasUsedInMs && this.forcedNew == batchClosedMetadata.forcedNew && this.eventsCount == batchClosedMetadata.eventsCount;
    }

    public int hashCode() {
        return (((Long.hashCode(this.lastTimeWasUsedInMs) * 31) + Boolean.hashCode(this.forcedNew)) * 31) + Long.hashCode(this.eventsCount);
    }

    @NotNull
    public String toString() {
        return "BatchClosedMetadata(lastTimeWasUsedInMs=" + this.lastTimeWasUsedInMs + ", forcedNew=" + this.forcedNew + ", eventsCount=" + this.eventsCount + ")";
    }
}
