package kotlin;

import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import io.ably.lib.transport.Defaults;
import java.util.Locale;
import ke.Mark;
import kotlin.C36783g4;
import kotlin.C36807i4;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesCommissionInfoItem;
import p378kc.AffiliatesLodgingStatsSuccessResponse;
import p658v0.C76975c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qr1.C62963h;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;

/* compiled from: ViewStatsCommission.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\n\u0010\b\u001a\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0011\u0010\b\u001a\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u001a\u0010\u000e\u001a\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u001b\u0010\u000e\u001a\u001f\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u001eH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a3\u0010%\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"H\u0001¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lkc/gi;", "data", "", "F", "(Lkc/gi;Landroidx/compose/runtime/a;I)V", "", "name", "D", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "title", "z", "Lkc/gi$c;", "commissionInfo", "x", "(Lkc/gi$c;Landroidx/compose/runtime/a;I)V", "p", "domain", "n", "Lqc3/h;", "logo", "r", "(Lqc3/h;Landroidx/compose/runtime/a;I)V", "Lke/n2;", "logoMark", "H", "(Lke/n2;Landroidx/compose/runtime/a;I)Lqc3/h;", "B", Defaults.ABLY_VERSION_PARAM, "Landroidx/compose/ui/Modifier;", "modifier", "Lkc/d7;", "t", "(Landroidx/compose/ui/Modifier;Lkc/d7;Landroidx/compose/runtime/a;I)V", "value", "Lmd3/a;", "titleTextStyle", "valueTextStyle", "l", "(Ljava/lang/String;Ljava/lang/String;Lmd3/a;Lmd3/a;Landroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vk1.j0 */
/* loaded from: classes18.dex */
public final class C77922j0 {

    /* compiled from: ViewStatsCommission.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vk1.j0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesLodgingStatsSuccessResponse.CommissionInfo f319183d;

        public a(AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo) {
            this.f319183d = commissionInfo;
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m244952a(androidx.compose.runtime.InterfaceC3048a r10, int r11) {
            /*
                r9 = this;
                r0 = r11 & 3
                r1 = 2
                if (r0 != r1) goto L10
                boolean r0 = r10.mo12229d()
                if (r0 != 0) goto Lc
                goto L10
            Lc:
                r10.mo12256p()
                return
            L10:
                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                if (r0 == 0) goto L1f
                r0 = -1
                java.lang.String r1 = "com.eg.shareduicomponents.affiliate.viewstats.CommissionInfoCard.<anonymous> (ViewStatsCommission.kt:85)"
                r2 = 334544079(0x13f0bccf, float:6.0770697E-27)
                androidx.compose.runtime.C3049b.m12472S(r2, r11, r0, r1)
            L1f:
                kc.gi$c r9 = r9.f319183d
                androidx.compose.ui.Modifier$Companion r0 = androidx.compose.p019ui.Modifier.INSTANCE
                androidx.compose.foundation.layout.g r11 = androidx.compose.foundation.layout.C2008g.f10113a
                androidx.compose.foundation.layout.g$m r11 = r11.m7427h()
                androidx.compose.ui.c$a r1 = androidx.compose.p019ui.InterfaceC3070c.INSTANCE
                androidx.compose.ui.c$b r1 = r1.m12808k()
                r7 = 0
                androidx.compose.ui.layout.k0 r11 = androidx.compose.foundation.layout.C2036p.m7539a(r11, r1, r10, r7)
                int r1 = kotlin.C53447i.m167445a(r10, r7)
                n0.r r2 = r10.mo12239i()
                androidx.compose.ui.Modifier r3 = androidx.compose.p019ui.C3093f.m12883f(r10, r0)
                androidx.compose.ui.node.c$a r4 = androidx.compose.p019ui.node.InterfaceC3377c.INSTANCE
                kotlin.jvm.functions.Function0 r5 = r4.m14357a()
                n0.e r6 = r10.mo12178E()
                if (r6 != 0) goto L4f
                kotlin.C53447i.m167447c()
            L4f:
                r10.mo12250n()
                boolean r6 = r10.getInserting()
                if (r6 == 0) goto L5c
                r10.mo12213V(r5)
                goto L5f
            L5c:
                r10.mo12241j()
            L5f:
                androidx.compose.runtime.a r5 = kotlin.C53451i3.m167455a(r10)
                kotlin.jvm.functions.Function2 r6 = r4.m14361e()
                kotlin.C53451i3.m167457c(r5, r11, r6)
                kotlin.jvm.functions.Function2 r11 = r4.m14363g()
                kotlin.C53451i3.m167457c(r5, r2, r11)
                kotlin.jvm.functions.Function2 r11 = r4.m14358b()
                boolean r2 = r5.getInserting()
                if (r2 != 0) goto L89
                java.lang.Object r2 = r5.mo12199O()
                java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
                boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r6)
                if (r2 != 0) goto L97
            L89:
                java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
                r5.mo12187I(r2)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r5.mo12235g(r1, r11)
            L97:
                kotlin.jvm.functions.Function2 r11 = r4.m14362f()
                kotlin.C53451i3.m167457c(r5, r3, r11)
                androidx.compose.foundation.layout.s r11 = androidx.compose.foundation.layout.C2044s.f10280a
                kotlin.C77922j0.m244941p(r9, r10, r7)
                com.expediagroup.egds.tokens.c r11 = com.expediagroup.egds.tokens.C18518c.f60317a
                int r8 = com.expediagroup.egds.tokens.C18518c.f60318b
                float r2 = r11.m48112A5(r10, r8)
                r5 = 13
                r6 = 0
                r1 = 0
                r3 = 0
                r4 = 0
                androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.C1998d1.m7352o(r0, r1, r2, r3, r4, r5, r6)
                androidx.compose.foundation.layout.C2049t1.m7612a(r1, r10, r7)
                kotlin.C77922j0.m244919B(r9, r10, r7)
                r1 = 928759826(0x375bc012, float:1.3098137E-5)
                r10.mo12271u(r1)
                kc.d7 r1 = kotlin.C36807i4.m110282e(r9)
                if (r1 == 0) goto Ld4
                java.lang.String r1 = r1.getTitle()
                if (r1 == 0) goto Ld4
                int r1 = r1.length()
                if (r1 <= 0) goto Ld4
                goto Le2
            Ld4:
                kc.d7 r1 = kotlin.C36807i4.m110279b(r9)
                if (r1 == 0) goto Ldf
                java.lang.String r1 = r1.getTitle()
                goto Le0
            Ldf:
                r1 = 0
            Le0:
                if (r1 == 0) goto Lf3
            Le2:
                float r2 = r11.m48120B5(r10, r8)
                r5 = 13
                r6 = 0
                r1 = 0
                r3 = 0
                r4 = 0
                androidx.compose.ui.Modifier r11 = androidx.compose.foundation.layout.C1998d1.m7352o(r0, r1, r2, r3, r4, r5, r6)
                androidx.compose.foundation.layout.C2049t1.m7612a(r11, r10, r7)
            Lf3:
                r10.mo12262r()
                kotlin.C77922j0.m244947v(r9, r10, r7)
                r10.mo12244l()
                boolean r9 = androidx.compose.runtime.C3049b.m12463J()
                if (r9 == 0) goto L105
                androidx.compose.runtime.C3049b.m12471R()
            L105:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C77922j0.a.m244952a(androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m244952a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m244918A(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244951z(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m244919B(@NotNull final AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C2038p1 c2038p1;
        Modifier.Companion companion;
        int i16;
        Intrinsics.checkNotNullParameter(commissionInfo, "commissionInfo");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1173842638);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(commissionInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1173842638, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.EstimateAndAVGRow (ViewStatsCommission.kt:154)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "viewStatsDetailsEstimateAVG");
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p12 = C2038p1.f10238a;
            AffiliatesCommissionInfoItem affiliatesCommissionInfoItemM110282e = C36807i4.m110282e(commissionInfo);
            interfaceC3048aMo12172C.mo12271u(-767390628);
            if (affiliatesCommissionInfoItemM110282e == null) {
                i16 = 0;
                c2038p1 = c2038p12;
                companion = companion2;
            } else {
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p12, companion2, 1.0f, false, 2, null);
                c2038p1 = c2038p12;
                companion = companion2;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2044s c2044s = C2044s.f10280a;
                String title = affiliatesCommissionInfoItemM110282e.getTitle();
                String value = affiliatesCommissionInfoItemM110282e.getValue();
                EnumC52076d enumC52076d = EnumC52076d.f208148e;
                EnumC52075c enumC52075c = EnumC52075c.f208136g;
                i16 = 0;
                m244937l(title, value, new AbstractC52073a.b(enumC52076d, enumC52075c, 0, null, 12, null), new AbstractC52073a.e(EnumC52076d.f208149f, enumC52075c, 0, null, 12, null), interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 6) | (AbstractC52073a.e.f208129f << 9), 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesCommissionInfoItem affiliatesCommissionInfoItemM110279b = C36807i4.m110279b(commissionInfo);
            interfaceC3048aMo12172C.mo12271u(-767369956);
            if (affiliatesCommissionInfoItemM110279b != null) {
                Modifier modifierM7538e2 = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, i16);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e2);
                Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                C2044s c2044s2 = C2044s.f10280a;
                String title2 = affiliatesCommissionInfoItemM110279b.getTitle();
                String value2 = affiliatesCommissionInfoItemM110279b.getValue();
                EnumC52076d enumC52076d2 = EnumC52076d.f208148e;
                EnumC52075c enumC52075c2 = EnumC52075c.f208135f;
                m244937l(title2, value2, new AbstractC52073a.b(enumC52076d2, enumC52075c2, 0, null, 12, null), new AbstractC52073a.e(EnumC52076d.f208149f, enumC52075c2, 0, null, 12, null), interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 9) | (AbstractC52073a.b.f208126f << 6), 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77922j0.m244920C(commissionInfo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m244920C(AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244919B(commissionInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m244921D(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1266223519);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1266223519, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.PropertyName (ViewStatsCommission.kt:57)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "viewStatsDetailsPropertyName"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.e.f208129f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77922j0.m244922E(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m244922E(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244921D(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m244923F(@NotNull final AffiliatesLodgingStatsSuccessResponse data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(844772736);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(844772736, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.ViewStatsCommission (ViewStatsCommission.kt:40)");
            }
            AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo = data.getCommissionInfo();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "viewStatsDetails");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m244921D(C36807i4.m110284g(data), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1103040110);
            if (commissionInfo != null) {
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                m244951z(C36807i4.m110280c(commissionInfo), interfaceC3048aMo12172C, 0);
                C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                m244949x(commissionInfo, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77922j0.m244924G(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m244924G(AffiliatesLodgingStatsSuccessResponse affiliatesLodgingStatsSuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244923F(affiliatesLodgingStatsSuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final AbstractC62206h m244925H(Mark mark, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC62206h remote;
        interfaceC3048a.mo12271u(545215142);
        if (C3049b.m12463J()) {
            C3049b.m12472S(545215142, i14, -1, "com.eg.shareduicomponents.affiliate.viewstats.imageType (ViewStatsCommission.kt:139)");
        }
        String token = mark.getToken();
        String lowerCase = mark.get__typename().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Context applicationContext = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (C36783g4.m110185a(applicationContext, token, lowerCase)) {
            Integer numM195972m = C62963h.m195972m(CarConstants.KEY_MARK + token, null, interfaceC3048a, 0, 1);
            Intrinsics.m123812g(numM195972m);
            remote = new AbstractC62206h.Local(numM195972m.intValue(), false, 2, null);
        } else {
            String strM110285h = C36807i4.m110285h(mark);
            remote = strM110285h != null ? new AbstractC62206h.Remote(strM110285h, false, null, false, 12, null) : null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return remote;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m244937l(@org.jetbrains.annotations.NotNull final java.lang.String r23, @org.jetbrains.annotations.NotNull final java.lang.String r24, md3.AbstractC52073a r25, md3.AbstractC52073a r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77922j0.m244937l(java.lang.String, java.lang.String, md3.a, md3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m244938m(String str, String str2, AbstractC52073a abstractC52073a, AbstractC52073a abstractC52073a2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m244937l(str, str2, abstractC52073a, abstractC52073a2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m244939n(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-561697554);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-561697554, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.BrandDomain (ViewStatsCommission.kt:114)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.a(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "viewStatsDetailsBrandDomain"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.a.f208125f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77922j0.m244940o(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m244940o(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244939n(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m244941p(@NotNull final AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(commissionInfo, "commissionInfo");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(726335088);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(commissionInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(726335088, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.BrandInfo (ViewStatsCommission.kt:101)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "viewStatsDetailsBrandInfo");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC62206h abstractC62206hM244925H = m244925H(C36807i4.m110283f(commissionInfo), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1528197745);
            if (abstractC62206hM244925H != null) {
                m244943r(abstractC62206hM244925H, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            m244939n(C36807i4.m110281d(commissionInfo), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77922j0.m244942q(commissionInfo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m244942q(AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244941p(commissionInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m244943r(final AbstractC62206h abstractC62206h, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2139435990);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(abstractC62206h) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2139435990, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.BrandLogo (ViewStatsCommission.kt:126)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18399a0.m45666b(abstractC62206h, C3519q2.m15206a(companion, "viewStatsDetailsBrandImage"), null, sizeValue, null, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, (i15 & 14) | 48, 0, 8180);
            C2049t1.m7612a(C1998d1.m7352o(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77922j0.m244944s(abstractC62206h, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m244944s(AbstractC62206h abstractC62206h, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244943r(abstractC62206h, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m244945t(@NotNull final Modifier modifier, @NotNull final AffiliatesCommissionInfoItem data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-634642095);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(data) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-634642095, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.CommissionAndValidityData (ViewStatsCommission.kt:207)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m244937l(data.getTitle(), data.getValue(), null, null, interfaceC3048aMo12172C, 0, 12);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77922j0.m244946u(modifier, data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m244946u(Modifier modifier, AffiliatesCommissionInfoItem affiliatesCommissionInfoItem, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244945t(modifier, affiliatesCommissionInfoItem, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m244947v(@NotNull final AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(commissionInfo, "commissionInfo");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1767073075);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(commissionInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1767073075, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.CommissionAndValidityRow (ViewStatsCommission.kt:192)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "viewStatsDetailsCommissionValidity");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m244945t(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), commissionInfo.getAffiliatesCommissionInfo().getCommissionRate().getAffiliatesCommissionInfoItem(), interfaceC3048aMo12172C, 0);
            m244945t(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), commissionInfo.getAffiliatesCommissionInfo().getValidityPeriod().getAffiliatesCommissionInfoItem(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77922j0.m244948w(commissionInfo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m244948w(AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244947v(commissionInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m244949x(final AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-549448032);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(commissionInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-549448032, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.CommissionInfoCard (ViewStatsCommission.kt:76)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(334544079, true, new a(commissionInfo), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "viewStatsDetailsCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77922j0.m244950y(commissionInfo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m244950y(AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244949x(commissionInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m244951z(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-460264350);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-460264350, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.CommissionInfoTitle (ViewStatsCommission.kt:66)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "viewStatsDetailsTitle"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.d.f208128f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77922j0.m244918A(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
