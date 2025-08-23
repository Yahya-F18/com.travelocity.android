package pw2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import rz2.C66903q;
import tv2.C74260r;
import tz2.InterfaceC74591w;
import u90.SmokeTestDialog;
import vj0.InterfaceC77835d;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: TripsItinerarayUIDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a+\u0010\u0007\u001a\u00020\u00002\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00000\u0003H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\u000e\u0010\t\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "h", "(Landroidx/compose/runtime/a;I)V", "Lkotlin/Function2;", "", "Lu90/t;", "onSignal", "e", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "showDialog", "smokeTestDialog", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.i3 */
/* loaded from: classes2.dex */
public final class C61401i3 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: pw2.i3$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244195d;

        /* renamed from: e */
        public /* synthetic */ Object f244196e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f244197f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f244198g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f244199h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f244200i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f244197f = interfaceC77835d;
            this.f244198g = coroutineContext;
            this.f244199h = function1;
            this.f244200i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f244197f, this.f244198g, this.f244199h, this.f244200i, continuation);
            aVar.f244196e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f244195d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f244196e;
            this.f244197f.subscribe(Reflection.m123839c(C74260r.class), interfaceC84103o0, this.f244198g, this.f244199h, this.f244200i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static final void m191846e(final Function2<? super Boolean, ? super SmokeTestDialog, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(331091622);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(331091622, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.SubscribeToSignals (TripsItinerarayUIDialog.kt:73)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(-1251116312);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.g3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61401i3.m191847f(function2, (C74260r) obj);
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
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.h3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61401i3.m191848g(function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m191847f(Function2 function2, C74260r it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.m234017a();
        throw null;
    }

    /* renamed from: g */
    public static final Unit m191848g(Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191846e(function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m191849h(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1433371403);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1433371403, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsItineraryUIDialog (TripsItinerarayUIDialog.kt:19)");
            }
            interfaceC3048aMo12172C.mo12271u(1487369827);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1487371840);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1487374643);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function2() { // from class: pw2.e3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C61401i3.m191854m(interfaceC53449i1, interfaceC53449i12, ((Boolean) obj).booleanValue(), (SmokeTestDialog) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            m191846e((Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            SmokeTestDialog smokeTestDialogM191852k = m191852k(interfaceC53449i12);
            if (smokeTestDialogM191852k != null) {
                ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                smokeTestDialogM191852k.m235889a();
                throw null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.f3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61401i3.m191850i(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m191850i(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191849h(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m191851j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: k */
    public static final SmokeTestDialog m191852k(InterfaceC53449i1<SmokeTestDialog> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: l */
    public static final void m191853l(InterfaceC53449i1<SmokeTestDialog> interfaceC53449i1, SmokeTestDialog smokeTestDialog) {
        interfaceC53449i1.setValue(smokeTestDialog);
    }

    /* renamed from: m */
    public static final Unit m191854m(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, boolean z14, SmokeTestDialog smokeTestDialog) {
        m191851j(interfaceC53449i1, z14);
        m191853l(interfaceC53449i12, smokeTestDialog);
        return Unit.f159932a;
    }
}
