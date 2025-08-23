package vt2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C20475j;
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
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import za3.C87004d;

/* compiled from: TripsUIBottomMenu.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a3\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\t\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/material/f2;", "state", "Lkotlin/Function1;", "Lcq1/j;", "", "actionContent", "bottomSheetDialogHelper", "e", "(Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function3;Lcq1/j;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function3;Lcq1/j;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vt2.c */
/* loaded from: classes2.dex */
public final class C78324c {

    /* compiled from: TripsUIBottomMenu.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vt2.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<C20475j, InterfaceC3048a, Integer, Unit> f320842d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f320843e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function3<? super C20475j, ? super InterfaceC3048a, ? super Integer, Unit> function3, C20475j c20475j) {
            this.f320842d = function3;
            this.f320843e = c20475j;
        }

        /* renamed from: a */
        public final void m246034a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(978090729, i14, -1, "com.eg.shareduicomponents.trips.common.menu.TripsUIBottomMenu.<anonymous> (TripsUIBottomMenu.kt:25)");
            }
            C78324c.m246029c(this.f320842d, this.f320843e, interfaceC3048a, C20475j.f70343e << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246034a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m246029c(final Function3<? super C20475j, ? super InterfaceC3048a, ? super Integer, Unit> function3, final C20475j c20475j, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(3362679);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(3362679, i15, -1, "com.eg.shareduicomponents.trips.common.menu.BottomSheetContent (TripsUIBottomMenu.kt:39)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            function3.invoke(c20475j, interfaceC3048aMo12172C, Integer.valueOf(C20475j.f70343e | ((i15 >> 3) & 14) | ((i15 << 3) & 112)));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vt2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78324c.m246030d(function3, c20475j, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m246030d(Function3 function3, C20475j c20475j, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246029c(function3, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m246031e(@NotNull C2738f2 state, @NotNull final Function3<? super C20475j, ? super InterfaceC3048a, ? super Integer, Unit> actionContent, @NotNull final C20475j bottomSheetDialogHelper, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C2738f2 c2738f2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(actionContent, "actionContent");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1515338610);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2738f2 = state;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1515338610, i15, -1, "com.eg.shareduicomponents.trips.common.menu.TripsUIBottomMenu (TripsUIBottomMenu.kt:20)");
            }
            if (state.m10805e() == EnumC2743g2.Expanded) {
                c2738f2 = state;
                C87004d.m273023d(new AbstractC7990d.c(true, C76975c.m241308e(978090729, true, new a(actionContent, bottomSheetDialogHelper), interfaceC3048aMo12172C, 54)), null, c2738f2, true, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3072 | (C2738f2.f14586e << 6) | ((i15 << 6) & 896), 18);
            } else {
                c2738f2 = state;
                bottomSheetDialogHelper.m59708g();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vt2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78324c.m246032f(c2738f2, actionContent, bottomSheetDialogHelper, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m246032f(C2738f2 c2738f2, Function3 function3, C20475j c20475j, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246031e(c2738f2, function3, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
