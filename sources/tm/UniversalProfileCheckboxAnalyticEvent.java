package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.lt4;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileCheckboxAnalyticEvent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ltm/s3;", "Lma/m0;", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "Lmd0/lt4;", "subType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/lt4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmd0/lt4;", "()Lmd0/lt4;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.s3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileCheckboxAnalyticEvent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventVersion;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String payload;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final lt4 subType;

    public UniversalProfileCheckboxAnalyticEvent(@NotNull String eventName, @NotNull String eventVersion, @NotNull String payload, @NotNull lt4 subType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(subType, "subType");
        this.eventName = eventName;
        this.eventVersion = eventVersion;
        this.payload = payload;
        this.subType = subType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEventVersion() {
        return this.eventVersion;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final lt4 getSubType() {
        return this.subType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileCheckboxAnalyticEvent)) {
            return false;
        }
        UniversalProfileCheckboxAnalyticEvent universalProfileCheckboxAnalyticEvent = (UniversalProfileCheckboxAnalyticEvent) other;
        return Intrinsics.m123810e(this.eventName, universalProfileCheckboxAnalyticEvent.eventName) && Intrinsics.m123810e(this.eventVersion, universalProfileCheckboxAnalyticEvent.eventVersion) && Intrinsics.m123810e(this.payload, universalProfileCheckboxAnalyticEvent.payload) && this.subType == universalProfileCheckboxAnalyticEvent.subType;
    }

    public int hashCode() {
        return (((((this.eventName.hashCode() * 31) + this.eventVersion.hashCode()) * 31) + this.payload.hashCode()) * 31) + this.subType.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileCheckboxAnalyticEvent(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ", subType=" + this.subType + ")";
    }
}
