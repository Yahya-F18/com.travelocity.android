package y12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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

/* compiled from: Analytics.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\t\u0010\nJF\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001c\u0010\u000eR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Ly12/g;", "", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", "properties", "<init>", "(Lmd0/vr0;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/vr0;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ly12/g;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/vr0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/vr0;", "b", "Ljava/lang/String;", "d", PhoneLaunchActivity.TAG, "Ljava/util/Map;", "e", "()Ljava/util/Map;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ClientSideAnalytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final vr0 eventType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referrerId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> properties;

    public ClientSideAnalytics(vr0 vr0Var, @NotNull String linkName, @NotNull String referrerId, @NotNull Map<String, String> properties) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.eventType = vr0Var;
        this.linkName = linkName;
        this.referrerId = referrerId;
        this.properties = properties;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ ClientSideAnalytics m266313b(ClientSideAnalytics clientSideAnalytics, vr0 vr0Var, String str, String str2, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            vr0Var = clientSideAnalytics.eventType;
        }
        if ((i14 & 2) != 0) {
            str = clientSideAnalytics.linkName;
        }
        if ((i14 & 4) != 0) {
            str2 = clientSideAnalytics.referrerId;
        }
        if ((i14 & 8) != 0) {
            map = clientSideAnalytics.properties;
        }
        return clientSideAnalytics.m266314a(vr0Var, str, str2, map);
    }

    @NotNull
    /* renamed from: a */
    public final ClientSideAnalytics m266314a(vr0 eventType, @NotNull String linkName, @NotNull String referrerId, @NotNull Map<String, String> properties) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        Intrinsics.checkNotNullParameter(properties, "properties");
        return new ClientSideAnalytics(eventType, linkName, referrerId, properties);
    }

    /* renamed from: c, reason: from getter */
    public final vr0 getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    /* renamed from: e */
    public final Map<String, String> m266317e() {
        return this.properties;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientSideAnalytics)) {
            return false;
        }
        ClientSideAnalytics clientSideAnalytics = (ClientSideAnalytics) other;
        return this.eventType == clientSideAnalytics.eventType && Intrinsics.m123810e(this.linkName, clientSideAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, clientSideAnalytics.referrerId) && Intrinsics.m123810e(this.properties, clientSideAnalytics.properties);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    public int hashCode() {
        vr0 vr0Var = this.eventType;
        return ((((((vr0Var == null ? 0 : vr0Var.hashCode()) * 31) + this.linkName.hashCode()) * 31) + this.referrerId.hashCode()) * 31) + this.properties.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClientSideAnalytics(eventType=" + this.eventType + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", properties=" + this.properties + ")";
    }

    public /* synthetic */ ClientSideAnalytics(vr0 vr0Var, String str, String str2, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : vr0Var, str, str2, (i14 & 8) != 0 ? C41077t.m123590j() : map);
    }
}
