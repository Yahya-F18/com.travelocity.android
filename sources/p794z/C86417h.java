package p794z;

import androidx.compose.foundation.gestures.C1922k0;
import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.gestures.InterfaceC1936r0;
import androidx.compose.p019ui.InterfaceC3250i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.AnimationState;
import kotlin.C76883b0;
import kotlin.C76922l;
import kotlin.C76926m;
import kotlin.Deprecated;
import kotlin.InterfaceC76910i;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: SnapFlingBehavior.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ0\u0010\u0010\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J<\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u001b*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u001d\u0010\u0011JD\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0!*\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\"\u0010#JS\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u001b*\u00020\u000b2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b)\u0010#J\u001f\u0010*\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010.R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\"\u00108\u001a\u0002018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lz/h;", "Landroidx/compose/foundation/gestures/r0;", "Lz/j;", "snapLayoutInfoProvider", "Lv/z;", "", "decayAnimationSpec", "Lv/i;", "snapAnimationSpec", "<init>", "(Lz/j;Lv/z;Lv/i;)V", "Landroidx/compose/foundation/gestures/h0;", "initialVelocity", "Lkotlin/Function1;", "", "onRemainingDistanceUpdated", "b", "(Landroidx/compose/foundation/gestures/h0;FLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "onRemainingScrollOffsetUpdate", "Lz/a;", "Lv/m;", "i", "offset", "velocity", "updateRemainingScrollOffset", "Lv/k;", "l", "(Landroidx/compose/foundation/gestures/h0;FFLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initialTargetOffset", "Lkotlin/ParameterName;", "name", "delta", "onAnimationStep", "k", "j", "(FF)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lz/j;", "Lv/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv/i;", "Landroidx/compose/ui/i;", "d", "Landroidx/compose/ui/i;", "getMotionScaleDuration$foundation_release", "()Landroidx/compose/ui/i;", "setMotionScaleDuration$foundation_release", "(Landroidx/compose/ui/i;)V", "motionScaleDuration", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z.h */
/* loaded from: classes.dex */
public final class C86417h implements InterfaceC1936r0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC86419j snapLayoutInfoProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76970z<Float> decayAnimationSpec;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76910i<Float> snapAnimationSpec;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3250i motionScaleDuration = C1922k0.m6933e();

    /* compiled from: SnapFlingBehavior.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", m123675f = "SnapFlingBehavior.kt", m123676l = {123}, m123677m = "fling")
    /* renamed from: z.h$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f356621d;

        /* renamed from: e */
        public /* synthetic */ Object f356622e;

        /* renamed from: g */
        public int f356624g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f356622e = obj;
            this.f356624g |= Integer.MIN_VALUE;
            return C86417h.this.m271186i(null, 0.0f, null, this);
        }
    }

    /* compiled from: SnapFlingBehavior.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "Lz/a;", "", "Lv/m;", "<anonymous>", "(Lxv3/o0;)Lz/a;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", m123675f = "SnapFlingBehavior.kt", m123676l = {142, 161}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: z.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super C86410a<Float, C76926m>>, Object> {

        /* renamed from: d */
        public Object f356625d;

        /* renamed from: e */
        public int f356626e;

        /* renamed from: g */
        public final /* synthetic */ float f356628g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Float, Unit> f356629h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC1916h0 f356630i;

        /* compiled from: SnapFlingBehavior.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "delta", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: z.h$b$a */
        public static final class a extends Lambda implements Function1<Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.FloatRef f356631d;

            /* renamed from: e */
            public final /* synthetic */ Function1<Float, Unit> f356632e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Ref.FloatRef floatRef, Function1<? super Float, Unit> function1) {
                super(1);
                this.f356631d = floatRef;
                this.f356632e = function1;
            }

            /* renamed from: a */
            public final void m271190a(float f14) {
                Ref.FloatRef floatRef = this.f356631d;
                float f15 = floatRef.f160325d - f14;
                floatRef.f160325d = f15;
                this.f356632e.invoke(Float.valueOf(f15));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
                m271190a(f14.floatValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: SnapFlingBehavior.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "delta", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: z.h$b$b, reason: collision with other inner class name */
        public static final class C90350b extends Lambda implements Function1<Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Ref.FloatRef f356633d;

            /* renamed from: e */
            public final /* synthetic */ Function1<Float, Unit> f356634e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C90350b(Ref.FloatRef floatRef, Function1<? super Float, Unit> function1) {
                super(1);
                this.f356633d = floatRef;
                this.f356634e = function1;
            }

            /* renamed from: a */
            public final void m271191a(float f14) {
                Ref.FloatRef floatRef = this.f356633d;
                float f15 = floatRef.f160325d - f14;
                floatRef.f160325d = f15;
                this.f356634e.invoke(Float.valueOf(f15));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
                m271191a(f14.floatValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(float f14, Function1<? super Float, Unit> function1, InterfaceC1916h0 interfaceC1916h0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f356628g = f14;
            this.f356629h = function1;
            this.f356630i = interfaceC1916h0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C86417h.this.new b(this.f356628g, this.f356629h, this.f356630i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Ref.FloatRef floatRef;
            Object objM271189l;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f356626e;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                float fMo271168b = C86417h.this.snapLayoutInfoProvider.mo271168b(this.f356628g, C76883b0.m240851a(C86417h.this.decayAnimationSpec, 0.0f, this.f356628g));
                if (Float.isNaN(fMo271168b)) {
                    throw new IllegalStateException("calculateApproachOffset returned NaN. Please use a valid value.");
                }
                floatRef = new Ref.FloatRef();
                float fAbs = Math.abs(fMo271168b) * Math.signum(this.f356628g);
                floatRef.f160325d = fAbs;
                this.f356629h.invoke(Boxing.m123671c(fAbs));
                C86417h c86417h = C86417h.this;
                InterfaceC1916h0 interfaceC1916h0 = this.f356630i;
                float f14 = floatRef.f160325d;
                float f15 = this.f356628g;
                C90350b c90350b = new C90350b(floatRef, this.f356629h);
                this.f356625d = floatRef;
                this.f356626e = 1;
                objM271189l = c86417h.m271189l(interfaceC1916h0, f14, f15, c90350b, this);
                if (objM271189l != objM68194g) {
                }
            }
            if (i14 != 1) {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            Ref.FloatRef floatRef2 = (Ref.FloatRef) this.f356625d;
            ResultKt.m122984b(obj);
            floatRef = floatRef2;
            objM271189l = obj;
            AnimationState animationState = (AnimationState) objM271189l;
            float fMo271167a = C86417h.this.snapLayoutInfoProvider.mo271167a(((Number) animationState.m240994v()).floatValue());
            if (Float.isNaN(fMo271167a)) {
                throw new IllegalStateException("calculateSnapOffset returned NaN. Please use a valid value.");
            }
            floatRef.f160325d = fMo271167a;
            InterfaceC1916h0 interfaceC1916h02 = this.f356630i;
            AnimationState animationStateM241018g = C76922l.m241018g(animationState, 0.0f, 0.0f, 0L, 0L, false, 30, null);
            InterfaceC76910i interfaceC76910i = C86417h.this.snapAnimationSpec;
            a aVar = new a(floatRef, this.f356629h);
            this.f356625d = null;
            this.f356626e = 2;
            Object objM271199h = C86418i.m271199h(interfaceC1916h02, fMo271167a, fMo271167a, animationStateM241018g, interfaceC76910i, aVar, this);
            return objM271199h == objM68194g ? objM68194g : objM271199h;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super C86410a<Float, C76926m>> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SnapFlingBehavior.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", m123675f = "SnapFlingBehavior.kt", m123676l = {110}, m123677m = "performFling")
    /* renamed from: z.h$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f356635d;

        /* renamed from: f */
        public int f356637f;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f356635d = obj;
            this.f356637f |= Integer.MIN_VALUE;
            return C86417h.this.mo7073b(null, 0.0f, null, this);
        }
    }

    /* compiled from: SnapFlingBehavior.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", m123675f = "SnapFlingBehavior.kt", m123676l = {187}, m123677m = "tryApproach")
    /* renamed from: z.h$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f356638d;

        /* renamed from: f */
        public int f356640f;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f356638d = obj;
            this.f356640f |= Integer.MIN_VALUE;
            return C86417h.this.m271189l(null, 0.0f, 0.0f, null, this);
        }
    }

    public C86417h(@NotNull InterfaceC86419j interfaceC86419j, @NotNull InterfaceC76970z<Float> interfaceC76970z, @NotNull InterfaceC76910i<Float> interfaceC76910i) {
        this.snapLayoutInfoProvider = interfaceC86419j;
        this.decayAnimationSpec = interfaceC76970z;
        this.snapAnimationSpec = interfaceC76910i;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.InterfaceC1936r0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo7073b(@org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.InterfaceC1916h0 r5, float r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Float> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof p794z.C86417h.c
            if (r0 == 0) goto L13
            r0 = r8
            z.h$c r0 = (p794z.C86417h.c) r0
            int r1 = r0.f356637f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f356637f = r1
            goto L18
        L13:
            z.h$c r0 = new z.h$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f356635d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f356637f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r8)
            goto L3d
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r8)
            r0.f356637f = r3
            java.lang.Object r8 = r4.m271186i(r5, r6, r7, r0)
            if (r8 != r1) goto L3d
            return r1
        L3d:
            z.a r8 = (p794z.C86410a) r8
            java.lang.Object r4 = r8.m271148a()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            v.k r5 = r8.m271149b()
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L53
            goto L5d
        L53:
            java.lang.Object r4 = r5.m240994v()
            java.lang.Number r4 = (java.lang.Number) r4
            float r6 = r4.floatValue()
        L5d:
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p794z.C86417h.mo7073b(androidx.compose.foundation.gestures.h0, float, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean equals(Object other) {
        if (other instanceof C86417h) {
            C86417h c86417h = (C86417h) other;
            if (Intrinsics.m123810e(c86417h.snapAnimationSpec, this.snapAnimationSpec) && Intrinsics.m123810e(c86417h.decayAnimationSpec, this.decayAnimationSpec) && Intrinsics.m123810e(c86417h.snapLayoutInfoProvider, this.snapLayoutInfoProvider)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.snapAnimationSpec.hashCode() * 31) + this.decayAnimationSpec.hashCode()) * 31) + this.snapLayoutInfoProvider.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m271186i(androidx.compose.foundation.gestures.InterfaceC1916h0 r11, float r12, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r13, kotlin.coroutines.Continuation<? super p794z.C86410a<java.lang.Float, kotlin.C76926m>> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof p794z.C86417h.a
            if (r0 == 0) goto L13
            r0 = r14
            z.h$a r0 = (p794z.C86417h.a) r0
            int r1 = r0.f356624g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f356624g = r1
            goto L18
        L13:
            z.h$a r0 = new z.h$a
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f356622e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f356624g
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r10 = r0.f356621d
            r13 = r10
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            kotlin.ResultKt.m122984b(r14)
            goto L51
        L2e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L36:
            kotlin.ResultKt.m122984b(r14)
            androidx.compose.ui.i r14 = r10.motionScaleDuration
            z.h$b r4 = new z.h$b
            r9 = 0
            r5 = r10
            r8 = r11
            r6 = r12
            r7 = r13
            r4.<init>(r6, r7, r8, r9)
            r0.f356621d = r7
            r0.f356624g = r3
            java.lang.Object r14 = xv3.C84078i.m264606g(r14, r4, r0)
            if (r14 != r1) goto L50
            return r1
        L50:
            r13 = r7
        L51:
            z.a r14 = (p794z.C86410a) r14
            r10 = 0
            java.lang.Float r10 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r10)
            r13.invoke(r10)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p794z.C86417h.m271186i(androidx.compose.foundation.gestures.h0, float, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: j */
    public final boolean m271187j(float offset, float velocity) {
        return Math.abs(C76883b0.m240851a(this.decayAnimationSpec, 0.0f, velocity)) >= Math.abs(offset);
    }

    /* renamed from: k */
    public final Object m271188k(InterfaceC1916h0 interfaceC1916h0, float f14, float f15, Function1<? super Float, Unit> function1, Continuation<? super C86410a<Float, C76926m>> continuation) {
        return C86418i.m271200i(interfaceC1916h0, f14, f15, m271187j(f14, f15) ? new C86412c(this.decayAnimationSpec) : new C86422m(this.snapAnimationSpec), function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m271189l(androidx.compose.foundation.gestures.InterfaceC1916h0 r18, float r19, float r20, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r21, kotlin.coroutines.Continuation<? super kotlin.AnimationState<java.lang.Float, kotlin.C76926m>> r22) {
        /*
            r17 = this;
            r0 = r22
            boolean r1 = r0 instanceof p794z.C86417h.d
            if (r1 == 0) goto L18
            r1 = r0
            z.h$d r1 = (p794z.C86417h.d) r1
            int r2 = r1.f356640f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f356640f = r2
            r2 = r17
        L16:
            r7 = r1
            goto L20
        L18:
            z.h$d r1 = new z.h$d
            r2 = r17
            r1.<init>(r0)
            goto L16
        L20:
            java.lang.Object r0 = r7.f356638d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r3 = r7.f356640f
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            kotlin.ResultKt.m122984b(r0)
            goto L71
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            kotlin.ResultKt.m122984b(r0)
            float r0 = java.lang.Math.abs(r19)
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L46
            goto L4e
        L46:
            float r0 = java.lang.Math.abs(r20)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L60
        L4e:
            r15 = 28
            r16 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r8 = r19
            r9 = r20
            v.k r0 = kotlin.C76922l.m241014c(r8, r9, r10, r12, r14, r15, r16)
            return r0
        L60:
            r7.f356640f = r4
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            java.lang.Object r0 = r2.m271188k(r3, r4, r5, r6, r7)
            if (r0 != r1) goto L71
            return r1
        L71:
            z.a r0 = (p794z.C86410a) r0
            v.k r0 = r0.m271150c()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p794z.C86417h.m271189l(androidx.compose.foundation.gestures.h0, float, float, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
