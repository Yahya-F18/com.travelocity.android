package com.expedia.bookings.launch.profilecompleteness;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.serde.Key;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56354o;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: ProfileCompletenessPayloadData.kt */
@kotlin.Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J8\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u0018R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010%\u0012\u0004\b*\u0010(\u001a\u0004\b)\u0010\u0018R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010%\u0012\u0004\b,\u0010(\u001a\u0004\b+\u0010\u0018R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010%\u0012\u0004\b.\u0010(\u001a\u0004\b-\u0010\u0018¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/Event;", "", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "actionLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$project_travelocityRelease", "(Lcom/expedia/bookings/launch/profilecompleteness/Event;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/launch/profilecompleteness/Event;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEventType", "getEventType$annotations", "()V", "getEventName", "getEventName$annotations", "getEventVersion", "getEventVersion$annotations", "getActionLocation", "getActionLocation$annotations", "Companion", "$serializer", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class Event {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String actionLocation;

    @NotNull
    private final String eventName;

    @NotNull
    private final String eventType;

    @NotNull
    private final String eventVersion;

    /* compiled from: ProfileCompletenessPayloadData.kt */
    @kotlin.Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/Event$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/launch/profilecompleteness/Event;", "serializer", "()Lnw3/d;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<Event> serializer() {
            return Event$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ Event(int i14, String str, String str2, String str3, String str4, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, Event$$serializer.INSTANCE.getDescriptor());
        }
        this.eventType = str;
        this.eventName = str2;
        this.eventVersion = str3;
        if ((i14 & 8) == 0) {
            this.actionLocation = ProfileCompletenessPayloadDataKt.ACTION_LOCATION_TEXT;
        } else {
            this.actionLocation = str4;
        }
    }

    public static /* synthetic */ Event copy$default(Event event, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = event.eventType;
        }
        if ((i14 & 2) != 0) {
            str2 = event.eventName;
        }
        if ((i14 & 4) != 0) {
            str3 = event.eventVersion;
        }
        if ((i14 & 8) != 0) {
            str4 = event.actionLocation;
        }
        return event.copy(str, str2, str3, str4);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$project_travelocityRelease(Event self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196984w(serialDesc, 0, self.eventType);
        output.mo196984w(serialDesc, 1, self.eventName);
        output.mo196984w(serialDesc, 2, self.eventVersion);
        if (!output.mo196960F(serialDesc, 3) && Intrinsics.m123810e(self.actionLocation, ProfileCompletenessPayloadDataKt.ACTION_LOCATION_TEXT)) {
            return;
        }
        output.mo196984w(serialDesc, 3, self.actionLocation);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getEventVersion() {
        return this.eventVersion;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getActionLocation() {
        return this.actionLocation;
    }

    @NotNull
    public final Event copy(@NotNull String eventType, @NotNull String eventName, @NotNull String eventVersion, @NotNull String actionLocation) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        Intrinsics.checkNotNullParameter(actionLocation, "actionLocation");
        return new Event(eventType, eventName, eventVersion, actionLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event)) {
            return false;
        }
        Event event = (Event) other;
        return Intrinsics.m123810e(this.eventType, event.eventType) && Intrinsics.m123810e(this.eventName, event.eventName) && Intrinsics.m123810e(this.eventVersion, event.eventVersion) && Intrinsics.m123810e(this.actionLocation, event.actionLocation);
    }

    @NotNull
    public final String getActionLocation() {
        return this.actionLocation;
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
        return (((((this.eventType.hashCode() * 31) + this.eventName.hashCode()) * 31) + this.eventVersion.hashCode()) * 31) + this.actionLocation.hashCode();
    }

    @NotNull
    public String toString() {
        return "Event(eventType=" + this.eventType + ", eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", actionLocation=" + this.actionLocation + ")";
    }

    public Event(@NotNull String eventType, @NotNull String eventName, @NotNull String eventVersion, @NotNull String actionLocation) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        Intrinsics.checkNotNullParameter(actionLocation, "actionLocation");
        this.eventType = eventType;
        this.eventName = eventName;
        this.eventVersion = eventVersion;
        this.actionLocation = actionLocation;
    }

    public /* synthetic */ Event(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i14 & 8) != 0 ? ProfileCompletenessPayloadDataKt.ACTION_LOCATION_TEXT : str4);
    }

    @InterfaceC56354o("action_location")
    public static /* synthetic */ void getActionLocation$annotations() {
    }

    @InterfaceC56354o(Key.EVENT_NAME)
    public static /* synthetic */ void getEventName$annotations() {
    }

    @InterfaceC56354o(GoogleEngageTelemetry.EVENT_TYPE)
    public static /* synthetic */ void getEventType$annotations() {
    }

    @InterfaceC56354o(Key.EVENT_VERSION)
    public static /* synthetic */ void getEventVersion$annotations() {
    }
}
