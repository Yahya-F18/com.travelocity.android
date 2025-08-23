package ix2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ConversationContextInput;
import org.jetbrains.annotations.NotNull;
import re.VacAnalyticsFragment;
import tz2.InterfaceC74590v;

/* compiled from: VacTracking.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0016\u0010\u0017JI\u0010 \u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lix2/n;", "Ltz2/v;", "", "Lix2/h;", "Lix2/q;", "serverPayloadMap", "", "j", "(Ljava/util/Map;)V", "Lix2/j;", "srcLocation", "", "pageNameDetailed", "h", "(Lix2/j;Ljava/lang/String;)V", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "i", "(Ljava/lang/String;)V", "Lmd0/x40;", "conversationContextInput", PhoneLaunchActivity.TAG, "(Lmd0/x40;)V", "e", "()Lmd0/x40;", "Lre/pf0;", "vacAnalyticFragment", "Lix2/b;", "clientSideAttributes", "Lix2/d;", "eventMapper", "srcProvider", "pageName", "g", "(Lre/pf0;Lix2/b;Lix2/d;Ltz2/v;Ljava/lang/String;)V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ix2.n */
/* loaded from: classes2.dex */
public interface InterfaceC35731n extends InterfaceC74590v {

    /* compiled from: VacTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ix2.n$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m106906a(InterfaceC35731n interfaceC35731n, EnumC35727j enumC35727j, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleTrack");
            }
            if ((i14 & 2) != 0) {
                str = "";
            }
            interfaceC35731n.mo98846h(enumC35727j, str);
        }

        /* renamed from: b */
        public static void m106907b(@NotNull InterfaceC35731n interfaceC35731n, VacAnalyticsFragment vacAnalyticsFragment, ClientSideAttributes clientSideAttributes, InterfaceC35721d interfaceC35721d, InterfaceC74590v interfaceC74590v, String str) {
            Event eventMo106873b;
            VacAnalyticsFragment.OnVirtualAgentControlPageViewAnalyticEvent onVirtualAgentControlPageViewAnalyticEvent;
            VacAnalyticsFragment.OnVirtualAgentControlImpressionAnalyticEvent onVirtualAgentControlImpressionAnalyticEvent;
            VacAnalyticsFragment.OnVirtualAgentControlOutcomeAnalyticEvent onVirtualAgentControlOutcomeAnalyticEvent;
            VacAnalyticsFragment.OnVirtualAgentControlInteractionAnalyticEvent onVirtualAgentControlInteractionAnalyticEvent;
            if (vacAnalyticsFragment != null && (onVirtualAgentControlInteractionAnalyticEvent = vacAnalyticsFragment.getOnVirtualAgentControlInteractionAnalyticEvent()) != null) {
                C35724g.m106885a(onVirtualAgentControlInteractionAnalyticEvent.getPayload(), onVirtualAgentControlInteractionAnalyticEvent.getEventName(), str == null ? "" : str);
            }
            if (vacAnalyticsFragment != null && (onVirtualAgentControlOutcomeAnalyticEvent = vacAnalyticsFragment.getOnVirtualAgentControlOutcomeAnalyticEvent()) != null) {
                C35724g.m106885a(onVirtualAgentControlOutcomeAnalyticEvent.getPayload(), onVirtualAgentControlOutcomeAnalyticEvent.getEventName(), str == null ? "" : str);
            }
            if (vacAnalyticsFragment != null && (onVirtualAgentControlImpressionAnalyticEvent = vacAnalyticsFragment.getOnVirtualAgentControlImpressionAnalyticEvent()) != null) {
                C35724g.m106885a(onVirtualAgentControlImpressionAnalyticEvent.getPayload(), onVirtualAgentControlImpressionAnalyticEvent.getEventName(), str == null ? "" : str);
            }
            if (vacAnalyticsFragment != null && (onVirtualAgentControlPageViewAnalyticEvent = vacAnalyticsFragment.getOnVirtualAgentControlPageViewAnalyticEvent()) != null) {
                C35724g.m106885a(onVirtualAgentControlPageViewAnalyticEvent.getPayload(), onVirtualAgentControlPageViewAnalyticEvent.getEventName(), str == null ? "" : str);
            }
            C35726i c35726i = new C35726i(interfaceC35731n.mo98843e());
            if (str == null || (eventMo106873b = c35726i.mo106873b(clientSideAttributes, str)) == null) {
                return;
            }
            String eventType = clientSideAttributes != null ? clientSideAttributes.getEventType() : null;
            if (Intrinsics.m123810e(eventType, "virtual_agent_quick_reply.presented")) {
                if (interfaceC74590v != null) {
                    InterfaceC74590v.a.m234668b(interfaceC74590v, eventMo106873b, null, 2, null);
                }
            } else {
                if (!Intrinsics.m123810e(eventType, "virtual_agent_quick_reply.selected") || interfaceC74590v == null) {
                    return;
                }
                interfaceC74590v.track(eventMo106873b, "");
            }
        }

        /* renamed from: c */
        public static /* synthetic */ void m106908c(InterfaceC35731n interfaceC35731n, VacAnalyticsFragment vacAnalyticsFragment, ClientSideAttributes clientSideAttributes, InterfaceC35721d interfaceC35721d, InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleVacEvents");
            }
            if ((i14 & 2) != 0) {
                clientSideAttributes = null;
            }
            if ((i14 & 4) != 0) {
                interfaceC35721d = null;
            }
            if ((i14 & 8) != 0) {
                interfaceC74590v = null;
            }
            if ((i14 & 16) != 0) {
                str = null;
            }
            interfaceC35731n.mo98845g(vacAnalyticsFragment, clientSideAttributes, interfaceC35721d, interfaceC74590v, str);
        }

        /* renamed from: d */
        public static void m106909d(@NotNull InterfaceC35731n interfaceC35731n, @NotNull com.p063eg.clickstream.Event event, String str) {
            Intrinsics.checkNotNullParameter(event, "event");
            InterfaceC74590v.a.m234667a(interfaceC35731n, event, str);
        }

        @Deprecated
        /* renamed from: e */
        public static void m106910e(@NotNull InterfaceC35731n interfaceC35731n, @NotNull Event event, String str, String str2) {
            Intrinsics.checkNotNullParameter(event, "event");
            InterfaceC74590v.a.m234669c(interfaceC35731n, event, str, str2);
        }

        /* renamed from: f */
        public static void m106911f(@NotNull InterfaceC35731n interfaceC35731n, @NotNull String eventName, String str, String str2, @NotNull Map<String, String> properties) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(properties, "properties");
            InterfaceC74590v.a.m234670d(interfaceC35731n, eventName, str, str2, properties);
        }
    }

    /* renamed from: e */
    ConversationContextInput mo98843e();

    /* renamed from: f */
    void mo98844f(ConversationContextInput conversationContextInput);

    /* renamed from: g */
    void mo98845g(VacAnalyticsFragment vacAnalyticFragment, ClientSideAttributes clientSideAttributes, InterfaceC35721d eventMapper, InterfaceC74590v srcProvider, String pageName);

    /* renamed from: h */
    void mo98846h(@NotNull EnumC35727j srcLocation, @NotNull String pageNameDetailed);

    /* renamed from: i */
    void mo98847i(String conversationId);

    /* renamed from: j */
    void mo98848j(@NotNull Map<EnumC35725h, ? extends AbstractC35734q> serverPayloadMap);
}
