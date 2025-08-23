package ph3;

import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ih3.CarsDeepLinkParam;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mh3.CarsSearchFormParser;
import nh3.C55155a;
import nh3.EnumC55158d;
import oh3.AbstractC57503a;
import oh3.C57505c;
import oh3.SearchFormsState;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import ph3.C60082k;
import rh3.C65467a;

/* compiled from: SearchFormsApp.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m122960d2 = {"Lrh3/a;", "viewModel", "", "b", "(Lrh3/a;Landroidx/compose/runtime/a;I)V", "Loh3/b;", "searchState", "search-entry_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ph3.k */
/* loaded from: classes7.dex */
public final class C60082k {

    /* compiled from: SearchFormsApp.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ph3.k$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C57505c f238875d;

        /* renamed from: e */
        public final /* synthetic */ C65467a f238876e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<SearchFormsState> f238877f;

        /* compiled from: SearchFormsApp.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ph3.k$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90046a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f238878a;

            static {
                int[] iArr = new int[EnumC55158d.values().length];
                try {
                    iArr[EnumC55158d.f218311d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC55158d.f218312e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC55158d.f218313f.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f238878a = iArr;
            }
        }

        public a(C57505c c57505c, C65467a c65467a, InterfaceC53426d3<SearchFormsState> interfaceC53426d3) {
            this.f238875d = c57505c;
            this.f238876e = c65467a;
            this.f238877f = interfaceC53426d3;
        }

        /* renamed from: h */
        public static final Unit m187621h(C57505c c57505c, CarsDeepLinkParam it) {
            Intrinsics.checkNotNullParameter(it, "it");
            c57505c.m179662b(new AbstractC57503a.UpdateCarsDeepLinkParam(it));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m187622g(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(padding) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1266214797, i14, -1, "com.experiences.searchentry.containers.searchform.ui.SearchFormsApp.<anonymous> (SearchFormsApp.kt:22)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), padding);
            final C57505c c57505c = this.f238875d;
            C65467a c65467a = this.f238876e;
            InterfaceC53426d3<SearchFormsState> interfaceC53426d3 = this.f238877f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i15 = C90046a.f238878a[C60082k.m187617c(interfaceC53426d3).getRoute().ordinal()];
            if (i15 == 1) {
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12271u(1371320764);
                C60077f.m187613b(c57505c, interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            } else if (i15 == 2) {
                interfaceC3048a.mo12271u(1371473005);
                CarsSearchFormParser c52264bM171639a = c65467a.getSearchFormDeepLinkRouter().getCarsSearchFormParser();
                C55155a c55155aM204794o3 = c65467a.getCarsRouter();
                CarsDeepLinkParam carsDeepLinkParam = C60082k.m187617c(interfaceC53426d3).getCarsDeepLinkParam();
                interfaceC3048a.mo12271u(459892321);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(c57505c);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ph3.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C60082k.a.m187621h(c57505c, (CarsDeepLinkParam) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C60075d.m187605b(c55155aM204794o3, carsDeepLinkParam, (Function1) objMo12199O, c52264bM171639a, interfaceC3048a, 0);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12262r();
            } else {
                if (i15 != 3) {
                    interfaceC3048a.mo12271u(459876123);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1372053201);
                C60084m.m187624b(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m187622g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m187616b(@NotNull final C65467a viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-6358261);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-6358261, i15, -1, "com.experiences.searchentry.containers.searchform.ui.SearchFormsApp (SearchFormsApp.kt:18)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C1995c2.m7304b(Modifier.INSTANCE), null, null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(1266214797, true, new a(viewModel.getStateRepository(), viewModel, C53493s2.m167615b(viewModel.getStateRepository().m179661a(), null, interfaceC3048aMo12172C, 0, 1)), interfaceC3048aMo12172C, 54), interfaceC3048a2, 0, 12582912, 131070);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph3.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60082k.m187618d(viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final SearchFormsState m187617c(InterfaceC53426d3<SearchFormsState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: d */
    public static final Unit m187618d(C65467a c65467a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187616b(c65467a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
