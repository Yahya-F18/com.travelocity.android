package kotlin;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C66045p;
import kotlin.C90423g0;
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
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import re.IconFragment;
import re.UiGraphicFragment;
import rz2.C66903q;
import s72.C68042r;
import t50.TripsUIOpenMenuFragment;
import t50.TripsUIOpenMenuItemFragment;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vt2.C78324c;
import vt2.C78328g;
import x50.TripsUIMenuItem;

/* compiled from: TripUIBottomMenu.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcq1/j;", "bottomSheetDialogHelper", "", "Lt50/n3$a;", "menuItems", "Lt50/n3$c;", "openMenuAnalytics", "Lkotlin/Function1;", "Lt50/s3$a;", "", "onMenuItemClick", "d", "(Lcq1/j;Ljava/util/List;Lt50/n3$c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lt50/n3;", "tripsUIOpenMenu", "g", "(Lcq1/j;Lt50/n3;Lkotlin/jvm/functions/Function1;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ru2.p */
/* loaded from: classes2.dex */
public final class C66045p {

    /* compiled from: TripUIBottomMenu.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ru2.p$a */
    public static final class a implements Function3<C20475j, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TripsUIOpenMenuFragment.Item> f265261d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TripsUIOpenMenuItemFragment.Action, Unit> f265262e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<TripsUIOpenMenuFragment.Item> list, Function1<? super TripsUIOpenMenuItemFragment.Action, Unit> function1) {
            this.f265261d = list;
            this.f265262e = function1;
        }

        /* renamed from: h */
        public static final Unit m207196h(Function1 function1, TripsUIOpenMenuItemFragment.Action action) {
            function1.invoke(action);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m207197g(C20475j it, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            TripsUIMenuItem tripsUIMenuItem;
            TripsUIMenuItem.Graphic graphic;
            UiGraphicFragment uiGraphicFragment;
            UiGraphicFragment.OnIcon onIcon;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1073056772, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.common.TripUIBottomMenu.<anonymous> (TripUIBottomMenu.kt:32)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), "TripUIBottomMenu");
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            List<TripsUIOpenMenuFragment.Item> list = this.f265261d;
            final Function1<TripsUIOpenMenuItemFragment.Action, Unit> function1 = this.f265262e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(1409172061);
            interfaceC3048a.mo12271u(1409173314);
            for (TripsUIOpenMenuFragment.Item item : list) {
                final TripsUIOpenMenuItemFragment.Action action = item.getTripsUIOpenMenuItemFragment().getAction();
                TripsUIOpenMenuItemFragment.Item item2 = item.getTripsUIOpenMenuItemFragment().getItem();
                IconFragment iconFragment = (item2 == null || (tripsUIMenuItem = item2.getTripsUIMenuItem()) == null || (graphic = tripsUIMenuItem.getGraphic()) == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) ? null : onIcon.getIconFragment();
                TripsUIOpenMenuItemFragment.Item item3 = item.getTripsUIOpenMenuItemFragment().getItem();
                TripsUIMenuItem tripsUIMenuItem2 = item3 != null ? item3.getTripsUIMenuItem() : null;
                interfaceC3048a.mo12271u(1409186870);
                if (tripsUIMenuItem2 == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    String title = tripsUIMenuItem2.getTitle();
                    String accessibility = tripsUIMenuItem2.getAccessibility();
                    if (accessibility == null) {
                        accessibility = tripsUIMenuItem2.getTitle();
                    }
                    String str = accessibility;
                    interfaceC3048a.mo12271u(-15441251);
                    boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(action);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: ru2.o
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C66045p.a.m207196h(function1, action);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a2 = interfaceC3048a;
                    C78328g.m246038d(title, str, iconFragment, (Function0) objMo12199O, interfaceC3048a2, 0, 0);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a = interfaceC3048a2;
            }
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a;
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C20475j c20475j, InterfaceC3048a interfaceC3048a, Integer num) {
            m207197g(c20475j, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripUIBottomMenu.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ru2.p$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20475j f265263d;

        /* renamed from: e */
        public final /* synthetic */ TripsUIOpenMenuFragment f265264e;

        /* renamed from: f */
        public final /* synthetic */ Function1<TripsUIOpenMenuItemFragment.Action, Unit> f265265f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(C20475j c20475j, TripsUIOpenMenuFragment tripsUIOpenMenuFragment, Function1<? super TripsUIOpenMenuItemFragment.Action, Unit> function1) {
            this.f265263d = c20475j;
            this.f265264e = tripsUIOpenMenuFragment;
            this.f265265f = function1;
        }

        /* renamed from: h */
        public static final Unit m207199h(C20475j c20475j, Function1 function1, TripsUIOpenMenuItemFragment.Action it) {
            Intrinsics.checkNotNullParameter(it, "it");
            c20475j.m59708g();
            function1.invoke(it);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m207200g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1942678292, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.common.openTripsUiMenu.<anonymous>.<anonymous> (TripUIBottomMenu.kt:74)");
            }
            C20475j c20475j = this.f265263d;
            List<TripsUIOpenMenuFragment.Item> listM223918a = this.f265264e.m223918a();
            TripsUIOpenMenuFragment.OpenMenuAnalytics openMenuAnalytics = this.f265264e.getOpenMenuAnalytics();
            interfaceC3048a.mo12271u(470275447);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f265263d) | interfaceC3048a.mo12268t(this.f265265f);
            final C20475j c20475j2 = this.f265263d;
            final Function1<TripsUIOpenMenuItemFragment.Action, Unit> function1 = this.f265265f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ru2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66045p.b.m207199h(c20475j2, function1, (TripsUIOpenMenuItemFragment.Action) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C66045p.m207190d(c20475j, listM223918a, openMenuAnalytics, (Function1) objMo12199O, interfaceC3048a, C20475j.f70343e);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m207200g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m207190d(@NotNull final C20475j bottomSheetDialogHelper, @NotNull final List<TripsUIOpenMenuFragment.Item> menuItems, final TripsUIOpenMenuFragment.OpenMenuAnalytics openMenuAnalytics, @NotNull final Function1<? super TripsUIOpenMenuItemFragment.Action, Unit> onMenuItemClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        Intrinsics.checkNotNullParameter(onMenuItemClick, "onMenuItemClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1644052112);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(menuItems) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(openMenuAnalytics) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onMenuItemClick) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1644052112, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.common.TripUIBottomMenu (TripUIBottomMenu.kt:26)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            C78324c.m246031e(C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048aMo12172C, 6, 14), C76975c.m241308e(-1073056772, true, new a(menuItems, onMenuItemClick), interfaceC3048aMo12172C, 54), bottomSheetDialogHelper, interfaceC3048aMo12172C, ((i15 << 6) & 896) | C2738f2.f14586e | 48 | (C20475j.f70343e << 6));
            if (openMenuAnalytics != null) {
                interfaceC3048aMo12172C.mo12271u(-1574387964);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(openMenuAnalytics);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ru2.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C66045p.m207191e(tracking, openMenuAnalytics);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ru2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66045p.m207192f(bottomSheetDialogHelper, menuItems, openMenuAnalytics, onMenuItemClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m207191e(InterfaceC74590v interfaceC74590v, TripsUIOpenMenuFragment.OpenMenuAnalytics openMenuAnalytics) {
        C68042r.m213549l(interfaceC74590v, openMenuAnalytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m207192f(C20475j c20475j, List list, TripsUIOpenMenuFragment.OpenMenuAnalytics openMenuAnalytics, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207190d(c20475j, list, openMenuAnalytics, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m207193g(@NotNull final C20475j bottomSheetDialogHelper, @NotNull TripsUIOpenMenuFragment tripsUIOpenMenu, @NotNull Function1<? super TripsUIOpenMenuItemFragment.Action, Unit> onMenuItemClick) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(tripsUIOpenMenu, "tripsUIOpenMenu");
        Intrinsics.checkNotNullParameter(onMenuItemClick, "onMenuItemClick");
        if (tripsUIOpenMenu.m223918a() != null) {
            C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(new Function0() { // from class: ru2.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C66045p.m207194h(bottomSheetDialogHelper);
                }
            }, C76975c.m241306c(1942678292, true, new b(bottomSheetDialogHelper, tripsUIOpenMenu, onMenuItemClick)), 0, 4, null), false, false, 6, null);
        }
    }

    /* renamed from: h */
    public static final Unit m207194h(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }
}
