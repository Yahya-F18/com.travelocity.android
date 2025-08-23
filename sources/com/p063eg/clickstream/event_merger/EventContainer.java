package com.p063eg.clickstream.event_merger;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ServerClientEventMerger.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m122960d2 = {"Lcom/eg/clickstream/event_merger/EventContainer;", "", "event", "Lcom/eg/clickstream/event_merger/Event;", "(Lcom/eg/clickstream/event_merger/Event;)V", "getEvent", "()Lcom/eg/clickstream/event_merger/Event;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class EventContainer {

    @NotNull
    private final Event event;

    public EventContainer(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
    }

    public static /* synthetic */ EventContainer copy$default(EventContainer eventContainer, Event event, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            event = eventContainer.event;
        }
        return eventContainer.copy(event);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    public final EventContainer copy(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return new EventContainer(event);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EventContainer) && Intrinsics.m123810e(this.event, ((EventContainer) other).event);
    }

    @NotNull
    public final Event getEvent() {
        return this.event;
    }

    public int hashCode() {
        return this.event.hashCode();
    }

    @NotNull
    public String toString() {
        return "EventContainer(event=" + this.event + ")";
    }
}
