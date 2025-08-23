package wv0;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002\u0016\u0019B_\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u000eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0017\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010\u001cR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010\u001cR\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0017\u001a\u0004\b*\u0010\u000e¨\u0006,"}, m122960d2 = {"Lwv0/b;", "", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "eventCategory", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "actionLocation", "actionReason", "eventProducer", "tenant", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getEventType", "b", "getEventCategory", "setEventCategory", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getEventVersion", "e", "getActionLocation", "setActionLocation", PhoneLaunchActivity.TAG, "getActionReason", "setActionReason", "g", "getEventProducer", "setEventProducer", "h", "getTenant", "i", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wv0.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Event {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    public static final int f334443j = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(GoogleEngageTelemetry.EVENT_TYPE)
    @NotNull
    public final String eventType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event_category")
    public String eventCategory;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(Key.EVENT_NAME)
    @NotNull
    public final String eventName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(Key.EVENT_VERSION)
    @NotNull
    public final String eventVersion;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("action_location")
    public String actionLocation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("action_reason")
    public String actionReason;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event_producer")
    public String eventProducer;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("tenant")
    @NotNull
    public final String tenant;

    /* compiled from: Event.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\bR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\bR\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\b¨\u0006\u0018"}, m122960d2 = {"Lwv0/b$a;", "", "<init>", "()V", "Lwv0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwv0/b;", "", "Ljava/lang/String;", ProductTemplateFailureEventKeys.EVENT_TYPE, "b", "eventCategory", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "eventName", "d", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "e", "actionLocation", PhoneLaunchActivity.TAG, "actionReason", "g", "eventProducer", "h", "tenant", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wv0.b$a */
    public static final class a {

        /* renamed from: b, reason: from kotlin metadata */
        public String eventCategory;

        /* renamed from: e, reason: from kotlin metadata */
        public String actionLocation;

        /* renamed from: f, reason: from kotlin metadata */
        public String actionReason;

        /* renamed from: g, reason: from kotlin metadata */
        public String eventProducer;

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public String eventType = "Interaction";

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public String eventName = "calendar_new_dates.selected";

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public String eventVersion = "2.3.0";

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public String tenant = "EGClickstream";

        @NotNull
        /* renamed from: a */
        public final Event m256131a() {
            return new Event(this.eventType, this.eventCategory, this.eventName, this.eventVersion, this.actionLocation, this.actionReason, this.eventProducer, this.tenant);
        }
    }

    /* compiled from: Event.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lwv0/b$b;", "", "<init>", "()V", "Lwv0/b$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwv0/b$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wv0.b$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m256132a() {
            return new a();
        }

        public Companion() {
        }
    }

    public Event() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event)) {
            return false;
        }
        Event event = (Event) other;
        return Intrinsics.m123810e(this.eventType, event.eventType) && Intrinsics.m123810e(this.eventCategory, event.eventCategory) && Intrinsics.m123810e(this.eventName, event.eventName) && Intrinsics.m123810e(this.eventVersion, event.eventVersion) && Intrinsics.m123810e(this.actionLocation, event.actionLocation) && Intrinsics.m123810e(this.actionReason, event.actionReason) && Intrinsics.m123810e(this.eventProducer, event.eventProducer) && Intrinsics.m123810e(this.tenant, event.tenant);
    }

    public int hashCode() {
        int iHashCode = this.eventType.hashCode() * 31;
        String str = this.eventCategory;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eventName.hashCode()) * 31) + this.eventVersion.hashCode()) * 31;
        String str2 = this.actionLocation;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.actionReason;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.eventProducer;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.tenant.hashCode();
    }

    @NotNull
    public String toString() {
        return "Event(eventType=" + this.eventType + ", eventCategory=" + this.eventCategory + ", eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", actionLocation=" + this.actionLocation + ", actionReason=" + this.actionReason + ", eventProducer=" + this.eventProducer + ", tenant=" + this.tenant + ")";
    }

    public Event(@NotNull String eventType, String str, @NotNull String eventName, @NotNull String eventVersion, String str2, String str3, String str4, @NotNull String tenant) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        Intrinsics.checkNotNullParameter(tenant, "tenant");
        this.eventType = eventType;
        this.eventCategory = str;
        this.eventName = eventName;
        this.eventVersion = eventVersion;
        this.actionLocation = str2;
        this.actionReason = str3;
        this.eventProducer = str4;
        this.tenant = tenant;
    }

    public /* synthetic */ Event(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "Interaction" : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? "calendar_new_dates.selected" : str3, (i14 & 8) != 0 ? "2.3.0" : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6, (i14 & 64) != 0 ? null : str7, (i14 & 128) != 0 ? "EGClickstream" : str8);
    }
}
