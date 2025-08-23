package ig2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.vr0;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sy.LodgingCategorizedUnit;
import tz2.InterfaceC74590v;

/* compiled from: CategorizedUnitFooterText.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lsy/i4$f;", "footerText", "", "lodgingCategorizedUnitId", "Landroidx/compose/ui/Modifier;", "modifier", "", "e", "(Lsy/i4$f;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.y */
/* loaded from: classes19.dex */
public final class C34497y {
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102745e(@org.jetbrains.annotations.NotNull final sy.LodgingCategorizedUnit.FooterText r21, final java.lang.String r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34497y.m102745e(sy.i4$f, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m102746f(LodgingCategorizedUnit.FooterText footerText, String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102745e(footerText, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m102747g(LodgingCategorizedUnit.FooterText footerText, InterfaceC74590v interfaceC74590v) {
        LodgingCategorizedUnit.ImpressionAnalytics impressionAnalytics = footerText.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            String referrerId = impressionAnalytics.getReferrerId();
            String linkName = impressionAnalytics.getLinkName();
            vr0 eventType = impressionAnalytics.getEventType();
            String rawValue = eventType != null ? eventType.getRawValue() : null;
            List<LodgingCategorizedUnit.UisPrimeMessage> listM220263d = impressionAnalytics.m220263d();
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listM220263d, 10)), 16));
            for (LodgingCategorizedUnit.UisPrimeMessage uisPrimeMessage : listM220263d) {
                Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
                linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
            }
            interfaceC74590v.trackEvent(referrerId, linkName, rawValue, linkedHashMap);
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m102748h(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m102749i(LodgingCategorizedUnit.FooterText footerText, String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = footerText.getAccessibilityLabel();
        if (accessibilityLabel != null) {
            str = accessibilityLabel;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }
}
