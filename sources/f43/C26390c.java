package f43;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p658v0.C76975c;
import pc3.EnumC59867a;

/* compiled from: EGProfileMessagingCardComposable.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lf43/a;", "viewModel", "", "b", "(Lf43/a;Landroidx/compose/runtime/a;I)V", "egcomponents_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f43.c */
/* loaded from: classes3.dex */
public final class C26390c {

    /* compiled from: EGProfileMessagingCardComposable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: f43.c$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGProfileMessagingCardAttributes f96185d;

        public a(EGProfileMessagingCardAttributes eGProfileMessagingCardAttributes) {
            this.f96185d = eGProfileMessagingCardAttributes;
        }

        /* renamed from: a */
        public final void m78492a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1611934751, i14, -1, "com.egcomponents.profilemessagingcard.ProfileMessagingCard.<anonymous> (EGProfileMessagingCardComposable.kt:25)");
            }
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7424e = c2008g.m7424e();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion.m12809l();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7349l = C1998d1.m7349l(C2043r1.m7573h(companion2, 0.0f, 1, null), C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048a2, 0), C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048a2, 0));
            EGProfileMessagingCardAttributes eGProfileMessagingCardAttributes = this.f96185d;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12809l, interfaceC3048a2, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7349l);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            DrawableResource.ResIdHolder icon = eGProfileMessagingCardAttributes.getIcon();
            interfaceC3048a2.mo12271u(259315481);
            if (icon != null) {
                C18470y.m46500a(icon.getId(), EnumC59867a.f237977h, C1998d1.m7349l(companion2, C71327f.m223050a(C18515R.dimen.spacing__zero, interfaceC3048a2, 0), C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048a2, 0)), "", null, interfaceC3048a, 3120, 16);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM7348k = C1998d1.m7348k(InterfaceC2035o1.m7538e(c2038p1, C2043r1.m7573h(companion2, 0.0f, 1, null), 1.0f, false, 2, null), C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048a2, 0));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a2, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String heading = eGProfileMessagingCardAttributes.getHeading();
            interfaceC3048a2.mo12271u(118996704);
            if (heading != null) {
                C18465v0.m46468a(heading, new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
            }
            interfaceC3048a2.mo12262r();
            List<CharSequence> listM78488c = eGProfileMessagingCardAttributes.m78488c();
            interfaceC3048a2.mo12271u(119005289);
            if (listM78488c != null) {
                interfaceC3048a2.mo12271u(119006289);
                Iterator<T> it4 = listM78488c.iterator();
                while (it4.hasNext()) {
                    C18465v0.m46468a(((CharSequence) it4.next()).toString(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m78492a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m78490b(@NotNull final EGProfileMessagingCardAttributes viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1186092835);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1186092835, i15, -1, "com.egcomponents.profilemessagingcard.ProfileMessagingCard (EGProfileMessagingCardComposable.kt:20)");
            }
            C18436j.m46020j(false, null, null, null, null, false, false, false, null, null, C76975c.m241308e(1611934751, true, new a(viewModel), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6, 6, 1022);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f43.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26390c.m78491c(viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m78491c(EGProfileMessagingCardAttributes eGProfileMessagingCardAttributes, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78490b(eGProfileMessagingCardAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
