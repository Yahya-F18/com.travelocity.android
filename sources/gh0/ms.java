package gh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlowFrameRecord.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0080\b\u0018\u0000 \u00152\u00020\u0001:\u0001\rJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0014\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\r\u0010\u0010\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Lgh0/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "b", "()J", "startTimestampNs", "setDurationNs", "(J)V", "durationNs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: gh0.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ms {

    /* renamed from: a, reason: from kotlin metadata */
    public final long startTimestampNs;

    /* renamed from: b, reason: from kotlin metadata */
    public long durationNs;

    /* renamed from: a, reason: from getter */
    public final long getDurationNs() {
        return this.durationNs;
    }

    /* renamed from: b, reason: from getter */
    public final long getStartTimestampNs() {
        return this.startTimestampNs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ms)) {
            return false;
        }
        ms msVar = (ms) other;
        return this.startTimestampNs == msVar.startTimestampNs && this.durationNs == msVar.durationNs;
    }

    public int hashCode() {
        return (Long.hashCode(this.startTimestampNs) * 31) + Long.hashCode(this.durationNs);
    }

    @NotNull
    public String toString() {
        return (this.durationNs / 1000000.0d) + "ms";
    }
}
