package iw2;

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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import e60.TripsUIItemCardMenu;
import e60.TripsUIItemCardMenuItem;
import g60.TripsUIItemCardMenuItemPriceAlerts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jw2.C38337b0;
import jw2.C38358i0;
import jw2.C38359i1;
import jw2.C38376o0;
import jw2.C38386r1;
import jw2.C38396w0;
import jw2.C38397x;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import tv2.AbstractC74249l0;
import za3.C87004d;
import zz2.C89027h;

/* compiled from: TripsUIItemCardBottomMenu.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a`\u0010\u000e\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aX\u0010\u0011\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aZ\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"", "Le60/o2$a;", "menuItems", "Landroidx/compose/material/f2;", "state", "Lkotlin/Function1;", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "Lkotlin/Function0;", "dismissMenu", "d", "(Ljava/util/List;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "items", PhoneLaunchActivity.TAG, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "h", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Ljava/util/List;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: iw2.d */
/* loaded from: classes2.dex */
public final class C35690d {

    /* compiled from: TripsUIItemCardBottomMenu.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iw2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TripsUIItemCardMenu.Item> f136646d;

        /* renamed from: e */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f136647e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f136648f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<TripsUIItemCardMenu.Item> list, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, Function0<Unit> function0) {
            this.f136646d = list;
            this.f136647e = function1;
            this.f136648f = function0;
        }

        /* renamed from: a */
        public final void m106762a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1393617994, i14, -1, "com.eg.shareduicomponents.trips.tripItems.menu.TripsUIItemCardBottomMenu.<anonymous> (TripsUIItemCardBottomMenu.kt:38)");
            }
            C35690d.m106758f(this.f136646d, this.f136647e, this.f136648f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m106762a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m106756d(@NotNull final List<TripsUIItemCardMenu.Item> menuItems, @NotNull C2738f2 state, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, @NotNull final Function0<Unit> dismissMenu, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C2738f2 c2738f2;
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(dismissMenu, "dismissMenu");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(407919963);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(menuItems) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismissMenu) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2738f2 = state;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(407919963, i15, -1, "com.eg.shareduicomponents.trips.tripItems.menu.TripsUIItemCardBottomMenu (TripsUIItemCardBottomMenu.kt:32)");
            }
            if (state.m10805e() == EnumC2743g2.Expanded) {
                c2738f2 = state;
                C87004d.m273023d(new AbstractC7990d.c(true, C76975c.m241308e(-1393617994, true, new a(menuItems, onResult, dismissMenu), interfaceC3048aMo12172C, 54)), null, c2738f2, true, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3072 | (C2738f2.f14586e << 6) | ((i15 << 3) & 896), 18);
            } else {
                c2738f2 = state;
                dismissMenu.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C2738f2 c2738f22 = c2738f2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iw2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35690d.m106757e(menuItems, c2738f22, onResult, dismissMenu, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m106757e(List list, C2738f2 c2738f2, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106756d(list, c2738f2, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m106758f(@NotNull final List<TripsUIItemCardMenu.Item> items, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, @NotNull final Function0<Unit> dismissMenu, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(dismissMenu, "dismissMenu");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1292074502);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(items) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismissMenu) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1292074502, i15, -1, "com.eg.shareduicomponents.trips.tripItems.menu.TripsUIItemCardBottomMenuContent (TripsUIItemCardBottomMenu.kt:58)");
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
            m106760h(items, onResult, dismissMenu, interfaceC3048aMo12172C, i15 & 1022);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iw2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35690d.m106759g(items, onResult, dismissMenu, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m106759g(List list, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106758f(list, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: h */
    public static final List<Unit> m106760h(@NotNull List<TripsUIItemCardMenu.Item> list, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, @NotNull Function0<Unit> dismissMenu, InterfaceC3048a interfaceC3048a, int i14) {
        Unit unit;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(dismissMenu, "dismissMenu");
        interfaceC3048a.mo12271u(987053472);
        if (C3049b.m12463J()) {
            C3049b.m12472S(987053472, i14, -1, "com.eg.shareduicomponents.trips.tripItems.menu.items (TripsUIItemCardBottomMenu.kt:74)");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            TripsUIItemCardMenuItem tripsUIItemCardMenuItem = ((TripsUIItemCardMenu.Item) it.next()).getTripsUIItemCardMenuItem();
            if (tripsUIItemCardMenuItem.getTripsUIMenuItemLink() != null) {
                interfaceC3048a.mo12271u(-659898660);
                C38359i1.m114762d(tripsUIItemCardMenuItem.getTripsUIMenuItemLink(), null, dismissMenu, interfaceC3048a, i14 & 896, 2);
                interfaceC3048a.mo12262r();
                unit = Unit.f159932a;
            } else if (tripsUIItemCardMenuItem.getTripsUIItemCardMenuItemRemoveItemFromTrip() != null) {
                interfaceC3048a.mo12271u(1018179336);
                C38397x.m114878n(tripsUIItemCardMenuItem.getTripsUIItemCardMenuItemRemoveItemFromTrip(), dismissMenu, onResult, interfaceC3048a, ((i14 >> 3) & 112) | ((i14 << 3) & 896));
                interfaceC3048a.mo12262r();
                unit = Unit.f159932a;
            } else if (tripsUIItemCardMenuItem.getTripsUIItemCardMenuItemChangeDates() != null) {
                interfaceC3048a.mo12271u(-659884002);
                C38337b0.m114717d(tripsUIItemCardMenuItem.getTripsUIItemCardMenuItemChangeDates(), onResult, interfaceC3048a, i14 & 112);
                interfaceC3048a.mo12262r();
                unit = Unit.f159932a;
            } else if (tripsUIItemCardMenuItem.getTripsUIItemCardMenuItemPriceAlerts() != null) {
                interfaceC3048a.mo12271u(-659876631);
                TripsUIItemCardMenuItemPriceAlerts tripsUIItemCardMenuItemPriceAlerts = tripsUIItemCardMenuItem.getTripsUIItemCardMenuItemPriceAlerts();
                interfaceC3048a.mo12271u(-659872105);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: iw2.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35690d.m106761i((Long) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C38358i0.m114754k(tripsUIItemCardMenuItemPriceAlerts, onResult, (Function1) objMo12199O, interfaceC3048a, (i14 & 112) | 384, 0);
                interfaceC3048a.mo12262r();
                unit = Unit.f159932a;
            } else if (tripsUIItemCardMenuItem.getTripsUIItemCardMenuItemUpdateTrip() != null) {
                interfaceC3048a.mo12271u(-659867017);
                C38376o0.m114793d(tripsUIItemCardMenuItem.getTripsUIItemCardMenuItemUpdateTrip(), onResult, dismissMenu, interfaceC3048a, i14 & 1008);
                interfaceC3048a.mo12262r();
                unit = Unit.f159932a;
            } else if (tripsUIItemCardMenuItem.getTripsUIItemCardMenuItemMoveConnectedItem() != null) {
                interfaceC3048a.mo12271u(1019216193);
                C38396w0.m114842m(tripsUIItemCardMenuItem.getTripsUIItemCardMenuItemMoveConnectedItem(), dismissMenu, onResult, interfaceC3048a, ((i14 >> 3) & 112) | ((i14 << 3) & 896));
                interfaceC3048a.mo12262r();
                unit = Unit.f159932a;
            } else if (tripsUIItemCardMenuItem.getTripsUIItemCardMenuViewPackage() != null) {
                interfaceC3048a.mo12271u(-659850486);
                C38386r1.m114814i(tripsUIItemCardMenuItem.getTripsUIItemCardMenuViewPackage(), null, dismissMenu, null, interfaceC3048a, i14 & 896, 10);
                interfaceC3048a.mo12262r();
                unit = Unit.f159932a;
            } else {
                interfaceC3048a.mo12271u(1019619130);
                interfaceC3048a.mo12262r();
                unit = null;
            }
            if (unit != null) {
                arrayList.add(unit);
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: i */
    public static final Map m106761i(Long l14) {
        return C89027h.m279694a(l14);
    }
}
