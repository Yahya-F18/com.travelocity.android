package oo2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ep2.C25398c;
import ge.EgdsButton;
import kotlin.C20502s;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C73824t;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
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
import l10.EGDSSearchPlaybackFragment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import po2.C60761a;
import vp2.C78202i;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: CarsPlaybackComponent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lpo2/a;", "viewModel", "Ln0/i1;", "", "collapsePlayback", "", "j", "(Landroidx/compose/ui/Modifier;Lpo2/a;Ln0/i1;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "onClick", "g", "(Lpo2/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oo2.h */
/* loaded from: classes2.dex */
public final class C58141h {

    /* compiled from: CarsPlaybackComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.cars.CarsPlaybackComponentKt$CarsCollapsedPlayback$2$1", m123675f = "CarsPlaybackComponent.kt", m123676l = {108}, m123677m = "invokeSuspend")
    /* renamed from: oo2.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231255d;

        /* renamed from: e */
        public final /* synthetic */ C60761a f231256e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f231257f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C60761a c60761a, C3143y c3143y, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f231256e = c60761a;
            this.f231257f = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f231256e, this.f231257f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f231255d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f231256e.m189664R3()) {
                    long jM189692r3 = this.f231256e.getCompositionTime();
                    this.f231255d = 1;
                    if (C84143y0.m264760b(jM189692r3, this) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C73824t.m232878j(this.f231257f);
            this.f231256e.m189678g4();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public static final void m181871g(@NotNull final C60761a viewModel, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifierM14163a;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1766141044);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1766141044, i15, -1, "com.eg.shareduicomponents.searchtools.forms.cars.CarsCollapsedPlayback (CarsPlaybackComponent.kt:87)");
            }
            interfaceC3048aMo12172C.mo12271u(12155803);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (viewModel.getMeasuredCollapsedPlaybackHeight() != 0) {
                interfaceC3048aMo12172C.mo12271u(376931699);
                modifierM14163a = C2043r1.m7574i(Modifier.INSTANCE, C20502s.m59796c(viewModel.getMeasuredCollapsedPlaybackHeight(), null, interfaceC3048aMo12172C, 0, 1));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(12162237);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(12162671);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: oo2.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C58141h.m181872h(viewModel, (C42769r) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierM14163a = C3351x0.m14163a(companion2, (Function1) objMo12199O2);
                interfaceC3048aMo12172C.mo12262r();
            }
            EGDSSearchPlaybackFragment eGDSSearchPlaybackFragmentM189663Q3 = viewModel.m189663Q3();
            interfaceC3048aMo12172C.mo12271u(12168523);
            if (eGDSSearchPlaybackFragmentM189663Q3 != null) {
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM14163a);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C78202i.m245615i(eGDSSearchPlaybackFragmentM189663Q3, null, null, onClick, c3143y, false, interfaceC3048aMo12172C, ((i15 << 6) & 7168) | 24576, 38);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Boolean boolValueOf = Boolean.valueOf(viewModel.m189664R3());
            interfaceC3048aMo12172C.mo12271u(12177742);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(viewModel, c3143y, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oo2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58141h.m181873i(viewModel, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m181872h(C60761a c60761a, C42769r c42769r) {
        if (c60761a.getMeasuredCollapsedPlaybackHeight() == 0) {
            c60761a.m189684m4(C42769r.m134845f(c42769r.getPackedValue()));
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m181873i(C60761a c60761a, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m181871g(c60761a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m181874j(Modifier modifier, @NotNull final C60761a viewModel, @NotNull final InterfaceC53449i1<Boolean> collapsePlayback, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(collapsePlayback, "collapsePlayback");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1025213842);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(collapsePlayback) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1025213842, i18, -1, "com.eg.shareduicomponents.searchtools.forms.cars.CarsPlaybackComponent (CarsPlaybackComponent.kt:36)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "CarsPlaybackComponent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            InterfaceC53449i1<Boolean> interfaceC53449i1M189667U3 = viewModel.m189667U3();
            String strM189647E3 = viewModel.m189647E3();
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            InterfaceC2006f1 interfaceC2006f1M7341d = C1998d1.m7341d(c18518c.m48461s5(interfaceC3048aMo12172C, i19), c18518c.m48120B5(interfaceC3048aMo12172C, i19), c18518c.m48461s5(interfaceC3048aMo12172C, i19), c18518c.m48120B5(interfaceC3048aMo12172C, i19));
            interfaceC3048aMo12172C.mo12271u(-1656703162);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1656700434);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function0() { // from class: oo2.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58141h.m181875k(viewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C25398c.m75322d(interfaceC53449i1M189667U3, strM189647E3, c3143y, null, interfaceC2006f1M7341d, (Function0) objMo12199O2, interfaceC3048aMo12172C, 384, 8);
            if (collapsePlayback.getValue().booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(182008428);
                interfaceC3048aMo12172C.mo12271u(-1656695299);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel) | ((i18 & 896) == 256);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: oo2.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C58141h.m181876l(collapsePlayback, viewModel);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                m181871g(viewModel, (Function0) objMo12199O3, interfaceC3048aMo12172C, (i18 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(182194118);
                C58144i0.m181886G(viewModel, interfaceC3048aMo12172C, (i18 >> 3) & 14);
                EgdsButton egdsButtonM189662P3 = viewModel.m189662P3();
                if (egdsButtonM189662P3 != null) {
                    Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "SearchButton");
                    interfaceC3048aMo12172C.mo12271u(-1206499164);
                    boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(viewModel) | ((i18 & 896) == 256);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O4 == companion2.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: oo2.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C58141h.m181877m(collapsePlayback, viewModel);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C78202i.m245620n(modifierM15206a2, egdsButtonM189662P3, (Function0) objMo12199O4, interfaceC3048aMo12172C, 6);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oo2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58141h.m181878n(modifier3, viewModel, collapsePlayback, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m181875k(C60761a c60761a) {
        c60761a.m189640A4();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m181876l(InterfaceC53449i1 interfaceC53449i1, C60761a c60761a) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        c60761a.m189707y4();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m181877m(InterfaceC53449i1 interfaceC53449i1, C60761a c60761a) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        c60761a.m189642B4();
        c60761a.m189705x4();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m181878n(Modifier modifier, C60761a c60761a, InterfaceC53449i1 interfaceC53449i1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m181874j(modifier, c60761a, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
