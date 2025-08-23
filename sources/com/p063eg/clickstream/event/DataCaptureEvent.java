package com.p063eg.clickstream.event;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.p063eg.clickstream.BaseDelegatedTrackableFactory;
import com.p063eg.clickstream.ClickstreamTrackable;
import com.p063eg.clickstream.api.Event;
import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.api.Trackable;
import com.p063eg.clickstream.time.DateTimeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataCaptureEvent.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\t\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/event/DataCaptureEvent;", "Lcom/eg/clickstream/ClickstreamTrackable;", "context", "Lcom/eg/clickstream/event/DataCaptureEvent$Context;", "(Lcom/eg/clickstream/event/DataCaptureEvent$Context;)V", "event", "Lcom/eg/clickstream/api/Event;", "getEvent", "()Lcom/eg/clickstream/api/Event;", "Builder", "Context", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class DataCaptureEvent extends ClickstreamTrackable {

    @NotNull
    private final Event event;

    /* compiled from: DataCaptureEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/eg/clickstream/event/DataCaptureEvent$Builder;", "", "eventPublisher", "Lcom/eg/clickstream/api/EventPublisher;", "dateTimeSource", "Lcom/eg/clickstream/time/DateTimeSource;", "(Lcom/eg/clickstream/api/EventPublisher;Lcom/eg/clickstream/time/DateTimeSource;)V", "decorator", "Lcom/eg/clickstream/BaseDelegatedTrackableFactory;", "event", "Lcom/eg/clickstream/api/Event;", "pageName", "", "build", "Lcom/eg/clickstream/api/Trackable;", "track", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private final BaseDelegatedTrackableFactory decorator;
        private Event event;

        @NotNull
        private String pageName;

        public Builder(@NotNull EventPublisher eventPublisher, @NotNull DateTimeSource dateTimeSource) {
            Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
            Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
            this.decorator = new BaseDelegatedTrackableFactory(eventPublisher, dateTimeSource);
            this.pageName = "Test Exposure";
        }

        @NotNull
        public final Trackable build() {
            Event event = this.event;
            if (event == null) {
                Intrinsics.m123828w("event");
                event = null;
            }
            return this.decorator.newInstanceEmptyContext(new Context(event).getEvent(), this.pageName);
        }

        @NotNull
        public final Builder event(@NotNull Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
            return this;
        }

        @NotNull
        public final Builder pageName(@NotNull String pageName) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            this.pageName = pageName;
            return this;
        }

        public final void track() {
            build().track();
        }
    }

    /* compiled from: DataCaptureEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, m122960d2 = {"Lcom/eg/clickstream/event/DataCaptureEvent$Context;", "Lcom/eg/clickstream/api/Event;", "event", "(Lcom/eg/clickstream/api/Event;)V", "getEvent", "()Lcom/eg/clickstream/api/Event;", GoogleEngageTelemetry.EVENT_TYPE, "", "getEvent_type", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final /* data */ class Context implements Event {

        @NotNull
        private final Event event;

        public Context(@NotNull Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
        }

        public static /* synthetic */ Context copy$default(Context context, Event event, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                event = context.event;
            }
            return context.copy(event);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Event getEvent() {
            return this.event;
        }

        @NotNull
        public final Context copy(@NotNull Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return new Context(event);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Context) && Intrinsics.m123810e(this.event, ((Context) other).event);
        }

        @NotNull
        public final Event getEvent() {
            return this.event;
        }

        @Override // com.p063eg.clickstream.api.Event
        @NotNull
        public String getEvent_type() {
            return this.event.getEvent_type();
        }

        public int hashCode() {
            return this.event.hashCode();
        }

        @NotNull
        public String toString() {
            return "Context(event=" + this.event + ")";
        }
    }

    private DataCaptureEvent(Context context) {
        this.event = context;
    }

    @Override // com.p063eg.clickstream.api.EventPayload
    @NotNull
    public Event getEvent() {
        return this.event;
    }
}
