package aw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C7174r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.jetbrains.annotations.NotNull;

/* compiled from: Reduce.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a \u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0003\u001aD\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@¢\u0006\u0004\b\n\u0010\u000b\u001a\"\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\f\u0010\u0003\u001aF\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@¢\u0006\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m122960d2 = {"T", "Law3/i;", "e", "(Law3/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "predicate", "b", "(Law3/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
/* renamed from: aw3.z */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5638z {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Limit.kt */
    @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"aw3/z$a", "Law3/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.z$a */
    public static final class a<T> implements InterfaceC5606j<T> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef f30063d;

        public a(Ref.ObjectRef objectRef) {
            this.f30063d = objectRef;
        }

        @Override // aw3.InterfaceC5606j
        public Object emit(T t14, Continuation<? super Unit> continuation) {
            this.f30063d.f160328d = t14;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Limit.kt */
    @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"aw3/z$b", "Law3/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.z$b */
    public static final class b<T> implements InterfaceC5606j<T> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f30064d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef f30065e;

        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", m123675f = "Reduce.kt", m123676l = {131}, m123677m = "emit")
        /* renamed from: aw3.z$b$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f30066d;

            /* renamed from: e */
            public /* synthetic */ Object f30067e;

            /* renamed from: f */
            public int f30068f;

            /* renamed from: h */
            public Object f30070h;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f30067e = obj;
                this.f30068f |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        public b(Function2 function2, Ref.ObjectRef objectRef) {
            this.f30064d = function2;
            this.f30065e = objectRef;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof aw3.C5638z.b.a
                if (r0 == 0) goto L13
                r0 = r6
                aw3.z$b$a r0 = (aw3.C5638z.b.a) r0
                int r1 = r0.f30068f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f30068f = r1
                goto L18
            L13:
                aw3.z$b$a r0 = new aw3.z$b$a
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.f30067e
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f30068f
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.f30070h
                java.lang.Object r4 = r0.f30066d
                aw3.z$b r4 = (aw3.C5638z.b) r4
                kotlin.ResultKt.m122984b(r6)
                goto L51
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.m122984b(r6)
                kotlin.jvm.functions.Function2 r6 = r4.f30064d
                r0.f30066d = r4
                r0.f30070h = r5
                r0.f30068f = r3
                r2 = 6
                kotlin.jvm.internal.InlineMarker.m123805c(r2)
                java.lang.Object r6 = r6.invoke(r5, r0)
                r0 = 7
                kotlin.jvm.internal.InlineMarker.m123805c(r0)
                if (r6 != r1) goto L51
                return r1
            L51:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 != 0) goto L5c
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            L5c:
                kotlin.jvm.internal.Ref$ObjectRef r6 = r4.f30065e
                r6.f160328d = r5
                kotlinx.coroutines.flow.internal.AbortFlowException r5 = new kotlinx.coroutines.flow.internal.AbortFlowException
                r5.<init>(r4)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5638z.b.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: Reduce.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m123675f = "Reduce.kt", m123676l = {179}, m123677m = "first")
    /* renamed from: aw3.z$c */
    public static final class c<T> extends ContinuationImpl {

        /* renamed from: d */
        public Object f30071d;

        /* renamed from: e */
        public Object f30072e;

        /* renamed from: f */
        public /* synthetic */ Object f30073f;

        /* renamed from: g */
        public int f30074g;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30073f = obj;
            this.f30074g |= Integer.MIN_VALUE;
            return C5608k.m25653D(null, this);
        }
    }

    /* compiled from: Reduce.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m123675f = "Reduce.kt", m123676l = {179}, m123677m = "first")
    /* renamed from: aw3.z$d */
    public static final class d<T> extends ContinuationImpl {

        /* renamed from: d */
        public Object f30075d;

        /* renamed from: e */
        public Object f30076e;

        /* renamed from: f */
        public Object f30077f;

        /* renamed from: g */
        public /* synthetic */ Object f30078g;

        /* renamed from: h */
        public int f30079h;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30078g = obj;
            this.f30079h |= Integer.MIN_VALUE;
            return C5608k.m25654E(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Limit.kt */
    @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"aw3/z$e", "Law3/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.z$e */
    public static final class e<T> implements InterfaceC5606j<T> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef f30080d;

        public e(Ref.ObjectRef objectRef) {
            this.f30080d = objectRef;
        }

        @Override // aw3.InterfaceC5606j
        public Object emit(T t14, Continuation<? super Unit> continuation) {
            this.f30080d.f160328d = t14;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Limit.kt */
    @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"aw3/z$f", "Law3/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.z$f */
    public static final class f<T> implements InterfaceC5606j<T> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f30081d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef f30082e;

        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2", m123675f = "Reduce.kt", m123676l = {131}, m123677m = "emit")
        /* renamed from: aw3.z$f$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f30083d;

            /* renamed from: e */
            public /* synthetic */ Object f30084e;

            /* renamed from: f */
            public int f30085f;

            /* renamed from: h */
            public Object f30087h;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f30084e = obj;
                this.f30085f |= Integer.MIN_VALUE;
                return f.this.emit(null, this);
            }
        }

        public f(Function2 function2, Ref.ObjectRef objectRef) {
            this.f30081d = function2;
            this.f30082e = objectRef;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof aw3.C5638z.f.a
                if (r0 == 0) goto L13
                r0 = r6
                aw3.z$f$a r0 = (aw3.C5638z.f.a) r0
                int r1 = r0.f30085f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f30085f = r1
                goto L18
            L13:
                aw3.z$f$a r0 = new aw3.z$f$a
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.f30084e
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f30085f
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.f30087h
                java.lang.Object r4 = r0.f30083d
                aw3.z$f r4 = (aw3.C5638z.f) r4
                kotlin.ResultKt.m122984b(r6)
                goto L51
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.m122984b(r6)
                kotlin.jvm.functions.Function2 r6 = r4.f30081d
                r0.f30083d = r4
                r0.f30087h = r5
                r0.f30085f = r3
                r2 = 6
                kotlin.jvm.internal.InlineMarker.m123805c(r2)
                java.lang.Object r6 = r6.invoke(r5, r0)
                r0 = 7
                kotlin.jvm.internal.InlineMarker.m123805c(r0)
                if (r6 != r1) goto L51
                return r1
            L51:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 != 0) goto L5c
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            L5c:
                kotlin.jvm.internal.Ref$ObjectRef r6 = r4.f30082e
                r6.f160328d = r5
                kotlinx.coroutines.flow.internal.AbortFlowException r5 = new kotlinx.coroutines.flow.internal.AbortFlowException
                r5.<init>(r4)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5638z.f.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: Reduce.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m123675f = "Reduce.kt", m123676l = {179}, m123677m = "firstOrNull")
    /* renamed from: aw3.z$g */
    public static final class g<T> extends ContinuationImpl {

        /* renamed from: d */
        public Object f30088d;

        /* renamed from: e */
        public Object f30089e;

        /* renamed from: f */
        public /* synthetic */ Object f30090f;

        /* renamed from: g */
        public int f30091g;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30090f = obj;
            this.f30091g |= Integer.MIN_VALUE;
            return C5608k.m25655F(null, this);
        }
    }

    /* compiled from: Reduce.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m123675f = "Reduce.kt", m123676l = {179}, m123677m = "firstOrNull")
    /* renamed from: aw3.z$h */
    public static final class h<T> extends ContinuationImpl {

        /* renamed from: d */
        public Object f30092d;

        /* renamed from: e */
        public Object f30093e;

        /* renamed from: f */
        public /* synthetic */ Object f30094f;

        /* renamed from: g */
        public int f30095g;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30094f = obj;
            this.f30095g |= Integer.MIN_VALUE;
            return C5608k.m25656G(null, null, this);
        }
    }

    /* compiled from: Reduce.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m123675f = "Reduce.kt", m123676l = {53}, m123677m = "single")
    /* renamed from: aw3.z$i */
    public static final class i<T> extends ContinuationImpl {

        /* renamed from: d */
        public Object f30096d;

        /* renamed from: e */
        public /* synthetic */ Object f30097e;

        /* renamed from: f */
        public int f30098f;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30097e = obj;
            this.f30098f |= Integer.MIN_VALUE;
            return C5608k.m25681c0(null, this);
        }
    }

    /* compiled from: Reduce.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.z$j */
    public static final class j<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<Object> f30099d;

        public j(Ref.ObjectRef<Object> objectRef) {
            this.f30099d = objectRef;
        }

        @Override // aw3.InterfaceC5606j
        public final Object emit(T t14, Continuation<? super Unit> continuation) {
            Ref.ObjectRef<Object> objectRef = this.f30099d;
            if (objectRef.f160328d != C7174r.f37368a) {
                throw new IllegalArgumentException("Flow has more than one element");
            }
            objectRef.f160328d = t14;
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object m25819a(@org.jetbrains.annotations.NotNull aw3.InterfaceC5604i<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r5) {
        /*
            boolean r0 = r5 instanceof aw3.C5638z.c
            if (r0 == 0) goto L13
            r0 = r5
            aw3.z$c r0 = (aw3.C5638z.c) r0
            int r1 = r0.f30074g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30074g = r1
            goto L18
        L13:
            aw3.z$c r0 = new aw3.z$c
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f30073f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f30074g
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f30072e
            aw3.z$a r4 = (aw3.C5638z.a) r4
            java.lang.Object r0 = r0.f30071d
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            kotlin.ResultKt.m122984b(r5)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L31
            goto L62
        L31:
            r5 = move-exception
            goto L5f
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.m122984b(r5)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            cw3.c0 r2 = kotlin.C7174r.f37368a
            r5.f160328d = r2
            aw3.z$a r2 = new aw3.z$a
            r2.<init>(r5)
            r0.f30071d = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.f30072e = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.f30074g = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            if (r4 != r1) goto L59
            return r1
        L59:
            r0 = r5
            goto L62
        L5b:
            r4 = move-exception
            r0 = r5
            r5 = r4
            r4 = r2
        L5f:
            kotlin.C7170n.m30401a(r5, r4)
        L62:
            T r4 = r0.f160328d
            cw3.c0 r5 = kotlin.C7174r.f37368a
            if (r4 == r5) goto L69
            return r4
        L69:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r5 = "Expected at least one element"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5638z.m25819a(aw3.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object m25820b(@org.jetbrains.annotations.NotNull aw3.InterfaceC5604i<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r6) {
        /*
            boolean r0 = r6 instanceof aw3.C5638z.d
            if (r0 == 0) goto L13
            r0 = r6
            aw3.z$d r0 = (aw3.C5638z.d) r0
            int r1 = r0.f30079h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30079h = r1
            goto L18
        L13:
            aw3.z$d r0 = new aw3.z$d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f30078g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f30079h
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r4 = r0.f30077f
            aw3.z$b r4 = (aw3.C5638z.b) r4
            java.lang.Object r5 = r0.f30076e
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref.ObjectRef) r5
            java.lang.Object r0 = r0.f30075d
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            kotlin.ResultKt.m122984b(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L35
            goto L6a
        L35:
            r6 = move-exception
            goto L67
        L37:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3f:
            kotlin.ResultKt.m122984b(r6)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            cw3.c0 r2 = kotlin.C7174r.f37368a
            r6.f160328d = r2
            aw3.z$b r2 = new aw3.z$b
            r2.<init>(r5, r6)
            r0.f30075d = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L62
            r0.f30076e = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L62
            r0.f30077f = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L62
            r0.f30079h = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L62
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L62
            if (r4 != r1) goto L5f
            return r1
        L5f:
            r0 = r5
            r5 = r6
            goto L6a
        L62:
            r4 = move-exception
            r0 = r5
            r5 = r6
            r6 = r4
            r4 = r2
        L67:
            kotlin.C7170n.m30401a(r6, r4)
        L6a:
            T r4 = r5.f160328d
            cw3.c0 r5 = kotlin.C7174r.f37368a
            if (r4 == r5) goto L71
            return r4
        L71:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Expected at least one element matching the predicate "
            r5.append(r6)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5638z.m25820b(aw3.i, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object m25821c(@org.jetbrains.annotations.NotNull aw3.InterfaceC5604i<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r5) {
        /*
            boolean r0 = r5 instanceof aw3.C5638z.g
            if (r0 == 0) goto L13
            r0 = r5
            aw3.z$g r0 = (aw3.C5638z.g) r0
            int r1 = r0.f30091g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30091g = r1
            goto L18
        L13:
            aw3.z$g r0 = new aw3.z$g
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f30090f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f30091g
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f30089e
            aw3.z$e r4 = (aw3.C5638z.e) r4
            java.lang.Object r0 = r0.f30088d
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            kotlin.ResultKt.m122984b(r5)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L31
            goto L5e
        L31:
            r5 = move-exception
            goto L5b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.m122984b(r5)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            aw3.z$e r2 = new aw3.z$e
            r2.<init>(r5)
            r0.f30088d = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            r0.f30089e = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            r0.f30091g = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            if (r4 != r1) goto L55
            return r1
        L55:
            r0 = r5
            goto L5e
        L57:
            r4 = move-exception
            r0 = r5
            r5 = r4
            r4 = r2
        L5b:
            kotlin.C7170n.m30401a(r5, r4)
        L5e:
            T r4 = r0.f160328d
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5638z.m25821c(aw3.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object m25822d(@org.jetbrains.annotations.NotNull aw3.InterfaceC5604i<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r6) {
        /*
            boolean r0 = r6 instanceof aw3.C5638z.h
            if (r0 == 0) goto L13
            r0 = r6
            aw3.z$h r0 = (aw3.C5638z.h) r0
            int r1 = r0.f30095g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30095g = r1
            goto L18
        L13:
            aw3.z$h r0 = new aw3.z$h
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f30094f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f30095g
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f30093e
            aw3.z$f r4 = (aw3.C5638z.f) r4
            java.lang.Object r5 = r0.f30092d
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref.ObjectRef) r5
            kotlin.ResultKt.m122984b(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L31
            goto L5e
        L31:
            r6 = move-exception
            goto L5b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.m122984b(r6)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            aw3.z$f r2 = new aw3.z$f
            r2.<init>(r5, r6)
            r0.f30092d = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            r0.f30093e = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            r0.f30095g = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            if (r4 != r1) goto L55
            return r1
        L55:
            r5 = r6
            goto L5e
        L57:
            r4 = move-exception
            r5 = r6
            r6 = r4
            r4 = r2
        L5b:
            kotlin.C7170n.m30401a(r6, r4)
        L5e:
            T r4 = r5.f160328d
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5638z.m25822d(aw3.i, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object m25823e(@org.jetbrains.annotations.NotNull aw3.InterfaceC5604i<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r5) {
        /*
            boolean r0 = r5 instanceof aw3.C5638z.i
            if (r0 == 0) goto L13
            r0 = r5
            aw3.z$i r0 = (aw3.C5638z.i) r0
            int r1 = r0.f30098f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30098f = r1
            goto L18
        L13:
            aw3.z$i r0 = new aw3.z$i
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f30097e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f30098f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f30096d
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
            kotlin.ResultKt.m122984b(r5)
            goto L52
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r5)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            cw3.c0 r2 = kotlin.C7174r.f37368a
            r5.f160328d = r2
            aw3.z$j r2 = new aw3.z$j
            r2.<init>(r5)
            r0.f30096d = r5
            r0.f30098f = r3
            java.lang.Object r4 = r4.collect(r2, r0)
            if (r4 != r1) goto L51
            return r1
        L51:
            r4 = r5
        L52:
            T r4 = r4.f160328d
            cw3.c0 r5 = kotlin.C7174r.f37368a
            if (r4 == r5) goto L59
            return r4
        L59:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r5 = "Flow is empty"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5638z.m25823e(aw3.i, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
