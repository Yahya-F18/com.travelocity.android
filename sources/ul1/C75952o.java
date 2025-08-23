package ul1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p061cj.BookingServicingOriginalBookingPriceDetailsQuery;
import p396l2.EnumC42771t;

/* compiled from: OriginalBookingAmountCardLoaded.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcj/o$d;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lcj/o$d;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ul1.o */
/* loaded from: classes18.dex */
public final class C75952o {

    /* compiled from: OriginalBookingAmountCardLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ul1.o$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingOriginalBookingPriceDetailsQuery.OriginalBookingPriceDetails f307762d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f307763e;

        public a(BookingServicingOriginalBookingPriceDetailsQuery.OriginalBookingPriceDetails originalBookingPriceDetails, Modifier modifier) {
            this.f307762d = originalBookingPriceDetails;
            this.f307763e = modifier;
        }

        /* renamed from: a */
        public final void m237962a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(paddingValues) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(720193907, i14, -1, "com.eg.shareduicomponents.bookingservicing.originalbookingamount.OriginalBookingAmountCardLoaded.<anonymous> (OriginalBookingAmountCardLoaded.kt:23)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(C1998d1.m7350m(Modifier.INSTANCE, paddingValues.mo7410b(EnumC42771t.Ltr), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, paddingValues.getBottom(), 7, null), 0.0f, 1, null);
            BookingServicingOriginalBookingPriceDetailsQuery.OriginalBookingPriceDetails originalBookingPriceDetails = this.f307762d;
            Modifier modifier = this.f307763e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(1362710479);
            if (originalBookingPriceDetails == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                C75944g.m237942r(originalBookingPriceDetails.getBookingServicingPriceDetailsFragment(), modifier, false, interfaceC3048a2, 0, 4);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m237962a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237960b(final p061cj.BookingServicingOriginalBookingPriceDetailsQuery.OriginalBookingPriceDetails r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            r0 = r20
            r1 = r23
            r2 = r24
            r3 = 1219279477(0x48acba75, float:353747.66)
            r4 = r22
            androidx.compose.runtime.a r15 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L16
            r4 = r1 | 6
            goto L26
        L16:
            r4 = r1 & 6
            if (r4 != 0) goto L25
            boolean r4 = r15.mo12203Q(r0)
            if (r4 == 0) goto L22
            r4 = 4
            goto L23
        L22:
            r4 = 2
        L23:
            r4 = r4 | r1
            goto L26
        L25:
            r4 = r1
        L26:
            r5 = r2 & 2
            if (r5 == 0) goto L2f
            r4 = r4 | 48
        L2c:
            r6 = r21
            goto L41
        L2f:
            r6 = r1 & 48
            if (r6 != 0) goto L2c
            r6 = r21
            boolean r7 = r15.mo12268t(r6)
            if (r7 == 0) goto L3e
            r7 = 32
            goto L40
        L3e:
            r7 = 16
        L40:
            r4 = r4 | r7
        L41:
            r7 = r4 & 19
            r8 = 18
            if (r7 != r8) goto L53
            boolean r7 = r15.mo12229d()
            if (r7 != 0) goto L4e
            goto L53
        L4e:
            r15.mo12256p()
            r3 = r6
            goto La0
        L53:
            if (r5 == 0) goto L58
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L59
        L58:
            r5 = r6
        L59:
            boolean r6 = androidx.compose.runtime.C3049b.m12463J()
            if (r6 == 0) goto L65
            r6 = -1
            java.lang.String r7 = "com.eg.shareduicomponents.bookingservicing.originalbookingamount.OriginalBookingAmountCardLoaded (OriginalBookingAmountCardLoaded.kt:16)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r6, r7)
        L65:
            r3 = 0
            r4 = 0
            r6 = 1
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.C2043r1.m7573h(r5, r3, r6, r4)
            java.lang.String r4 = "OriginalBookingAmountCardLoaded"
            androidx.compose.ui.Modifier r3 = androidx.compose.p019ui.platform.C3519q2.m15206a(r3, r4)
            ul1.o$a r4 = new ul1.o$a
            r4.<init>(r0, r5)
            r7 = 54
            r8 = 720193907(0x2aed4973, float:4.2150623E-13)
            v0.a r14 = p658v0.C76975c.m241308e(r8, r6, r4, r15, r7)
            r17 = 6
            r18 = 1020(0x3fc, float:1.43E-42)
            r4 = 1
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r16 = 6
            r19 = r5
            r5 = r3
            r3 = r19
            com.expediagroup.egds.components.core.composables.C18436j.m46020j(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto La0
            androidx.compose.runtime.C3049b.m12471R()
        La0:
            n0.i2 r4 = r15.mo12181F()
            if (r4 == 0) goto Lae
            ul1.n r5 = new ul1.n
            r5.<init>()
            r4.mo12535a(r5)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ul1.C75952o.m237960b(cj.o$d, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m237961c(BookingServicingOriginalBookingPriceDetailsQuery.OriginalBookingPriceDetails originalBookingPriceDetails, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237960b(originalBookingPriceDetails, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
