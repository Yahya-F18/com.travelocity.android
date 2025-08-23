package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.C1900a0;
import androidx.compose.foundation.gestures.C1931p;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.EnumC84111q0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: LongPressTextDragObserver.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001c\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, m122960d2 = {"Lm1/e0;", "Landroidx/compose/foundation/text/i0;", "observer", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lm1/e0;Landroidx/compose/foundation/text/i0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "d", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.z */
/* loaded from: classes.dex */
public final class C2652z {

    /* compiled from: LongPressTextDragObserver.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lxv3/b2;", "<anonymous>", "(Lxv3/o0;)Lxv3/b2;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2", m123675f = "LongPressTextDragObserver.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.z$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC84046b2>, Object> {

        /* renamed from: d */
        public int f13730d;

        /* renamed from: e */
        public /* synthetic */ Object f13731e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC45853e0 f13732f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2395i0 f13733g;

        /* compiled from: LongPressTextDragObserver.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$1", m123675f = "LongPressTextDragObserver.kt", m123676l = {83}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.z$a$a, reason: collision with other inner class name */
        public static final class C89155a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f13734d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC45853e0 f13735e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC2395i0 f13736f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89155a(InterfaceC45853e0 interfaceC45853e0, InterfaceC2395i0 interfaceC2395i0, Continuation<? super C89155a> continuation) {
                super(2, continuation);
                this.f13735e = interfaceC45853e0;
                this.f13736f = interfaceC2395i0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89155a(this.f13735e, this.f13736f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f13734d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC45853e0 interfaceC45853e0 = this.f13735e;
                    InterfaceC2395i0 interfaceC2395i0 = this.f13736f;
                    this.f13734d = 1;
                    if (C2652z.m10473e(interfaceC45853e0, interfaceC2395i0, this) == objM68194g) {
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
                return ((C89155a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: LongPressTextDragObserver.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$2", m123675f = "LongPressTextDragObserver.kt", m123676l = {86}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.z$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f13737d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC45853e0 f13738e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC2395i0 f13739f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC45853e0 interfaceC45853e0, InterfaceC2395i0 interfaceC2395i0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f13738e = interfaceC45853e0;
                this.f13739f = interfaceC2395i0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f13738e, this.f13739f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f13737d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC45853e0 interfaceC45853e0 = this.f13738e;
                    InterfaceC2395i0 interfaceC2395i0 = this.f13739f;
                    this.f13737d = 1;
                    if (C2652z.m10472d(interfaceC45853e0, interfaceC2395i0, this) == objM68194g) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC45853e0 interfaceC45853e0, InterfaceC2395i0 interfaceC2395i0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13732f = interfaceC45853e0;
            this.f13733g = interfaceC2395i0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f13732f, this.f13733g, continuation);
            aVar.f13731e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f13730d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f13731e;
            EnumC84111q0 enumC84111q0 = EnumC84111q0.f346806g;
            C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new C89155a(this.f13732f, this.f13733g, null), 1, null);
            return C84086k.m264625d(interfaceC84103o0, null, enumC84111q0, new b(this.f13732f, this.f13733g, null), 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC84046b2> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LongPressTextDragObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.z$b */
    public static final class b extends Lambda implements Function1<C21061g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2395i0 f13740d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2395i0 interfaceC2395i0) {
            super(1);
            this.f13740d = interfaceC2395i0;
        }

        /* renamed from: a */
        public final void m10474a(long j14) {
            this.f13740d.mo9036c(j14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m10474a(c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LongPressTextDragObserver.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.z$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2395i0 f13741d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2395i0 interfaceC2395i0) {
            super(0);
            this.f13741d = interfaceC2395i0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f13741d.onStop();
        }
    }

    /* compiled from: LongPressTextDragObserver.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.z$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2395i0 f13742d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC2395i0 interfaceC2395i0) {
            super(0);
            this.f13742d = interfaceC2395i0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f13742d.onCancel();
        }
    }

    /* compiled from: LongPressTextDragObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lm1/x;", "<anonymous parameter 0>", "Ld1/g;", "offset", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.z$e */
    public static final class e extends Lambda implements Function2<PointerInputChange, C21061g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2395i0 f13743d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC2395i0 interfaceC2395i0) {
            super(2);
            this.f13743d = interfaceC2395i0;
        }

        /* renamed from: a */
        public final void m10475a(@NotNull PointerInputChange pointerInputChange, long j14) {
            this.f13743d.mo9035b(j14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, C21061g c21061g) {
            m10475a(pointerInputChange, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LongPressTextDragObserver.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", m123675f = "LongPressTextDragObserver.kt", m123676l = {99, 103}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.z$f */
    public static final class f extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f13744d;

        /* renamed from: e */
        public int f13745e;

        /* renamed from: f */
        public /* synthetic */ Object f13746f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2395i0 f13747g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC2395i0 interfaceC2395i0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f13747g = interfaceC2395i0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            f fVar = new f(this.f13747g, continuation);
            fVar.f13746f = obj;
            return fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        
            if (r13 != r0) goto L18;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005d -> B:18:0x0060). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.f13745e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2c
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r12.f13744d
                m1.x r1 = (p421m1.PointerInputChange) r1
                java.lang.Object r4 = r12.f13746f
                m1.c r4 = (p421m1.InterfaceC45848c) r4
                kotlin.ResultKt.m122984b(r13)
                r7 = r12
                goto L60
            L1b:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L23:
                java.lang.Object r1 = r12.f13746f
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                kotlin.ResultKt.m122984b(r13)
                r7 = r12
                goto L45
            L2c:
                kotlin.ResultKt.m122984b(r13)
                java.lang.Object r13 = r12.f13746f
                r4 = r13
                m1.c r4 = (p421m1.InterfaceC45848c) r4
                r12.f13746f = r4
                r12.f13745e = r3
                r5 = 0
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r12
                java.lang.Object r13 = androidx.compose.foundation.gestures.C1934q0.m7064e(r4, r5, r6, r7, r8, r9)
                if (r13 != r0) goto L44
                goto L5f
            L44:
                r1 = r4
            L45:
                m1.x r13 = (p421m1.PointerInputChange) r13
                androidx.compose.foundation.text.i0 r12 = r7.f13747g
                long r4 = r13.getPosition()
                r12.mo9034a(r4)
                r4 = r1
                r1 = r13
            L52:
                r7.f13746f = r4
                r7.f13744d = r1
                r7.f13745e = r2
                r12 = 0
                java.lang.Object r13 = p421m1.InterfaceC45848c.m144389G0(r4, r12, r7, r3, r12)
                if (r13 != r0) goto L60
            L5f:
                return r0
            L60:
                m1.m r13 = (p421m1.C45868m) r13
                java.util.List r12 = r13.m144477c()
                int r13 = r12.size()
                r5 = 0
            L6b:
                if (r5 >= r13) goto L8b
                java.lang.Object r6 = r12.get(r5)
                m1.x r6 = (p421m1.PointerInputChange) r6
                long r8 = r6.getId()
                long r10 = r1.getId()
                boolean r8 = p421m1.C45882w.m144565d(r8, r10)
                if (r8 == 0) goto L88
                boolean r6 = r6.getPressed()
                if (r6 == 0) goto L88
                goto L52
            L88:
                int r5 = r5 + 1
                goto L6b
            L8b:
                androidx.compose.foundation.text.i0 r12 = r7.f13747g
                r12.mo9037d()
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2652z.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static final Object m10471c(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull InterfaceC2395i0 interfaceC2395i0, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e = C84107p0.m264718e(new a(interfaceC45853e0, interfaceC2395i0, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* renamed from: d */
    public static final Object m10472d(InterfaceC45853e0 interfaceC45853e0, InterfaceC2395i0 interfaceC2395i0, Continuation<? super Unit> continuation) {
        Object objM6984f = C1931p.m6984f(interfaceC45853e0, new b(interfaceC2395i0), new c(interfaceC2395i0), new d(interfaceC2395i0), new e(interfaceC2395i0), continuation);
        return objM6984f == C23268a.m68194g() ? objM6984f : Unit.f159932a;
    }

    /* renamed from: e */
    public static final Object m10473e(InterfaceC45853e0 interfaceC45853e0, InterfaceC2395i0 interfaceC2395i0, Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new f(interfaceC2395i0, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }
}
