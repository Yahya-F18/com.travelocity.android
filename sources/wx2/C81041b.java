package wx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import md0.g50;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;

/* compiled from: TelemetryService.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u001d\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00042\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00142\u0006\u0010\u0013\u001a\u00020\u00042\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\t\u0010#\u001a\u0004\b\u001d\u0010$\"\u0004\b%\u0010&R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010 \"\u0004\b+\u0010\"R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lwx2/b;", "", "<init>", "()V", "", "sessionId", "Ltz2/u;", "telemetry", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ltz2/u;)V", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "participantId", "Lmd0/g50;", "conversationType", "g", "(Ljava/lang/String;Ljava/lang/String;Lmd0/g50;)V", "Lwx2/a;", "eventName", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "", "additionalData", PhoneLaunchActivity.TAG, "(Lwx2/a;Ljava/lang/String;Ljava/util/Map;)V", "errorMessage", "d", "(Lwx2/a;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "j", "(Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "Ltz2/u;", "()Ltz2/u;", "i", "(Ltz2/u;)V", "getConversationId$virtual_agent_productionRelease", "setConversationId$virtual_agent_productionRelease", "e", "getParticipantId$virtual_agent_productionRelease", "setParticipantId$virtual_agent_productionRelease", "Lmd0/g50;", "getConversationType$virtual_agent_productionRelease", "()Lmd0/g50;", "setConversationType$virtual_agent_productionRelease", "(Lmd0/g50;)V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wx2.b */
/* loaded from: classes2.dex */
public final class C81041b {

    /* renamed from: b, reason: from kotlin metadata */
    public static String sessionId;

    /* renamed from: c, reason: from kotlin metadata */
    public static InterfaceC74589u telemetry;

    /* renamed from: d, reason: from kotlin metadata */
    public static String conversationId;

    /* renamed from: e, reason: from kotlin metadata */
    public static String participantId;

    /* renamed from: f, reason: from kotlin metadata */
    public static g50 conversationType;

    /* renamed from: a */
    @NotNull
    public static final C81041b f334779a = new C81041b();

    /* renamed from: g */
    public static final int f334785g = 8;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static /* synthetic */ void m256326e(C81041b c81041b, EnumC81040a enumC81040a, String str, String str2, Map map, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            map = null;
        }
        c81041b.m256330d(enumC81040a, str, str2, map);
    }

    @NotNull
    /* renamed from: a */
    public final String m256327a() {
        String str = sessionId;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("sessionId");
        return null;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC74589u m256328b() {
        InterfaceC74589u interfaceC74589u = telemetry;
        if (interfaceC74589u != null) {
            return interfaceC74589u;
        }
        Intrinsics.m123828w("telemetry");
        return null;
    }

    /* renamed from: c */
    public final void m256329c(@NotNull String sessionId2, @NotNull InterfaceC74589u telemetry2) {
        Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
        Intrinsics.checkNotNullParameter(telemetry2, "telemetry");
        C81041b c81041b = f334779a;
        c81041b.m256333h(sessionId2);
        c81041b.m256334i(telemetry2);
    }

    /* renamed from: d */
    public final void m256330d(@NotNull EnumC81040a eventName, @NotNull String operationName, String errorMessage, Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(operationName, "operationName");
        InterfaceC74589u interfaceC74589uM256328b = m256328b();
        String value = eventName.getValue();
        if (errorMessage == null) {
            errorMessage = "";
        }
        C74588t.m234663a(interfaceC74589uM256328b, new AbstractC74587s.Error(value, errorMessage, m256335j(operationName, additionalData)));
    }

    /* renamed from: f */
    public final void m256331f(@NotNull EnumC81040a eventName, @NotNull String operationName, @NotNull Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(operationName, "operationName");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        C74588t.m234663a(m256328b(), new AbstractC74587s.Visible(eventName.getValue(), m256335j(operationName, additionalData)));
    }

    /* renamed from: g */
    public final void m256332g(String conversationId2, String participantId2, g50 conversationType2) {
        conversationId = conversationId2;
        participantId = participantId2;
        conversationType = conversationType2;
    }

    /* renamed from: h */
    public final void m256333h(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        sessionId = str;
    }

    /* renamed from: i */
    public final void m256334i(@NotNull InterfaceC74589u interfaceC74589u) {
        Intrinsics.checkNotNullParameter(interfaceC74589u, "<set-?>");
        telemetry = interfaceC74589u;
    }

    /* renamed from: j */
    public final Map<String, String> m256335j(String operationName, Map<String, String> additionalData) {
        Pair pairM122991a = TuplesKt.m122991a(GraphQLAction.JSON_PROPERTY_OPERATION_NAME, operationName);
        String str = participantId;
        if (str == null) {
            str = "";
        }
        Pair pairM122991a2 = TuplesKt.m122991a("participantID", str);
        String str2 = conversationId;
        if (str2 == null) {
            str2 = "";
        }
        Pair pairM122991a3 = TuplesKt.m122991a("conversationID", str2);
        g50 g50Var = conversationType;
        String rawValue = g50Var != null ? g50Var.getRawValue() : null;
        Map mapM123594n = C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("conversationType", rawValue != null ? rawValue : ""), TuplesKt.m122991a("sessionID", m256327a()), TuplesKt.m122991a("logSource", "VacLogging:"));
        if (additionalData == null) {
            additionalData = C41077t.m123590j();
        }
        return C41077t.m123597q(mapM123594n, additionalData);
    }
}
