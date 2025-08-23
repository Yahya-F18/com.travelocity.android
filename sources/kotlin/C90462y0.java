package kotlin;

import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.C9068b;
import cp2.LegalTextState;
import du3.C23268a;
import ge.EgdsParagraph;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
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
import md0.io0;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import qq1.C62940u;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;
import za3.C87007g;

/* compiled from: LegalTextToolTip.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lkotlin/Function0;", "", "onClose", "Lcp2/h;", "legalTextState", "g", "(Lkotlin/jvm/functions/Function0;Lcp2/h;Landroidx/compose/runtime/a;I)V", "k", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yo2.y0, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C90462y0 {

    /* compiled from: LegalTextToolTip.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.LegalTextToolTipKt$LegalTextToolTipBottomSheet$1$1$1", m123675f = "LegalTextToolTip.kt", m123676l = {53}, m123677m = "invokeSuspend")
    /* renamed from: yo2.y0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354094d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f354095e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f354095e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f354095e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f354094d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f354095e;
                this.f354094d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LegalTextToolTip.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yo2.y0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f354096d;

        /* renamed from: e */
        public final /* synthetic */ LegalTextState f354097e;

        /* compiled from: LegalTextToolTip.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.LegalTextToolTipKt$LegalTextToolTipBottomSheet$2$1$1", m123675f = "LegalTextToolTip.kt", m123676l = {57}, m123677m = "invokeSuspend")
        /* renamed from: yo2.y0$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f354098d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f354099e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f354099e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f354099e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f354098d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f354099e;
                    this.f354098d = 1;
                    if (c2738f2.m10814n(this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: LegalTextToolTip.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yo2.y0$b$b, reason: collision with other inner class name */
        public static final class C90342b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ LegalTextState f354100d;

            public C90342b(LegalTextState legalTextState) {
                this.f354100d = legalTextState;
            }

            /* renamed from: a */
            public final void m269578a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1590612278, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.LegalTextToolTipBottomSheet.<anonymous>.<anonymous> (LegalTextToolTip.kt:66)");
                }
                C62940u.m195924b(null, null, false, null, null, C33519j.INSTANCE.m99530f(), new EgdsParagraph(this.f354100d.getLegalTextToolTip(), io0.f193082h), interfaceC3048a, 0, 31);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m269578a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(C2738f2 c2738f2, LegalTextState legalTextState) {
            this.f354096d = c2738f2;
            this.f354097e = legalTextState;
        }

        /* renamed from: a */
        public final void m269577a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-188922157, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.LegalTextToolTipBottomSheet.<anonymous> (LegalTextToolTip.kt:55)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(1576516252);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f354096d);
            C2738f2 c2738f2 = this.f354096d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c2738f2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LegalTextToolTipBottomSheet");
            String closeAccessibility = this.f354097e.getCloseAccessibility();
            if (closeAccessibility == null) {
                closeAccessibility = "";
            }
            C87004d.m273024e(new AbstractC7990d.b(null, closeAccessibility, true, C76975c.m241308e(-1590612278, true, new C90342b(this.f354097e), interfaceC3048a, 54), 1, null), modifierM15206a, this.f354096d, false, false, false, null, interfaceC3048a, AbstractC7990d.b.f41029f | 24624 | (C2738f2.f14586e << 6), 104);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m269577a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LegalTextToolTip.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yo2.y0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LegalTextState f354101d;

        public c(LegalTextState legalTextState) {
            this.f354101d = legalTextState;
        }

        /* renamed from: a */
        public final void m269579a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1472938439, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.LegalTextToolTipPopover.<anonymous> (LegalTextToolTip.kt:97)");
            }
            C62940u.m195924b(C3519q2.m15206a(Modifier.INSTANCE, "LegalTextToolTipPopover"), null, false, null, null, C33519j.INSTANCE.m99530f(), new EgdsParagraph(this.f354101d.getLegalTextToolTip(), io0.f193082h), interfaceC3048a, 6, 30);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m269579a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m269569g(@NotNull final Function0<Unit> onClose, @NotNull final LegalTextState legalTextState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(legalTextState, "legalTextState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1013377516);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onClose) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(legalTextState) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1013377516, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.LegalTextToolTipBottomSheet (LegalTextToolTip.kt:38)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Hidden;
            interfaceC3048aMo12172C.mo12271u(1271556787);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: yo2.v0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C90462y0.m269570h(onClose, (EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            final C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O2, false, interfaceC3048aMo12172C, 6, 10);
            interfaceC3048aMo12172C.mo12271u(1271564695);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: yo2.w0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90462y0.m269571i(coroutineScope, c2738f2M10779j);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C9068b.m35798d(true, false, (Function0) objMo12199O3, C76975c.m241308e(-188922157, true, new b(c2738f2M10779j, legalTextState), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3078, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90462y0.m269572j(onClose, legalTextState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final boolean m269570h(Function0 function0, EnumC2743g2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it != EnumC2743g2.Hidden) {
            return true;
        }
        function0.invoke();
        return true;
    }

    /* renamed from: i */
    public static final Unit m269571i(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m269572j(Function0 function0, LegalTextState legalTextState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269569g(function0, legalTextState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m269573k(@NotNull final Function0<Unit> onClose, @NotNull final LegalTextState legalTextState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(legalTextState, "legalTextState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1988064413);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onClose) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(legalTextState) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1988064413, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.LegalTextToolTipPopover (LegalTextToolTip.kt:89)");
            }
            InterfaceC3070c interfaceC3070cM12800c = InterfaceC3070c.INSTANCE.m12800c();
            String closeAccessibility = legalTextState.getCloseAccessibility();
            if (closeAccessibility == null) {
                closeAccessibility = "";
            }
            interfaceC3048aMo12172C.mo12271u(601639954);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yo2.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90462y0.m269574l(onClose);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.a aVar = new AbstractC7990d.a((Function0) objMo12199O, closeAccessibility, true, C76975c.m241308e(1472938439, true, new c(legalTextState), interfaceC3048aMo12172C, 54));
            float fM48302Y4 = C18518c.f60317a.m48302Y4(interfaceC3048aMo12172C, C18518c.f60318b);
            interfaceC3048aMo12172C.mo12271u(601656998);
            boolean z15 = i16 == 4;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: yo2.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90462y0.m269575m(onClose);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87007g.m273062c(aVar, (Function0) objMo12199O2, null, 0L, interfaceC3070cM12800c, 0.0f, fM48302Y4, interfaceC3048aMo12172C, AbstractC7990d.a.f41025f | 24576, 44);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90462y0.m269576n(onClose, legalTextState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m269574l(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m269575m(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m269576n(Function0 function0, LegalTextState legalTextState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269573k(function0, legalTextState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
