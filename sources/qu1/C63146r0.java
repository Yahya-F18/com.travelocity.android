package qu1;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bu1.C7024c;
import cu1.InterfaceC20687a;
import fu1.InterfaceC28019b;
import gt1.RemoteValidationData;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ou1.InterfaceC58394b;
import ov1.InterfaceC58411a;
import p163d.C21020d;
import p658v0.C76975c;
import qt1.InterfaceC63068a;
import qu1.C63146r0;
import re.CreditCardCtaButton;
import re.CreditCardSheetContent;
import su1.BottomSheetState;
import su1.C69783q;

/* compiled from: FormScreen.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aW\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lqt1/a;", "sessionTimeoutHandler", "", "toolbarTitle", "Lou1/b;", "uiState", "Lov1/a;", "viewModel", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lkotlin/Function1;", "Lcu1/a;", "", "onAction", "h", "(Landroidx/compose/ui/Modifier;Lqt1/a;Ljava/lang/String;Lou1/b;Lov1/a;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu1.r0 */
/* loaded from: classes18.dex */
public final class C63146r0 {

    /* compiled from: FormScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qu1.r0$a */
    public static final class a implements Function3<Function0<? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BottomSheetState f251860d;

        /* renamed from: e */
        public final /* synthetic */ String f251861e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC58394b f251862f;

        /* renamed from: g */
        public final /* synthetic */ LazyListState f251863g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC58411a f251864h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC20687a, Unit> f251865i;

        /* compiled from: FormScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: qu1.r0$a$a, reason: collision with other inner class name */
        public static final class C90091a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC58394b f251866d;

            /* renamed from: e */
            public final /* synthetic */ LazyListState f251867e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC58411a f251868f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f251869g;

            /* renamed from: h */
            public final /* synthetic */ BottomSheetState f251870h;

            /* renamed from: i */
            public final /* synthetic */ Function1<InterfaceC20687a, Unit> f251871i;

            /* JADX WARN: Multi-variable type inference failed */
            public C90091a(InterfaceC58394b interfaceC58394b, LazyListState lazyListState, InterfaceC58411a interfaceC58411a, Function0<Unit> function0, BottomSheetState bottomSheetState, Function1<? super InterfaceC20687a, Unit> function1) {
                this.f251866d = interfaceC58394b;
                this.f251867e = lazyListState;
                this.f251868f = interfaceC58411a;
                this.f251869g = function0;
                this.f251870h = bottomSheetState;
                this.f251871i = function1;
            }

            /* renamed from: n */
            public static final Unit m196486n(InterfaceC58411a interfaceC58411a, CreditCardCtaButton.Action action) {
                interfaceC58411a.mo167032s(InterfaceC28019b.a.f103874a);
                return Unit.f159932a;
            }

            /* renamed from: r */
            public static final Unit m196487r(Function0 function0, CreditCardCtaButton.Action action) {
                function0.invoke();
                return Unit.f159932a;
            }

            /* renamed from: v */
            public static final Unit m196488v(InterfaceC58411a interfaceC58411a, String id4, String value) {
                Intrinsics.checkNotNullParameter(id4, "id");
                Intrinsics.checkNotNullParameter(value, "value");
                interfaceC58411a.mo167032s(new InterfaceC28019b.OnValueChange(id4, value));
                return Unit.f159932a;
            }

            /* renamed from: w */
            public static final Unit m196489w(BottomSheetState bottomSheetState, CreditCardSheetContent content) {
                Intrinsics.checkNotNullParameter(content, "content");
                bottomSheetState.m217880g(content);
                return Unit.f159932a;
            }

            /* renamed from: x */
            public static final Unit m196490x(InterfaceC58411a interfaceC58411a, RemoteValidationData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                interfaceC58411a.mo167032s(new InterfaceC28019b.b(data));
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m196491m(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            /* renamed from: m */
            public final void m196491m(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
                int i15;
                Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                if ((i14 & 6) == 0) {
                    i15 = i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2);
                } else {
                    i15 = i14;
                }
                if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1392050380, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.FormScreen.<anonymous>.<anonymous> (FormScreen.kt:64)");
                }
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "formContent");
                InterfaceC58394b interfaceC58394b = this.f251866d;
                LazyListState lazyListState = this.f251867e;
                interfaceC3048a.mo12271u(-144104129);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f251868f);
                final InterfaceC58411a interfaceC58411a = this.f251868f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: qu1.m0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63146r0.a.C90091a.m196486n(interfaceC58411a, (CreditCardCtaButton.Action) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-144099300);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f251869g);
                final Function0<Unit> function0 = this.f251869g;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: qu1.n0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63146r0.a.C90091a.m196487r(function0, (CreditCardCtaButton.Action) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function1 function12 = (Function1) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-144095908);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f251868f);
                final InterfaceC58411a interfaceC58411a2 = this.f251868f;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function2() { // from class: qu1.o0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C63146r0.a.C90091a.m196488v(interfaceC58411a2, (String) obj, (String) obj2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                Function2 function2 = (Function2) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-144090664);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.f251870h);
                final BottomSheetState bottomSheetState = this.f251870h;
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: qu1.p0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63146r0.a.C90091a.m196489w(bottomSheetState, (CreditCardSheetContent) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                Function1 function13 = (Function1) objMo12199O4;
                interfaceC3048a.mo12262r();
                Function1<InterfaceC20687a, Unit> function14 = this.f251871i;
                interfaceC3048a.mo12271u(-144086085);
                boolean zMo12203Q4 = interfaceC3048a.mo12203Q(this.f251868f);
                final InterfaceC58411a interfaceC58411a3 = this.f251868f;
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12203Q4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: qu1.q0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63146r0.a.C90091a.m196490x(interfaceC58411a3, (RemoteValidationData) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                C63131k.m196442e(modifierM15206a, paddingValues, interfaceC58394b, lazyListState, function1, function12, function2, function13, function14, (Function1) objMo12199O5, interfaceC3048a, ((i15 << 3) & 112) | 6, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(BottomSheetState bottomSheetState, String str, InterfaceC58394b interfaceC58394b, LazyListState lazyListState, InterfaceC58411a interfaceC58411a, Function1<? super InterfaceC20687a, Unit> function1) {
            this.f251860d = bottomSheetState;
            this.f251861e = str;
            this.f251862f = interfaceC58394b;
            this.f251863g = lazyListState;
            this.f251864h = interfaceC58411a;
            this.f251865i = function1;
        }

        /* renamed from: i */
        public static final Unit m196478i(BottomSheetState bottomSheetState) {
            bottomSheetState.m217876c();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m196479k(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m196480h(final Function0<Unit> onEarlyExit, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(onEarlyExit, "onEarlyExit");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12203Q(onEarlyExit) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1671314849, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.FormScreen.<anonymous> (FormScreen.kt:56)");
            }
            BottomSheetState bottomSheetState = this.f251860d;
            String str = this.f251861e;
            interfaceC3048a.mo12271u(-725992833);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f251860d);
            final BottomSheetState bottomSheetState2 = this.f251860d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: qu1.k0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63146r0.a.m196478i(bottomSheetState2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C69783q.m217866f(null, bottomSheetState, str, (Function0) objMo12199O, onEarlyExit, C76975c.m241308e(-1392050380, true, new C90091a(this.f251862f, this.f251863g, this.f251864h, onEarlyExit, this.f251860d, this.f251865i), interfaceC3048a, 54), interfaceC3048a, ((i15 << 12) & 57344) | 196608, 1);
            boolean z14 = ((Boolean) interfaceC3048a.mo12231e(C7024c.m30037c())).booleanValue() && !this.f251860d.m217878e();
            interfaceC3048a.mo12271u(-725951827);
            boolean z15 = (i15 & 14) == 4;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: qu1.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63146r0.a.m196479k(onEarlyExit);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C21020d.m61607a(z14, (Function0) objMo12199O2, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0, InterfaceC3048a interfaceC3048a, Integer num) {
            m196480h(function0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0131  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m196468h(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final qt1.InterfaceC63068a r22, final java.lang.String r23, @org.jetbrains.annotations.NotNull final ou1.InterfaceC58394b r24, @org.jetbrains.annotations.NotNull final ov1.InterfaceC58411a r25, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.lazy.LazyListState r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cu1.InterfaceC20687a, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qu1.C63146r0.m196468h(androidx.compose.ui.Modifier, qt1.a, java.lang.String, ou1.b, ov1.a, androidx.compose.foundation.lazy.LazyListState, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m196469i(InterfaceC63068a interfaceC63068a) {
        interfaceC63068a.onSessionRestart();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m196470j(Function1 function1) {
        function1.invoke(InterfaceC20687a.a.f71357a);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m196471k(Modifier modifier, InterfaceC63068a interfaceC63068a, String str, InterfaceC58394b interfaceC58394b, InterfaceC58411a interfaceC58411a, LazyListState lazyListState, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196468h(modifier, interfaceC63068a, str, interfaceC58394b, interfaceC58411a, lazyListState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m196472l(Function1 function1) {
        function1.invoke(InterfaceC20687a.b.f71358a);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m196473m(Function1 function1) {
        function1.invoke(InterfaceC20687a.e.f71361a);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m196474n(Function1 function1) {
        function1.invoke(InterfaceC20687a.a.f71357a);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m196475o(Function1 function1, CreditCardCtaButton.Action action) {
        function1.invoke(new InterfaceC20687a.c(action));
        return Unit.f159932a;
    }
}
