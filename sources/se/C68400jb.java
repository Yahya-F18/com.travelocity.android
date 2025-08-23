package se;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51324wk;
import md0.ef1;
import md0.s05;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacAnalyticsFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lse/jb;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onVirtualAgentControlInteractionAnalyticEvent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onVirtualAgentControlPageViewAnalyticEvent", "d", "__onVirtualAgentControlImpressionAnalyticEvent", "e", "__onVirtualAgentControlOutcomeAnalyticEvent", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.jb */
/* loaded from: classes13.dex */
public final class C68400jb {

    /* renamed from: a */
    @NotNull
    public static final C68400jb f273946a = new C68400jb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onVirtualAgentControlInteractionAnalyticEvent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onVirtualAgentControlPageViewAnalyticEvent;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onVirtualAgentControlImpressionAnalyticEvent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onVirtualAgentControlOutcomeAnalyticEvent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f273952g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("eventName", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, C46503v.m146498b(companion.m149368a())).m146484c();
        C51324wk.Companion companion2 = C51324wk.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a("payload", C46503v.m146498b(companion2.m161773a())).m146484c(), new C46499t.a("subType", s05.INSTANCE.m157069a()).m146484c());
        __onVirtualAgentControlInteractionAnalyticEvent = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("eventName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("payload", C46503v.m146498b(companion2.m161773a())).m146484c());
        __onVirtualAgentControlPageViewAnalyticEvent = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("eventName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("payload", C46503v.m146498b(companion2.m161773a())).m146484c());
        __onVirtualAgentControlImpressionAnalyticEvent = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("eventName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("payload", C46503v.m146498b(companion2.m161773a())).m146484c());
        __onVirtualAgentControlOutcomeAnalyticEvent = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VirtualAgentControlInteractionAnalyticEvent", C41062e.m123518e("VirtualAgentControlInteractionAnalyticEvent")).m146496c(listM123530q).m146494a(), new C46501u.a("VirtualAgentControlPageViewAnalyticEvent", C41062e.m123518e("VirtualAgentControlPageViewAnalyticEvent")).m146496c(listM123530q2).m146494a(), new C46501u.a("VirtualAgentControlImpressionAnalyticEvent", C41062e.m123518e("VirtualAgentControlImpressionAnalyticEvent")).m146496c(listM123530q3).m146494a(), new C46501u.a("VirtualAgentControlOutcomeAnalyticEvent", C41062e.m123518e("VirtualAgentControlOutcomeAnalyticEvent")).m146496c(listM123530q4).m146494a());
        f273952g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214308a() {
        return __root;
    }
}
