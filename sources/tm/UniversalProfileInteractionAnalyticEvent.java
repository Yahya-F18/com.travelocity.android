package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ps4;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileInteractionAnalyticEvent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Ltm/o9;", "Lma/m0;", "", "__typename", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "Lmd0/ps4;", "subType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/ps4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Lmd0/ps4;", "()Lmd0/ps4;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.o9, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileInteractionAnalyticEvent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventVersion;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String payload;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ps4 subType;

    public UniversalProfileInteractionAnalyticEvent(@NotNull String __typename, @NotNull String eventName, @NotNull String eventVersion, @NotNull String payload, ps4 ps4Var) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.__typename = __typename;
        this.eventName = eventName;
        this.eventVersion = eventVersion;
        this.payload = payload;
        this.subType = ps4Var;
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

    /* renamed from: d, reason: from getter */
    public final ps4 getSubType() {
        return this.subType;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileInteractionAnalyticEvent)) {
            return false;
        }
        UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent = (UniversalProfileInteractionAnalyticEvent) other;
        return Intrinsics.m123810e(this.__typename, universalProfileInteractionAnalyticEvent.__typename) && Intrinsics.m123810e(this.eventName, universalProfileInteractionAnalyticEvent.eventName) && Intrinsics.m123810e(this.eventVersion, universalProfileInteractionAnalyticEvent.eventVersion) && Intrinsics.m123810e(this.payload, universalProfileInteractionAnalyticEvent.payload) && this.subType == universalProfileInteractionAnalyticEvent.subType;
    }

    public int hashCode() {
        int iHashCode = ((((((this.__typename.hashCode() * 31) + this.eventName.hashCode()) * 31) + this.eventVersion.hashCode()) * 31) + this.payload.hashCode()) * 31;
        ps4 ps4Var = this.subType;
        return iHashCode + (ps4Var == null ? 0 : ps4Var.hashCode());
    }

    @NotNull
    public String toString() {
        return "UniversalProfileInteractionAnalyticEvent(__typename=" + this.__typename + ", eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ", subType=" + this.subType + ")";
    }
}
