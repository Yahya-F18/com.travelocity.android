package xv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.ClientSideImpressionEventAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: ClientSideTracking.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\f\u001a\u00020\u0006*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ltz2/v;", "Lke/n;", "analytics", "", "", "additionalProperties", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lke/n;Ljava/util/Map;)V", "Lke/m4;", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "b", "(Ltz2/v;Lke/m4;Lmd0/vr0;Ljava/util/Map;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv2.a */
/* loaded from: classes2.dex */
public final class C84037a {
    /* renamed from: a */
    public static final void m264404a(@NotNull InterfaceC74590v interfaceC74590v, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, @NotNull Map<String, String> additionalProperties) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
        if (clientSideImpressionEventAnalytics == null || StringsKt.m130339n0(clientSideImpressionEventAnalytics.getReferrerId())) {
            return;
        }
        interfaceC74590v.trackEvent(clientSideImpressionEventAnalytics.getReferrerId(), clientSideImpressionEventAnalytics.getLinkName(), vr0.f205001h.getRawValue(), additionalProperties);
    }

    /* renamed from: b */
    public static final void m264405b(@NotNull InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, @NotNull vr0 eventType, @NotNull Map<String, String> additionalProperties) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
        if (uisPrimeClientSideAnalytics == null || StringsKt.m130339n0(uisPrimeClientSideAnalytics.getReferrerId())) {
            return;
        }
        String referrerId = uisPrimeClientSideAnalytics.getReferrerId();
        String linkName = uisPrimeClientSideAnalytics.getLinkName();
        String rawValue = eventType.getRawValue();
        Map mapM123581c = C41076s.m123581c();
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c = uisPrimeClientSideAnalytics.m120756c();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listM120756c, 10)), 16));
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : listM120756c) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        mapM123581c.putAll(linkedHashMap);
        mapM123581c.put(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES);
        mapM123581c.putAll(additionalProperties);
        Unit unit = Unit.f159932a;
        interfaceC74590v.trackEvent(referrerId, linkName, rawValue, C41076s.m123580b(mapM123581c));
    }

    /* renamed from: c */
    public static /* synthetic */ void m264406c(InterfaceC74590v interfaceC74590v, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, Map map, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            map = C41077t.m123590j();
        }
        m264404a(interfaceC74590v, clientSideImpressionEventAnalytics, map);
    }

    /* renamed from: d */
    public static /* synthetic */ void m264407d(InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, vr0 vr0Var, Map map, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            vr0Var = vr0.f205000g;
        }
        if ((i14 & 4) != 0) {
            map = C41077t.m123590j();
        }
        m264405b(interfaceC74590v, uisPrimeClientSideAnalytics, vr0Var, map);
    }
}
