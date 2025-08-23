package sp1;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.AndroidPopup_androidKt;
import androidx.compose.p019ui.window.C3640n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42767p;
import p396l2.C42768q;
import p658v0.C76975c;
import sp1.C69540r;

/* compiled from: CoachmarkModifier.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\f²\u0006\u000e\u0010\t\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lsp1/h;", "controller", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lsp1/h;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/Modifier;", "Ll2/p;", "target", "Lsp1/f;", "state", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sp1.r */
/* loaded from: classes18.dex */
public final class C69540r {

    /* compiled from: CoachmarkModifier.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sp1.r$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ C69530h f278711d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f278712e;

        /* compiled from: CoachmarkModifier.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: sp1.r$a$a, reason: collision with other inner class name */
        public static final class C90135a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f278713d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90135a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                this.f278713d = function2;
            }

            /* renamed from: a */
            public final void m217186a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1388425380, i14, -1, "com.eg.shareduicomponents.coachmark.coachMark.<anonymous>.<anonymous> (CoachmarkModifier.kt:45)");
                }
                Modifier modifierM6778d = C1882e.m6778d(C3519q2.m15206a(Modifier.INSTANCE, "COACHMARK_CONTENT_TAG"), Color.INSTANCE.m13137g(), null, 2, null);
                Function2<InterfaceC3048a, Integer, Unit> function2 = this.f278713d;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                function2.invoke(interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m217186a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C69530h c69530h, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f278711d = c69530h;
            this.f278712e = function2;
        }

        /* renamed from: i */
        public static final C42767p m217180i(InterfaceC53449i1<C42767p> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* renamed from: k */
        public static final void m217181k(InterfaceC53449i1<C42767p> interfaceC53449i1, C42767p c42767p) {
            interfaceC53449i1.setValue(c42767p);
        }

        /* renamed from: m */
        public static final EnumC69528f m217182m(InterfaceC53426d3<? extends EnumC69528f> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* renamed from: n */
        public static final Unit m217183n(C69530h c69530h) {
            c69530h.m217153c();
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m217184r(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            m217181k(interfaceC53449i1, C42768q.m134839b(C3350x.m14158c(it)));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final Modifier m217185h(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1211292757);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1211292757, i14, -1, "com.eg.shareduicomponents.coachmark.coachMark.<anonymous> (CoachmarkModifier.kt:28)");
            }
            interfaceC3048a.mo12271u(-643106223);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C42767p.INSTANCE.m134837a(), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.f278711d.m217156f(), null, interfaceC3048a, 0, 1);
            EnumC69527e position = this.f278711d.getPosition();
            C42767p c42767pM217180i = m217180i(interfaceC53449i1);
            interfaceC3048a.mo12271u(-643101998);
            boolean zMo12268t = interfaceC3048a.mo12268t(position) | interfaceC3048a.mo12268t(c42767pM217180i);
            C69530h c69530h = this.f278711d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C69526d(m217180i(interfaceC53449i1), c69530h.getPosition());
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            C69526d c69526d = (C69526d) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-643096717);
            if (m217182m(interfaceC53426d3M167615b) == EnumC69528f.f278681e) {
                C3640n c3640n = new C3640n(false, false, this.f278711d.getDismissOnClickOutside(), false, 11, (DefaultConstructorMarker) null);
                interfaceC3048a.mo12271u(-643089517);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f278711d);
                final C69530h c69530h2 = this.f278711d;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: sp1.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69540r.a.m217183n(c69530h2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                AndroidPopup_androidKt.m15491a(c69526d, (Function0) objMo12199O3, c3640n, C76975c.m241308e(1388425380, true, new C90135a(this.f278712e), interfaceC3048a, 54), interfaceC3048a, 3072, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-643079172);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: sp1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69540r.a.m217184r(interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14150a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m217185h(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m217177a(@NotNull Modifier modifier, @NotNull C69530h controller, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(content, "content");
        return C3093f.m12880c(modifier, null, new a(controller, content), 1, null);
    }
}
