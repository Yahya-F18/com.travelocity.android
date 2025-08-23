package ke;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickStreamEventFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001a\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lke/a;", "Lma/m0;", "", "actionLocation", "clickstreamTraceId", "eventCategory", "eventName", ProductTemplateFailureEventKeys.EVENT_TYPE, ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.a, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ClickStreamEventFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String actionLocation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String clickstreamTraceId;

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

    public ClickStreamEventFragment(String str, String str2, @NotNull String eventCategory, @NotNull String eventName, @NotNull String eventType, @NotNull String eventVersion) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        this.actionLocation = str;
        this.clickstreamTraceId = str2;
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
    public final String getClickstreamTraceId() {
        return this.clickstreamTraceId;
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
        if (!(other instanceof ClickStreamEventFragment)) {
            return false;
        }
        ClickStreamEventFragment clickStreamEventFragment = (ClickStreamEventFragment) other;
        return Intrinsics.m123810e(this.actionLocation, clickStreamEventFragment.actionLocation) && Intrinsics.m123810e(this.clickstreamTraceId, clickStreamEventFragment.clickstreamTraceId) && Intrinsics.m123810e(this.eventCategory, clickStreamEventFragment.eventCategory) && Intrinsics.m123810e(this.eventName, clickStreamEventFragment.eventName) && Intrinsics.m123810e(this.eventType, clickStreamEventFragment.eventType) && Intrinsics.m123810e(this.eventVersion, clickStreamEventFragment.eventVersion);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getEventVersion() {
        return this.eventVersion;
    }

    public int hashCode() {
        String str = this.actionLocation;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clickstreamTraceId;
        return ((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.eventCategory.hashCode()) * 31) + this.eventName.hashCode()) * 31) + this.eventType.hashCode()) * 31) + this.eventVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClickStreamEventFragment(actionLocation=" + this.actionLocation + ", clickstreamTraceId=" + this.clickstreamTraceId + ", eventCategory=" + this.eventCategory + ", eventName=" + this.eventName + ", eventType=" + this.eventType + ", eventVersion=" + this.eventVersion + ")";
    }
}
