package ls2;

import android.content.res.Configuration;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53423d0;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ls2.C45147c;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: DisappearedFromScreen.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r²\u0006\u0010\u0010\f\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function0;", "", "disappeared", "b", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/w;", "", "screenHeightInPx", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/w;F)Z", "isVisible", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ls2.c */
/* loaded from: classes2.dex */
public final class C45147c {

    /* compiled from: DisappearedFromScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ls2.c$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f181406d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"ls2/c$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ls2.c$a$a, reason: collision with other inner class name */
        public static final class C89943a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ Function0 f181407a;

            public C89943a(Function0 function0) {
                this.f181407a = function0;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f181407a.invoke();
            }
        }

        public a(Function0<Unit> function0) {
            this.f181406d = function0;
        }

        /* renamed from: i */
        private static final void m142524i(InterfaceC53449i1<Boolean> interfaceC53449i1, Boolean bool) {
            interfaceC53449i1.setValue(bool);
        }

        /* renamed from: k */
        public static final InterfaceC53418c0 m142525k(Function0 function0, C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            return new C89943a(function0);
        }

        /* renamed from: m */
        public static final Unit m142526m(InterfaceC42755d interfaceC42755d, Configuration configuration, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            m142524i(interfaceC53449i1, Boolean.valueOf(C45147c.m142521c(it, interfaceC42755d.mo6765w1(C42759h.m134762p(configuration.screenHeightDp)))));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final Modifier m142527h(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1484988820);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1484988820, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.utils.composables.modifier.disappearedFromScreen.<anonymous> (DisappearedFromScreen.kt:23)");
            }
            interfaceC3048a.mo12271u(1940907316);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            final Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(1940912418);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f181406d);
            final Function0<Unit> function0 = this.f181406d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ls2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45147c.a.m142525k(function0, (C53423d0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O2, interfaceC3048a, 6);
            interfaceC3048a.mo12271u(1940917102);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12203Q(configuration);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ls2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45147c.a.m142526m(interfaceC42755d, configuration, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14150a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m142527h(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m142520b(@NotNull Modifier modifier, @NotNull Function0<Unit> disappeared) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(disappeared, "disappeared");
        return C3093f.m12880c(modifier, null, new a(disappeared), 1, null);
    }

    /* renamed from: c */
    public static final boolean m142521c(InterfaceC3348w interfaceC3348w, float f14) {
        return interfaceC3348w.isAttached() && C21061g.m61897n(C3350x.m14162g(interfaceC3348w)) + ((float) 100) <= f14;
    }
}
