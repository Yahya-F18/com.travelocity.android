package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import com.expedia.cars.utils.TimeFormattersKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p002a0.C0010f;
import p002a0.C0011g;
import p002a0.InterfaceC0016l;
import p421m1.C45868m;
import p421m1.C45874p;
import p421m1.EnumC45872o;
import p501p1.InterfaceC59256c1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Hoverable.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0006J*\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/foundation/k0;", "Lp1/c1;", "Landroidx/compose/ui/Modifier$a;", "La0/l;", "interactionSource", "<init>", "(La0/l;)V", "", "M1", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "R0", "(Lm1/m;Lm1/o;J)V", "m0", "()V", "onDetach", "J1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K1", "L1", "d", "La0/l;", "La0/f;", "e", "La0/f;", "hoverInteraction", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.k0 */
/* loaded from: classes.dex */
public final class C1963k0 extends Modifier.AbstractC3066a implements InterfaceC59256c1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC0016l interactionSource;

    /* renamed from: e, reason: from kotlin metadata */
    public C0010f hoverInteraction;

    /* compiled from: Hoverable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.HoverableNode", m123675f = "Hoverable.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m123677m = "emitEnter")
    /* renamed from: androidx.compose.foundation.k0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f9895d;

        /* renamed from: e */
        public Object f9896e;

        /* renamed from: f */
        public /* synthetic */ Object f9897f;

        /* renamed from: h */
        public int f9899h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9897f = obj;
            this.f9899h |= Integer.MIN_VALUE;
            return C1963k0.this.m7186J1(this);
        }
    }

    /* compiled from: Hoverable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.HoverableNode", m123675f = "Hoverable.kt", m123676l = {119}, m123677m = "emitExit")
    /* renamed from: androidx.compose.foundation.k0$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f9900d;

        /* renamed from: e */
        public /* synthetic */ Object f9901e;

        /* renamed from: g */
        public int f9903g;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9901e = obj;
            this.f9903g |= Integer.MIN_VALUE;
            return C1963k0.this.m7187K1(this);
        }
    }

    /* compiled from: Hoverable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.HoverableNode$onPointerEvent$1", m123675f = "Hoverable.kt", m123676l = {94}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.k0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9904d;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C1963k0.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9904d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C1963k0 c1963k0 = C1963k0.this;
                this.f9904d = 1;
                if (c1963k0.m7186J1(this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Hoverable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.HoverableNode$onPointerEvent$2", m123675f = "Hoverable.kt", m123676l = {TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.k0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9906d;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C1963k0.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9906d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C1963k0 c1963k0 = C1963k0.this;
                this.f9906d = 1;
                if (c1963k0.m7187K1(this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C1963k0(@NotNull InterfaceC0016l interfaceC0016l) {
        this.interactionSource = interfaceC0016l;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: J1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7186J1(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.C1963k0.a
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.foundation.k0$a r0 = (androidx.compose.foundation.C1963k0.a) r0
            int r1 = r0.f9899h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9899h = r1
            goto L18
        L13:
            androidx.compose.foundation.k0$a r0 = new androidx.compose.foundation.k0$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f9897f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9899h
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f9896e
            a0.f r4 = (p002a0.C0010f) r4
            java.lang.Object r0 = r0.f9895d
            androidx.compose.foundation.k0 r0 = (androidx.compose.foundation.C1963k0) r0
            kotlin.ResultKt.m122984b(r5)
            r5 = r4
            r4 = r0
            goto L56
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.m122984b(r5)
            a0.f r5 = r4.hoverInteraction
            if (r5 != 0) goto L58
            a0.f r5 = new a0.f
            r5.<init>()
            a0.l r2 = r4.interactionSource
            r0.f9895d = r4
            r0.f9896e = r5
            r0.f9899h = r3
            java.lang.Object r0 = r2.mo18b(r5, r0)
            if (r0 != r1) goto L56
            return r1
        L56:
            r4.hoverInteraction = r5
        L58:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.C1963k0.m7186J1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: K1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7187K1(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.C1963k0.b
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.foundation.k0$b r0 = (androidx.compose.foundation.C1963k0.b) r0
            int r1 = r0.f9903g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9903g = r1
            goto L18
        L13:
            androidx.compose.foundation.k0$b r0 = new androidx.compose.foundation.k0$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f9901e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9903g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f9900d
            androidx.compose.foundation.k0 r4 = (androidx.compose.foundation.C1963k0) r4
            kotlin.ResultKt.m122984b(r5)
            goto L4e
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r5)
            a0.f r5 = r4.hoverInteraction
            if (r5 == 0) goto L51
            a0.g r2 = new a0.g
            r2.<init>(r5)
            a0.l r5 = r4.interactionSource
            r0.f9900d = r4
            r0.f9903g = r3
            java.lang.Object r5 = r5.mo18b(r2, r0)
            if (r5 != r1) goto L4e
            return r1
        L4e:
            r5 = 0
            r4.hoverInteraction = r5
        L51:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.C1963k0.m7187K1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: L1 */
    public final void m7188L1() {
        C0010f c0010f = this.hoverInteraction;
        if (c0010f != null) {
            this.interactionSource.mo17a(new C0011g(c0010f));
            this.hoverInteraction = null;
        }
    }

    /* renamed from: M1 */
    public final void m7189M1(@NotNull InterfaceC0016l interactionSource) {
        if (Intrinsics.m123810e(this.interactionSource, interactionSource)) {
            return;
        }
        m7188L1();
        this.interactionSource = interactionSource;
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: R0 */
    public void mo6698R0(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
        if (pass == EnumC45872o.Main) {
            int type = pointerEvent.getType();
            C45874p.Companion companion = C45874p.INSTANCE;
            if (C45874p.m144509i(type, companion.m144510a())) {
                C84086k.m264625d(getCoroutineScope(), null, null, new c(null), 3, null);
            } else if (C45874p.m144509i(type, companion.m144511b())) {
                C84086k.m264625d(getCoroutineScope(), null, null, new d(null), 3, null);
            }
        }
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: m0 */
    public void mo6710m0() {
        m7188L1();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        m7188L1();
    }
}
