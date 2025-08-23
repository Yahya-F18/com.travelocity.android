package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import kotlin.C38613e;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90417c;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n12.C53587g0;
import n12.SweepstakesDashboardData;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import t12.C71359s;
import t12.SweepstakesSignUpData;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: SweepstakesDashboardNavHandler.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a~\u0010\u0010\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001aG\u0010\u0017\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ln12/h;", "state", "Lkotlin/Function0;", "", "onFinish", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "shareText", "onShare", "onLogin", "onPlayTrivia", "retryAction", "g", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ln0/i1;", "", "showSignUpSheet", "Luz2/d$c;", "value", "d", "(Ln0/i1;Luz2/d$c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s12.d */
/* loaded from: classes19.dex */
public final class C67026d {

    /* compiled from: SweepstakesDashboardNavHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesDashboardNavHandlerKt$HandleSignUpSheet$1$1", m123675f = "SweepstakesDashboardNavHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: s12.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f268295d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f268296e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f268296e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f268296e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f268295d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f268296e.setValue(Boxing.m123669a(true));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m210130d(final InterfaceC53449i1<Boolean> interfaceC53449i1, final AbstractC76863d.Success<SweepstakesDashboardData> success, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        SweepstakesSignUpData signUpScreen;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-241831705);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(success) : interfaceC3048aMo12172C.mo12203Q(success) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-241831705, i15, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.HandleSignUpSheet (SweepstakesDashboardNavHandler.kt:55)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1226003543);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (interfaceC53449i1.getValue().booleanValue() && (signUpScreen = success.mo240752a().getSignUpScreen()) != null) {
                interfaceC3048aMo12172C.mo12271u(558422303);
                boolean z15 = (i16 == 4) | ((i15 & 7168) == 2048);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: s12.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C67026d.m210131e(interfaceC53449i1, function02);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C71359s.m223087F(signUpScreen, function0, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 >> 3) & 112);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s12.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C67026d.m210132f(interfaceC53449i1, success, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m210131e(InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m210132f(InterfaceC53449i1 interfaceC53449i1, AbstractC76863d.Success success, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m210130d(interfaceC53449i1, success, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m210133g(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SweepstakesDashboardData>> state, @NotNull Function0<Unit> function0, @NotNull final Function1<? super String, Unit> onShare, @NotNull final Function0<Unit> onLogin, @NotNull final Function0<Unit> onPlayTrivia, @NotNull final Function0<Unit> retryAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> onFinish = function0;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onShare, "onShare");
        Intrinsics.checkNotNullParameter(onLogin, "onLogin");
        Intrinsics.checkNotNullParameter(onPlayTrivia, "onPlayTrivia");
        Intrinsics.checkNotNullParameter(retryAction, "retryAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1732963936);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onFinish) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onShare) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLogin) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPlayTrivia) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retryAction) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1732963936, i16, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesDashboardNavHandler (SweepstakesDashboardNavHandler.kt:23)");
            }
            AbstractC76863d<SweepstakesDashboardData> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1287149295);
                interfaceC3048aMo12172C.mo12271u(-2119730182);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                AbstractC76863d.Success success = (AbstractC76863d.Success) value;
                int i17 = i16 << 3;
                C53587g0.m167978Z((SweepstakesDashboardData) success.mo240752a(), onFinish, onPlayTrivia, onShare, interfaceC3048aMo12172C, (i16 & 112) | ((i16 >> 6) & 896) | (i17 & 7168));
                if (((SweepstakesDashboardData) success.mo240752a()).getSignUpScreen() == null) {
                    onFinish = function0;
                } else {
                    m210130d(interfaceC53449i1, success, function0, onLogin, interfaceC3048aMo12172C, (AbstractC76863d.Success.f311906j << 3) | 6 | (i17 & 896) | (i16 & 7168));
                    onFinish = function0;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-1286691983);
                C38613e.m115479b(null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-2119732634);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1286602734);
                C90417c.m115474b(onFinish, retryAction, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | ((i16 >> 12) & 112));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s12.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C67026d.m210134h(state, onFinish, onShare, onLogin, onPlayTrivia, retryAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m210134h(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function1 function1, Function0 function02, Function0 function03, Function0 function04, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m210133g(interfaceC53426d3, function0, function1, function02, function03, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
