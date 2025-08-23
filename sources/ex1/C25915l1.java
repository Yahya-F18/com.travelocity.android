package ex1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ax1.DealsUnavailableCardData;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import qq1.C62919e0;

/* compiled from: DealsUnavailableCard.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lax1/v;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lax1/v;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ex1.l1 */
/* loaded from: classes18.dex */
public final class C25915l1 {

    /* compiled from: DealsUnavailableCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ex1.l1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DealsUnavailableCardData f93839d;

        public a(DealsUnavailableCardData dealsUnavailableCardData) {
            this.f93839d = dealsUnavailableCardData;
        }

        /* renamed from: a */
        public final void m76765a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1343028716, i14, -1, "com.eg.shareduicomponents.dealdiscovery.listings.presentation.composbles.DealsUnavailableCard.<anonymous> (DealsUnavailableCard.kt:25)");
            }
            C62919e0.m195855b(C1998d1.m7348k(C3519q2.m15206a(Modifier.INSTANCE, "DealUnavailabilityLabel"), C18518c.f60317a.m48240Q5(interfaceC3048a, C18518c.f60318b)), this.f93839d.getDealsUnavailableLabel(), 0, 0, 0, interfaceC3048a, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m76765a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m76763b(@org.jetbrains.annotations.NotNull final ax1.DealsUnavailableCardData r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            r0 = r21
            r1 = r24
            r2 = r25
            java.lang.String r3 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            r3 = -1960422256(0xffffffff8b265490, float:-3.2034055E-32)
            r4 = r23
            androidx.compose.runtime.a r7 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L1b
            r4 = r1 | 6
            goto L2b
        L1b:
            r4 = r1 & 6
            if (r4 != 0) goto L2a
            boolean r4 = r7.mo12268t(r0)
            if (r4 == 0) goto L27
            r4 = 4
            goto L28
        L27:
            r4 = 2
        L28:
            r4 = r4 | r1
            goto L2b
        L2a:
            r4 = r1
        L2b:
            r5 = r2 & 2
            if (r5 == 0) goto L34
            r4 = r4 | 48
        L31:
            r6 = r22
            goto L46
        L34:
            r6 = r1 & 48
            if (r6 != 0) goto L31
            r6 = r22
            boolean r8 = r7.mo12268t(r6)
            if (r8 == 0) goto L43
            r8 = 32
            goto L45
        L43:
            r8 = 16
        L45:
            r4 = r4 | r8
        L46:
            r8 = r4 & 19
            r9 = 18
            if (r8 != r9) goto L57
            boolean r8 = r7.mo12229d()
            if (r8 != 0) goto L53
            goto L57
        L53:
            r7.mo12256p()
            goto Lb3
        L57:
            if (r5 == 0) goto L5d
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
            r10 = r5
            goto L5e
        L5d:
            r10 = r6
        L5e:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L6a
            r5 = -1
            java.lang.String r6 = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.composbles.DealsUnavailableCard (DealsUnavailableCard.kt:19)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r5, r6)
        L6a:
            sb3.a r11 = new sb3.a
            sb3.d r12 = new sb3.d
            ex1.l1$a r3 = new ex1.l1$a
            r3.<init>(r0)
            r4 = 54
            r5 = -1343028716(0xffffffffaff30214, float:-4.420292E-10)
            r6 = 1
            v0.a r15 = p658v0.C76975c.m241308e(r5, r6, r3, r7, r4)
            r16 = 2
            r17 = 0
            r13 = 0
            r14 = 0
            r12.<init>(r13, r14, r15, r16, r17)
            sb3.c r16 = sb3.EnumC68178c.f272728e
            r19 = 110(0x6e, float:1.54E-43)
            r20 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r3 = 0
            r4 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.C2043r1.m7573h(r10, r3, r6, r4)
            java.lang.String r4 = "DealUnavailableCard"
            androidx.compose.ui.Modifier r5 = androidx.compose.p019ui.platform.C3519q2.m15206a(r3, r4)
            int r8 = sb3.EGDSCardAttributes.f272704i
            r9 = 4
            r6 = 0
            r4 = r11
            com.expediagroup.egds.components.core.composables.C18436j.m46018h(r4, r5, r6, r7, r8, r9)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto Lb2
            androidx.compose.runtime.C3049b.m12471R()
        Lb2:
            r6 = r10
        Lb3:
            n0.i2 r3 = r7.mo12181F()
            if (r3 == 0) goto Lc1
            ex1.k1 r4 = new ex1.k1
            r4.<init>()
            r3.mo12535a(r4)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ex1.C25915l1.m76763b(ax1.v, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m76764c(DealsUnavailableCardData dealsUnavailableCardData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76763b(dealsUnavailableCardData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
