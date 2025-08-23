package jw2;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import du3.C23268a;
import dw2.C23604k;
import g60.TripsUIItemCardMenuItemUpdateTrip;
import g60.TripsUITripPlanningSheet;
import java.util.List;
import jw2.C38376o0;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideAnalytics;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import re.IconFragment;
import re.UiGraphicFragment;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import tv2.AbstractC74249l0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import x50.TripsUIMenuItem;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsMenuItemUpdateTrip.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aR\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002+\u0010\t\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\f\u0010\r\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0012*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0018\u0010\u0019\u001a\u00020\u0016*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001d\u001a\u00020\u001a*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lg60/s0;", "item", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "Lkotlin/Function0;", "dismissMenu", "d", "(Lg60/s0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "k", "(Lg60/s0;)Ljava/lang/String;", "title", "Lre/kx;", "j", "(Lg60/s0;)Lre/kx;", IconElement.JSON_PROPERTY_ICON, "Lke/l;", "h", "(Lg60/s0;)Lke/l;", "clickTracking", "Lk50/c;", "i", "(Lg60/s0;)Lk50/c;", "clickstreamTracking", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jw2.o0 */
/* loaded from: classes2.dex */
public final class C38376o0 {

    /* compiled from: TripsMenuItemUpdateTrip.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.TripsMenuItemUpdateTripKt$TripsMenuItemUpdateTrip$2$1$1", m123675f = "TripsMenuItemUpdateTrip.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jw2.o0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f148206d;

        /* renamed from: e */
        public final /* synthetic */ C20520z f148207e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIItemCardMenuItemUpdateTrip f148208f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f148209g;

        /* renamed from: h */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f148210h;

        /* compiled from: TripsMenuItemUpdateTrip.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: jw2.o0$a$a, reason: collision with other inner class name */
        public static final class C89872a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TripsUIItemCardMenuItemUpdateTrip f148211d;

            /* renamed from: e */
            public final /* synthetic */ C20520z f148212e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f148213f;

            /* renamed from: g */
            public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f148214g;

            /* JADX WARN: Multi-variable type inference failed */
            public C89872a(TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTrip, C20520z c20520z, Function0<Unit> function0, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
                this.f148211d = tripsUIItemCardMenuItemUpdateTrip;
                this.f148212e = c20520z;
                this.f148213f = function0;
                this.f148214g = function1;
            }

            /* renamed from: h */
            public static final Unit m114804h(C20520z c20520z, Function0 function0) {
                c20520z.m59847g();
                function0.invoke();
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m114805g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-586151577, i14, -1, "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.TripsMenuItemUpdateTrip.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsMenuItemUpdateTrip.kt:70)");
                }
                TripsUITripPlanningSheet tripsUITripPlanningSheet = this.f148211d.getPlanningSheet().getTripsUITripPlanningSheet();
                interfaceC3048a.mo12271u(45068698);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f148212e) | interfaceC3048a.mo12268t(this.f148213f);
                final C20520z c20520z = this.f148212e;
                final Function0<Unit> function0 = this.f148213f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jw2.n0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38376o0.a.C89872a.m114804h(c20520z, function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C23604k.m69394u(tripsUITripPlanningSheet, "ItemUpdateTrip_MenuItem", (Function0) objMo12199O, this.f148214g, interfaceC3048a, 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m114805g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C20520z c20520z, TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTrip, Function0<Unit> function0, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f148207e = c20520z;
            this.f148208f = tripsUIItemCardMenuItemUpdateTrip;
            this.f148209g = function0;
            this.f148210h = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m114802n() {
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f148207e, this.f148208f, this.f148209g, this.f148210h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f148206d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f148207e.m59848h(new FullScreenDialogData(null, null, null, null, null, new Function0() { // from class: jw2.m0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C38376o0.a.m114802n();
                }
            }, C76975c.m241306c(-586151577, true, new C89872a(this.f148208f, this.f148207e, this.f148209g, this.f148210h)), 0, null, 407, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m114793d(@NotNull final TripsUIItemCardMenuItemUpdateTrip item, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, @NotNull final Function0<Unit> dismissMenu, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(dismissMenu, "dismissMenu");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-94051415);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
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
                C3049b.m12472S(-94051415, i15, -1, "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.TripsMenuItemUpdateTrip (TripsMenuItemUpdateTrip.kt:45)");
            }
            interfaceC3048aMo12172C.mo12271u(-966348201);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "menuItemUpdateTrip");
            interfaceC3048aMo12172C.mo12271u(-966337641);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: jw2.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C38376o0.m114794e((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O2, 1, null);
            String accessibility = item.getItem().getTripsUIMenuItem().getAccessibility();
            interfaceC3048aMo12172C.mo12271u(-966331460);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(item) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(c20520z) | ((i15 & 896) == 256);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                Object obj = new Function0() { // from class: jw2.k0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C38376o0.m114795f(interfaceC74590vM234673a, item, coroutineScope, c20520z, dismissMenu, onResult);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O3 = obj;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM241498f, false, accessibility, null, (Function0) objMo12199O3, 5, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7350m(modifierM8471d, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, cVarM12806i, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            IconFragment iconFragmentM114799j = m114799j(item);
            interfaceC3048aMo12172C.mo12271u(1832389750);
            if (iconFragmentM114799j != null) {
                C18470y.m46503d(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconFragmentM114799j.getToken()), EnumC59867a.f237976g, C3519q2.m15206a(companion2, "menuItemUpdateTripIcon_" + iconFragmentM114799j.getToken()), iconFragmentM114799j.getDescription(), C18516a.f60310a.m47391Z6(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 48, 0);
                C2049t1.m7612a(C2043r1.m7587v(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(m114800k(item), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jw2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C38376o0.m114796g(item, onResult, dismissMenu, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m114794e(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m114795f(InterfaceC74590v interfaceC74590v, TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTrip, InterfaceC84103o0 interfaceC84103o0, C20520z c20520z, Function0 function0, Function1 function1) {
        C68042r.m213549l(interfaceC74590v, m114797h(tripsUIItemCardMenuItemUpdateTrip));
        InterfaceC74590v.a.m234668b(interfaceC74590v, C38359i1.m114766h(m114798i(tripsUIItemCardMenuItemUpdateTrip)), null, 2, null);
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c20520z, tripsUIItemCardMenuItemUpdateTrip, function0, function1, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m114796g(TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTrip, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114793d(tripsUIItemCardMenuItemUpdateTrip, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final ClientSideAnalytics m114797h(TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTrip) {
        return tripsUIItemCardMenuItemUpdateTrip.getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: i */
    public static final TripsUIClickstreamAnalytics m114798i(TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTrip) {
        return tripsUIItemCardMenuItemUpdateTrip.getClickstreamAnalytics().getTripsUIClickstreamAnalytics();
    }

    /* renamed from: j */
    public static final IconFragment m114799j(TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTrip) {
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        TripsUIMenuItem.Graphic graphic = tripsUIItemCardMenuItemUpdateTrip.getItem().getTripsUIMenuItem().getGraphic();
        if (graphic == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIconFragment();
    }

    /* renamed from: k */
    public static final String m114800k(TripsUIItemCardMenuItemUpdateTrip tripsUIItemCardMenuItemUpdateTrip) {
        return tripsUIItemCardMenuItemUpdateTrip.getItem().getTripsUIMenuItem().getTitle();
    }
}
