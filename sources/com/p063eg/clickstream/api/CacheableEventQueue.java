package com.p063eg.clickstream.api;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheableEventQueue.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/clickstream/api/CacheableEventQueue;", "", "dequeueEvent", "Lcom/eg/clickstream/api/EventPayload;", "enqueueEvent", "", "event", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public interface CacheableEventQueue {
    @NotNull
    EventPayload dequeueEvent();

    void enqueueEvent(@NotNull EventPayload event);
}
