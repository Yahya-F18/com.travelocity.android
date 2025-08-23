package wx1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealTrackingInsightsData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lwx1/f;", "", "", "eventName", "eventCategory", ProductTemplateFailureEventKeys.EVENT_TYPE, "actionLocation", "analyticsPayload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wx1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsClickStreamEvent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventCategory;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String actionLocation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String analyticsPayload;

    public DealsClickStreamEvent(@NotNull String eventName, @NotNull String eventCategory, @NotNull String eventType, String str, String str2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.eventName = eventName;
        this.eventCategory = eventCategory;
        this.eventType = eventType;
        this.actionLocation = str;
        this.analyticsPayload = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getActionLocation() {
        return this.actionLocation;
    }

    /* renamed from: b, reason: from getter */
    public final String getAnalyticsPayload() {
        return this.analyticsPayload;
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
        if (!(other instanceof DealsClickStreamEvent)) {
            return false;
        }
        DealsClickStreamEvent dealsClickStreamEvent = (DealsClickStreamEvent) other;
        return Intrinsics.m123810e(this.eventName, dealsClickStreamEvent.eventName) && Intrinsics.m123810e(this.eventCategory, dealsClickStreamEvent.eventCategory) && Intrinsics.m123810e(this.eventType, dealsClickStreamEvent.eventType) && Intrinsics.m123810e(this.actionLocation, dealsClickStreamEvent.actionLocation) && Intrinsics.m123810e(this.analyticsPayload, dealsClickStreamEvent.analyticsPayload);
    }

    public int hashCode() {
        int iHashCode = ((((this.eventName.hashCode() * 31) + this.eventCategory.hashCode()) * 31) + this.eventType.hashCode()) * 31;
        String str = this.actionLocation;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.analyticsPayload;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DealsClickStreamEvent(eventName=" + this.eventName + ", eventCategory=" + this.eventCategory + ", eventType=" + this.eventType + ", actionLocation=" + this.actionLocation + ", analyticsPayload=" + this.analyticsPayload + ")";
    }

    public /* synthetic */ DealsClickStreamEvent(String str, String str2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? "" : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5);
    }
}
