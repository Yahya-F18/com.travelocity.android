package com.expedia.bookings.cache;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;

/* compiled from: RateLimiter.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\bH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/cache/RateLimiter;", "T", "", "shouldFetch", "", Element.JSON_PROPERTY_KEY, "(Ljava/lang/Object;)Z", "reset", "", "(Ljava/lang/Object;)V", "resetAll", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface RateLimiter<T> {
    void reset(T key);

    void resetAll();

    boolean shouldFetch(T key);
}
