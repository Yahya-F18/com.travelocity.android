package pw2;

import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tv2.C74247k0;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xv2.C84037a;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripItinerarySnackBarManager.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a=\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/material/h3;", "snackBarHostState", "Lxv3/o0;", "scope", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "actionPerformed", "g", "(Landroidx/compose/material/h3;Lxv3/o0;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "d", "(Ltz2/v;Lxv3/o0;Landroidx/compose/material/h3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.f2 */
/* loaded from: classes2.dex */
public final class C61379f2 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: pw2.f2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244123d;

        /* renamed from: e */
        public /* synthetic */ Object f244124e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f244125f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f244126g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f244127h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f244128i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f244125f = interfaceC77835d;
            this.f244126g = coroutineContext;
            this.f244127h = function1;
            this.f244128i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f244125f, this.f244126g, this.f244127h, this.f244128i, continuation);
            aVar.f244124e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f244123d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f244124e;
            this.f244125f.subscribe(Reflection.m123839c(C74247k0.class), interfaceC84103o0, this.f244126g, this.f244127h, this.f244128i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripItinerarySnackBarManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripItinerarySnackBarManagerKt$SubscribeToEGSignals$1$1$1", m123675f = "TripItinerarySnackBarManager.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: pw2.f2$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244129d;

        /* renamed from: e */
        public final /* synthetic */ C74247k0 f244130e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f244131f;

        /* renamed from: g */
        public final /* synthetic */ C2749h3 f244132g;

        /* compiled from: TripItinerarySnackBarManager.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.f2$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f244133a;

            static {
                int[] iArr = new int[EnumC2754i3.values().length];
                try {
                    iArr[EnumC2754i3.ActionPerformed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f244133a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C74247k0 c74247k0, Function0<Unit> function0, C2749h3 c2749h3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f244130e = c74247k0;
            this.f244131f = function0;
            this.f244132g = c2749h3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f244130e, this.f244131f, this.f244132g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function0<Unit> function0;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f244129d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                TripsToastSignalPayload payload = this.f244130e.getPayload();
                C2749h3 c2749h3 = this.f244132g;
                String toastText = payload.getToastText();
                String actionLabel = payload.getActionLabel();
                EnumC2739f3 enumC2739f3 = EnumC2739f3.Short;
                this.f244129d = 1;
                obj = c2749h3.m10862d(toastText, actionLabel, enumC2739f3, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            if (a.f244133a[((EnumC2754i3) obj).ordinal()] == 1 && (function0 = this.f244131f) != null) {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m191811d(final InterfaceC74590v interfaceC74590v, final InterfaceC84103o0 interfaceC84103o0, final C2749h3 c2749h3, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-218214897);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-218214897, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.SubscribeToEGSignals (TripItinerarySnackBarManager.kt:41)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(395177309);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.d2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61379f2.m191812e(interfaceC74590v, interfaceC84103o0, function0, c2749h3, (C74247k0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            Unit unit = Unit.f159932a;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object aVar = new a(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O2 = aVar;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.e2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61379f2.m191813f(interfaceC74590v, interfaceC84103o0, c2749h3, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m191812e(InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, Function0 function0, C2749h3 c2749h3, C74247k0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        C84037a.m264406c(interfaceC74590v, signal.getPayload().getImpressionAnalytics(), null, 2, null);
        C84086k.m264625d(interfaceC84103o0, null, null, new b(signal, function0, c2749h3, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m191813f(InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191811d(interfaceC74590v, interfaceC84103o0, c2749h3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m191814g(@NotNull C2749h3 snackBarHostState, InterfaceC84103o0 interfaceC84103o0, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final C2749h3 c2749h3;
        final InterfaceC74590v interfaceC74590v2;
        final InterfaceC84103o0 interfaceC84103o02;
        final Function0<Unit> function02;
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2042303651);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(snackBarHostState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= ((i15 & 2) == 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0)) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= ((i15 & 4) == 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC74590v)) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
            interfaceC74590v2 = interfaceC74590v;
            interfaceC84103o02 = interfaceC84103o0;
            c2749h3 = snackBarHostState;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                if ((i15 & 2) != 0) {
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                        interfaceC3048aMo12172C.mo12187I(c53498u);
                        objMo12199O = c53498u;
                    }
                    interfaceC84103o0 = ((C53498u) objMo12199O).getCoroutineScope();
                    i16 &= -113;
                }
                if ((i15 & 4) != 0) {
                    interfaceC74590v = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                    i16 &= -897;
                }
                if (i17 != 0) {
                    function0 = null;
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 2) != 0) {
                    i16 &= -113;
                }
                if ((i15 & 4) != 0) {
                    i16 &= -897;
                }
            }
            InterfaceC84103o0 interfaceC84103o03 = interfaceC84103o0;
            InterfaceC74590v interfaceC74590v3 = interfaceC74590v;
            Function0<Unit> function03 = function0;
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(2042303651, i16, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripItinerarySnackBarManager (TripItinerarySnackBarManager.kt:26)");
            }
            m191811d(interfaceC74590v3, interfaceC84103o03, snackBarHostState, function03, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (i16 & 112) | ((i16 << 6) & 896) | (i16 & 7168));
            c2749h3 = snackBarHostState;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC74590v2 = interfaceC74590v3;
            interfaceC84103o02 = interfaceC84103o03;
            function02 = function03;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.c2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61379f2.m191815h(c2749h3, interfaceC84103o02, interfaceC74590v2, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m191815h(C2749h3 c2749h3, InterfaceC84103o0 interfaceC84103o0, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191814g(c2749h3, interfaceC84103o0, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
