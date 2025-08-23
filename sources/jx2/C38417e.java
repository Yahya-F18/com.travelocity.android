package jx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacPerformanceManager.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Ljx2/e;", "", "<init>", "()V", "Ljx2/c;", "performanceEvent", "", "reset", "", "", "payload", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljx2/c;ZLjava/util/Map;)V", "", "b", "Ljava/util/Set;", "firedEvents", "Ljx2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljx2/b;", "dispatcher", "d", "Ljava/lang/String;", "flowId", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jx2.e */
/* loaded from: classes2.dex */
public final class C38417e {

    /* renamed from: d, reason: from kotlin metadata */
    public static String flowId;

    /* renamed from: a */
    @NotNull
    public static final C38417e f148333a = new C38417e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> firedEvents = new LinkedHashSet();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC38414b dispatcher = new C38416d();

    /* renamed from: e */
    public static final int f148337e = 8;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m114918b(C38417e c38417e, C38415c c38415c, boolean z14, Map map, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            map = null;
        }
        c38417e.m114919a(c38415c, z14, map);
    }

    /* renamed from: a */
    public final void m114919a(@NotNull C38415c performanceEvent, boolean reset, Map<String, String> payload) {
        Intrinsics.checkNotNullParameter(performanceEvent, "performanceEvent");
        if (reset) {
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            flowId = uuidRandomUUID.toString();
            firedEvents.clear();
        }
        String str = flowId;
        if (str == null || str.length() == 0) {
            return;
        }
        boolean z14 = performanceEvent.getFireBehavior() == EnumC38413a.f148319e;
        if (z14 && firedEvents.contains(performanceEvent.getEventName())) {
            return;
        }
        if (z14) {
            firedEvents.add(performanceEvent.getEventName());
        }
        InterfaceC38414b interfaceC38414b = dispatcher;
        String eventName = performanceEvent.getEventName();
        String str2 = flowId;
        if (str2 == null) {
            str2 = "";
        }
        Map mapM123594n = C41077t.m123594n(TuplesKt.m122991a("flowId", str2), TuplesKt.m122991a("performanceEventTime", String.valueOf(System.currentTimeMillis())));
        if (payload == null) {
            payload = C41077t.m123590j();
        }
        interfaceC38414b.mo114915a(eventName, C41077t.m123597q(mapM123594n, payload));
    }
}
