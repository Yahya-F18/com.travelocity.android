package ed2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import ge.EgdsStandardBadge;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import tz2.InterfaceC74590v;

/* compiled from: LodgingCardStandardBadge.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lge/r7;", "badge", "Landroidx/compose/ui/Modifier;", "modifier", "", "d", "(Lge/r7;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ed2.f */
/* loaded from: classes19.dex */
public final class C24598f {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m72670d(final ge.EgdsStandardBadge r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ed2.C24598f.m72670d(ge.r7, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m72671e(EgdsStandardBadge egdsStandardBadge, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m72670d(egdsStandardBadge, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m72672f(EgdsStandardBadge egdsStandardBadge, InterfaceC74590v interfaceC74590v) {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        EgdsStandardBadge.ImpressionAnalytics impressionAnalytics = egdsStandardBadge.getImpressionAnalytics();
        if (impressionAnalytics != null && (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideImpressionEventAnalytics.getReferrerId(), clientSideImpressionEventAnalytics.getLinkName(), null, null, 12, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m72673g(EgdsStandardBadge egdsStandardBadge, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m72670d(egdsStandardBadge, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
