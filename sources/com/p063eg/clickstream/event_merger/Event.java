package com.p063eg.clickstream.event_merger;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ServerClientEventMerger.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/eg/clickstream/event_merger/Event;", "", "eventName", "", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "(Ljava/lang/String;Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "getEventVersion", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class Event {

    @InterfaceC55851c(Key.EVENT_NAME)
    @NotNull
    private final String eventName;

    @InterfaceC55851c(Key.EVENT_VERSION)
    @NotNull
    private final String eventVersion;

    public Event(@NotNull String eventName, @NotNull String eventVersion) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        this.eventName = eventName;
        this.eventVersion = eventVersion;
    }

    public static /* synthetic */ Event copy$default(Event event, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = event.eventName;
        }
        if ((i14 & 2) != 0) {
            str2 = event.eventVersion;
        }
        return event.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEventVersion() {
        return this.eventVersion;
    }

    @NotNull
    public final Event copy(@NotNull String eventName, @NotNull String eventVersion) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        return new Event(eventName, eventVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event)) {
            return false;
        }
        Event event = (Event) other;
        return Intrinsics.m123810e(this.eventName, event.eventName) && Intrinsics.m123810e(this.eventVersion, event.eventVersion);
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final String getEventVersion() {
        return this.eventVersion;
    }

    public int hashCode() {
        return (this.eventName.hashCode() * 31) + this.eventVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "Event(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ")";
    }
}
