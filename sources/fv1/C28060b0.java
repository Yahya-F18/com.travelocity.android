package fv1;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5605i0;
import bu1.CreditCardApplicationData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import cu1.InterfaceC20688b;
import du3.C23268a;
import jt1.C37988c;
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
import lt1.C45273f;
import nv1.C56279h;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p692w4.AbstractC78835a;
import p699wb.CreditCardApplicationPrefillScreenQuery;
import p727x4.C81550a;
import p727x4.C81552c;
import qt1.C63073f;
import rv1.C66082b;
import rz2.C66903q;
import su1.C69778o0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import wr3.C80813a;
import xv3.InterfaceC84103o0;

/* compiled from: CreditCardApplicationPrefillScreen.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aU\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lwb/s$d;", "state", "Lkotlin/Function1;", "Lcu1/b;", "", "onNavigationEvent", "Lbu1/a;", "setApplicationData", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fv1.b0 */
/* loaded from: classes18.dex */
public final class C28060b0 {

    /* compiled from: CreditCardApplicationPrefillScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.savetime.CreditCardApplicationPrefillScreenKt$CreditCardApplicationPrefillScreen$1$2$1", m123675f = "CreditCardApplicationPrefillScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fv1.b0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f104050d;

        /* renamed from: e */
        public final /* synthetic */ Function1<CreditCardApplicationData, Unit> f104051e;

        /* renamed from: f */
        public final /* synthetic */ C66082b f104052f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super CreditCardApplicationData, Unit> function1, C66082b c66082b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f104051e = function1;
            this.f104052f = c66082b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f104051e, this.f104052f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f104050d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f104051e.invoke(new CreditCardApplicationData(this.f104052f.getAcquisitionId(), this.f104052f.getCardType()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: f */
    public static final void m83559f(Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<CreditCardApplicationPrefillScreenQuery.Data>> state, @NotNull final Function1<? super InterfaceC20688b, Unit> onNavigationEvent, @NotNull final Function1<? super CreditCardApplicationData, Unit> setApplicationData, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onNavigationEvent, "onNavigationEvent");
        Intrinsics.checkNotNullParameter(setApplicationData, "setApplicationData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1020761881);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(setApplicationData) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1020761881, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.prefill.savetime.CreditCardApplicationPrefillScreen (CreditCardApplicationPrefillScreen.kt:28)");
            }
            AbstractC76863d<CreditCardApplicationPrefillScreenQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-899625465);
                final CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen creditCardApplicationPrefillScreen = ((CreditCardApplicationPrefillScreenQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getCreditCardApplicationPrefillScreen();
                if (creditCardApplicationPrefillScreen == null) {
                    modifier2 = modifier3;
                } else {
                    final C63073f c63073f = new C63073f((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
                    final C37988c c37988c = new C37988c(((InterfaceC59117a.a) interfaceC3048aMo12172C.mo12231e(C66903q.m209711J())).create());
                    final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                    interfaceC3048aMo12172C.mo12271u(-919851161);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(creditCardApplicationPrefillScreen) | interfaceC3048aMo12172C.mo12203Q(c37988c) | interfaceC3048aMo12172C.mo12203Q(tracking);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: fv1.w
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C28060b0.m83560g(creditCardApplicationPrefillScreen, c37988c, tracking, (C66082b.b) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    Function1 function1 = (Function1) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1968695051);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, C81550a.f337112c);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    C4095g1.c cVarM175399b = C56279h.m175399b(interfaceC4101i1M258235a, interfaceC3048aMo12172C, 0);
                    AbstractC78835a abstractC78835aM255718b = interfaceC4101i1M258235a instanceof InterfaceC4121o ? C80813a.m255718b(((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras(), function1) : C80813a.m255718b(AbstractC78835a.a.f323498b, function1);
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    int i18 = i16;
                    AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C66082b.class), interfaceC4101i1M258235a, null, cVarM175399b, abstractC78835aM255718b, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12221Z();
                    interfaceC3048aMo12172C.mo12262r();
                    C66082b c66082b = (C66082b) abstractC4086d1M258242e;
                    InterfaceC5605i0<InterfaceC20688b> navigationEvent = c66082b.getNavigationEvent();
                    interfaceC3048aMo12172C.mo12271u(-919839828);
                    int i19 = i18 & 896;
                    boolean z14 = i19 == 256;
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: fv1.x
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C28060b0.m83561h(onNavigationEvent, (InterfaceC20688b) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C45273f.m142988b(navigationEvent, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 1);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                    interfaceC3048aMo12172C.mo12271u(-919836513);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c66082b) | ((i18 & 7168) == 2048);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new a(setApplicationData, c66082b, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
                    interfaceC3048aMo12172C.mo12271u(-919825826);
                    boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c63073f) | (i19 == 256);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: fv1.y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C28060b0.m83562i(c63073f, onNavigationEvent, (UiLinkAction) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    modifier2 = modifier3;
                    C28076p.m83600e(modifier2, null, creditCardApplicationPrefillScreen, (Function1) objMo12199O4, c66082b, interfaceC3048aMo12172C, i18 & 14, 2);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier2 = modifier3;
                if (value instanceof AbstractC76863d.Error) {
                    interfaceC3048aMo12172C.mo12271u(-897801456);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(value instanceof AbstractC76863d.Loading)) {
                        interfaceC3048aMo12172C.mo12271u(-721758733);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-897766271);
                    C69778o0.m217859b(null, interfaceC3048aMo12172C, 0, 1);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier4 = modifier2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fv1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28060b0.m83564k(modifier4, state, onNavigationEvent, setApplicationData, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final C66082b m83560g(CreditCardApplicationPrefillScreenQuery.CreditCardApplicationPrefillScreen creditCardApplicationPrefillScreen, C37988c c37988c, InterfaceC74590v interfaceC74590v, C66082b.b factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return factory.create(creditCardApplicationPrefillScreen, c37988c, interfaceC74590v);
    }

    /* renamed from: h */
    public static final Unit m83561h(Function1 function1, InterfaceC20688b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m83562i(C63073f c63073f, final Function1 function1, UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
        c63073f.m196315b(uiLinkAction, new Function1() { // from class: fv1.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C28060b0.m83563j(function1, (UiLinkAction) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m83563j(Function1 function1, UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new InterfaceC20688b.NavigateToWebView(it));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m83564k(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83559f(modifier, interfaceC53426d3, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
