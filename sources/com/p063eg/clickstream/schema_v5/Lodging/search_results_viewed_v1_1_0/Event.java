package com.p063eg.clickstream.schema_v5.Lodging.search_results_viewed_v1_1_0;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Event.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000b\"\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\u000e¨\u0006!"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/Lodging/search_results_viewed_v1_1_0/Event;", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "eventCategory", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "actionLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEventType", "()Ljava/lang/String;", "getEventCategory", "setEventCategory", "(Ljava/lang/String;)V", "getEventName", "getEventVersion", "getActionLocation", "setActionLocation", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class Event {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("action_location")
    private String actionLocation;

    @InterfaceC55851c("event_category")
    private String eventCategory;

    @InterfaceC55851c(Key.EVENT_NAME)
    @NotNull
    private final String eventName;

    @InterfaceC55851c(GoogleEngageTelemetry.EVENT_TYPE)
    @NotNull
    private final String eventType;

    @InterfaceC55851c(Key.EVENT_VERSION)
    @NotNull
    private final String eventVersion;

    /* compiled from: Event.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/Lodging/search_results_viewed_v1_1_0/Event$Builder;", "", "<init>", "()V", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "eventCategory", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "actionLocation", "build", "Lcom/eg/clickstream/schema_v5/Lodging/search_results_viewed_v1_1_0/Event;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        private String actionLocation;
        private String eventCategory;

        @NotNull
        private String eventType = "Page View";

        @NotNull
        private String eventName = "search_results.viewed";

        @NotNull
        private String eventVersion = "1.1.0";

        @NotNull
        public final Builder actionLocation(String actionLocation) {
            this.actionLocation = actionLocation;
            return this;
        }

        @NotNull
        public final Event build() {
            return new Event(this.eventType, this.eventCategory, this.eventName, this.eventVersion, this.actionLocation);
        }

        @NotNull
        public final Builder eventCategory(String eventCategory) {
            this.eventCategory = eventCategory;
            return this;
        }

        @NotNull
        public final Builder eventName(@NotNull String eventName) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            this.eventName = eventName;
            return this;
        }

        @NotNull
        public final Builder eventType(@NotNull String eventType) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            this.eventType = eventType;
            return this;
        }

        @NotNull
        public final Builder eventVersion(@NotNull String eventVersion) {
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            this.eventVersion = eventVersion;
            return this;
        }
    }

    /* compiled from: Event.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/Lodging/search_results_viewed_v1_1_0/Event$Companion;", "", "<init>", "()V", "builder", "Lcom/eg/clickstream/schema_v5/Lodging/search_results_viewed_v1_1_0/Event$Builder;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder() {
            return new Builder();
        }

        private Companion() {
        }
    }

    public Event() {
        this(null, null, null, null, null, 31, null);
    }

    @JvmStatic
    @NotNull
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    public static /* synthetic */ Event copy$default(Event event, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = event.eventType;
        }
        if ((i14 & 2) != 0) {
            str2 = event.eventCategory;
        }
        if ((i14 & 4) != 0) {
            str3 = event.eventName;
        }
        if ((i14 & 8) != 0) {
            str4 = event.eventVersion;
        }
        if ((i14 & 16) != 0) {
            str5 = event.actionLocation;
        }
        String str6 = str5;
        String str7 = str3;
        return event.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getEventVersion() {
        return this.eventVersion;
    }

    /* renamed from: component5, reason: from getter */
    public final String getActionLocation() {
        return this.actionLocation;
    }

    @NotNull
    public final Event copy(@NotNull String eventType, String eventCategory, @NotNull String eventName, @NotNull String eventVersion, String actionLocation) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        return new Event(eventType, eventCategory, eventName, eventVersion, actionLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event)) {
            return false;
        }
        Event event = (Event) other;
        return Intrinsics.m123810e(this.eventType, event.eventType) && Intrinsics.m123810e(this.eventCategory, event.eventCategory) && Intrinsics.m123810e(this.eventName, event.eventName) && Intrinsics.m123810e(this.eventVersion, event.eventVersion) && Intrinsics.m123810e(this.actionLocation, event.actionLocation);
    }

    public final String getActionLocation() {
        return this.actionLocation;
    }

    public final String getEventCategory() {
        return this.eventCategory;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final String getEventType() {
        return this.eventType;
    }

    @NotNull
    public final String getEventVersion() {
        return this.eventVersion;
    }

    public int hashCode() {
        int iHashCode = this.eventType.hashCode() * 31;
        String str = this.eventCategory;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eventName.hashCode()) * 31) + this.eventVersion.hashCode()) * 31;
        String str2 = this.actionLocation;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setActionLocation(String str) {
        this.actionLocation = str;
    }

    public final void setEventCategory(String str) {
        this.eventCategory = str;
    }

    @NotNull
    public String toString() {
        return "Event(eventType=" + this.eventType + ", eventCategory=" + this.eventCategory + ", eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", actionLocation=" + this.actionLocation + ")";
    }

    public Event(@NotNull String eventType, String str, @NotNull String eventName, @NotNull String eventVersion, String str2) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        this.eventType = eventType;
        this.eventCategory = str;
        this.eventName = eventName;
        this.eventVersion = eventVersion;
        this.actionLocation = str2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ Event(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.String r2 = "Page View"
        L6:
            r8 = r7 & 2
            r0 = 0
            if (r8 == 0) goto Lc
            r3 = r0
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L12
            java.lang.String r4 = "search_results.viewed"
        L12:
            r8 = r7 & 8
            if (r8 == 0) goto L18
            java.lang.String r5 = "1.1.0"
        L18:
            r7 = r7 & 16
            if (r7 == 0) goto L23
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L29
        L23:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L29:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.schema_v5.Lodging.search_results_viewed_v1_1_0.Event.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
