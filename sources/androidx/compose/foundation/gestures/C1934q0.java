package androidx.compose.foundation.gestures;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.EnumC45872o;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: TapGestureDetector.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u008d\u0001\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012/\b\u0002\u0010\u000b\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u0003*\u00020\u000fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0012*\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0016\u001a\u00020\u0003*\u00020\u00002/\b\u0002\u0010\u000b\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0080@¢\u0006\u0004\b\u0016\u0010\u0017\u001a(\u0010\u001c\u001a\u00020\u0012*\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\u001c\u0010\u001d\u001a \u0010\u001e\u001a\u0004\u0018\u00010\u0012*\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\u001e\u0010\u001f\";\u0010\"\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lm1/e0;", "Lkotlin/Function1;", "Ld1/g;", "", "onDoubleTap", "onLongPress", "Lkotlin/Function3;", "Landroidx/compose/foundation/gestures/d0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "onPress", "onTap", "i", "(Lm1/e0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lm1/c;", "g", "(Lm1/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lm1/x;", "firstUp", PhoneLaunchActivity.TAG, "(Lm1/c;Lm1/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Lm1/e0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "requireUnconsumed", "Lm1/o;", "pass", "d", "(Lm1/c;ZLm1/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Lm1/c;Lm1/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function3;", "NoPressGesture", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.q0 */
/* loaded from: classes.dex */
public final class C1934q0 {

    /* renamed from: a */
    @NotNull
    public static final Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> f9651a = new a(null);

    /* compiled from: TapGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/gestures/d0;", "Ld1/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d0;Ld1/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", m123675f = "TapGestureDetector.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.q0$a */
    public static final class a extends SuspendLambda implements Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9652d;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1908d0 interfaceC1908d0, C21061g c21061g, Continuation<? super Unit> continuation) {
            return m279719invoked4ec7I(interfaceC1908d0, c21061g.getPackedValue(), continuation);
        }

        /* renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m279719invoked4ec7I(@NotNull InterfaceC1908d0 interfaceC1908d0, long j14, Continuation<? super Unit> continuation) {
            return new a(continuation).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f9652d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: TapGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", m123675f = "TapGestureDetector.kt", m123676l = {279}, m123677m = "awaitFirstDown")
    /* renamed from: androidx.compose.foundation.gestures.q0$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f9653d;

        /* renamed from: e */
        public Object f9654e;

        /* renamed from: f */
        public boolean f9655f;

        /* renamed from: g */
        public /* synthetic */ Object f9656g;

        /* renamed from: h */
        public int f9657h;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9656g = obj;
            this.f9657h |= Integer.MIN_VALUE;
            return C1934q0.m7063d(null, false, null, this);
        }
    }

    /* compiled from: TapGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "Lm1/x;", "<anonymous>", "(Lm1/c;)Lm1/x;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", m123675f = "TapGestureDetector.kt", m123676l = {212}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.q0$c */
    public static final class c extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super PointerInputChange>, Object> {

        /* renamed from: d */
        public long f9658d;

        /* renamed from: e */
        public int f9659e;

        /* renamed from: f */
        public /* synthetic */ Object f9660f;

        /* renamed from: g */
        public final /* synthetic */ PointerInputChange f9661g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PointerInputChange pointerInputChange, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9661g = pointerInputChange;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.f9661g, continuation);
            cVar.f9660f = obj;
            return cVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0047 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0052 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0045 -> B:12:0x0048). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f9659e
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                long r3 = r11.f9658d
                java.lang.Object r1 = r11.f9660f
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                kotlin.ResultKt.m122984b(r12)
                r8 = r11
                r5 = r1
                goto L48
            L17:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1f:
                kotlin.ResultKt.m122984b(r12)
                java.lang.Object r12 = r11.f9660f
                m1.c r12 = (p421m1.InterfaceC45848c) r12
                m1.x r1 = r11.f9661g
                long r3 = r1.getUptimeMillis()
                androidx.compose.ui.platform.c3 r1 = r12.getViewConfiguration()
                long r5 = r1.mo14330a()
                long r3 = r3 + r5
                r5 = r12
            L36:
                r11.f9660f = r5
                r11.f9658d = r3
                r11.f9659e = r2
                r6 = 0
                r7 = 0
                r9 = 3
                r10 = 0
                r8 = r11
                java.lang.Object r12 = androidx.compose.foundation.gestures.C1934q0.m7064e(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L48
                return r0
            L48:
                m1.x r12 = (p421m1.PointerInputChange) r12
                long r6 = r12.getUptimeMillis()
                int r11 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r11 < 0) goto L53
                return r12
            L53:
                r11 = r8
                goto L36
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1934q0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super PointerInputChange> continuation) {
            return ((c) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TapGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", m123675f = "TapGestureDetector.kt", m123676l = {195}, m123677m = "consumeUntilUp")
    /* renamed from: androidx.compose.foundation.gestures.q0$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f9662d;

        /* renamed from: e */
        public /* synthetic */ Object f9663e;

        /* renamed from: f */
        public int f9664f;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9663e = obj;
            this.f9664f |= Integer.MIN_VALUE;
            return C1934q0.m7066g(null, this);
        }
    }

    /* compiled from: TapGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", m123675f = "TapGestureDetector.kt", m123676l = {232}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.q0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9665d;

        /* renamed from: e */
        public /* synthetic */ Object f9666e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC45853e0 f9667f;

        /* renamed from: g */
        public final /* synthetic */ Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> f9668g;

        /* renamed from: h */
        public final /* synthetic */ Function1<C21061g, Unit> f9669h;

        /* renamed from: i */
        public final /* synthetic */ C1910e0 f9670i;

        /* compiled from: TapGestureDetector.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", m123675f = "TapGestureDetector.kt", m123676l = {237, 245}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.gestures.q0$e$a */
        public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f9671d;

            /* renamed from: e */
            public /* synthetic */ Object f9672e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f9673f;

            /* renamed from: g */
            public final /* synthetic */ Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> f9674g;

            /* renamed from: h */
            public final /* synthetic */ Function1<C21061g, Unit> f9675h;

            /* renamed from: i */
            public final /* synthetic */ C1910e0 f9676i;

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", m123675f = "TapGestureDetector.kt", m123676l = {234}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$e$a$a, reason: collision with other inner class name */
            public static final class C89079a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9677d;

                /* renamed from: e */
                public final /* synthetic */ C1910e0 f9678e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89079a(C1910e0 c1910e0, Continuation<? super C89079a> continuation) {
                    super(2, continuation);
                    this.f9678e = c1910e0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89079a(this.f9678e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f9677d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C1910e0 c1910e0 = this.f9678e;
                        this.f9677d = 1;
                        if (c1910e0.m6868v(this) == objM68194g) {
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
                    return ((C89079a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2", m123675f = "TapGestureDetector.kt", m123676l = {241}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$e$a$b */
            public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9679d;

                /* renamed from: e */
                public final /* synthetic */ Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> f9680e;

                /* renamed from: f */
                public final /* synthetic */ C1910e0 f9681f;

                /* renamed from: g */
                public final /* synthetic */ PointerInputChange f9682g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(Function3<? super InterfaceC1908d0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, C1910e0 c1910e0, PointerInputChange pointerInputChange, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f9680e = function3;
                    this.f9681f = c1910e0;
                    this.f9682g = pointerInputChange;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new b(this.f9680e, this.f9681f, this.f9682g, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f9679d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> function3 = this.f9680e;
                        C1910e0 c1910e0 = this.f9681f;
                        C21061g c21061gM61887d = C21061g.m61887d(this.f9682g.getPosition());
                        this.f9679d = 1;
                        if (function3.invoke(c1910e0, c21061gM61887d, this) == objM68194g) {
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
                    return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3", m123675f = "TapGestureDetector.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$e$a$c */
            public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9683d;

                /* renamed from: e */
                public final /* synthetic */ C1910e0 f9684e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(C1910e0 c1910e0, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f9684e = c1910e0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new c(this.f9684e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    C23268a.m68194g();
                    if (this.f9683d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.f9684e.m6866a();
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$4", m123675f = "TapGestureDetector.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$e$a$d */
            public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9685d;

                /* renamed from: e */
                public final /* synthetic */ C1910e0 f9686e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(C1910e0 c1910e0, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f9686e = c1910e0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new d(this.f9686e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    C23268a.m68194g();
                    if (this.f9685d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.f9686e.m6867r();
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC84103o0 interfaceC84103o0, Function3<? super InterfaceC1908d0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super C21061g, Unit> function1, C1910e0 c1910e0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9673f = interfaceC84103o0;
                this.f9674g = function3;
                this.f9675h = function1;
                this.f9676i = c1910e0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f9673f, this.f9674g, this.f9675h, this.f9676i, continuation);
                aVar.f9672e = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
            
                if (r0 == r6) goto L18;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) {
                /*
                    r16 = this;
                    r3 = r16
                    java.lang.Object r6 = du3.C23268a.m68194g()
                    int r0 = r3.f9671d
                    r7 = 2
                    r8 = 1
                    r9 = 0
                    if (r0 == 0) goto L29
                    if (r0 == r8) goto L1f
                    if (r0 != r7) goto L17
                    kotlin.ResultKt.m122984b(r17)
                    r0 = r17
                    goto L79
                L17:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L1f:
                    java.lang.Object r0 = r3.f9672e
                    m1.c r0 = (p421m1.InterfaceC45848c) r0
                    kotlin.ResultKt.m122984b(r17)
                    r1 = r17
                    goto L4f
                L29:
                    kotlin.ResultKt.m122984b(r17)
                    java.lang.Object r0 = r3.f9672e
                    m1.c r0 = (p421m1.InterfaceC45848c) r0
                    xv3.o0 r10 = r3.f9673f
                    androidx.compose.foundation.gestures.q0$e$a$a r13 = new androidx.compose.foundation.gestures.q0$e$a$a
                    androidx.compose.foundation.gestures.e0 r1 = r3.f9676i
                    r13.<init>(r1, r9)
                    r14 = 3
                    r15 = 0
                    r11 = 0
                    r12 = 0
                    xv3.C84078i.m264603d(r10, r11, r12, r13, r14, r15)
                    r3.f9672e = r0
                    r3.f9671d = r8
                    r1 = 0
                    r2 = 0
                    r4 = 3
                    r5 = 0
                    java.lang.Object r1 = androidx.compose.foundation.gestures.C1934q0.m7064e(r0, r1, r2, r3, r4, r5)
                    if (r1 != r6) goto L4f
                    goto L78
                L4f:
                    m1.x r1 = (p421m1.PointerInputChange) r1
                    r1.m144570a()
                    kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.d0, d1.g, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r3.f9674g
                    kotlin.jvm.functions.Function3 r4 = androidx.compose.foundation.gestures.C1934q0.m7062c()
                    if (r2 == r4) goto L6e
                    xv3.o0 r10 = r3.f9673f
                    androidx.compose.foundation.gestures.q0$e$a$b r13 = new androidx.compose.foundation.gestures.q0$e$a$b
                    kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.d0, d1.g, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r3.f9674g
                    androidx.compose.foundation.gestures.e0 r4 = r3.f9676i
                    r13.<init>(r2, r4, r1, r9)
                    r14 = 3
                    r15 = 0
                    r11 = 0
                    r12 = 0
                    xv3.C84078i.m264603d(r10, r11, r12, r13, r14, r15)
                L6e:
                    r3.f9672e = r9
                    r3.f9671d = r7
                    java.lang.Object r0 = androidx.compose.foundation.gestures.C1934q0.m7071l(r0, r9, r3, r8, r9)
                    if (r0 != r6) goto L79
                L78:
                    return r6
                L79:
                    m1.x r0 = (p421m1.PointerInputChange) r0
                    if (r0 != 0) goto L8e
                    xv3.o0 r1 = r3.f9673f
                    androidx.compose.foundation.gestures.q0$e$a$c r4 = new androidx.compose.foundation.gestures.q0$e$a$c
                    androidx.compose.foundation.gestures.e0 r0 = r3.f9676i
                    r4.<init>(r0, r9)
                    r5 = 3
                    r6 = 0
                    r2 = 0
                    r3 = 0
                    xv3.C84078i.m264603d(r1, r2, r3, r4, r5, r6)
                    goto Lb0
                L8e:
                    r0.m144570a()
                    xv3.o0 r7 = r3.f9673f
                    androidx.compose.foundation.gestures.q0$e$a$d r10 = new androidx.compose.foundation.gestures.q0$e$a$d
                    androidx.compose.foundation.gestures.e0 r1 = r3.f9676i
                    r10.<init>(r1, r9)
                    r11 = 3
                    r12 = 0
                    r8 = 0
                    r9 = 0
                    xv3.C84078i.m264603d(r7, r8, r9, r10, r11, r12)
                    kotlin.jvm.functions.Function1<d1.g, kotlin.Unit> r1 = r3.f9675h
                    if (r1 == 0) goto Lb0
                    long r2 = r0.getPosition()
                    d1.g r0 = p165d1.C21061g.m61887d(r2)
                    r1.invoke(r0)
                Lb0:
                    kotlin.Unit r0 = kotlin.Unit.f159932a
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1934q0.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC45853e0 interfaceC45853e0, Function3<? super InterfaceC1908d0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super C21061g, Unit> function1, C1910e0 c1910e0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f9667f = interfaceC45853e0;
            this.f9668g = function3;
            this.f9669h = function1;
            this.f9670i = c1910e0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            e eVar = new e(this.f9667f, this.f9668g, this.f9669h, this.f9670i, continuation);
            eVar.f9666e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9665d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f9666e;
                InterfaceC45853e0 interfaceC45853e0 = this.f9667f;
                a aVar = new a(interfaceC84103o0, this.f9668g, this.f9669h, this.f9670i, null);
                this.f9665d = 1;
                if (C1900a0.m6816d(interfaceC45853e0, aVar, this) == objM68194g) {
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TapGestureDetector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", m123675f = "TapGestureDetector.kt", m123676l = {99}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.q0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9687d;

        /* renamed from: e */
        public /* synthetic */ Object f9688e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC45853e0 f9689f;

        /* renamed from: g */
        public final /* synthetic */ Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> f9690g;

        /* renamed from: h */
        public final /* synthetic */ Function1<C21061g, Unit> f9691h;

        /* renamed from: i */
        public final /* synthetic */ Function1<C21061g, Unit> f9692i;

        /* renamed from: j */
        public final /* synthetic */ Function1<C21061g, Unit> f9693j;

        /* compiled from: TapGestureDetector.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", m123675f = "TapGestureDetector.kt", m123676l = {100, 114, 129, 141, 156, 178}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.gestures.q0$f$a */
        public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f9694d;

            /* renamed from: e */
            public Object f9695e;

            /* renamed from: f */
            public Object f9696f;

            /* renamed from: g */
            public long f9697g;

            /* renamed from: h */
            public int f9698h;

            /* renamed from: i */
            public /* synthetic */ Object f9699i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC84103o0 f9700j;

            /* renamed from: k */
            public final /* synthetic */ Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> f9701k;

            /* renamed from: l */
            public final /* synthetic */ Function1<C21061g, Unit> f9702l;

            /* renamed from: m */
            public final /* synthetic */ Function1<C21061g, Unit> f9703m;

            /* renamed from: n */
            public final /* synthetic */ Function1<C21061g, Unit> f9704n;

            /* renamed from: o */
            public final /* synthetic */ C1910e0 f9705o;

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10", m123675f = "TapGestureDetector.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$f$a$a, reason: collision with other inner class name */
            public static final class C89080a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9706d;

                /* renamed from: e */
                public final /* synthetic */ C1910e0 f9707e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89080a(C1910e0 c1910e0, Continuation<? super C89080a> continuation) {
                    super(2, continuation);
                    this.f9707e = c1910e0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89080a(this.f9707e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    C23268a.m68194g();
                    if (this.f9706d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.f9707e.m6867r();
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89080a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", m123675f = "TapGestureDetector.kt", m123676l = {103}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$f$a$b */
            public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9708d;

                /* renamed from: e */
                public final /* synthetic */ C1910e0 f9709e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C1910e0 c1910e0, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f9709e = c1910e0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new b(this.f9709e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f9708d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C1910e0 c1910e0 = this.f9709e;
                        this.f9708d = 1;
                        if (c1910e0.m6868v(this) == objM68194g) {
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
                    return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2", m123675f = "TapGestureDetector.kt", m123676l = {106}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$f$a$c */
            public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9710d;

                /* renamed from: e */
                public final /* synthetic */ Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> f9711e;

                /* renamed from: f */
                public final /* synthetic */ C1910e0 f9712f;

                /* renamed from: g */
                public final /* synthetic */ PointerInputChange f9713g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public c(Function3<? super InterfaceC1908d0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, C1910e0 c1910e0, PointerInputChange pointerInputChange, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f9711e = function3;
                    this.f9712f = c1910e0;
                    this.f9713g = pointerInputChange;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new c(this.f9711e, this.f9712f, this.f9713g, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f9710d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> function3 = this.f9711e;
                        C1910e0 c1910e0 = this.f9712f;
                        C21061g c21061gM61887d = C21061g.m61887d(this.f9713g.getPosition());
                        this.f9710d = 1;
                        if (function3.invoke(c1910e0, c21061gM61887d, this) == objM68194g) {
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

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "Lm1/x;", "<anonymous>", "(Lm1/c;)Lm1/x;"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3", m123675f = "TapGestureDetector.kt", m123676l = {115}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$f$a$d */
            public static final class d extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super PointerInputChange>, Object> {

                /* renamed from: d */
                public int f9714d;

                /* renamed from: e */
                public /* synthetic */ Object f9715e;

                public d(Continuation<? super d> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    d dVar = new d(continuation);
                    dVar.f9715e = obj;
                    return dVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f9714d;
                    if (i14 != 0) {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                        return obj;
                    }
                    ResultKt.m122984b(obj);
                    InterfaceC45848c interfaceC45848c = (InterfaceC45848c) this.f9715e;
                    this.f9714d = 1;
                    Object objM7071l = C1934q0.m7071l(interfaceC45848c, null, this, 1, null);
                    return objM7071l == objM68194g ? objM68194g : objM7071l;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super PointerInputChange> continuation) {
                    return ((d) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4", m123675f = "TapGestureDetector.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$f$a$e */
            public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9716d;

                /* renamed from: e */
                public final /* synthetic */ C1910e0 f9717e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(C1910e0 c1910e0, Continuation<? super e> continuation) {
                    super(2, continuation);
                    this.f9717e = c1910e0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new e(this.f9717e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    C23268a.m68194g();
                    if (this.f9716d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.f9717e.m6866a();
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5", m123675f = "TapGestureDetector.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$f$a$f, reason: collision with other inner class name */
            public static final class C89081f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9718d;

                /* renamed from: e */
                public final /* synthetic */ C1910e0 f9719e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89081f(C1910e0 c1910e0, Continuation<? super C89081f> continuation) {
                    super(2, continuation);
                    this.f9719e = c1910e0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89081f(this.f9719e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    C23268a.m68194g();
                    if (this.f9718d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.f9719e.m6867r();
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89081f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6", m123675f = "TapGestureDetector.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$f$a$g */
            public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9720d;

                /* renamed from: e */
                public final /* synthetic */ C1910e0 f9721e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public g(C1910e0 c1910e0, Continuation<? super g> continuation) {
                    super(2, continuation);
                    this.f9721e = c1910e0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new g(this.f9721e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    C23268a.m68194g();
                    if (this.f9720d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.f9721e.m6867r();
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7", m123675f = "TapGestureDetector.kt", m123676l = {148}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$f$a$h */
            public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9722d;

                /* renamed from: e */
                public final /* synthetic */ C1910e0 f9723e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public h(C1910e0 c1910e0, Continuation<? super h> continuation) {
                    super(2, continuation);
                    this.f9723e = c1910e0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new h(this.f9723e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f9722d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C1910e0 c1910e0 = this.f9723e;
                        this.f9722d = 1;
                        if (c1910e0.m6868v(this) == objM68194g) {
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
                    return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8", m123675f = "TapGestureDetector.kt", m123676l = {151}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$f$a$i */
            public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9724d;

                /* renamed from: e */
                public final /* synthetic */ Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> f9725e;

                /* renamed from: f */
                public final /* synthetic */ C1910e0 f9726f;

                /* renamed from: g */
                public final /* synthetic */ PointerInputChange f9727g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public i(Function3<? super InterfaceC1908d0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, C1910e0 c1910e0, PointerInputChange pointerInputChange, Continuation<? super i> continuation) {
                    super(2, continuation);
                    this.f9725e = function3;
                    this.f9726f = c1910e0;
                    this.f9727g = pointerInputChange;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new i(this.f9725e, this.f9726f, this.f9727g, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f9724d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> function3 = this.f9725e;
                        C1910e0 c1910e0 = this.f9726f;
                        C21061g c21061gM61887d = C21061g.m61887d(this.f9727g.getPosition());
                        this.f9724d = 1;
                        if (function3.invoke(c1910e0, c21061gM61887d, this) == objM68194g) {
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
                    return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: TapGestureDetector.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9", m123675f = "TapGestureDetector.kt", m123676l = {157}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.gestures.q0$f$a$j */
            public static final class j extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f9728d;

                /* renamed from: e */
                public /* synthetic */ Object f9729e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC84103o0 f9730f;

                /* renamed from: g */
                public final /* synthetic */ Function1<C21061g, Unit> f9731g;

                /* renamed from: h */
                public final /* synthetic */ Function1<C21061g, Unit> f9732h;

                /* renamed from: i */
                public final /* synthetic */ Ref.ObjectRef<PointerInputChange> f9733i;

                /* renamed from: j */
                public final /* synthetic */ C1910e0 f9734j;

                /* compiled from: TapGestureDetector.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1", m123675f = "TapGestureDetector.kt", m123676l = {}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.foundation.gestures.q0$f$a$j$a, reason: collision with other inner class name */
                public static final class C89082a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f9735d;

                    /* renamed from: e */
                    public final /* synthetic */ C1910e0 f9736e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89082a(C1910e0 c1910e0, Continuation<? super C89082a> continuation) {
                        super(2, continuation);
                        this.f9736e = c1910e0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new C89082a(this.f9736e, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        C23268a.m68194g();
                        if (this.f9735d != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                        this.f9736e.m6867r();
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((C89082a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* compiled from: TapGestureDetector.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2", m123675f = "TapGestureDetector.kt", m123676l = {}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.foundation.gestures.q0$f$a$j$b */
                public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f9737d;

                    /* renamed from: e */
                    public final /* synthetic */ C1910e0 f9738e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(C1910e0 c1910e0, Continuation<? super b> continuation) {
                        super(2, continuation);
                        this.f9738e = c1910e0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new b(this.f9738e, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        C23268a.m68194g();
                        if (this.f9737d != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                        this.f9738e.m6866a();
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public j(InterfaceC84103o0 interfaceC84103o0, Function1<? super C21061g, Unit> function1, Function1<? super C21061g, Unit> function12, Ref.ObjectRef<PointerInputChange> objectRef, C1910e0 c1910e0, Continuation<? super j> continuation) {
                    super(2, continuation);
                    this.f9730f = interfaceC84103o0;
                    this.f9731g = function1;
                    this.f9732h = function12;
                    this.f9733i = objectRef;
                    this.f9734j = c1910e0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    j jVar = new j(this.f9730f, this.f9731g, this.f9732h, this.f9733i, this.f9734j, continuation);
                    jVar.f9729e = obj;
                    return jVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f9728d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC45848c interfaceC45848c = (InterfaceC45848c) this.f9729e;
                        this.f9728d = 1;
                        obj = C1934q0.m7071l(interfaceC45848c, null, this, 1, null);
                        if (obj == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    PointerInputChange pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange != null) {
                        pointerInputChange.m144570a();
                        C84086k.m264625d(this.f9730f, null, null, new C89082a(this.f9734j, null), 3, null);
                        this.f9731g.invoke(C21061g.m61887d(pointerInputChange.getPosition()));
                        return Unit.f159932a;
                    }
                    C84086k.m264625d(this.f9730f, null, null, new b(this.f9734j, null), 3, null);
                    Function1<C21061g, Unit> function1 = this.f9732h;
                    if (function1 == null) {
                        return null;
                    }
                    function1.invoke(C21061g.m61887d(this.f9733i.f160328d.getPosition()));
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                    return ((j) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC84103o0 interfaceC84103o0, Function3<? super InterfaceC1908d0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super C21061g, Unit> function1, Function1<? super C21061g, Unit> function12, Function1<? super C21061g, Unit> function13, C1910e0 c1910e0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9700j = interfaceC84103o0;
                this.f9701k = function3;
                this.f9702l = function1;
                this.f9703m = function12;
                this.f9704n = function13;
                this.f9705o = c1910e0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f9700j, this.f9701k, this.f9702l, this.f9703m, this.f9704n, this.f9705o, continuation);
                aVar.f9699i = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:44:0x0145, code lost:
            
                if (androidx.compose.foundation.gestures.C1934q0.m7066g(r4, r19) != r6) goto L46;
             */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x01f4, code lost:
            
                if (r2.mo144394X(r0, r8, r19) == r6) goto L78;
             */
            /* JADX WARN: Code restructure failed: missing block: B:77:0x0228, code lost:
            
                if (androidx.compose.foundation.gestures.C1934q0.m7066g(r2, r19) == r6) goto L78;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00ad  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00c3  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00f0  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00f9 A[Catch: PointerEventTimeoutCancellationException -> 0x010a, TryCatch #0 {PointerEventTimeoutCancellationException -> 0x010a, blocks: (B:34:0x00f3, B:36:0x00f9, B:38:0x010e), top: B:84:0x00f3 }] */
            /* JADX WARN: Removed duplicated region for block: B:38:0x010e A[Catch: PointerEventTimeoutCancellationException -> 0x010a, TRY_LEAVE, TryCatch #0 {PointerEventTimeoutCancellationException -> 0x010a, blocks: (B:34:0x00f3, B:36:0x00f9, B:38:0x010e), top: B:84:0x00f3 }] */
            /* JADX WARN: Removed duplicated region for block: B:42:0x0129  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x015e  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x0192  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x01a7  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x01fd  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x0210  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
                /*
                    Method dump skipped, instructions count: 592
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1934q0.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC45853e0 interfaceC45853e0, Function3<? super InterfaceC1908d0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super C21061g, Unit> function1, Function1<? super C21061g, Unit> function12, Function1<? super C21061g, Unit> function13, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f9689f = interfaceC45853e0;
            this.f9690g = function3;
            this.f9691h = function1;
            this.f9692i = function12;
            this.f9693j = function13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            f fVar = new f(this.f9689f, this.f9690g, this.f9691h, this.f9692i, this.f9693j, continuation);
            fVar.f9688e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9687d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f9688e;
                C1910e0 c1910e0 = new C1910e0(this.f9689f);
                InterfaceC45853e0 interfaceC45853e0 = this.f9689f;
                a aVar = new a(interfaceC84103o0, this.f9690g, this.f9691h, this.f9692i, this.f9693j, c1910e0, null);
                this.f9687d = 1;
                if (C1900a0.m6816d(interfaceC45853e0, aVar, this) == objM68194g) {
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
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TapGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", m123675f = "TapGestureDetector.kt", m123676l = {305, 320}, m123677m = "waitForUpOrCancellation")
    /* renamed from: androidx.compose.foundation.gestures.q0$g */
    public static final class g extends ContinuationImpl {

        /* renamed from: d */
        public Object f9739d;

        /* renamed from: e */
        public Object f9740e;

        /* renamed from: f */
        public /* synthetic */ Object f9741f;

        /* renamed from: g */
        public int f9742g;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9741f = obj;
            this.f9742g |= Integer.MIN_VALUE;
            return C1934q0.m7070k(null, null, this);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:18:0x0051). Please report as a decompilation issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m7063d(@org.jetbrains.annotations.NotNull p421m1.InterfaceC45848c r9, boolean r10, @org.jetbrains.annotations.NotNull p421m1.EnumC45872o r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p421m1.PointerInputChange> r12) {
        /*
            boolean r0 = r12 instanceof androidx.compose.foundation.gestures.C1934q0.b
            if (r0 == 0) goto L13
            r0 = r12
            androidx.compose.foundation.gestures.q0$b r0 = (androidx.compose.foundation.gestures.C1934q0.b) r0
            int r1 = r0.f9657h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9657h = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.q0$b r0 = new androidx.compose.foundation.gestures.q0$b
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f9656g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9657h
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            boolean r9 = r0.f9655f
            java.lang.Object r10 = r0.f9654e
            m1.o r10 = (p421m1.EnumC45872o) r10
            java.lang.Object r11 = r0.f9653d
            m1.c r11 = (p421m1.InterfaceC45848c) r11
            kotlin.ResultKt.m122984b(r12)
            r8 = r10
            r10 = r9
            r9 = r11
            r11 = r8
            goto L51
        L37:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3f:
            kotlin.ResultKt.m122984b(r12)
        L42:
            r0.f9653d = r9
            r0.f9654e = r11
            r0.f9655f = r10
            r0.f9657h = r3
            java.lang.Object r12 = r9.mo144396b0(r11, r0)
            if (r12 != r1) goto L51
            return r1
        L51:
            m1.m r12 = (p421m1.C45868m) r12
            java.util.List r2 = r12.m144477c()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L5d:
            if (r6 >= r4) goto L77
            java.lang.Object r7 = r2.get(r6)
            m1.x r7 = (p421m1.PointerInputChange) r7
            if (r10 == 0) goto L6c
            boolean r7 = p421m1.C45870n.m144487a(r7)
            goto L70
        L6c:
            boolean r7 = p421m1.C45870n.m144488b(r7)
        L70:
            if (r7 != 0) goto L74
            r2 = r5
            goto L78
        L74:
            int r6 = r6 + 1
            goto L5d
        L77:
            r2 = r3
        L78:
            if (r2 == 0) goto L42
            java.util.List r9 = r12.m144477c()
            java.lang.Object r9 = r9.get(r5)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1934q0.m7063d(m1.c, boolean, m1.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e */
    public static /* synthetic */ Object m7064e(InterfaceC45848c interfaceC45848c, boolean z14, EnumC45872o enumC45872o, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        if ((i14 & 2) != 0) {
            enumC45872o = EnumC45872o.Main;
        }
        return m7063d(interfaceC45848c, z14, enumC45872o, continuation);
    }

    /* renamed from: f */
    public static final Object m7065f(InterfaceC45848c interfaceC45848c, PointerInputChange pointerInputChange, Continuation<? super PointerInputChange> continuation) {
        return interfaceC45848c.mo144392J0(interfaceC45848c.getViewConfiguration().mo14332e(), new c(pointerInputChange, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[LOOP:0: B:19:0x0050->B:20:0x0052, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m7066g(p421m1.InterfaceC45848c r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.C1934q0.d
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.gestures.q0$d r0 = (androidx.compose.foundation.gestures.C1934q0.d) r0
            int r1 = r0.f9664f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9664f = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.q0$d r0 = new androidx.compose.foundation.gestures.q0$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f9663e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9664f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.f9662d
            m1.c r8 = (p421m1.InterfaceC45848c) r8
            kotlin.ResultKt.m122984b(r9)
            goto L44
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.ResultKt.m122984b(r9)
        L38:
            r0.f9662d = r8
            r0.f9664f = r3
            r9 = 0
            java.lang.Object r9 = p421m1.InterfaceC45848c.m144389G0(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L44
            return r1
        L44:
            m1.m r9 = (p421m1.C45868m) r9
            java.util.List r2 = r9.m144477c()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L50:
            if (r6 >= r4) goto L5e
            java.lang.Object r7 = r2.get(r6)
            m1.x r7 = (p421m1.PointerInputChange) r7
            r7.m144570a()
            int r6 = r6 + 1
            goto L50
        L5e:
            java.util.List r9 = r9.m144477c()
            int r2 = r9.size()
        L66:
            if (r5 >= r2) goto L78
            java.lang.Object r4 = r9.get(r5)
            m1.x r4 = (p421m1.PointerInputChange) r4
            boolean r4 = r4.getPressed()
            if (r4 == 0) goto L75
            goto L38
        L75:
            int r5 = r5 + 1
            goto L66
        L78:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1934q0.m7066g(m1.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: h */
    public static final Object m7067h(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Function3<? super InterfaceC1908d0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super C21061g, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new e(interfaceC45853e0, function3, function1, new C1910e0(interfaceC45853e0), null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* renamed from: i */
    public static final Object m7068i(@NotNull InterfaceC45853e0 interfaceC45853e0, Function1<? super C21061g, Unit> function1, Function1<? super C21061g, Unit> function12, @NotNull Function3<? super InterfaceC1908d0, ? super C21061g, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super C21061g, Unit> function13, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new f(interfaceC45853e0, function3, function12, function1, function13, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* renamed from: j */
    public static /* synthetic */ Object m7069j(InterfaceC45853e0 interfaceC45853e0, Function1 function1, Function1 function12, Function3 function3, Function1 function13, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function1 = null;
        }
        if ((i14 & 2) != 0) {
            function12 = null;
        }
        if ((i14 & 4) != 0) {
            function3 = f9651a;
        }
        if ((i14 & 8) != 0) {
            function13 = null;
        }
        return m7068i(interfaceC45853e0, function1, function12, function3, function13, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b3, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c0, code lost:
    
        if (r0 == r2) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c0 -> B:13:0x0037). Please report as a decompilation issue!!! */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m7070k(@org.jetbrains.annotations.NotNull p421m1.InterfaceC45848c r17, @org.jetbrains.annotations.NotNull p421m1.EnumC45872o r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p421m1.PointerInputChange> r19) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1934q0.m7070k(m1.c, m1.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: l */
    public static /* synthetic */ Object m7071l(InterfaceC45848c interfaceC45848c, EnumC45872o enumC45872o, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC45872o = EnumC45872o.Main;
        }
        return m7070k(interfaceC45848c, enumC45872o, continuation);
    }
}
