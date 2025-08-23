package p81;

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
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0011B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\t¨\u0006\u0019"}, m122960d2 = {"Lp81/a;", "", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getEventType", "b", "getEventName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getEventVersion", "d", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p81.a, reason: from toString */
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

    public Event() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event)) {
            return false;
        }
        Event event = (Event) other;
        return Intrinsics.m123810e(this.eventType, event.eventType) && Intrinsics.m123810e(this.eventName, event.eventName) && Intrinsics.m123810e(this.eventVersion, event.eventVersion);
    }

    public int hashCode() {
        return (((this.eventType.hashCode() * 31) + this.eventName.hashCode()) * 31) + this.eventVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "Event(eventType=" + this.eventType + ", eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ")";
    }

    public Event(@NotNull String eventType, @NotNull String eventName, @NotNull String eventVersion) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        this.eventType = eventType;
        this.eventName = eventName;
        this.eventVersion = eventVersion;
    }

    public /* synthetic */ Event(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "Impression" : str, (i14 & 2) != 0 ? "profile_additional_travelers_names.presented" : str2, (i14 & 4) != 0 ? "1.4.0" : str3);
    }
}
