package vb2;

import android.content.Context;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import ly.LodgingPriceInsightTrackingView;
import md0.p32;
import s72.C68042r;
import tz2.InterfaceC74590v;
import zk2.InterfaceC87968d;

/* compiled from: LodgingPriceAlertsInsight.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\u000f\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", "currentPrice", "Lvb2/f;", "lodgingPriceAlertsActionHandler", "Lkotlin/Function1;", "Lxb2/a;", "", "onAction", "Lly/g;", "view", "Ln0/d3;", "Lvb2/k1;", "signalState", "Lzk2/d;", "permissionHandler", "d", "(Ljava/lang/String;Lvb2/f;Lkotlin/jvm/functions/Function1;Lly/g;Ln0/d3;Lzk2/d;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vb2.e0 */
/* loaded from: classes19.dex */
public final class C77551e0 {
    /* JADX WARN: Removed duplicated region for block: B:109:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0210  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243302d(final java.lang.String r21, @org.jetbrains.annotations.NotNull final vb2.InterfaceC77553f r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super xb2.AbstractC82429a, kotlin.Unit> r23, final ly.LodgingPriceInsightTrackingView r24, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<vb2.LodgingPriceAlertsState> r25, @org.jetbrains.annotations.NotNull final zk2.InterfaceC87968d r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vb2.C77551e0.m243302d(java.lang.String, vb2.f, kotlin.jvm.functions.Function1, ly.g, n0.d3, zk2.d, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: e */
    public static final Unit m243303e(InterfaceC53426d3 interfaceC53426d3, Map map, InterfaceC74590v interfaceC74590v) {
        p32 subscriptionStatusType;
        ClientSideImpressionEventAnalytics impression;
        LodgingPriceAlertsState lodgingPriceAlertsState = (LodgingPriceAlertsState) interfaceC53426d3.getValue();
        if (lodgingPriceAlertsState != null && (subscriptionStatusType = lodgingPriceAlertsState.getSubscriptionStatusType()) != null) {
            BellIconAnalytics bellIconAnalytics = map != null ? (BellIconAnalytics) map.get(subscriptionStatusType) : null;
            if (bellIconAnalytics != null && (impression = bellIconAnalytics.getImpression()) != null) {
                C68042r.m213551n(interfaceC74590v, impression);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m243304f(InterfaceC53426d3 interfaceC53426d3, InterfaceC77553f interfaceC77553f, Context context, Function2 function2, Map map, InterfaceC74590v interfaceC74590v) {
        p32 subscriptionStatusType;
        ClientSideAnalytics interaction;
        LodgingPriceAlertsState lodgingPriceAlertsState = (LodgingPriceAlertsState) interfaceC53426d3.getValue();
        if (lodgingPriceAlertsState != null && (subscriptionStatusType = lodgingPriceAlertsState.getSubscriptionStatusType()) != null) {
            BellIconAnalytics bellIconAnalytics = map != null ? (BellIconAnalytics) map.get(subscriptionStatusType) : null;
            if (bellIconAnalytics != null && (interaction = bellIconAnalytics.getInteraction()) != null) {
                C68042r.m213549l(interfaceC74590v, interaction);
            }
        }
        interfaceC77553f.onSubscriptionAction(context, function2);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m243305g(String str, InterfaceC77553f interfaceC77553f, Function1 function1, LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView, InterfaceC53426d3 interfaceC53426d3, InterfaceC87968d interfaceC87968d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243302d(str, interfaceC77553f, function1, lodgingPriceInsightTrackingView, interfaceC53426d3, interfaceC87968d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
