package com.p063eg.clickstream;

import com.p063eg.clickstream.api.EventPayload;
import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.api.Trackable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DelegatedTrackableFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/DelegatedTrackable;", "T", "Lcom/eg/clickstream/api/EventPayload;", "Lcom/eg/clickstream/api/Trackable;", "trackableEvent", "publisher", "Lcom/eg/clickstream/api/EventPublisher;", "(Lcom/eg/clickstream/api/EventPayload;Lcom/eg/clickstream/api/EventPublisher;)V", "Lcom/eg/clickstream/api/EventPayload;", "track", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class DelegatedTrackable<T extends EventPayload> implements Trackable {

    @NotNull
    private final EventPublisher publisher;

    @NotNull
    private final T trackableEvent;

    public DelegatedTrackable(@NotNull T trackableEvent, @NotNull EventPublisher publisher) {
        Intrinsics.checkNotNullParameter(trackableEvent, "trackableEvent");
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        this.trackableEvent = trackableEvent;
        this.publisher = publisher;
    }

    @Override // com.p063eg.clickstream.api.Trackable
    public void track() {
        this.publisher.publish(this.trackableEvent);
    }
}
