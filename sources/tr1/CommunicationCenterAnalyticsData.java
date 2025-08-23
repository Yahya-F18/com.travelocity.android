package tr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterAnalyticsData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\rR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Ltr1/b;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "eventName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "properties", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lmd0/vr0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getReferrerId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/Map;", "()Ljava/util/Map;", "e", "Lmd0/vr0;", "()Lmd0/vr0;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tr1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CommunicationCenterAnalyticsData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referrerId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String linkName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> properties;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final vr0 eventType;

    public CommunicationCenterAnalyticsData() {
        this(null, null, null, null, null, 31, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* renamed from: b, reason: from getter */
    public final vr0 getEventType() {
        return this.eventType;
    }

    /* renamed from: c, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    /* renamed from: d */
    public final Map<String, String> m233500d() {
        return this.properties;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterAnalyticsData)) {
            return false;
        }
        CommunicationCenterAnalyticsData communicationCenterAnalyticsData = (CommunicationCenterAnalyticsData) other;
        return Intrinsics.m123810e(this.referrerId, communicationCenterAnalyticsData.referrerId) && Intrinsics.m123810e(this.eventName, communicationCenterAnalyticsData.eventName) && Intrinsics.m123810e(this.linkName, communicationCenterAnalyticsData.linkName) && Intrinsics.m123810e(this.properties, communicationCenterAnalyticsData.properties) && this.eventType == communicationCenterAnalyticsData.eventType;
    }

    public int hashCode() {
        int iHashCode = ((this.referrerId.hashCode() * 31) + this.eventName.hashCode()) * 31;
        String str = this.linkName;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.properties.hashCode()) * 31;
        vr0 vr0Var = this.eventType;
        return iHashCode2 + (vr0Var != null ? vr0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterAnalyticsData(referrerId=" + this.referrerId + ", eventName=" + this.eventName + ", linkName=" + this.linkName + ", properties=" + this.properties + ", eventType=" + this.eventType + ")";
    }

    public CommunicationCenterAnalyticsData(@NotNull String referrerId, @NotNull String eventName, String str, @NotNull Map<String, String> properties, vr0 vr0Var) {
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.referrerId = referrerId;
        this.eventName = eventName;
        this.linkName = str;
        this.properties = properties;
        this.eventType = vr0Var;
    }

    public /* synthetic */ CommunicationCenterAnalyticsData(String str, String str2, String str3, Map map, vr0 vr0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? C41077t.m123590j() : map, (i14 & 16) != 0 ? null : vr0Var);
    }
}
