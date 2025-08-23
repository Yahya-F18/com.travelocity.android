package gw1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.List;
import ke.Mark;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import tm.UniversalProfileDashboardFooter;

/* compiled from: DashboardFooter.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ltm/b5;", "fragment", "Landroidx/compose/ui/Modifier;", "modifier", "", "e", "(Ltm/b5;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "Lke/n2;", "markList", "d", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw1.d */
/* loaded from: classes18.dex */
public final class C30874d {
    /* renamed from: d */
    public static final void m91969d(final List<Mark> list, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1048819206);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1048819206, i15, -1, "com.eg.shareduicomponents.customerprofile.dashboard.DashboardFooter (DashboardFooter.kt:44)");
            }
            C30892v.m92009b(list, C3519q2.m15206a(modifier, "DASHBOARD_FOOTER_ICONS"), interfaceC3048aMo12172C, i15 & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30874d.m91973h(list, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0087  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m91970e(@org.jetbrains.annotations.NotNull final tm.UniversalProfileDashboardFooter r5, final androidx.compose.p019ui.Modifier r6, androidx.compose.runtime.InterfaceC3048a r7, final int r8, final int r9) {
        /*
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 2106340031(0x7d8c32bf, float:2.3294426E37)
            androidx.compose.runtime.a r7 = r7.mo12172C(r0)
            r1 = r9 & 1
            if (r1 == 0) goto L13
            r1 = r8 | 6
            goto L23
        L13:
            r1 = r8 & 6
            if (r1 != 0) goto L22
            boolean r1 = r7.mo12203Q(r5)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r8
            goto L23
        L22:
            r1 = r8
        L23:
            r2 = r9 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r3 = r8 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r7.mo12268t(r6)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r1 = r1 | r3
        L3a:
            r3 = r1 & 19
            r4 = 18
            if (r3 != r4) goto L4c
            boolean r3 = r7.mo12229d()
            if (r3 != 0) goto L47
            goto L4c
        L47:
            r7.mo12256p()
            goto Lcb
        L4c:
            if (r2 == 0) goto L50
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.p019ui.Modifier.INSTANCE
        L50:
            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
            if (r2 == 0) goto L5c
            r2 = -1
            java.lang.String r3 = "com.eg.shareduicomponents.customerprofile.dashboard.DashboardFooter (DashboardFooter.kt:25)"
            androidx.compose.runtime.C3049b.m12472S(r0, r1, r2, r3)
        L5c:
            java.util.List r0 = r5.m230946a()
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto Lda
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L6b
            goto Lda
        L6b:
            java.util.List r0 = r5.m230946a()
            r2 = 179257830(0xaaf41e6, float:1.6876675E-32)
            r7.mo12271u(r2)
            boolean r0 = r7.mo12268t(r0)
            java.lang.Object r2 = r7.mo12199O()
            if (r0 != 0) goto L87
            androidx.compose.runtime.a$a r0 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r0 = r0.m12453a()
            if (r2 != r0) goto Laf
        L87:
            java.util.List r0 = r5.m230946a()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L96:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lac
            java.lang.Object r3 = r0.next()
            tm.b5$a r3 = (tm.UniversalProfileDashboardFooter.IconList) r3
            ke.n2 r3 = r3.getMark()
            if (r3 == 0) goto L96
            r2.add(r3)
            goto L96
        Lac:
            r7.mo12187I(r2)
        Laf:
            java.util.List r2 = (java.util.List) r2
            r7.mo12262r()
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc2
            r0 = r1 & 112(0x70, float:1.57E-43)
            m91969d(r2, r6, r7, r0)
        Lc2:
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto Lcb
            androidx.compose.runtime.C3049b.m12471R()
        Lcb:
            n0.i2 r7 = r7.mo12181F()
            if (r7 == 0) goto Lf1
            gw1.b r0 = new gw1.b
            r0.<init>()
            r7.mo12535a(r0)
            return
        Lda:
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto Le3
            androidx.compose.runtime.C3049b.m12471R()
        Le3:
            n0.i2 r7 = r7.mo12181F()
            if (r7 == 0) goto Lf1
            gw1.a r0 = new gw1.a
            r0.<init>()
            r7.mo12535a(r0)
        Lf1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gw1.C30874d.m91970e(tm.b5, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m91971f(UniversalProfileDashboardFooter universalProfileDashboardFooter, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m91970e(universalProfileDashboardFooter, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m91972g(UniversalProfileDashboardFooter universalProfileDashboardFooter, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m91970e(universalProfileDashboardFooter, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m91973h(List list, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91969d(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
