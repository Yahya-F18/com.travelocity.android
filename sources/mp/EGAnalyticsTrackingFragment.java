package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGAnalyticsTrackingFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001f\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001d\u0010\f¨\u0006 "}, m122960d2 = {"Lmp/a0;", "Lma/m0;", "", "eventCategory", "eventName", ProductTemplateFailureEventKeys.EVENT_TYPE, ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "actionLocation", "clickstreamTraceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "e", "h", PhoneLaunchActivity.TAG, "i", "j", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.a0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EGAnalyticsTrackingFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventCategory;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventVersion;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String actionLocation;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String clickstreamTraceId;

    public EGAnalyticsTrackingFragment(@NotNull String eventCategory, @NotNull String eventName, @NotNull String eventType, @NotNull String eventVersion, String str, String str2) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        this.eventCategory = eventCategory;
        this.eventName = eventName;
        this.eventType = eventType;
        this.eventVersion = eventVersion;
        this.actionLocation = str;
        this.clickstreamTraceId = str2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getEventVersion() {
        return this.eventVersion;
    }

    /* renamed from: e, reason: from getter */
    public final String getActionLocation() {
        return this.actionLocation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGAnalyticsTrackingFragment)) {
            return false;
        }
        EGAnalyticsTrackingFragment eGAnalyticsTrackingFragment = (EGAnalyticsTrackingFragment) other;
        return Intrinsics.m123810e(this.eventCategory, eGAnalyticsTrackingFragment.eventCategory) && Intrinsics.m123810e(this.eventName, eGAnalyticsTrackingFragment.eventName) && Intrinsics.m123810e(this.eventType, eGAnalyticsTrackingFragment.eventType) && Intrinsics.m123810e(this.eventVersion, eGAnalyticsTrackingFragment.eventVersion) && Intrinsics.m123810e(this.actionLocation, eGAnalyticsTrackingFragment.actionLocation) && Intrinsics.m123810e(this.clickstreamTraceId, eGAnalyticsTrackingFragment.clickstreamTraceId);
    }

    /* renamed from: f, reason: from getter */
    public final String getClickstreamTraceId() {
        return this.clickstreamTraceId;
    }

    @NotNull
    /* renamed from: g */
    public final String m165596g() {
        return this.eventCategory;
    }

    @NotNull
    /* renamed from: h */
    public final String m165597h() {
        return this.eventName;
    }

    public int hashCode() {
        int iHashCode = ((((((this.eventCategory.hashCode() * 31) + this.eventName.hashCode()) * 31) + this.eventType.hashCode()) * 31) + this.eventVersion.hashCode()) * 31;
        String str = this.actionLocation;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.clickstreamTraceId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final String m165598i() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: j */
    public final String m165599j() {
        return this.eventVersion;
    }

    @NotNull
    public String toString() {
        return "EGAnalyticsTrackingFragment(eventCategory=" + this.eventCategory + ", eventName=" + this.eventName + ", eventType=" + this.eventType + ", eventVersion=" + this.eventVersion + ", actionLocation=" + this.actionLocation + ", clickstreamTraceId=" + this.clickstreamTraceId + ")";
    }
}
