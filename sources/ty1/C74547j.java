package ty1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import pq1.C60875j;

/* compiled from: DestinationRecommendationHeadingTipLoading.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"", "b", "(Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty1.j */
/* loaded from: classes18.dex */
public final class C74547j {
    /* renamed from: b */
    public static final void m234604b(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(940913791);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(940913791, i14, -1, "com.eg.shareduicomponents.destination.headingtip.DestinationRecommendationHeadingTipLoading (DestinationRecommendationHeadingTipLoading.kt:10)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C60875j.m190233i(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, c18518c.m48144E5(interfaceC3048aMo12172C, i15), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i15), 0.0f, 10, null), "HeadingTipLoading"), null, 0.0f, c18518c.m48508y4(interfaceC3048aMo12172C, i15), 0.0f, null, true, null, interfaceC3048aMo12172C, 1572864, 182);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ty1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74547j.m234605c(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m234605c(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234604b(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
