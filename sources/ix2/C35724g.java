package ix2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19427e;
import defpackage.EventData;
import defpackage.Root;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.ChatWindowUIQuery;
import re.VacAnalyticsFragment;
import wx2.C81041b;
import wx2.EnumC81040a;

/* compiled from: VacAnalyticHelper.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0007\u001a+\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000e\".\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u000f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"", "Lwb/f$a;", "analytics", "", "Lix2/h;", "Lix2/q;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Ljava/util/Map;", "", "payload", "eventName", "pageName", "Lix2/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lix2/l;", "", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "d", "(Ljava/util/Map;)V", "serverMap", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ix2.g */
/* loaded from: classes2.dex */
public final class C35724g {

    /* renamed from: a */
    public static Map<EnumC35725h, AbstractC35734q> f136774a;

    /* renamed from: a */
    public static final C35729l m106885a(@NotNull String payload, @NotNull String eventName, @NotNull String pageName) {
        Map<String, EventData> map;
        EventData eventData;
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        try {
            Map<String, Map<String, EventData>> mapM99029a = ((Root) new C19427e().m53906l(payload, Root.class)).m99029a();
            if (mapM99029a == null || (map = mapM99029a.get(eventName)) == null || (eventData = (EventData) CollectionsKt.m123363w0(map.values())) == null) {
                return null;
            }
            eventData.m192525a();
            return null;
        } catch (Exception e14) {
            C81041b c81041b = C81041b.f334779a;
            EnumC81040a enumC81040a = EnumC81040a.f334775g;
            String message = e14.getMessage();
            if (message == null) {
                message = "";
            }
            c81041b.m256330d(enumC81040a, "ClickStreamEventParsing", message, C41076s.m123584f(TuplesKt.m122991a("payload", payload)));
            return null;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Map<EnumC35725h, AbstractC35734q> m106886b() {
        Map<EnumC35725h, AbstractC35734q> map = f136774a;
        if (map != null) {
            return map;
        }
        Intrinsics.m123828w("serverMap");
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static final Map<EnumC35725h, AbstractC35734q> m106887c(List<ChatWindowUIQuery.Analytic> list) {
        VacAnalyticsFragment.OnVirtualAgentControlInteractionAnalyticEvent onVirtualAgentControlInteractionAnalyticEvent;
        VacAnalyticsFragment vacAnalyticsFragmentM248343a;
        VacAnalyticsFragment.OnVirtualAgentControlPageViewAnalyticEvent onVirtualAgentControlPageViewAnalyticEvent;
        m106888d(new LinkedHashMap());
        if (list != null) {
            for (ChatWindowUIQuery.Analytic aVar : list) {
                String strM248344b = aVar.get__typename();
                if (Intrinsics.m123810e(strM248344b, "VirtualAgentControlInteractionAnalyticEvent")) {
                    VacAnalyticsFragment vacAnalyticsFragmentM248343a2 = aVar.getVacAnalyticsFragment();
                    if (vacAnalyticsFragmentM248343a2 != null && (onVirtualAgentControlInteractionAnalyticEvent = vacAnalyticsFragmentM248343a2.getOnVirtualAgentControlInteractionAnalyticEvent()) != null) {
                        m106886b().put(EnumC35725h.f136775d, new VirtualAgentControlInteractionAnalyticEventData(onVirtualAgentControlInteractionAnalyticEvent.getEventName(), onVirtualAgentControlInteractionAnalyticEvent.getEventVersion(), onVirtualAgentControlInteractionAnalyticEvent.getPayload()));
                    }
                } else if (Intrinsics.m123810e(strM248344b, "VirtualAgentControlPageViewAnalyticEvent") && (vacAnalyticsFragmentM248343a = aVar.getVacAnalyticsFragment()) != null && (onVirtualAgentControlPageViewAnalyticEvent = vacAnalyticsFragmentM248343a.getOnVirtualAgentControlPageViewAnalyticEvent()) != null) {
                    Map<EnumC35725h, AbstractC35734q> mapM106886b = m106886b();
                    Intrinsics.m123813h(mapM106886b, "null cannot be cast to non-null type kotlin.collections.MutableMap<com.eg.shareduicomponents.virtualAgent.chatbot.analytics.VacAnalyticType, com.eg.shareduicomponents.virtualAgent.chatbot.analytics.VirtualAgentControlAnalyticEventData>");
                    TypeIntrinsics.m123875d(mapM106886b).put(EnumC35725h.f136777f, new VirtualAgentControlPageViewAnalyticEventData(onVirtualAgentControlPageViewAnalyticEvent.getEventName(), onVirtualAgentControlPageViewAnalyticEvent.getEventVersion(), onVirtualAgentControlPageViewAnalyticEvent.getPayload()));
                }
            }
        }
        return m106886b();
    }

    /* renamed from: d */
    public static final void m106888d(@NotNull Map<EnumC35725h, AbstractC35734q> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        f136774a = map;
    }
}
