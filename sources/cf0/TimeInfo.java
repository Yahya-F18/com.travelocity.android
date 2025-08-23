package cf0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TimeInfo.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u001a"}, m122960d2 = {"Lcf0/f;", "", "", "deviceTimeNs", "serverTimeNs", "serverTimeOffsetNs", "serverTimeOffsetMs", "<init>", "(JJJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "b", "getServerTimeNs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: cf0.f, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TimeInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long deviceTimeNs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long serverTimeNs;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long serverTimeOffsetNs;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long serverTimeOffsetMs;

    public TimeInfo(long j14, long j15, long j16, long j17) {
        this.deviceTimeNs = j14;
        this.serverTimeNs = j15;
        this.serverTimeOffsetNs = j16;
        this.serverTimeOffsetMs = j17;
    }

    /* renamed from: a, reason: from getter */
    public final long getDeviceTimeNs() {
        return this.deviceTimeNs;
    }

    /* renamed from: b, reason: from getter */
    public final long getServerTimeOffsetMs() {
        return this.serverTimeOffsetMs;
    }

    /* renamed from: c, reason: from getter */
    public final long getServerTimeOffsetNs() {
        return this.serverTimeOffsetNs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeInfo)) {
            return false;
        }
        TimeInfo timeInfo = (TimeInfo) other;
        return this.deviceTimeNs == timeInfo.deviceTimeNs && this.serverTimeNs == timeInfo.serverTimeNs && this.serverTimeOffsetNs == timeInfo.serverTimeOffsetNs && this.serverTimeOffsetMs == timeInfo.serverTimeOffsetMs;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.deviceTimeNs) * 31) + Long.hashCode(this.serverTimeNs)) * 31) + Long.hashCode(this.serverTimeOffsetNs)) * 31) + Long.hashCode(this.serverTimeOffsetMs);
    }

    @NotNull
    public String toString() {
        return "TimeInfo(deviceTimeNs=" + this.deviceTimeNs + ", serverTimeNs=" + this.serverTimeNs + ", serverTimeOffsetNs=" + this.serverTimeOffsetNs + ", serverTimeOffsetMs=" + this.serverTimeOffsetMs + ")";
    }
}
