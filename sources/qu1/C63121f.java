package qu1;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import cu1.InterfaceC20687a;
import cu1.InterfaceC20688b;
import du3.C23268a;
import ht1.C32978c;
import ht1.C32979d;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mt1.C53159a;
import mt1.C53160b;
import mt1.C53161c;
import mv1.C53243a;
import nt1.C56022a;
import nv1.C56279h;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import ou1.InterfaceC58394b;
import oz2.InterfaceC59117a;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p699wb.CreditCardApplicationFormScreenQuery;
import p727x4.C81550a;
import p727x4.C81552c;
import pt1.C60958a;
import qt1.C63073f;
import qt1.InterfaceC63068a;
import re.CreditCardApplicationFormScreen;
import re.CreditCardInactivityAndTimeout;
import rz2.C66903q;
import st1.C69667a;
import su1.C69746e2;
import su1.C69778o0;
import uz2.AbstractC76863d;
import wr3.C80813a;
import xv3.InterfaceC84103o0;

/* compiled from: CreditCardApplicationForm.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aQ\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0013\u001a\u00020\b*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lwb/r$c;", "state", "Lkotlin/Function1;", "Lcu1/b;", "", "onNavigationEvent", "", "acquisitionId", "Lqt1/a;", "sessionTimeoutHandler", "e", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lqt1/a;Landroidx/compose/runtime/a;II)V", "Lcu1/a;", "Lqt1/f;", "uiLinkActionHandler", "k", "(Lcu1/a;Lqt1/f;Lkotlin/jvm/functions/Function1;)V", "Lwb/r$b;", "data", "Lmv1/a;", "i", "(Lwb/r$b;Ljava/lang/String;Landroidx/compose/runtime/a;I)Lmv1/a;", "Lou1/b;", "uiState", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu1.f */
/* loaded from: classes18.dex */
public final class C63121f {

    /* compiled from: CreditCardApplicationForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.CreditCardApplicationFormKt$CreditCardApplicationForm$1$1$1", m123675f = "CreditCardApplicationForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: qu1.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f251796d;

        /* renamed from: e */
        public final /* synthetic */ CreditCardApplicationFormScreenQuery.CreditCardApplicationFormScreen f251797e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC63068a f251798f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CreditCardApplicationFormScreenQuery.CreditCardApplicationFormScreen creditCardApplicationFormScreen, InterfaceC63068a interfaceC63068a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f251797e = creditCardApplicationFormScreen;
            this.f251798f = interfaceC63068a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f251797e, this.f251798f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CreditCardApplicationFormScreen.InactivityAndTimeout inactivityAndTimeout;
            CreditCardInactivityAndTimeout creditCardInactivityAndTimeout;
            C23268a.m68194g();
            if (this.f251796d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CreditCardApplicationFormScreen creditCardApplicationFormScreen = this.f251797e.getCreditCardApplicationFormScreen();
            if (creditCardApplicationFormScreen != null && (inactivityAndTimeout = creditCardApplicationFormScreen.getInactivityAndTimeout()) != null && (creditCardInactivityAndTimeout = inactivityAndTimeout.getCreditCardInactivityAndTimeout()) != null) {
                this.f251798f.onSessionStart(creditCardInactivityAndTimeout);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static final void m196430e(Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<CreditCardApplicationFormScreenQuery.Data>> state, @NotNull final Function1<? super InterfaceC20688b, Unit> onNavigationEvent, @NotNull final String acquisitionId, @NotNull final InterfaceC63068a sessionTimeoutHandler, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onNavigationEvent, "onNavigationEvent");
        Intrinsics.checkNotNullParameter(acquisitionId, "acquisitionId");
        Intrinsics.checkNotNullParameter(sessionTimeoutHandler, "sessionTimeoutHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-590214571);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onNavigationEvent) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(acquisitionId) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(sessionTimeoutHandler) : interfaceC3048aMo12172C.mo12203Q(sessionTimeoutHandler) ? 16384 : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-590214571, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.CreditCardApplicationForm (CreditCardApplicationForm.kt:38)");
            }
            AbstractC76863d<CreditCardApplicationFormScreenQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-106500730);
                CreditCardApplicationFormScreenQuery.CreditCardApplicationFormScreen creditCardApplicationFormScreen = ((CreditCardApplicationFormScreenQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getCreditCardApplicationFormScreen();
                if (creditCardApplicationFormScreen == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    final C63073f c63073f = new C63073f((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
                    C53243a c53243aM196434i = m196434i(creditCardApplicationFormScreen, acquisitionId, interfaceC3048aMo12172C, (i16 >> 6) & 112);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c53243aM196434i.m175392M3(), null, null, null, interfaceC3048a2, 0, 7);
                    Unit unit = Unit.f159932a;
                    interfaceC3048a2.mo12271u(991512600);
                    boolean zMo12203Q = interfaceC3048a2.mo12203Q(creditCardApplicationFormScreen) | ((57344 & i16) == 16384 || ((i16 & 32768) != 0 && interfaceC3048a2.mo12203Q(sessionTimeoutHandler)));
                    Object objMo12199O = interfaceC3048a2.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new a(creditCardApplicationFormScreen, sessionTimeoutHandler, null);
                        interfaceC3048a2.mo12187I(objMo12199O);
                    }
                    interfaceC3048a2.mo12262r();
                    C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a2, 6);
                    InterfaceC58394b interfaceC58394bM196431f = m196431f(interfaceC53426d3M242495c);
                    interfaceC3048a2.mo12271u(-557604245);
                    if (interfaceC58394bM196431f != null) {
                        CreditCardApplicationFormScreen creditCardApplicationFormScreen2 = creditCardApplicationFormScreen.getCreditCardApplicationFormScreen();
                        String toolbarTitle = creditCardApplicationFormScreen2 != null ? creditCardApplicationFormScreen2.getToolbarTitle() : null;
                        interfaceC3048a2.mo12271u(-1215045382);
                        boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(c63073f) | ((i16 & 896) == 256);
                        Object objMo12199O2 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: qu1.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C63121f.m196432g(c63073f, onNavigationEvent, (InterfaceC20687a) obj);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a2.mo12262r();
                        int i18 = (i16 & 14) | ((i16 >> 9) & 112) | ((i16 << 12) & 3670016);
                        String str = toolbarTitle;
                        Modifier modifier4 = modifier3;
                        C69746e2.m217774d(modifier4, sessionTimeoutHandler, c53243aM196434i, interfaceC58394bM196431f, str, (Function1) objMo12199O2, onNavigationEvent, interfaceC3048a2, i18, 0);
                        modifier3 = modifier4;
                    }
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (value instanceof AbstractC76863d.Error) {
                    interfaceC3048a2.mo12271u(-105054394);
                    interfaceC3048a2.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Loading)) {
                        interfaceC3048a2.mo12271u(-557626732);
                        interfaceC3048a2.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048a2.mo12271u(-105019209);
                    C69778o0.m217859b(null, interfaceC3048a2, 0, 1);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier5 = modifier3;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63121f.m196433h(modifier5, state, onNavigationEvent, acquisitionId, sessionTimeoutHandler, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final InterfaceC58394b m196431f(InterfaceC53426d3<? extends InterfaceC58394b> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: g */
    public static final Unit m196432g(C63073f c63073f, Function1 function1, InterfaceC20687a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m196436k(action, c63073f, function1);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m196433h(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function1 function1, String str, InterfaceC63068a interfaceC63068a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196430e(modifier, interfaceC53426d3, function1, str, interfaceC63068a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final C53243a m196434i(final CreditCardApplicationFormScreenQuery.CreditCardApplicationFormScreen creditCardApplicationFormScreen, final String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2036944068);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2036944068, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.applicationFormViewModel (CreditCardApplicationForm.kt:145)");
        }
        InterfaceC59117a interfaceC59117aCreate = ((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create();
        final C32978c c32978c = new C32978c(interfaceC59117aCreate, new C69667a());
        final C32979d c32979d = new C32979d(new C53161c(interfaceC59117aCreate));
        interfaceC3048a.mo12271u(-1581402913);
        boolean zMo12203Q = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(str)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(creditCardApplicationFormScreen) | interfaceC3048a.mo12203Q(c32978c) | interfaceC3048a.mo12203Q(c32979d);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: qu1.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C63121f.m196435j(creditCardApplicationFormScreen, c32978c, c32979d, str, (C53243a.a) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1968695051);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        C4095g1.c cVarM175399b = C56279h.m175399b(interfaceC4101i1M258235a, interfaceC3048a, 0);
        AbstractC78835a abstractC78835aM255718b = interfaceC4101i1M258235a instanceof InterfaceC4121o ? C80813a.m255718b(((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras(), function1) : C80813a.m255718b(AbstractC78835a.a.f323498b, function1);
        interfaceC3048a.mo12197N(1729797275);
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C53243a.class), interfaceC4101i1M258235a, null, cVarM175399b, abstractC78835aM255718b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        C53243a c53243a = (C53243a) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c53243a;
    }

    /* renamed from: j */
    public static final C53243a m196435j(CreditCardApplicationFormScreenQuery.CreditCardApplicationFormScreen creditCardApplicationFormScreen, C32978c c32978c, C32979d c32979d, String str, C53243a.a factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return factory.create(new C56022a(), new C53159a(creditCardApplicationFormScreen, new C60958a(new C53160b())).m166803c(), c32978c, c32979d, str);
    }

    /* renamed from: k */
    public static final void m196436k(InterfaceC20687a interfaceC20687a, C63073f c63073f, final Function1<? super InterfaceC20688b, Unit> function1) {
        if (interfaceC20687a instanceof InterfaceC20687a.a) {
            function1.invoke(InterfaceC20688b.d.f71366a);
        } else if (interfaceC20687a instanceof InterfaceC20687a.c) {
            function1.invoke(InterfaceC20688b.f.f71369a);
        } else if (interfaceC20687a instanceof InterfaceC20687a.d) {
            c63073f.m196315b(((InterfaceC20687a.d) interfaceC20687a).getAction(), new Function1() { // from class: qu1.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C63121f.m196437l(function1, (UiLinkAction) obj);
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m196437l(Function1 function1, UiLinkAction link) {
        Intrinsics.checkNotNullParameter(link, "link");
        function1.invoke(new InterfaceC20688b.NavigateToWebView(link));
        return Unit.f159932a;
    }
}
