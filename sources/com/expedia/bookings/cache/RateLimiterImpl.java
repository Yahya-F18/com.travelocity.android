package com.expedia.bookings.cache;

import androidx.collection.C1737a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RateLimiter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/cache/RateLimiterImpl;", "T", "Lcom/expedia/bookings/cache/RateLimiter;", "", "timeout", "<init>", "(J)V", Element.JSON_PROPERTY_KEY, "", "shouldFetch", "(Ljava/lang/Object;)Z", "", "reset", "(Ljava/lang/Object;)V", "resetAll", "()V", "J", "getTimeout", "()J", "Landroidx/collection/a;", "timestamps", "Landroidx/collection/a;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class RateLimiterImpl<T> implements RateLimiter<T> {
    private final long timeout;

    @NotNull
    private final C1737a<T, Long> timestamps = new C1737a<>();

    public RateLimiterImpl(long j14) {
        this.timeout = j14;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    @Override // com.expedia.bookings.cache.RateLimiter
    public synchronized void reset(T key) {
        this.timestamps.remove(key);
    }

    @Override // com.expedia.bookings.cache.RateLimiter
    public synchronized void resetAll() {
        this.timestamps.clear();
    }

    @Override // com.expedia.bookings.cache.RateLimiter
    public synchronized boolean shouldFetch(T key) {
        Long l14 = this.timestamps.get(key);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (l14 != null && jCurrentTimeMillis - l14.longValue() <= this.timeout) {
            return false;
        }
        this.timestamps.put(key, Long.valueOf(jCurrentTimeMillis));
        return true;
    }
}
