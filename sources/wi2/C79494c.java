package wi2;

import aj2.InterfaceC1111s1;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3113f;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import wi2.C79494c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FocusEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "elementID", "Laj2/s1;", "viewModel", "b", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Laj2/s1;)Landroidx/compose/ui/Modifier;", "d", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wi2.c */
/* loaded from: classes2.dex */
public final class C79494c {

    /* compiled from: FocusEvent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wi2.c$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final a f327788d = new a();

        /* compiled from: FocusEvent.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.offersinquiry.common.helper.FocusEventKt$onRelocationEvent$1$1$1$1", m123675f = "FocusEvent.kt", m123676l = {32, 32}, m123677m = "invokeSuspend")
        /* renamed from: wi2.c$a$a, reason: collision with other inner class name */
        public static final class C90290a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f327789d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2306b f327790e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90290a(InterfaceC2306b interfaceC2306b, Continuation<? super C90290a> continuation) {
                super(2, continuation);
                this.f327790e = interfaceC2306b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90290a(this.f327790e, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
            
                if (androidx.compose.foundation.relocation.InterfaceC2306b.m8646b(r7, null, r6, 1, null) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r6.f327789d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r7)
                    goto L38
                L12:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1a:
                    kotlin.ResultKt.m122984b(r7)
                    goto L2c
                L1e:
                    kotlin.ResultKt.m122984b(r7)
                    r6.f327789d = r3
                    r4 = 300(0x12c, double:1.48E-321)
                    java.lang.Object r7 = xv3.C84143y0.m264760b(r4, r6)
                    if (r7 != r0) goto L2c
                    goto L37
                L2c:
                    androidx.compose.foundation.relocation.b r7 = r6.f327790e
                    r6.f327789d = r2
                    r1 = 0
                    java.lang.Object r6 = androidx.compose.foundation.relocation.InterfaceC2306b.m8646b(r7, r1, r6, r3, r1)
                    if (r6 != r0) goto L38
                L37:
                    return r0
                L38:
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: wi2.C79494c.a.C90290a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90290a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* renamed from: h */
        public static final Unit m250660h(InterfaceC84103o0 interfaceC84103o0, InterfaceC2306b interfaceC2306b, InterfaceC3114f0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.mo12972a()) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C90290a(interfaceC2306b, null), 3, null);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final Modifier m250661g(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(925647206);
            if (C3049b.m12463J()) {
                C3049b.m12472S(925647206, i14, -1, "com.eg.shareduicomponents.offersinquiry.common.helper.onRelocationEvent.<anonymous> (FocusEvent.kt:26)");
            }
            interfaceC3048a.mo12271u(-976530852);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C2308d.m8649a();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC2306b interfaceC2306b = (InterfaceC2306b) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-976528738);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C0015k.m16a();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O2;
            interfaceC3048a.mo12262r();
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O3 = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O3).getCoroutineScope();
            Modifier modifierM8650b = C2308d.m8650b(composed, interfaceC2306b);
            interfaceC3048a.mo12271u(-976523976);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(interfaceC2306b);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: wi2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C79494c.a.m250660h(coroutineScope, interfaceC2306b, (InterfaceC3114f0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM6657c = FocusableKt.m6657c(C3113f.m12971a(modifierM8650b, (Function1) objMo12199O4), false, interfaceC0016l, 1, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM6657c;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m250661g(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m250656b(@NotNull Modifier modifier, @NotNull final String elementID, @NotNull final InterfaceC1111s1 viewModel) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(elementID, "elementID");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return C3113f.m12971a(m250658d(modifier), new Function1() { // from class: wi2.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C79494c.m250657c(viewModel, elementID, (InterfaceC3114f0) obj);
            }
        });
    }

    /* renamed from: c */
    public static final Unit m250657c(InterfaceC1111s1 interfaceC1111s1, String str, InterfaceC3114f0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.mo12972a()) {
            interfaceC1111s1.mo3568e0(str);
        }
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final Modifier m250658d(Modifier modifier) {
        return C3093f.m12880c(modifier, null, a.f327788d, 1, null);
    }
}
