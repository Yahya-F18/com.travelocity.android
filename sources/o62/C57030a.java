package o62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p356jr.ClientSideMerchAnalyticsList;
import p356jr.FlightsMerchHubAncillaryAvailFailure;
import p356jr.FlightsMerchHubAncillaryAvailSuccess;
import p415lq.ClientSideAnalyticsFragment;

/* compiled from: MerchHubAnalyticsHelper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u0001*\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\u0001*\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0010\u001a\u00020\u0001*\u00020\u000f2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ljr/r$b;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljr/r$b;)Lke/l;", "Ljr/r$c;", "d", "(Ljr/r$c;)Lke/l;", "Llq/m;", "Lmd0/vr0;", "type", "e", "(Llq/m;Lmd0/vr0;)Lke/l;", "Ljr/f$b;", "b", "(Ljr/f$b;)Lke/l;", "Ljr/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljr/a;Lmd0/vr0;)Lke/l;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o62.a */
/* loaded from: classes19.dex */
public final class C57030a {
    @NotNull
    /* renamed from: a */
    public static final ClientSideAnalytics m177841a(@NotNull ClientSideMerchAnalyticsList clientSideMerchAnalyticsList, vr0 vr0Var) {
        Intrinsics.checkNotNullParameter(clientSideMerchAnalyticsList, "<this>");
        return new ClientSideAnalytics(clientSideMerchAnalyticsList.getLinkName(), clientSideMerchAnalyticsList.getReferrerId(), vr0Var);
    }

    @NotNull
    /* renamed from: b */
    public static final ClientSideAnalytics m177842b(@NotNull FlightsMerchHubAncillaryAvailFailure.AnalyticsList analyticsList) {
        Intrinsics.checkNotNullParameter(analyticsList, "<this>");
        return new ClientSideAnalytics(analyticsList.getLinkName(), analyticsList.getReferrerId(), null);
    }

    @NotNull
    /* renamed from: c */
    public static final ClientSideAnalytics m177843c(@NotNull FlightsMerchHubAncillaryAvailSuccess.AnalyticsList1 analyticsList1) {
        Intrinsics.checkNotNullParameter(analyticsList1, "<this>");
        return new ClientSideAnalytics(analyticsList1.getLinkName(), analyticsList1.getReferrerId(), null);
    }

    @NotNull
    /* renamed from: d */
    public static final ClientSideAnalytics m177844d(@NotNull FlightsMerchHubAncillaryAvailSuccess.AnalyticsList analyticsList) {
        Intrinsics.checkNotNullParameter(analyticsList, "<this>");
        return new ClientSideAnalytics(analyticsList.getLinkName(), analyticsList.getReferrerId(), null);
    }

    @NotNull
    /* renamed from: e */
    public static final ClientSideAnalytics m177845e(@NotNull ClientSideAnalyticsFragment clientSideAnalyticsFragment, vr0 vr0Var) {
        Intrinsics.checkNotNullParameter(clientSideAnalyticsFragment, "<this>");
        return new ClientSideAnalytics(clientSideAnalyticsFragment.getLinkName(), clientSideAnalyticsFragment.getReferrerId(), vr0Var);
    }

    /* renamed from: f */
    public static /* synthetic */ ClientSideAnalytics m177846f(ClientSideMerchAnalyticsList clientSideMerchAnalyticsList, vr0 vr0Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            vr0Var = null;
        }
        return m177841a(clientSideMerchAnalyticsList, vr0Var);
    }

    /* renamed from: g */
    public static /* synthetic */ ClientSideAnalytics m177847g(ClientSideAnalyticsFragment clientSideAnalyticsFragment, vr0 vr0Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            vr0Var = null;
        }
        return m177845e(clientSideAnalyticsFragment, vr0Var);
    }
}
