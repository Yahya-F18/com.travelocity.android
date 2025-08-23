package c92;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechButtonFragment;
import p390ku.InsurtechNudgeRejectedCollapsedView;
import p658v0.C76975c;
import y82.C85068u;

/* compiled from: InsuranceParityNudgeRejectedView.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a1\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lku/j4;", "insurtechNudgeRejectedCollapsedView", "Lkotlin/Function0;", "", "onReconsider", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lku/j4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "i", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c92.f */
/* loaded from: classes19.dex */
public final class C7674f {

    /* compiled from: InsuranceParityNudgeRejectedView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c92.f$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechNudgeRejectedCollapsedView f39441d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f39442e;

        /* compiled from: InsuranceParityNudgeRejectedView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: c92.f$a$a, reason: collision with other inner class name */
        public static final class C89349a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InsurtechNudgeRejectedCollapsedView f39443d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f39444e;

            public C89349a(InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView, Function0<Unit> function0) {
                this.f39443d = insurtechNudgeRejectedCollapsedView;
                this.f39444e = function0;
            }

            /* renamed from: a */
            public final void m31885a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(681029071, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsuranceParityNudgeRejectedView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InsuranceParityNudgeRejectedView.kt:42)");
                }
                C7674f.m31879i(null, this.f39443d, this.f39444e, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m31885a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView, Function0<Unit> function0) {
            this.f39441d = insurtechNudgeRejectedCollapsedView;
            this.f39442e = function0;
        }

        /* renamed from: a */
        public final void m31884a(InterfaceC2006f1 paddingValue, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(paddingValue, "paddingValue");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(paddingValue) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(847264979, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsuranceParityNudgeRejectedView.<anonymous> (InsuranceParityNudgeRejectedView.kt:30)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7348k = C1998d1.m7348k(C1998d1.m7347j(C2043r1.m7573h(C3519q2.m15206a(companion, "Checkout nudge no view"), 0.0f, 1, null), paddingValue), C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
            InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView = this.f39441d;
            Function0<Unit> function0 = this.f39442e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InsurtechNudgeRejectedCollapsedView.Heading heading = insurtechNudgeRejectedCollapsedView.getHeading();
            interfaceC3048a.mo12271u(-1113850640);
            if (heading == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                C7706l1.m31923b(heading.getInsurtechModuleHeading(), C2043r1.m7573h(companion, 0.0f, 1, null), C76975c.m241308e(681029071, true, new C89349a(insurtechNudgeRejectedCollapsedView, function0), interfaceC3048a, 54), interfaceC3048a2, 432, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m31884a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m31876f(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final p390ku.InsurtechNudgeRejectedCollapsedView r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7674f.m31876f(androidx.compose.ui.Modifier, ku.j4, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m31877g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m31878h(Modifier modifier, InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31876f(modifier, insurtechNudgeRejectedCollapsedView, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m31879i(Modifier modifier, final InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1002548087);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(insurtechNudgeRejectedCollapsedView) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(1443164255);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: c92.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C7674f.m31880j();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1002548087, i16, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechRejectionAction (InsuranceParityNudgeRejectedView.kt:58)");
            }
            InsurtechNudgeRejectedCollapsedView.Action action = insurtechNudgeRejectedCollapsedView.getAction();
            if (action != null) {
                interfaceC3048aMo12172C.mo12271u(1443167997);
                InsurtechButtonFragment insurtechButtonFragment = action.getInsurtechButtonFragment();
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-997447223);
                boolean z14 = (i16 & 896) == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: c92.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C7674f.m31881k(function0, (InsurtechActionFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C85068u.m267484g(insurtechButtonFragment, modifier3, false, false, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i16 << 3) & 112, 12);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        final Function0<Unit> function02 = function0;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7674f.m31882l(modifier2, insurtechNudgeRejectedCollapsedView, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m31880j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m31881k(Function0 function0, InsurtechActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m31882l(Modifier modifier, InsurtechNudgeRejectedCollapsedView insurtechNudgeRejectedCollapsedView, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m31879i(modifier, insurtechNudgeRejectedCollapsedView, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
