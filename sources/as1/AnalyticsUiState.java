package as1;

import as1.AbstractC5359b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsUiState.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u000fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\fB\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\r\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\u000eJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R#\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040#8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b\u001f\u0010%¨\u0006'"}, m122960d2 = {"Las1/c;", "", "Las1/b;", "type", "", "referredId", "", "withCampaignId", "<init>", "(Las1/b;Ljava/lang/String;Z)V", "Lke/l;", "analytics", "(Lke/l;Z)V", "Lke/n;", "(Lke/n;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Las1/b;Ljava/lang/String;Z)Las1/c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Las1/b;", "e", "()Las1/b;", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "getWithCampaignId", "()Z", "", "Ljava/util/Map;", "()Ljava/util/Map;", "properties", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AnalyticsUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC5359b type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referredId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean withCampaignId;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> properties;

    public AnalyticsUiState(@NotNull AbstractC5359b type, @NotNull String referredId, boolean z14) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(referredId, "referredId");
        this.type = type;
        this.referredId = referredId;
        this.withCampaignId = z14;
        Map<String, String> mapM123595o = C41077t.m123595o(TuplesKt.m122991a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, referredId));
        if (z14) {
            mapM123595o.put("campaignIdVisit", referredId);
        }
        this.properties = mapM123595o;
    }

    /* renamed from: b */
    public static /* synthetic */ AnalyticsUiState m24992b(AnalyticsUiState analyticsUiState, AbstractC5359b abstractC5359b, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC5359b = analyticsUiState.type;
        }
        if ((i14 & 2) != 0) {
            str = analyticsUiState.referredId;
        }
        if ((i14 & 4) != 0) {
            z14 = analyticsUiState.withCampaignId;
        }
        return analyticsUiState.m24993a(abstractC5359b, str, z14);
    }

    @NotNull
    /* renamed from: a */
    public final AnalyticsUiState m24993a(@NotNull AbstractC5359b type, @NotNull String referredId, boolean withCampaignId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(referredId, "referredId");
        return new AnalyticsUiState(type, referredId, withCampaignId);
    }

    @NotNull
    /* renamed from: c */
    public final Map<String, String> m24994c() {
        return this.properties;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getReferredId() {
        return this.referredId;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final AbstractC5359b getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsUiState)) {
            return false;
        }
        AnalyticsUiState analyticsUiState = (AnalyticsUiState) other;
        return Intrinsics.m123810e(this.type, analyticsUiState.type) && Intrinsics.m123810e(this.referredId, analyticsUiState.referredId) && this.withCampaignId == analyticsUiState.withCampaignId;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.referredId.hashCode()) * 31) + Boolean.hashCode(this.withCampaignId);
    }

    @NotNull
    public String toString() {
        return "AnalyticsUiState(type=" + this.type + ", referredId=" + this.referredId + ", withCampaignId=" + this.withCampaignId + ")";
    }

    public /* synthetic */ AnalyticsUiState(ClientSideAnalytics clientSideAnalytics, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(clientSideAnalytics, (i14 & 2) != 0 ? false : z14);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnalyticsUiState(@NotNull ClientSideAnalytics analytics, boolean z14) {
        this(new AbstractC5359b.a(analytics.getLinkName()), analytics.getReferrerId(), z14);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
    }

    public /* synthetic */ AnalyticsUiState(ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(clientSideImpressionEventAnalytics, (i14 & 2) != 0 ? false : z14);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnalyticsUiState(@NotNull ClientSideImpressionEventAnalytics analytics, boolean z14) {
        this(new AbstractC5359b.b(analytics.getEvent(), analytics.getLinkName()), analytics.getReferrerId(), z14);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
    }
}
