package mt2;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import iw2.C35696j;
import java.util.Iterator;
import java.util.List;
import k90.TripsUICommentMenu;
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
import mt2.C53166e;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import re.IconFragment;
import rz2.C66903q;
import s72.C68032h;
import s72.C68036l;
import s72.C68042r;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import x50.TripsUIMenu;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CommentThreeDotsMenu.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lxv3/o0;", "coroutineScope", "Lcq1/j;", "bottomSheetDialogHelper", "Lk90/e;", "tripsUICommentMenu", "", "d", "(Lxv3/o0;Lcq1/j;Lk90/e;Landroidx/compose/runtime/a;I)V", "", "Lk90/e$a;", "menuItems", "h", "(Lcq1/j;Ljava/util/List;Lxv3/o0;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mt2.e */
/* loaded from: classes2.dex */
public final class C53166e {

    /* compiled from: CommentThreeDotsMenu.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.commentsAndVotes.menu.CommentThreeDotsMenuKt$handleBottomMenuClick$1", m123675f = "CommentThreeDotsMenu.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mt2.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f213203d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f213204e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f213205f;

        /* renamed from: g */
        public final /* synthetic */ List<TripsUICommentMenu.Item> f213206g;

        /* compiled from: CommentThreeDotsMenu.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.commentsAndVotes.menu.CommentThreeDotsMenuKt$handleBottomMenuClick$1$1$1", m123675f = "CommentThreeDotsMenu.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: mt2.e$a$a, reason: collision with other inner class name */
        public static final class C89981a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f213207d;

            /* renamed from: e */
            public final /* synthetic */ C20475j f213208e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89981a(C20475j c20475j, Continuation<? super C89981a> continuation) {
                super(2, continuation);
                this.f213208e = c20475j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89981a(this.f213208e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f213207d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f213208e.m59708g();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89981a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: CommentThreeDotsMenu.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: mt2.e$a$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<TripsUICommentMenu.Item> f213209d;

            /* renamed from: e */
            public final /* synthetic */ C20475j f213210e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f213211f;

            /* compiled from: CommentThreeDotsMenu.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.commentsAndVotes.menu.CommentThreeDotsMenuKt$handleBottomMenuClick$1$2$2$1$1", m123675f = "CommentThreeDotsMenu.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: mt2.e$a$b$a, reason: collision with other inner class name */
            public static final class C89982a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f213212d;

                /* renamed from: e */
                public final /* synthetic */ C20475j f213213e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89982a(C20475j c20475j, Continuation<? super C89982a> continuation) {
                    super(2, continuation);
                    this.f213213e = c20475j;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C89982a(this.f213213e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f213212d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.f213213e.m59708g();
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89982a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public b(List<TripsUICommentMenu.Item> list, C20475j c20475j, InterfaceC84103o0 interfaceC84103o0) {
                this.f213209d = list;
                this.f213210e = c20475j;
                this.f213211f = interfaceC84103o0;
            }

            /* renamed from: i */
            public static final Unit m166832i(C20475j c20475j, InterfaceC77835d interfaceC77835d, List signals) {
                Intrinsics.checkNotNullParameter(signals, "signals");
                c20475j.m59708g();
                Iterator it = signals.iterator();
                while (it.hasNext()) {
                    interfaceC77835d.publish((AbstractC74249l0) it.next());
                }
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final Unit m166833k(InterfaceC84103o0 interfaceC84103o0, C20475j c20475j) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C89982a(c20475j, null), 3, null);
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m166834h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(679340632, i14, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.menu.handleBottomMenuClick.<anonymous>.<anonymous> (CommentThreeDotsMenu.kt:78)");
                }
                final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
                C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048a, 6, 14);
                List<TripsUICommentMenu.Item> list = this.f213209d;
                interfaceC3048a.mo12271u(119931287);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f213210e) | interfaceC3048a.mo12203Q(interfaceC77835d);
                final C20475j c20475j = this.f213210e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: mt2.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C53166e.a.b.m166832i(c20475j, interfaceC77835d, (List) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(119924537);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f213211f) | interfaceC3048a.mo12203Q(this.f213210e);
                final InterfaceC84103o0 interfaceC84103o0 = this.f213211f;
                final C20475j c20475j2 = this.f213210e;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: mt2.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C53166e.a.b.m166833k(interfaceC84103o0, c20475j2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C53186y.m166875c(list, c2738f2M10779j, function1, (Function0) objMo12199O2, interfaceC3048a, C2738f2.f14586e << 3);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m166834h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C20475j c20475j, InterfaceC84103o0 interfaceC84103o0, List<TripsUICommentMenu.Item> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f213204e = c20475j;
            this.f213205f = interfaceC84103o0;
            this.f213206g = list;
        }

        /* renamed from: n */
        public static final Unit m166829n(InterfaceC84103o0 interfaceC84103o0, C20475j c20475j) {
            C84086k.m264625d(interfaceC84103o0, null, null, new C89981a(c20475j, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f213204e, this.f213205f, this.f213206g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f213203d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C20475j c20475j = this.f213204e;
            final InterfaceC84103o0 interfaceC84103o0 = this.f213205f;
            final C20475j c20475j2 = this.f213204e;
            C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: mt2.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C53166e.a.m166829n(interfaceC84103o0, c20475j2);
                }
            }, C76975c.m241306c(679340632, true, new b(this.f213206g, this.f213204e, this.f213205f)), 0, 4, null), false, false, 6, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m166823d(@NotNull final InterfaceC84103o0 coroutineScope, @NotNull final C20475j bottomSheetDialogHelper, final TripsUICommentMenu tripsUICommentMenu, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsUICommentMenu.Menu menu;
        TripsUIMenu tripsUIMenu;
        TripsUICommentMenu.Menu menu2;
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-580916539);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(coroutineScope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUICommentMenu) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-580916539, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.menu.CommentThreeDotsMenu (CommentThreeDotsMenu.kt:34)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsUIMenu tripsUIMenu2 = (tripsUICommentMenu == null || (menu2 = tripsUICommentMenu.getMenu()) == null) ? null : menu2.getTripsUIMenu();
            final IconFragment iconFragmentM106774l = (tripsUICommentMenu == null || (menu = tripsUICommentMenu.getMenu()) == null || (tripsUIMenu = menu.getTripsUIMenu()) == null) ? null : C35696j.m106774l(tripsUIMenu);
            if (iconFragmentM106774l != null) {
                List<TripsUICommentMenu.Item> listM116214a = tripsUICommentMenu.m116214a();
                if (listM116214a == null || listM116214a.isEmpty()) {
                    listM116214a = null;
                }
                interfaceC3048aMo12172C.mo12271u(828592456);
                if (listM116214a != null) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
                    interfaceC3048aMo12172C.mo12271u(-390666214);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(iconFragmentM106774l);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: mt2.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C53166e.m166824e(iconFragmentM106774l, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    boolean z14 = true;
                    Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null);
                    interfaceC3048aMo12172C.mo12271u(-390662071);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(tripsUIMenu2);
                    if ((i15 & 112) != 32 && ((i15 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper))) {
                        z14 = false;
                    }
                    boolean zMo12203Q3 = zMo12203Q2 | z14 | interfaceC3048aMo12172C.mo12203Q(listM116214a) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        final TripsUIMenu tripsUIMenu3 = tripsUIMenu2;
                        final List<TripsUICommentMenu.Item> list = listM116214a;
                        Function0 function0 = new Function0() { // from class: mt2.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C53166e.m166825f(tracking, tripsUIMenu3, bottomSheetDialogHelper, list, coroutineScope);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(function0);
                        objMo12199O2 = function0;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18470y.m46503d(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconFragmentM106774l.getToken()), EnumC59867a.f237976g, C3519q2.m15206a(C2258n.m8471d(modifierM241498f, false, null, null, (Function0) objMo12199O2, 7, null), "commentThreeDotsMenuButton"), null, C68032h.m213511b(iconFragmentM106774l.getTheme()).m187179b(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 48, 8);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mt2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53166e.m166826g(coroutineScope, bottomSheetDialogHelper, tripsUICommentMenu, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m166824e(IconFragment iconFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, iconFragment.getDescription());
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m166825f(InterfaceC74590v interfaceC74590v, TripsUIMenu tripsUIMenu, C20475j c20475j, List list, InterfaceC84103o0 interfaceC84103o0) {
        C68042r.m213549l(interfaceC74590v, tripsUIMenu != null ? C35696j.m106773k(tripsUIMenu) : null);
        m166827h(c20475j, list, interfaceC84103o0);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m166826g(InterfaceC84103o0 interfaceC84103o0, C20475j c20475j, TripsUICommentMenu tripsUICommentMenu, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166823d(interfaceC84103o0, c20475j, tripsUICommentMenu, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m166827h(@NotNull C20475j bottomSheetDialogHelper, @NotNull List<TripsUICommentMenu.Item> menuItems, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        C84086k.m264625d(coroutineScope, null, null, new a(bottomSheetDialogHelper, coroutineScope, menuItems, null), 3, null);
    }
}
