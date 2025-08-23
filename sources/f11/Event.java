package f11;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Event.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0012B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lf11/a;", "", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "tenant", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getEventType", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getEventVersion", "d", "getTenant", "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f11.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Event {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(GoogleEngageTelemetry.EVENT_TYPE)
    @NotNull
    public final String eventType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(Key.EVENT_NAME)
    @NotNull
    public final String eventName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(Key.EVENT_VERSION)
    @NotNull
    public final String eventVersion;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("tenant")
    @NotNull
    public final String tenant;

    public Event() {
        this(null, null, null, null, 15, null);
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
        return Intrinsics.m123810e(this.eventType, event.eventType) && Intrinsics.m123810e(this.eventName, event.eventName) && Intrinsics.m123810e(this.eventVersion, event.eventVersion) && Intrinsics.m123810e(this.tenant, event.tenant);
    }

    public int hashCode() {
        return (((((this.eventType.hashCode() * 31) + this.eventName.hashCode()) * 31) + this.eventVersion.hashCode()) * 31) + this.tenant.hashCode();
    }

    @NotNull
    public String toString() {
        return "Event(eventType=" + this.eventType + ", eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", tenant=" + this.tenant + ")";
    }

    public Event(@NotNull String eventType, @NotNull String eventName, @NotNull String eventVersion, @NotNull String tenant) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        Intrinsics.checkNotNullParameter(tenant, "tenant");
        this.eventType = eventType;
        this.eventName = eventName;
        this.eventVersion = eventVersion;
        this.tenant = tenant;
    }

    public /* synthetic */ Event(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "Outcome" : str, (i14 & 2) != 0 ? "form.succeeded" : str2, (i14 & 4) != 0 ? "2.0.0" : str3, (i14 & 8) != 0 ? "EGClickstream" : str4);
    }
}
