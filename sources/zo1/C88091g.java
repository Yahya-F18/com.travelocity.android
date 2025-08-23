package zo1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.C9031R;
import du3.C23268a;
import jm1.C37246k1;
import jm1.NoInternetFailurePayload;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66903q;
import vj0.InterfaceC77835d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;
import zo1.C88091g;

/* compiled from: NoInternetSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a%\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n²\u0006\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "k", "(Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/f2;", "bottomSheetDialogState", "Lkotlin/Function0;", "onRetry", "g", "(Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "retryOperation", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zo1.g */
/* loaded from: classes18.dex */
public final class C88091g {

    /* compiled from: NoInternetSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.noInternetSheet.NoInternetSheetKt$NoInternetContent$1$1$1$1", m123675f = "NoInternetSheet.kt", m123676l = {132}, m123677m = "invokeSuspend")
    /* renamed from: zo1.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f364470d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f364471e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f364471e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f364471e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f364470d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f364471e;
                this.f364470d = 1;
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

    /* compiled from: NoInternetSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.noInternetSheet.NoInternetSheetKt$NoInternetContent$1$2$1$1", m123675f = "NoInternetSheet.kt", m123676l = {150}, m123677m = "invokeSuspend")
    /* renamed from: zo1.g$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f364472d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f364473e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f364473e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f364473e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f364472d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f364473e;
                this.f364472d = 1;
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NoInternetSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.noInternetSheet.NoInternetSheetKt$NoInternetSheet$1$1", m123675f = "NoInternetSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zo1.g$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f364474d;

        /* renamed from: e */
        public /* synthetic */ Object f364475e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f364476f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f364477g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Function0<Unit>> f364478h;

        /* renamed from: i */
        public final /* synthetic */ C2738f2 f364479i;

        /* compiled from: NoInternetSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.noInternetSheet.NoInternetSheetKt$NoInternetSheet$1$1$1$2", m123675f = "NoInternetSheet.kt", m123676l = {57}, m123677m = "invokeSuspend")
        /* renamed from: zo1.g$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f364480d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f364481e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f364481e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f364481e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f364480d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f364481e;
                    this.f364480d = 1;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Function0<Unit>> interfaceC53449i1, C2738f2 c2738f2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f364476f = interfaceC77835d;
            this.f364477g = interfaceC84103o0;
            this.f364478h = interfaceC53449i1;
            this.f364479i = c2738f2;
        }

        /* renamed from: w */
        public static final Unit m277221w(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, C2738f2 c2738f2, C37246k1 c37246k1) {
            Function0<Unit> function0M111394a;
            NoInternetFailurePayload payload = c37246k1.getPayload();
            if (payload == null || (function0M111394a = payload.m111394a()) == null) {
                function0M111394a = new Function0() { // from class: zo1.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88091g.c.m277222x();
                    }
                };
            }
            C88091g.m277213n(interfaceC53449i1, function0M111394a);
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m277222x() {
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f364476f, this.f364477g, this.f364478h, this.f364479i, continuation);
            cVar.f364475e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f364474d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f364475e;
            InterfaceC77835d interfaceC77835d = this.f364476f;
            final InterfaceC84103o0 interfaceC84103o02 = this.f364477g;
            final InterfaceC53449i1<Function0<Unit>> interfaceC53449i1 = this.f364478h;
            final C2738f2 c2738f2 = this.f364479i;
            Function1 function1 = new Function1() { // from class: zo1.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C88091g.c.m277221w(interfaceC84103o02, interfaceC53449i1, c2738f2, (C37246k1) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37246k1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NoInternetSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.noInternetSheet.NoInternetSheetKt$NoInternetSheet$2$1$1", m123675f = "NoInternetSheet.kt", m123676l = {82}, m123677m = "invokeSuspend")
    /* renamed from: zo1.g$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f364482d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f364483e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2738f2 c2738f2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f364483e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f364483e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f364482d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f364483e;
                this.f364482d = 1;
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NoInternetSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zo1.g$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f364484d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Function0<Unit>> f364485e;

        /* compiled from: NoInternetSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zo1.g$e$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2738f2 f364486d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Function0<Unit>> f364487e;

            public a(C2738f2 c2738f2, InterfaceC53449i1<Function0<Unit>> interfaceC53449i1) {
                this.f364486d = c2738f2;
                this.f364487e = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m277224a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-314404920, i14, -1, "com.eg.shareduicomponents.checkout.platformModules.noInternetSheet.NoInternetSheet.<anonymous>.<anonymous> (NoInternetSheet.kt:69)");
                }
                C88091g.m277206g(this.f364486d, C88091g.m277212m(this.f364487e), interfaceC3048a, C2738f2.f14586e);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m277224a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public e(C2738f2 c2738f2, InterfaceC53449i1<Function0<Unit>> interfaceC53449i1) {
            this.f364484d = c2738f2;
            this.f364485e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m277223a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-571612717, i14, -1, "com.eg.shareduicomponents.checkout.platformModules.noInternetSheet.NoInternetSheet.<anonymous> (NoInternetSheet.kt:66)");
            }
            C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(-314404920, true, new a(this.f364484d, this.f364485e), interfaceC3048a, 54)), C3519q2.m15206a(Modifier.INSTANCE, "NoInternetSheet"), this.f364484d, true, false, false, null, interfaceC3048a, AbstractC7990d.c.f41033d | 27696 | (C2738f2.f14586e << 6), 96);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m277223a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m277206g(final C2738f2 c2738f2, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1318050289);
        if ((i14 & 6) == 0) {
            i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1318050289, i15, -1, "com.eg.shareduicomponents.checkout.platformModules.noInternetSheet.NoInternetContent (NoInternetSheet.kt:93)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM7573h, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            int i17 = i15;
            C18465v0.m46468a(C71330i.m223057b(C9031R.string.no_internet_sheet_heading, interfaceC3048aMo12172C, 0), new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 60);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(C71330i.m223057b(C9031R.string.no_internet_sheet_description, interfaceC3048aMo12172C, 0), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7573h2 = C2043r1.m7573h(C3519q2.m15206a(companion2, "RetryButton"), 0.0f, 1, null);
            EnumC82438h enumC82438h = EnumC82438h.f340253g;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(enumC82438h), null, C71330i.m223057b(C9031R.string.checkout_retry, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(373522166);
            int i18 = i17 & 14;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | (i18 == 4 || ((i17 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2))) | ((i17 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: zo1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88091g.m277207h(coroutineScope, function0, c2738f2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM7573h2, null, interfaceC3048aMo12172C, 384, 8);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48517z5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7573h3 = C2043r1.m7573h(C3519q2.m15206a(companion2, "CancelButton"), 0.0f, 1, null);
            EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), null, C71330i.m223057b(C9031R.string.checkout_cancel, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(373540821);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | (i18 == 4 || ((i17 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2)));
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: zo1.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88091g.m277208i(coroutineScope, c2738f2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O3, modifierM7573h3, null, interfaceC3048aMo12172C, 384, 8);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zo1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88091g.m277209j(c2738f2, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m277207h(InterfaceC84103o0 interfaceC84103o0, Function0 function0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m277208i(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m277209j(C2738f2 c2738f2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m277206g(c2738f2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m277210k(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-473011853);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-473011853, i14, -1, "com.eg.shareduicomponents.checkout.platformModules.noInternetSheet.NoInternetSheet (NoInternetSheet.kt:41)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            final C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, null, false, interfaceC3048aMo12172C, 6, 14);
            interfaceC3048aMo12172C.mo12271u(54161724);
            C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(54164501);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(new Function0() { // from class: zo1.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88091g.m277211l();
                    }
                }, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(54167015);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new c(interfaceC77835d, coroutineScope, interfaceC53449i1, c2738f2M10779j, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            if (c2738f2M10779j.m10812l()) {
                interfaceC3048aMo12172C.mo12271u(54201996);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: zo1.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C88091g.m277214o(coroutineScope, c2738f2M10779j);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20475j.m59705i(c20475j, new BottomSheetDialogData((Function0) objMo12199O4, C76975c.m241308e(-571612717, true, new e(c2738f2M10779j, interfaceC53449i1), interfaceC3048aMo12172C, 54), 0, 4, null), false, false, 6, null);
            } else {
                c20475j.m59708g();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zo1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88091g.m277215p(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m277211l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Function0<Unit> m277212m(InterfaceC53449i1<Function0<Unit>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: n */
    public static final void m277213n(InterfaceC53449i1<Function0<Unit>> interfaceC53449i1, Function0<Unit> function0) {
        interfaceC53449i1.setValue(function0);
    }

    /* renamed from: o */
    public static final Unit m277214o(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new d(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m277215p(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m277210k(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
