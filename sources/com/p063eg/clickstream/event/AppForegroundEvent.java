package com.p063eg.clickstream.event;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.p063eg.clickstream.ClickstreamDelegatedTrackableFactory;
import com.p063eg.clickstream.ClickstreamPayloadFactory;
import com.p063eg.clickstream.ClickstreamTrackable;
import com.p063eg.clickstream.api.ClickstreamEvent;
import com.p063eg.clickstream.api.Event;
import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.api.Trackable;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.clickstream.time.DateTimeSource;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppForegroundEvent.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\t\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/event/AppForegroundEvent;", "Lcom/eg/clickstream/ClickstreamTrackable;", "context", "Lcom/eg/clickstream/event/AppForegroundEvent$Context;", "(Lcom/eg/clickstream/event/AppForegroundEvent$Context;)V", "event", "Lcom/eg/clickstream/api/Event;", "getEvent", "()Lcom/eg/clickstream/api/Event;", "Builder", "Context", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class AppForegroundEvent extends ClickstreamTrackable {

    @NotNull
    private final Event event;

    /* compiled from: AppForegroundEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/eg/clickstream/event/AppForegroundEvent$Builder;", "", "eventPublisher", "Lcom/eg/clickstream/api/EventPublisher;", "clickstreamPayloadFactory", "Lcom/eg/clickstream/ClickstreamPayloadFactory;", "dateTimeSource", "Lcom/eg/clickstream/time/DateTimeSource;", "(Lcom/eg/clickstream/api/EventPublisher;Lcom/eg/clickstream/ClickstreamPayloadFactory;Lcom/eg/clickstream/time/DateTimeSource;)V", "decorator", "Lcom/eg/clickstream/ClickstreamDelegatedTrackableFactory;", "page_name", "", "build", "Lcom/eg/clickstream/api/Trackable;", "track", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private final ClickstreamDelegatedTrackableFactory decorator;
        private String page_name;

        public Builder(@NotNull EventPublisher eventPublisher, @NotNull ClickstreamPayloadFactory clickstreamPayloadFactory, @NotNull DateTimeSource dateTimeSource) {
            Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
            Intrinsics.checkNotNullParameter(clickstreamPayloadFactory, "clickstreamPayloadFactory");
            Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
            this.decorator = new ClickstreamDelegatedTrackableFactory(eventPublisher, clickstreamPayloadFactory, dateTimeSource);
        }

        @NotNull
        public final Trackable build() {
            Context context = new Context(null, null, null, null, 15, null);
            ClickstreamDelegatedTrackableFactory clickstreamDelegatedTrackableFactory = this.decorator;
            String str = this.page_name;
            if (str == null) {
                Intrinsics.m123828w("page_name");
                str = null;
            }
            return clickstreamDelegatedTrackableFactory.newInstance(context, str);
        }

        @NotNull
        public final Builder page_name(@NotNull String page_name) {
            Intrinsics.checkNotNullParameter(page_name, "page_name");
            this.page_name = page_name;
            return this;
        }

        public final void track() {
            build().track();
        }
    }

    /* compiled from: AppForegroundEvent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, m122960d2 = {"Lcom/eg/clickstream/event/AppForegroundEvent$Context;", "Lcom/eg/clickstream/api/ClickstreamEvent;", "event_category", "", Key.EVENT_NAME, GoogleEngageTelemetry.EVENT_TYPE, Key.EVENT_VERSION, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEvent_category", "()Ljava/lang/String;", "getEvent_name", "getEvent_type", "getEvent_version", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final /* data */ class Context implements ClickstreamEvent {

        @NotNull
        private final String event_category;

        @NotNull
        private final String event_name;

        @NotNull
        private final String event_type;

        @NotNull
        private final String event_version;

        public Context() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ Context copy$default(Context context, String str, String str2, String str3, String str4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = context.event_category;
            }
            if ((i14 & 2) != 0) {
                str2 = context.event_name;
            }
            if ((i14 & 4) != 0) {
                str3 = context.event_type;
            }
            if ((i14 & 8) != 0) {
                str4 = context.event_version;
            }
            return context.copy(str, str2, str3, str4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getEvent_category() {
            return this.event_category;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getEvent_name() {
            return this.event_name;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getEvent_type() {
            return this.event_type;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getEvent_version() {
            return this.event_version;
        }

        @NotNull
        public final Context copy(@NotNull String event_category, @NotNull String event_name, @NotNull String event_type, @NotNull String event_version) {
            Intrinsics.checkNotNullParameter(event_category, "event_category");
            Intrinsics.checkNotNullParameter(event_name, "event_name");
            Intrinsics.checkNotNullParameter(event_type, "event_type");
            Intrinsics.checkNotNullParameter(event_version, "event_version");
            return new Context(event_category, event_name, event_type, event_version);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Context)) {
                return false;
            }
            Context context = (Context) other;
            return Intrinsics.m123810e(this.event_category, context.event_category) && Intrinsics.m123810e(this.event_name, context.event_name) && Intrinsics.m123810e(this.event_type, context.event_type) && Intrinsics.m123810e(this.event_version, context.event_version);
        }

        @Override // com.p063eg.clickstream.api.ClickstreamEvent
        @NotNull
        public String getEvent_category() {
            return this.event_category;
        }

        @Override // com.p063eg.clickstream.api.ClickstreamEvent
        @NotNull
        public String getEvent_name() {
            return this.event_name;
        }

        @Override // com.p063eg.clickstream.api.Event
        @NotNull
        public String getEvent_type() {
            return this.event_type;
        }

        @Override // com.p063eg.clickstream.api.ClickstreamEvent
        @NotNull
        public String getEvent_version() {
            return this.event_version;
        }

        public int hashCode() {
            return (((((this.event_category.hashCode() * 31) + this.event_name.hashCode()) * 31) + this.event_type.hashCode()) * 31) + this.event_version.hashCode();
        }

        @NotNull
        public String toString() {
            return "Context(event_category=" + this.event_category + ", event_name=" + this.event_name + ", event_type=" + this.event_type + ", event_version=" + this.event_version + ")";
        }

        public Context(@NotNull String event_category, @NotNull String event_name, @NotNull String event_type, @NotNull String event_version) {
            Intrinsics.checkNotNullParameter(event_category, "event_category");
            Intrinsics.checkNotNullParameter(event_name, "event_name");
            Intrinsics.checkNotNullParameter(event_type, "event_type");
            Intrinsics.checkNotNullParameter(event_version, "event_version");
            this.event_category = event_category;
            this.event_name = event_name;
            this.event_type = event_type;
            this.event_version = event_version;
        }

        public /* synthetic */ Context(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? "Global" : str, (i14 & 2) != 0 ? "native_app.foreground" : str2, (i14 & 4) != 0 ? "Interaction" : str3, (i14 & 8) != 0 ? "1.0.0" : str4);
        }
    }

    private AppForegroundEvent(Context context) {
        this.event = context;
    }

    @Override // com.p063eg.clickstream.api.EventPayload
    @NotNull
    public Event getEvent() {
        return this.event;
    }
}
