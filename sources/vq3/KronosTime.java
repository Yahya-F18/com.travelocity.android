package vq3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Clock.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lvq3/f;", "", "", "posixTimeMs", "timeSinceLastNtpSyncMs", "<init>", "(JLjava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "b", "Ljava/lang/Long;", "getTimeSinceLastNtpSyncMs", "()Ljava/lang/Long;", "kronos-java"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: vq3.f, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class KronosTime {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long posixTimeMs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Long timeSinceLastNtpSyncMs;

    public KronosTime(long j14, Long l14) {
        this.posixTimeMs = j14;
        this.timeSinceLastNtpSyncMs = l14;
    }

    /* renamed from: a, reason: from getter */
    public final long getPosixTimeMs() {
        return this.posixTimeMs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KronosTime)) {
            return false;
        }
        KronosTime kronosTime = (KronosTime) other;
        return this.posixTimeMs == kronosTime.posixTimeMs && Intrinsics.m123810e(this.timeSinceLastNtpSyncMs, kronosTime.timeSinceLastNtpSyncMs);
    }

    public int hashCode() {
        long j14 = this.posixTimeMs;
        int i14 = ((int) (j14 ^ (j14 >>> 32))) * 31;
        Long l14 = this.timeSinceLastNtpSyncMs;
        return i14 + (l14 != null ? l14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "KronosTime(posixTimeMs=" + this.posixTimeMs + ", timeSinceLastNtpSyncMs=" + this.timeSinceLastNtpSyncMs + ")";
    }
}
