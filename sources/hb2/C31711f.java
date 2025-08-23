package hb2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90400w0;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import rz2.C66903q;
import tv2.C74229b0;
import vj0.InterfaceC77835d;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: NotificationPermissionRequestReceiver.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0007²\u0006\u000e\u0010\u0004\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "e", "(Landroidx/compose/runtime/a;I)V", "", "showDialog", "Lkotlin/Function0;", "performMutation", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb2.f */
/* loaded from: classes19.dex */
public final class C31711f {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: hb2.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f119210d;

        /* renamed from: e */
        public /* synthetic */ Object f119211e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f119212f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f119213g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f119214h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f119215i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f119212f = interfaceC77835d;
            this.f119213g = coroutineContext;
            this.f119214h = function1;
            this.f119215i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f119212f, this.f119213g, this.f119214h, this.f119215i, continuation);
            aVar.f119211e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f119210d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f119211e;
            this.f119212f.subscribe(Reflection.m123839c(C74229b0.class), interfaceC84103o0, this.f119213g, this.f119214h, this.f119215i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static final void m94151e(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1493814229);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1493814229, i14, -1, "com.eg.shareduicomponents.legacy.trips.composables.NotificationPermissionRequestReceiver (NotificationPermissionRequestReceiver.kt:13)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(1290738681);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1290740662);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(new Function0() { // from class: hb2.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31711f.m94156j();
                    }
                }, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1290744381);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: hb2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31711f.m94159m(interfaceC53449i12, interfaceC53449i1, (C74229b0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            Unit unit = Unit.f159932a;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                a aVar = new a(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O4 = aVar;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(unit, (Function2) objMo12199O4, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12271u(1290747635);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: hb2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31711f.m94153g(interfaceC53449i1, interfaceC53449i12);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function0 function0 = (Function0) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            if (m94152f(interfaceC53449i1)) {
                C90400w0.m59833f(function0, function0, interfaceC3048aMo12172C, 54, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31711f.m94154h(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final boolean m94152f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final Unit m94153g(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m94155i(interfaceC53449i1, false);
        m94157k(interfaceC53449i12).invoke();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m94154h(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94151e(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m94155i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final Unit m94156j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Function0<Unit> m94157k(InterfaceC53449i1<Function0<Unit>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: l */
    public static final void m94158l(InterfaceC53449i1<Function0<Unit>> interfaceC53449i1, Function0<Unit> function0) {
        interfaceC53449i1.setValue(function0);
    }

    /* renamed from: m */
    public static final Unit m94159m(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C74229b0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m94158l(interfaceC53449i1, it.getPayload());
        m94155i(interfaceC53449i12, true);
        return Unit.f159932a;
    }
}
