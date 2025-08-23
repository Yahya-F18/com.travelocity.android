package k50;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIEGClickstreamEvent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001a\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lk50/g;", "Lma/m0;", "", "actionLocation", "actionReason", "eventCategory", "eventName", ProductTemplateFailureEventKeys.EVENT_TYPE, ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k50.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIEGClickstreamEvent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String actionLocation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String actionReason;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventCategory;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventName;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventVersion;

    public TripsUIEGClickstreamEvent(String str, String str2, @NotNull String eventCategory, @NotNull String eventName, @NotNull String eventType, @NotNull String eventVersion) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        this.actionLocation = str;
        this.actionReason = str2;
        this.eventCategory = eventCategory;
        this.eventName = eventName;
        this.eventType = eventType;
        this.eventVersion = eventVersion;
    }

    /* renamed from: a, reason: from getter */
    public final String getActionLocation() {
        return this.actionLocation;
    }

    /* renamed from: b, reason: from getter */
    public final String getActionReason() {
        return this.actionReason;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIEGClickstreamEvent)) {
            return false;
        }
        TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent = (TripsUIEGClickstreamEvent) other;
        return Intrinsics.m123810e(this.actionLocation, tripsUIEGClickstreamEvent.actionLocation) && Intrinsics.m123810e(this.actionReason, tripsUIEGClickstreamEvent.actionReason) && Intrinsics.m123810e(this.eventCategory, tripsUIEGClickstreamEvent.eventCategory) && Intrinsics.m123810e(this.eventName, tripsUIEGClickstreamEvent.eventName) && Intrinsics.m123810e(this.eventType, tripsUIEGClickstreamEvent.eventType) && Intrinsics.m123810e(this.eventVersion, tripsUIEGClickstreamEvent.eventVersion);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getEventVersion() {
        return this.eventVersion;
    }

    public int hashCode() {
        String str = this.actionLocation;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.actionReason;
        return ((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.eventCategory.hashCode()) * 31) + this.eventName.hashCode()) * 31) + this.eventType.hashCode()) * 31) + this.eventVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIEGClickstreamEvent(actionLocation=" + this.actionLocation + ", actionReason=" + this.actionReason + ", eventCategory=" + this.eventCategory + ", eventName=" + this.eventName + ", eventType=" + this.eventType + ", eventVersion=" + this.eventVersion + ")";
    }
}
