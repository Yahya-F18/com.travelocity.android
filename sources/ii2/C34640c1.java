package ii2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ke.ClickstreamAnalyticsData;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import org.jetbrains.annotations.NotNull;
import p813zj.LoyaltyIconInfoContentSection;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wp1.C80145a;

/* compiled from: PopUpOneKeyCashComposable.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lzj/c3;", "loyaltyIconInfoContentSection", "Lkotlin/Function0;", "", "onDismiss", "b", "(Lzj/c3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ii2.c1 */
/* loaded from: classes18.dex */
public final class C34640c1 {
    /* renamed from: b */
    public static final void m103290b(final LoyaltyIconInfoContentSection loyaltyIconInfoContentSection, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        LoyaltyIconInfoContentSection.Analytics analytics;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1514607991);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyIconInfoContentSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1514607991, i15, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.PopUpOneKeyCash (PopUpOneKeyCashComposable.kt:13)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            ClickstreamAnalyticsData clickstreamAnalyticsData = (loyaltyIconInfoContentSection == null || (analytics = loyaltyIconInfoContentSection.getAnalytics()) == null) ? null : analytics.getClickstreamAnalyticsData();
            String heading = loyaltyIconInfoContentSection != null ? loyaltyIconInfoContentSection.getHeading() : null;
            String actionText = loyaltyIconInfoContentSection != null ? loyaltyIconInfoContentSection.getActionText() : null;
            String str = heading;
            if (actionText == null) {
                actionText = "";
            }
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(actionText, false, onDismiss);
            if (clickstreamAnalyticsData != null) {
                C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData, tracking, interfaceC74589u, null, 8, null);
            }
            if (str == null) {
                str = "";
            }
            C34639c0.m103273l(str, loyaltyIconInfoContentSection != null ? loyaltyIconInfoContentSection.m274966c() : null, eGDSDialogButtonAttributes, onDismiss, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | ((i15 << 6) & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ii2.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34640c1.m103291c(loyaltyIconInfoContentSection, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m103291c(LoyaltyIconInfoContentSection loyaltyIconInfoContentSection, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103290b(loyaltyIconInfoContentSection, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
