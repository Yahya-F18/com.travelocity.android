package ey1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import tz2.InterfaceC74590v;
import wx1.DealsClickStreamEvent;

/* compiled from: TrackingUtil.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001¢\u0006\u0004\b\n\u0010\u0006\u001a#\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000b*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ltz2/v;", "", "Lke/l;", "analytics", "", "b", "(Ltz2/v;Ljava/util/List;)V", "Lwx1/f;", "d", "(Ltz2/v;Lwx1/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Pair;", "Lcom/eg/clickstream/schema_v5/Event;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwx1/f;)Lkotlin/Pair;", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ey1.c */
/* loaded from: classes18.dex */
public final class C26107c {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0149  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<com.p063eg.clickstream.schema_v5.Event, java.lang.String> m77406a(wx1.DealsClickStreamEvent r13) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ey1.C26107c.m77406a(wx1.f):kotlin.Pair");
    }

    /* renamed from: b */
    public static final void m77407b(@NotNull InterfaceC74590v interfaceC74590v, @NotNull List<ClientSideAnalytics> analytics) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Iterator<T> it = analytics.iterator();
        while (it.hasNext()) {
            C68042r.m213549l(interfaceC74590v, (ClientSideAnalytics) it.next());
        }
    }

    /* renamed from: c */
    public static final void m77408c(@NotNull InterfaceC74590v interfaceC74590v, @NotNull List<DealsClickStreamEvent> analytics) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Iterator<T> it = analytics.iterator();
        while (it.hasNext()) {
            m77409d(interfaceC74590v, (DealsClickStreamEvent) it.next());
        }
    }

    /* renamed from: d */
    public static final void m77409d(@NotNull InterfaceC74590v interfaceC74590v, @NotNull DealsClickStreamEvent analytics) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Pair<Event, String> pairM77406a = m77406a(analytics);
        if (pairM77406a != null) {
            interfaceC74590v.track(pairM77406a.m122970e(), pairM77406a.m122971f());
        }
    }
}
