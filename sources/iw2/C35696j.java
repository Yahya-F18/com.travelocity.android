package iw2;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import cw2.C20849f;
import du3.C23268a;
import e60.TripsUIItemCardMenu;
import iw2.C35696j;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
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
import s30.TripsAction;
import s30.TripsActionOrActionContainerAction;
import s30.TripsButton;
import s30.TripsInlineActionToast;
import s30.TripsNavigateToViewAction;
import s30.TripsToast;
import s72.C68032h;
import s72.C68036l;
import s72.C68042r;
import t50.TripsUIDatePickerAttributes;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import x50.TripsUIGraphicTrigger;
import x50.TripsUIMenu;
import x50.TripsUIMenuTrigger;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ThreeDotsMenu.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u0018*\u00020\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lxv3/o0;", "coroutineScope", "Lcq1/j;", "bottomSheetDialogHelper", "Le60/o2;", "tripsUIItemCardMenu", "", "e", "(Lxv3/o0;Lcq1/j;Le60/o2;Landroidx/compose/runtime/a;I)V", "", "Le60/o2$a;", "menuItems", "m", "(Lcq1/j;Ljava/util/List;Lxv3/o0;)V", "Lx50/f;", "Lre/kx;", "l", "(Lx50/f;)Lre/kx;", IconElement.JSON_PROPERTY_ICON, "Lke/l;", "k", "(Lx50/f;)Lke/l;", "clickAnalytics", "Ls30/zn;", "Ls30/zf;", "j", "(Ls30/zn;)Ls30/zf;", "action", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iw2.j */
/* loaded from: classes2.dex */
public final class C35696j {

    /* compiled from: ThreeDotsMenu.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.menu.ThreeDotsMenuKt$handleBottomMenuClick$1", m123675f = "ThreeDotsMenu.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iw2.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f136662d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f136663e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f136664f;

        /* renamed from: g */
        public final /* synthetic */ List<TripsUIItemCardMenu.Item> f136665g;

        /* compiled from: ThreeDotsMenu.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.menu.ThreeDotsMenuKt$handleBottomMenuClick$1$1$1", m123675f = "ThreeDotsMenu.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: iw2.j$a$a, reason: collision with other inner class name */
        public static final class C89818a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f136666d;

            /* renamed from: e */
            public final /* synthetic */ C20475j f136667e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89818a(C20475j c20475j, Continuation<? super C89818a> continuation) {
                super(2, continuation);
                this.f136667e = c20475j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89818a(this.f136667e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f136666d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f136667e.m59708g();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89818a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: ThreeDotsMenu.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: iw2.j$a$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<TripsUIItemCardMenu.Item> f136668d;

            /* renamed from: e */
            public final /* synthetic */ C20475j f136669e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f136670f;

            /* compiled from: ThreeDotsMenu.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.menu.ThreeDotsMenuKt$handleBottomMenuClick$1$2$2$1$1", m123675f = "ThreeDotsMenu.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: iw2.j$a$b$a, reason: collision with other inner class name */
            public static final class C89819a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f136671d;

                /* renamed from: e */
                public final /* synthetic */ C20475j f136672e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89819a(C20475j c20475j, Continuation<? super C89819a> continuation) {
                    super(2, continuation);
                    this.f136672e = c20475j;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C89819a(this.f136672e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f136671d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.f136672e.m59708g();
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89819a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public b(List<TripsUIItemCardMenu.Item> list, C20475j c20475j, InterfaceC84103o0 interfaceC84103o0) {
                this.f136668d = list;
                this.f136669e = c20475j;
                this.f136670f = interfaceC84103o0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: i */
            public static final Unit m106780i(C20475j c20475j, InterfaceC77835d interfaceC77835d, List signals) {
                Intrinsics.checkNotNullParameter(signals, "signals");
                c20475j.m59708g();
                Iterator it = signals.iterator();
                while (it.hasNext()) {
                    interfaceC77835d.publish((AbstractC74249l0) it.next());
                }
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: k */
            public static final Unit m106781k(InterfaceC84103o0 interfaceC84103o0, C20475j c20475j) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C89819a(c20475j, null), 3, null);
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m106782h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(36473238, i14, -1, "com.eg.shareduicomponents.trips.tripItems.menu.handleBottomMenuClick.<anonymous>.<anonymous> (ThreeDotsMenu.kt:92)");
                }
                final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
                C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048a, 6, 14);
                List<TripsUIItemCardMenu.Item> list = this.f136668d;
                interfaceC3048a.mo12271u(1581573066);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f136669e) | interfaceC3048a.mo12203Q(interfaceC77835d);
                final C20475j c20475j = this.f136669e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: iw2.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35696j.a.b.m106780i(c20475j, interfaceC77835d, (List) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(1581566244);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f136670f) | interfaceC3048a.mo12203Q(this.f136669e);
                final InterfaceC84103o0 interfaceC84103o0 = this.f136670f;
                final C20475j c20475j2 = this.f136669e;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: iw2.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C35696j.a.b.m106781k(interfaceC84103o0, c20475j2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C35690d.m106756d(list, c2738f2M10779j, function1, (Function0) objMo12199O2, interfaceC3048a, C2738f2.f14586e << 3);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m106782h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C20475j c20475j, InterfaceC84103o0 interfaceC84103o0, List<TripsUIItemCardMenu.Item> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f136663e = c20475j;
            this.f136664f = interfaceC84103o0;
            this.f136665g = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m106777n(InterfaceC84103o0 interfaceC84103o0, C20475j c20475j) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C89818a(c20475j, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f136663e, this.f136664f, this.f136665g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f136662d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C20475j c20475j = this.f136663e;
            final InterfaceC84103o0 interfaceC84103o0 = this.f136664f;
            final C20475j c20475j2 = this.f136663e;
            C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: iw2.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C35696j.a.m106777n(interfaceC84103o0, c20475j2);
                }
            }, C76975c.m241306c(36473238, true, new b(this.f136665g, this.f136663e, this.f136664f)), 0, 4, null), false, false, 6, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static final void m106767e(@NotNull final InterfaceC84103o0 coroutineScope, @NotNull final C20475j bottomSheetDialogHelper, final TripsUIItemCardMenu tripsUIItemCardMenu, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        TripsUIItemCardMenu.Menu menu;
        TripsUIMenu tripsUIMenu;
        TripsUIItemCardMenu.Menu menu2;
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-523073720);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(coroutineScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardMenu) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-523073720, i16, -1, "com.eg.shareduicomponents.trips.tripItems.menu.ThreeDotsMenu (ThreeDotsMenu.kt:40)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final TripsUIMenu tripsUIMenu2 = (tripsUIItemCardMenu == null || (menu2 = tripsUIItemCardMenu.getMenu()) == null) ? null : menu2.getTripsUIMenu();
            final IconFragment iconFragmentM106774l = (tripsUIItemCardMenu == null || (menu = tripsUIItemCardMenu.getMenu()) == null || (tripsUIMenu = menu.getTripsUIMenu()) == null) ? null : m106774l(tripsUIMenu);
            if (iconFragmentM106774l == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                List<TripsUIItemCardMenu.Item> listM71322a = tripsUIItemCardMenu.m71322a();
                final List<TripsUIItemCardMenu.Item> list = !listM71322a.isEmpty() ? listM71322a : null;
                interfaceC3048aMo12172C.mo12271u(-1136897572);
                if (list == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(-952112935);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(iconFragmentM106774l);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: iw2.e
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C35696j.m106769g(iconFragmentM106774l, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
                    interfaceC3048aMo12172C.mo12271u(-952105723);
                    int i17 = i16 & 112;
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(tripsUIMenu2) | (i17 == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper))) | interfaceC3048aMo12172C.mo12203Q(list) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        Function0 function0 = new Function0() { // from class: iw2.f
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C35696j.m106770h(tracking, tripsUIMenu2, bottomSheetDialogHelper, list, coroutineScope);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(function0);
                        objMo12199O2 = function0;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18470y.m46503d(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconFragmentM106774l.getToken()), EnumC59867a.f237977h, C3519q2.m15206a(FocusableKt.m6657c(C2258n.m8471d(modifierM241498f, false, null, null, (Function0) objMo12199O2, 7, null), false, null, 3, null), "threeDotsMenuButton"), null, C68032h.m213511b(iconFragmentM106774l.getTheme()).m187179b(interfaceC3048aMo12172C, 0), interfaceC3048a2, 48, 8);
                    TripsUIDatePickerAttributes tripsUIDatePickerAttributesM60975o = C20849f.m60975o(list);
                    interfaceC3048a2.mo12271u(711543717);
                    if (tripsUIDatePickerAttributesM60975o != null) {
                        interfaceC3048a2.mo12271u(-721939542);
                        boolean z14 = i17 == 32 || ((i16 & 64) != 0 && interfaceC3048a2.mo12203Q(bottomSheetDialogHelper));
                        Object objMo12199O3 = interfaceC3048a2.mo12199O();
                        if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: iw2.g
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C35696j.m106771i(bottomSheetDialogHelper);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O3);
                        }
                        interfaceC3048a2.mo12262r();
                        C20849f.m60968h(tripsUIDatePickerAttributesM60975o, null, null, (Function0) objMo12199O3, interfaceC3048a2, 0, 6);
                        interfaceC3048a2 = interfaceC3048a2;
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iw2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35696j.m106768f(coroutineScope, bottomSheetDialogHelper, tripsUIItemCardMenu, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m106768f(InterfaceC84103o0 interfaceC84103o0, C20475j c20475j, TripsUIItemCardMenu tripsUIItemCardMenu, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106767e(interfaceC84103o0, c20475j, tripsUIItemCardMenu, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m106769g(IconFragment iconFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241632d0(semantics, iconFragment.getDescription());
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m106770h(InterfaceC74590v interfaceC74590v, TripsUIMenu tripsUIMenu, C20475j c20475j, List list, InterfaceC84103o0 interfaceC84103o0) {
        C68042r.m213549l(interfaceC74590v, tripsUIMenu != null ? m106773k(tripsUIMenu) : null);
        m106775m(c20475j, list, interfaceC84103o0);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m106771i(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final TripsNavigateToViewAction m106772j(@NotNull TripsToast tripsToast) {
        TripsInlineActionToast.Button button;
        TripsButton tripsButton;
        TripsButton.ButtonAction buttonAction;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        TripsAction tripsAction;
        Intrinsics.checkNotNullParameter(tripsToast, "<this>");
        TripsInlineActionToast tripsInlineActionToast = tripsToast.getTripsInlineActionToast();
        if (tripsInlineActionToast == null || (button = tripsInlineActionToast.getButton()) == null || (tripsButton = button.getTripsButton()) == null || (buttonAction = tripsButton.getButtonAction()) == null || (tripsActionOrActionContainerAction = buttonAction.getTripsActionOrActionContainerAction()) == null || (tripsAction = tripsActionOrActionContainerAction.getTripsAction()) == null) {
            return null;
        }
        return tripsAction.getTripsNavigateToViewAction();
    }

    /* renamed from: k */
    public static final ClientSideAnalytics m106773k(TripsUIMenu tripsUIMenu) {
        TripsUIMenu.Trigger trigger;
        TripsUIMenuTrigger tripsUIMenuTrigger;
        TripsUIGraphicTrigger tripsUIGraphicTrigger;
        TripsUIGraphicTrigger.Analytics analytics;
        if (tripsUIMenu == null || (trigger = tripsUIMenu.getTrigger()) == null || (tripsUIMenuTrigger = trigger.getTripsUIMenuTrigger()) == null || (tripsUIGraphicTrigger = tripsUIMenuTrigger.getTripsUIGraphicTrigger()) == null || (analytics = tripsUIGraphicTrigger.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: l */
    public static final IconFragment m106774l(@NotNull TripsUIMenu tripsUIMenu) {
        TripsUIGraphicTrigger.Graphic graphic;
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(tripsUIMenu, "<this>");
        TripsUIGraphicTrigger tripsUIGraphicTrigger = tripsUIMenu.getTrigger().getTripsUIMenuTrigger().getTripsUIGraphicTrigger();
        if (tripsUIGraphicTrigger == null || (graphic = tripsUIGraphicTrigger.getGraphic()) == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIconFragment();
    }

    /* renamed from: m */
    public static final void m106775m(@NotNull C20475j bottomSheetDialogHelper, @NotNull List<TripsUIItemCardMenu.Item> menuItems, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        C84086k.m264625d(coroutineScope, null, null, new a(bottomSheetDialogHelper, coroutineScope, menuItems, null), 3, null);
    }
}
