package lo1;

import android.content.Context;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18437j0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import ke.Mark;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p513pi.PaymentOptionsLogoList;
import p658v0.C76975c;
import s72.C68036l;
import yc3.AbstractC85217a;
import yc3.AbstractC85220d;
import yc3.EGDSPaymentTypeAttributes;

/* compiled from: PaymentLogoList.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lpi/q4;", "logoList", "", "", "filterFopList", "", "b", "(Lpi/q4;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lo1.g0 */
/* loaded from: classes18.dex */
public final class C44455g0 {

    /* compiled from: PaymentLogoList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lo1.g0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<PaymentOptionsLogoList.PaymentLogo> f178478d;

        /* renamed from: e */
        public final /* synthetic */ Context f178479e;

        /* compiled from: PaymentLogoList.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: lo1.g0$a$a, reason: collision with other inner class name */
        public static final class C89940a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<PaymentOptionsLogoList.PaymentLogo> f178480d;

            /* renamed from: e */
            public final /* synthetic */ Context f178481e;

            public C89940a(List<PaymentOptionsLogoList.PaymentLogo> list, Context context) {
                this.f178480d = list;
                this.f178481e = context;
            }

            /* renamed from: a */
            public final void m139913a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1066064364, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentOptionsLogoList.<anonymous>.<anonymous> (PaymentLogoList.kt:37)");
                }
                List<PaymentOptionsLogoList.PaymentLogo> list = this.f178480d;
                Context context = this.f178481e;
                for (PaymentOptionsLogoList.PaymentLogo paymentLogo : list) {
                    if (paymentLogo.getPaymentTypeLogo().getMark() != null) {
                        interfaceC3048a.mo12271u(-2130147056);
                        Mark mark = paymentLogo.getPaymentTypeLogo().getMark().getMark();
                        C18437j0.m46038b(new EGDSPaymentTypeAttributes(mark.getDescription(), new AbstractC85217a.b(AbstractC85220d.b.f350840b), C68036l.m213517a(context, mark.getToken())), C3519q2.m15206a(Modifier.INSTANCE, "PaymentLogo"), interfaceC3048a, 48, 0);
                        interfaceC3048a.mo12262r();
                    } else if (paymentLogo.getPaymentTypeLogo().getIcon() != null) {
                        interfaceC3048a.mo12271u(-2129409256);
                        Icon icon = paymentLogo.getPaymentTypeLogo().getIcon().getIcon();
                        C18437j0.m46038b(new EGDSPaymentTypeAttributes(icon.getDescription(), new AbstractC85217a.a(AbstractC85220d.b.f350840b), C68036l.m213517a(context, icon.getToken())), null, interfaceC3048a, 0, 2);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-2128811514);
                        interfaceC3048a.mo12262r();
                    }
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
                m139913a(interfaceC2022k0, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(List<PaymentOptionsLogoList.PaymentLogo> list, Context context) {
            this.f178478d = list;
            this.f178479e = context;
        }

        /* renamed from: a */
        public final void m139912a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1983668871, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentOptionsLogoList.<anonymous> (PaymentLogoList.kt:32)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PaymentOptionsLogoList");
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C1997d0.m7318a(modifierM15206a, c2008g.m7434o(c18518c.m48112A5(interfaceC3048a, i15)), c2008g.m7434o(c18518c.m48112A5(interfaceC3048a, i15)), 0, 0, null, C76975c.m241308e(1066064364, true, new C89940a(this.f178478d, this.f178479e), interfaceC3048a, 54), interfaceC3048a, 1572870, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m139912a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m139910b(@org.jetbrains.annotations.NotNull final p513pi.PaymentOptionsLogoList r6, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r7, androidx.compose.runtime.InterfaceC3048a r8, final int r9) {
        /*
            java.lang.String r0 = "logoList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "filterFopList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = -2039915065(0xffffffff86695dc7, float:-4.3891326E-35)
            androidx.compose.runtime.a r8 = r8.mo12172C(r0)
            r1 = r9 & 6
            if (r1 != 0) goto L20
            boolean r1 = r8.mo12203Q(r6)
            if (r1 == 0) goto L1d
            r1 = 4
            goto L1e
        L1d:
            r1 = 2
        L1e:
            r1 = r1 | r9
            goto L21
        L20:
            r1 = r9
        L21:
            r2 = r9 & 48
            if (r2 != 0) goto L31
            boolean r2 = r8.mo12203Q(r7)
            if (r2 == 0) goto L2e
            r2 = 32
            goto L30
        L2e:
            r2 = 16
        L30:
            r1 = r1 | r2
        L31:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L43
            boolean r2 = r8.mo12229d()
            if (r2 != 0) goto L3e
            goto L43
        L3e:
            r8.mo12256p()
            goto Ld6
        L43:
            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
            if (r2 == 0) goto L4f
            r2 = -1
            java.lang.String r3 = "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentOptionsLogoList (PaymentLogoList.kt:26)"
            androidx.compose.runtime.C3049b.m12472S(r0, r1, r2, r3)
        L4f:
            n0.u1 r0 = androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt.m14820g()
            java.lang.Object r0 = r8.mo12231e(r0)
            android.content.Context r0 = (android.content.Context) r0
            r1 = 753890172(0x2cef737c, float:6.80561E-12)
            r8.mo12271u(r1)
            boolean r1 = r8.mo12268t(r6)
            java.lang.Object r2 = r8.mo12199O()
            if (r1 != 0) goto L71
            androidx.compose.runtime.a$a r1 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r1 = r1.m12453a()
            if (r2 != r1) goto La5
        L71:
            java.util.List r1 = r6.m187983a()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L80:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto La2
            java.lang.Object r3 = r1.next()
            r4 = r3
            pi.q4$a r4 = (p513pi.PaymentOptionsLogoList.PaymentLogo) r4
            r5 = r7
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            pi.g5 r4 = r4.getPaymentTypeLogo()
            java.lang.String r4 = r4.getPaymentMethod()
            boolean r4 = kotlin.collections.CollectionsKt.m123339k0(r5, r4)
            if (r4 != 0) goto L80
            r2.add(r3)
            goto L80
        La2:
            r8.mo12187I(r2)
        La5:
            java.util.List r2 = (java.util.List) r2
            r8.mo12262r()
            n0.u1 r1 = db3.C21585p.m63423d()
            r3 = 0
            db3.c r3 = db3.C21575f.m63406e(r8, r3)
            n0.v1 r1 = r1.m167645d(r3)
            lo1.g0$a r3 = new lo1.g0$a
            r3.<init>(r2, r0)
            r0 = 54
            r2 = 1983668871(0x763c6287, float:9.552248E32)
            r4 = 1
            v0.a r0 = p658v0.C76975c.m241308e(r2, r4, r3, r8, r0)
            int r2 = kotlin.C53504v1.f214261i
            r2 = r2 | 48
            kotlin.C53482q.m167585a(r1, r0, r8, r2)
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto Ld6
            androidx.compose.runtime.C3049b.m12471R()
        Ld6:
            n0.i2 r8 = r8.mo12181F()
            if (r8 == 0) goto Le4
            lo1.f0 r0 = new lo1.f0
            r0.<init>()
            r8.mo12535a(r0)
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lo1.C44455g0.m139910b(pi.q4, java.util.List, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: c */
    public static final Unit m139911c(PaymentOptionsLogoList paymentOptionsLogoList, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139910b(paymentOptionsLogoList, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
