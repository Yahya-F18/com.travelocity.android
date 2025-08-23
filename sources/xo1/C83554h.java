package xo1;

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
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import com.p063eg.shareduicomponents.checkout.common.composable.C9033a;
import du3.C23268a;
import jm1.C37212c;
import jm1.C37256n;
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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import md0.xx1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xo1.C83554h;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: ExitSheet.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u000e\u001a/\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lkotlin/Function0;", "", "onBackPressed", "i", "(Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/f2;", "bottomSheetDialogState", "onSecondaryButtonClick", "resetTimer", "g", "(Landroidx/compose/material/f2;Lmd0/xx1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "o", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetryProvider", "w", "(Ltz2/v;Ltz2/u;Ljava/lang/String;Lmd0/xx1;)V", "", "isSheetActive", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xo1.h */
/* loaded from: classes18.dex */
public final class C83554h {

    /* compiled from: ExitSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.exitSheet.ExitSheetKt$ExitSheet$1$1", m123675f = "ExitSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: xo1.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f344471d;

        /* renamed from: e */
        public /* synthetic */ Object f344472e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f344473f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f344474g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f344475h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f344476i;

        /* renamed from: j */
        public final /* synthetic */ C2738f2 f344477j;

        /* compiled from: ExitSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.exitSheet.ExitSheetKt$ExitSheet$1$1$1$1", m123675f = "ExitSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: xo1.h$a$a, reason: collision with other inner class name */
        public static final class C90311a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f344478d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f344479e;

            /* renamed from: f */
            public final /* synthetic */ C2738f2 f344480f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90311a(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Continuation<? super C90311a> continuation) {
                super(2, continuation);
                this.f344479e = interfaceC84103o0;
                this.f344480f = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90311a(this.f344479e, this.f344480f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f344478d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C9033a.m35720a(this.f344479e, this.f344480f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90311a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1, C2738f2 c2738f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f344473f = interfaceC77835d;
            this.f344474g = interfaceC84103o0;
            this.f344475h = function0;
            this.f344476i = interfaceC53449i1;
            this.f344477j = c2738f2;
        }

        /* renamed from: n */
        public static final Unit m263282n(InterfaceC84103o0 interfaceC84103o0, Function0 function0, InterfaceC53449i1 interfaceC53449i1, C2738f2 c2738f2, C37212c c37212c) {
            if (C83554h.m263267j(interfaceC53449i1)) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C90311a(interfaceC84103o0, c2738f2, null), 3, null);
            } else {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f344473f, this.f344474g, this.f344475h, this.f344476i, this.f344477j, continuation);
            aVar.f344472e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f344471d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f344472e;
            InterfaceC77835d interfaceC77835d = this.f344473f;
            final InterfaceC84103o0 interfaceC84103o02 = this.f344474g;
            final Function0<Unit> function0 = this.f344475h;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f344476i;
            final C2738f2 c2738f2 = this.f344477j;
            Function1 function1 = new Function1() { // from class: xo1.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C83554h.a.m263282n(interfaceC84103o02, function0, interfaceC53449i1, c2738f2, (C37212c) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37212c.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ExitSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.exitSheet.ExitSheetKt$ExitSheet$2$1", m123675f = "ExitSheet.kt", m123676l = {90}, m123677m = "invokeSuspend")
    /* renamed from: xo1.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f344481d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f344482e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f344482e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f344482e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f344481d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (!C83554h.m263267j(this.f344482e)) {
                    Duration.Companion companion = Duration.INSTANCE;
                    long jM130508s = DurationKt.m130508s(20, DurationUnit.f164534h);
                    this.f344481d = 1;
                    if (C84143y0.m264761c(jM130508s, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C83554h.m263268k(this.f344482e, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ExitSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xo1.h$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f344483d;

        /* renamed from: e */
        public final /* synthetic */ xx1 f344484e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f344485f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f344486g;

        /* compiled from: ExitSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: xo1.h$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2738f2 f344487d;

            /* renamed from: e */
            public final /* synthetic */ xx1 f344488e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f344489f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f344490g;

            /* compiled from: ExitSheet.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: xo1.h$c$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C90312a extends FunctionReferenceImpl implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f344491d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90312a(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                    super(0, Intrinsics.Kotlin.class, "resetTimer", "ExitSheet$resetTimer(Landroidx/compose/runtime/MutableState;)V", 0);
                    this.f344491d = interfaceC53449i1;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    C83554h.m263271n(this.f344491d);
                }
            }

            public a(C2738f2 c2738f2, xx1 xx1Var, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f344487d = c2738f2;
                this.f344488e = xx1Var;
                this.f344489f = function0;
                this.f344490g = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m263284a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(998367078, i14, -1, "com.eg.shareduicomponents.checkout.platformModules.exitSheet.ExitSheet.<anonymous>.<anonymous> (ExitSheet.kt:108)");
                }
                C2738f2 c2738f2 = this.f344487d;
                xx1 xx1Var = this.f344488e;
                Function0<Unit> function0 = this.f344489f;
                interfaceC3048a.mo12271u(-1858087396);
                InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f344490g;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C90312a(interfaceC53449i1);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C83554h.m263264g(c2738f2, xx1Var, function0, (Function0) ((KFunction) objMo12199O), interfaceC3048a, C2738f2.f14586e | 3072);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m263284a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public c(C2738f2 c2738f2, xx1 xx1Var, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f344483d = c2738f2;
            this.f344484e = xx1Var;
            this.f344485f = function0;
            this.f344486g = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m263283a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1200980859, i14, -1, "com.eg.shareduicomponents.checkout.platformModules.exitSheet.ExitSheet.<anonymous> (ExitSheet.kt:105)");
            }
            C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(998367078, true, new a(this.f344483d, this.f344484e, this.f344485f, this.f344486g), interfaceC3048a, 54)), C3519q2.m15206a(Modifier.INSTANCE, "ExitSheet"), this.f344483d, true, false, false, null, interfaceC3048a, AbstractC7990d.c.f41033d | 27696 | (C2738f2.f14586e << 6), 96);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m263283a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ExitSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.exitSheet.ExitSheetKt$ExitSheetButtons$1$1$1", m123675f = "ExitSheet.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED}, m123677m = "invokeSuspend")
    /* renamed from: xo1.h$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f344492d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f344493e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f344494f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f344493e = c2738f2;
            this.f344494f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f344493e, this.f344494f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f344492d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f344493e;
                this.f344492d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f344494f.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ExitSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.exitSheet.ExitSheetKt$ExitSheetButtons$2$1$1", m123675f = "ExitSheet.kt", m123676l = {230}, m123677m = "invokeSuspend")
    /* renamed from: xo1.h$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f344495d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f344496e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C2738f2 c2738f2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f344496e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f344496e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f344495d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f344496e;
                this.f344495d = 1;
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public static final void m263264g(final C2738f2 c2738f2, final xx1 xx1Var, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1443043454);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function03 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 2048 : 1024;
        } else {
            function03 = function02;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1443043454, i15, -1, "com.eg.shareduicomponents.checkout.platformModules.exitSheet.ExitContent (ExitSheet.kt:140)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM7573h, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18465v0.m46468a(C71330i.m223057b(C9031R.string.exit_sheet_heading, interfaceC3048aMo12172C, 0), new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 60);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(C71330i.m223057b(C9031R.string.exit_sheet_description, interfaceC3048aMo12172C, 0), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            m263272o(c2738f2, xx1Var, function0, function03, interfaceC3048aMo12172C, C2738f2.f14586e | (i15 & 14) | (i15 & 112) | (i15 & 896) | (i15 & 7168));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xo1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83554h.m263265h(c2738f2, xx1Var, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m263265h(C2738f2 c2738f2, xx1 xx1Var, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263264g(c2738f2, xx1Var, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m263266i(@NotNull final String checkoutSessionId, @NotNull final xx1 lineOfBusiness, @NotNull final Function0<Unit> onBackPressed, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C2738f2 c2738f2;
        Object aVar;
        final InterfaceC84103o0 interfaceC84103o0;
        InterfaceC3048a.Companion companion;
        InterfaceC53449i1 interfaceC53449i1;
        Continuation continuation;
        Unit unit;
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-756574245);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lineOfBusiness) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-756574245, i15, -1, "com.eg.shareduicomponents.checkout.platformModules.exitSheet.ExitSheet (ExitSheet.kt:55)");
            }
            C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, null, false, interfaceC3048aMo12172C, 6, 14);
            interfaceC3048aMo12172C.mo12271u(-1922834204);
            C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1922826284);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1922823846);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                c2738f2 = c2738f2M10779j;
                interfaceC84103o0 = coroutineScope;
                companion = companion2;
                interfaceC53449i1 = interfaceC53449i12;
                continuation = null;
                unit = unit2;
                aVar = new a(interfaceC77835d, interfaceC84103o0, onBackPressed, interfaceC53449i1, c2738f2, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
            } else {
                c2738f2 = c2738f2M10779j;
                aVar = objMo12199O3;
                interfaceC84103o0 = coroutineScope;
                interfaceC53449i1 = interfaceC53449i12;
                unit = unit2;
                companion = companion2;
                continuation = null;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) aVar, interfaceC3048aMo12172C, 6);
            Boolean boolValueOf = Boolean.valueOf(m263267j(interfaceC53449i1));
            interfaceC3048aMo12172C.mo12271u(-1922804530);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new b(interfaceC53449i1, continuation);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O4, interfaceC3048aMo12172C, 0);
            if (c2738f2.m10812l()) {
                m263280w(tracking, interfaceC74589u, checkoutSessionId, lineOfBusiness);
                interfaceC3048aMo12172C.mo12271u(-1922764284);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | interfaceC3048aMo12172C.mo12203Q(c2738f2);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: xo1.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C83554h.m263269l(interfaceC84103o0, c2738f2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C20475j.m59705i(c20475j, new BottomSheetDialogData((Function0) objMo12199O5, C76975c.m241308e(1200980859, true, new c(c2738f2, lineOfBusiness, onBackPressed, interfaceC53449i1), interfaceC3048aMo12172C, 54), 0, 4, null), false, false, 6, null);
            } else {
                c20475j.m59708g();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xo1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83554h.m263270m(checkoutSessionId, lineOfBusiness, onBackPressed, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final boolean m263267j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m263268k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final Unit m263269l(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C9033a.m35720a(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m263270m(String str, xx1 xx1Var, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263266i(str, xx1Var, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m263271n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        m263268k(interfaceC53449i1, false);
    }

    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Object, kotlin.jvm.internal.DefaultConstructorMarker, xb3.c] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* renamed from: o */
    public static final void m263272o(final C2738f2 c2738f2, final xx1 xx1Var, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function03;
        final InterfaceC84103o0 interfaceC84103o0;
        ?? r15;
        final C2738f2 c2738f22 = c2738f2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-498904739);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f22) : interfaceC3048aMo12172C.mo12203Q(c2738f22) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function03 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 2048 : 1024;
        } else {
            function03 = function02;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-498904739, i16, -1, "com.eg.shareduicomponents.checkout.platformModules.exitSheet.ExitSheetButtons (ExitSheet.kt:183)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion2, "CompleteCheckoutButton"), 0.0f, 1, null);
            EnumC82438h enumC82438h = EnumC82438h.f340253g;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(enumC82438h), null, C71330i.m223057b(C9031R.string.exit_sheet_complete_checkout, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(-1825519769);
            int i17 = i16 & 112;
            int i18 = i16 & 14;
            boolean zMo12203Q = (i17 == 32) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | (i18 == 4 || ((i16 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f22))) | ((i16 & 7168) == 2048);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                interfaceC84103o0 = coroutineScope;
                final Function0<Unit> function04 = function03;
                r15 = 0;
                Function0 function05 = new Function0() { // from class: xo1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83554h.m263273p(xx1Var, tracking, interfaceC84103o0, c2738f22, function04);
                    }
                };
                c2738f22 = c2738f22;
                interfaceC3048aMo12172C.mo12187I(function05);
                objMo12199O2 = function05;
            } else {
                interfaceC84103o0 = coroutineScope;
                r15 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM7573h, null, interfaceC3048aMo12172C, 384, 8);
            C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7573h2 = C2043r1.m7573h(C3519q2.m15206a(companion2, "GoBackToShoppingButton"), 0.0f, 1, r15);
            EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, r15, 2, r15), null, C71330i.m223057b(C9031R.string.exit_sheet_back, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(-1825493809);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | (i17 == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | (i18 == 4 || ((i16 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f22))) | ((i16 & 896) == 256);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                final C2738f2 c2738f23 = c2738f22;
                Function0 function06 = new Function0() { // from class: xo1.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83554h.m263274q(xx1Var, tracking, interfaceC84103o0, function0, c2738f23);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function06);
                objMo12199O3 = function06;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O3, modifierM7573h2, null, interfaceC3048aMo12172C, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xo1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83554h.m263275r(c2738f2, xx1Var, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m263273p(xx1 xx1Var, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function0 function0) {
        InterfaceC74590v.a.m234671e(interfaceC74590v, C83555i.m263286b("CKO", xx1Var), xx1Var.name(), null, 4, null);
        C84086k.m264625d(interfaceC84103o0, null, null, new d(c2738f2, function0, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m263274q(xx1 xx1Var, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, Function0 function0, C2738f2 c2738f2) {
        InterfaceC74590v.a.m234671e(interfaceC74590v, C83555i.m263286b("PDP", xx1Var), xx1Var.name(), null, 4, null);
        C84086k.m264625d(interfaceC84103o0, null, null, new e(c2738f2, null), 3, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m263275r(C2738f2 c2738f2, xx1 xx1Var, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263272o(c2738f2, xx1Var, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m263280w(InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("ExitSheet", null, null, str, null, xx1Var, 22, null));
        InterfaceC74590v.a.m234671e(interfaceC74590v, C83555i.m263285a(xx1Var), xx1Var.name(), null, 4, null);
    }
}
