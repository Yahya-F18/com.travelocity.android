package kotlin;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import dd3.AbstractC21638a;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;

/* compiled from: LoadingComponent.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.b */
/* loaded from: classes18.dex */
public final class C21822b {

    /* renamed from: a */
    @NotNull
    public static final C21822b f75517a = new C21822b();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f75518b = C76975c.m241306c(-1949449928, false, a.f75519d);

    /* compiled from: LoadingComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dh1.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f75519d = new a();

        /* renamed from: a */
        public final void m64089a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1949449928, i14, -1, "com.eg.shareduicomponents.ComposableSingletons$LoadingComponentKt.lambda-1.<anonymous> (LoadingComponent.kt:28)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048a, i15));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "LOADING_COMPONENT_COLUMN");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C90402k.m64104l(interfaceC3048a, 0);
            C90402k.m64106n(interfaceC3048a, 0);
            C90402k.m64104l(interfaceC3048a, 0);
            EnumC21643f enumC21643f = EnumC21643f.f74848f;
            EnumC21639b enumC21639b = EnumC21639b.f74831e;
            float f14 = Constants.SWIPE_MIN_DISTANCE;
            float f15 = 24;
            AbstractC21638a.SizeValue sizeValue = new AbstractC21638a.SizeValue(C42759h.m134762p(f15), C42759h.m134762p(f14), null);
            int i16 = AbstractC21638a.SizeValue.f74827c;
            C18449p0.m46231a(enumC21643f, enumC21639b, sizeValue, interfaceC3048a, (i16 << 6) | 54, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a, i15)), interfaceC3048a, 0);
            C90402k.m64104l(interfaceC3048a, 0);
            C18449p0.m46231a(enumC21643f, enumC21639b, new AbstractC21638a.SizeValue(C42759h.m134762p(f15), C42759h.m134762p(f14), null), interfaceC3048a, (i16 << 6) | 54, 0);
            C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a, i15)), "loadingColumnSpacer"), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64089a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m64088a() {
        return f75518b;
    }
}
