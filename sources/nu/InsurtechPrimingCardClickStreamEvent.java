package nu;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechPrimingCardClickStreamEvent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lnu/v1;", "Lma/m0;", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, ProductTemplateFailureEventKeys.EVENT_TYPE, "eventCategory", "actionLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "b", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nu.v1, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechPrimingCardClickStreamEvent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventVersion;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventCategory;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String actionLocation;

    public InsurtechPrimingCardClickStreamEvent(@NotNull String eventName, @NotNull String eventVersion, @NotNull String eventType, @NotNull String eventCategory, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        this.eventName = eventName;
        this.eventVersion = eventVersion;
        this.eventType = eventType;
        this.eventCategory = eventCategory;
        this.actionLocation = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getActionLocation() {
        return this.actionLocation;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getEventVersion() {
        return this.eventVersion;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechPrimingCardClickStreamEvent)) {
            return false;
        }
        InsurtechPrimingCardClickStreamEvent insurtechPrimingCardClickStreamEvent = (InsurtechPrimingCardClickStreamEvent) other;
        return Intrinsics.m123810e(this.eventName, insurtechPrimingCardClickStreamEvent.eventName) && Intrinsics.m123810e(this.eventVersion, insurtechPrimingCardClickStreamEvent.eventVersion) && Intrinsics.m123810e(this.eventType, insurtechPrimingCardClickStreamEvent.eventType) && Intrinsics.m123810e(this.eventCategory, insurtechPrimingCardClickStreamEvent.eventCategory) && Intrinsics.m123810e(this.actionLocation, insurtechPrimingCardClickStreamEvent.actionLocation);
    }

    public int hashCode() {
        int iHashCode = ((((((this.eventName.hashCode() * 31) + this.eventVersion.hashCode()) * 31) + this.eventType.hashCode()) * 31) + this.eventCategory.hashCode()) * 31;
        String str = this.actionLocation;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "InsurtechPrimingCardClickStreamEvent(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", eventType=" + this.eventType + ", eventCategory=" + this.eventCategory + ", actionLocation=" + this.actionLocation + ")";
    }
}
