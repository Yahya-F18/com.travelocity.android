package aw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84046b2;

/* compiled from: Errors.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ag\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012B\u0010\f\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a|\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012W\u0010\u0013\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000f¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u0014\u0010\u0015\u001a0\u0010\u0017\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0080@¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001b\u001a\u00020\u0012*\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001e\u001a\u00020\u0012*\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"T", "Law3/i;", "Lkotlin/Function3;", "Law3/j;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/i;Lkotlin/jvm/functions/Function3;)Law3/i;", "Lkotlin/Function4;", "", "attempt", "", "predicate", "e", "(Law3/i;Lkotlin/jvm/functions/Function4;)Law3/i;", "collector", "b", "(Law3/i;Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)Z", "other", "d", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Z", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
/* renamed from: aw3.w */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5632w {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/w$a", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.w$a */
    public static final class a<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f29959d;

        /* renamed from: e */
        public final /* synthetic */ Function3 f29960e;

        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", m123675f = "Errors.kt", m123676l = {109, 110}, m123677m = "collect")
        /* renamed from: aw3.w$a$a, reason: collision with other inner class name */
        public static final class C89305a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f29961d;

            /* renamed from: e */
            public int f29962e;

            /* renamed from: g */
            public Object f29964g;

            /* renamed from: h */
            public Object f29965h;

            public C89305a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29961d = obj;
                this.f29962e |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(InterfaceC5604i interfaceC5604i, Function3 function3) {
            this.f29959d = interfaceC5604i;
            this.f29960e = function3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
        
            if (r5 == r1) goto L23;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5604i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(aw3.InterfaceC5606j<? super T> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof aw3.C5632w.a.C89305a
                if (r0 == 0) goto L13
                r0 = r7
                aw3.w$a$a r0 = (aw3.C5632w.a.C89305a) r0
                int r1 = r0.f29962e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f29962e = r1
                goto L18
            L13:
                aw3.w$a$a r0 = new aw3.w$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f29961d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f29962e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L41
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.m122984b(r7)
                goto L6f
            L2c:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L34:
                java.lang.Object r5 = r0.f29965h
                r6 = r5
                aw3.j r6 = (aw3.InterfaceC5606j) r6
                java.lang.Object r5 = r0.f29964g
                aw3.w$a r5 = (aw3.C5632w.a) r5
                kotlin.ResultKt.m122984b(r7)
                goto L53
            L41:
                kotlin.ResultKt.m122984b(r7)
                aw3.i r7 = r5.f29959d
                r0.f29964g = r5
                r0.f29965h = r6
                r0.f29962e = r4
                java.lang.Object r7 = aw3.C5608k.m25690h(r7, r6, r0)
                if (r7 != r1) goto L53
                goto L6e
            L53:
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 == 0) goto L6f
                kotlin.jvm.functions.Function3 r5 = r5.f29960e
                r2 = 0
                r0.f29964g = r2
                r0.f29965h = r2
                r0.f29962e = r3
                r2 = 6
                kotlin.jvm.internal.InlineMarker.m123805c(r2)
                java.lang.Object r5 = r5.invoke(r6, r7, r0)
                r6 = 7
                kotlin.jvm.internal.InlineMarker.m123805c(r6)
                if (r5 != r1) goto L6f
            L6e:
                return r1
            L6f:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5632w.a.collect(aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: Errors.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", m123675f = "Errors.kt", m123676l = {152}, m123677m = "catchImpl")
    /* renamed from: aw3.w$b */
    public static final class b<T> extends ContinuationImpl {

        /* renamed from: d */
        public Object f29966d;

        /* renamed from: e */
        public /* synthetic */ Object f29967e;

        /* renamed from: f */
        public int f29968f;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f29967e = obj;
            this.f29968f |= Integer.MIN_VALUE;
            return C5608k.m25690h(null, null, this);
        }
    }

    /* compiled from: Errors.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw3.w$c */
    public static final class c<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5606j<T> f29969d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<Throwable> f29970e;

        /* compiled from: Errors.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", m123675f = "Errors.kt", m123676l = {154}, m123677m = "emit")
        /* renamed from: aw3.w$c$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f29971d;

            /* renamed from: e */
            public /* synthetic */ Object f29972e;

            /* renamed from: f */
            public final /* synthetic */ c<T> f29973f;

            /* renamed from: g */
            public int f29974g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(c<? super T> cVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f29973f = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29972e = obj;
                this.f29974g |= Integer.MIN_VALUE;
                return this.f29973f.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC5606j<? super T> interfaceC5606j, Ref.ObjectRef<Throwable> objectRef) {
            this.f29969d = interfaceC5606j;
            this.f29970e = objectRef;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Throwable] */
        @Override // aw3.InterfaceC5606j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof aw3.C5632w.c.a
                if (r0 == 0) goto L13
                r0 = r6
                aw3.w$c$a r0 = (aw3.C5632w.c.a) r0
                int r1 = r0.f29974g
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f29974g = r1
                goto L18
            L13:
                aw3.w$c$a r0 = new aw3.w$c$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f29972e
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f29974g
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r4 = r0.f29971d
                aw3.w$c r4 = (aw3.C5632w.c) r4
                kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L2d
                goto L47
            L2d:
                r5 = move-exception
                goto L4a
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.m122984b(r6)
                aw3.j<T> r6 = r4.f29969d     // Catch: java.lang.Throwable -> L2d
                r0.f29971d = r4     // Catch: java.lang.Throwable -> L2d
                r0.f29974g = r3     // Catch: java.lang.Throwable -> L2d
                java.lang.Object r4 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L2d
                if (r4 != r1) goto L47
                return r1
            L47:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            L4a:
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.Throwable> r4 = r4.f29970e
                r4.f160328d = r5
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5632w.c.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/w$d", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.w$d */
    public static final class d<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f29975d;

        /* renamed from: e */
        public final /* synthetic */ Function4 f29976e;

        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1", m123675f = "Errors.kt", m123676l = {113, 115}, m123677m = "collect")
        /* renamed from: aw3.w$d$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f29977d;

            /* renamed from: e */
            public int f29978e;

            /* renamed from: g */
            public Object f29980g;

            /* renamed from: h */
            public Object f29981h;

            /* renamed from: i */
            public Object f29982i;

            /* renamed from: j */
            public long f29983j;

            /* renamed from: k */
            public int f29984k;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29977d = obj;
                this.f29978e |= Integer.MIN_VALUE;
                return d.this.collect(null, this);
            }
        }

        public d(InterfaceC5604i interfaceC5604i, Function4 function4) {
            this.f29975d = interfaceC5604i;
            this.f29976e = function4;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007b -> B:30:0x00ab). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009c -> B:27:0x009f). Please report as a decompilation issue!!! */
        @Override // aw3.InterfaceC5604i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(aw3.InterfaceC5606j<? super T> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
            /*
                r12 = this;
                boolean r0 = r14 instanceof aw3.C5632w.d.a
                if (r0 == 0) goto L13
                r0 = r14
                aw3.w$d$a r0 = (aw3.C5632w.d.a) r0
                int r1 = r0.f29978e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f29978e = r1
                goto L18
            L13:
                aw3.w$d$a r0 = new aw3.w$d$a
                r0.<init>(r14)
            L18:
                java.lang.Object r14 = r0.f29977d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f29978e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L59
                if (r2 == r4) goto L43
                if (r2 != r3) goto L3b
                long r12 = r0.f29983j
                java.lang.Object r2 = r0.f29982i
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                java.lang.Object r5 = r0.f29981h
                aw3.j r5 = (aw3.InterfaceC5606j) r5
                java.lang.Object r6 = r0.f29980g
                aw3.w$d r6 = (aw3.C5632w.d) r6
                kotlin.ResultKt.m122984b(r14)
                goto L9f
            L3b:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L43:
                int r12 = r0.f29984k
                long r5 = r0.f29983j
                java.lang.Object r13 = r0.f29981h
                aw3.j r13 = (aw3.InterfaceC5606j) r13
                java.lang.Object r2 = r0.f29980g
                aw3.w$d r2 = (aw3.C5632w.d) r2
                kotlin.ResultKt.m122984b(r14)
                r9 = r2
                r2 = r12
                r10 = r5
                r5 = r13
                r6 = r9
                r12 = r10
                goto L79
            L59:
                kotlin.ResultKt.m122984b(r14)
                r5 = 0
            L5e:
                aw3.i r14 = r12.f29975d
                r0.f29980g = r12
                r0.f29981h = r13
                r2 = 0
                r0.f29982i = r2
                r0.f29983j = r5
                r2 = 0
                r0.f29984k = r2
                r0.f29978e = r4
                java.lang.Object r14 = aw3.C5608k.m25690h(r14, r13, r0)
                if (r14 != r1) goto L75
                goto L9b
            L75:
                r9 = r5
                r6 = r12
                r5 = r13
                r12 = r9
            L79:
                java.lang.Throwable r14 = (java.lang.Throwable) r14
                if (r14 == 0) goto Lab
                kotlin.jvm.functions.Function4 r2 = r6.f29976e
                java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.m123673e(r12)
                r0.f29980g = r6
                r0.f29981h = r5
                r0.f29982i = r14
                r0.f29983j = r12
                r0.f29978e = r3
                r8 = 6
                kotlin.jvm.internal.InlineMarker.m123805c(r8)
                java.lang.Object r2 = r2.invoke(r5, r14, r7, r0)
                r7 = 7
                kotlin.jvm.internal.InlineMarker.m123805c(r7)
                if (r2 != r1) goto L9c
            L9b:
                return r1
            L9c:
                r9 = r2
                r2 = r14
                r14 = r9
            L9f:
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r14 = r14.booleanValue()
                if (r14 == 0) goto Lb0
                r7 = 1
                long r12 = r12 + r7
                r2 = r4
            Lab:
                r9 = r12
                r13 = r5
                r12 = r6
                r5 = r9
                goto Lb1
            Lb0:
                throw r2
            Lb1:
                if (r2 != 0) goto L5e
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5632w.d.collect(aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5604i<T> m25800a(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function3<? super InterfaceC5606j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new a(interfaceC5604i, function3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object m25801b(@org.jetbrains.annotations.NotNull aw3.InterfaceC5604i<? extends T> r4, @org.jetbrains.annotations.NotNull aw3.InterfaceC5606j<? super T> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Throwable> r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof aw3.C5632w.b
            if (r0 == 0) goto L13
            r0 = r6
            aw3.w$b r0 = (aw3.C5632w.b) r0
            int r1 = r0.f29968f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f29968f = r1
            goto L18
        L13:
            aw3.w$b r0 = new aw3.w$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f29967e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f29968f
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.f29966d
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r5 = move-exception
            goto L53
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.m122984b(r6)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            aw3.w$c r2 = new aw3.w$c     // Catch: java.lang.Throwable -> L51
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L51
            r0.f29966d = r6     // Catch: java.lang.Throwable -> L51
            r0.f29968f = r3     // Catch: java.lang.Throwable -> L51
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: java.lang.Throwable -> L51
            if (r4 != r1) goto L4f
            return r1
        L4f:
            r4 = 0
            return r4
        L51:
            r5 = move-exception
            r4 = r6
        L53:
            T r4 = r4.f160328d
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r6 = m25803d(r5, r4)
            if (r6 != 0) goto L76
            kotlin.coroutines.CoroutineContext r6 = r0.getContext()
            boolean r6 = m25802c(r5, r6)
            if (r6 != 0) goto L76
            if (r4 != 0) goto L6a
            return r5
        L6a:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L72
            au3.C5427b.m25156a(r4, r5)
            throw r4
        L72:
            au3.C5427b.m25156a(r5, r4)
            throw r5
        L76:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5632w.m25801b(aw3.i, aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public static final boolean m25802c(Throwable th4, CoroutineContext coroutineContext) {
        InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) coroutineContext.get(InterfaceC84046b2.INSTANCE);
        if (interfaceC84046b2 == null || !interfaceC84046b2.isCancelled()) {
            return false;
        }
        return m25803d(th4, interfaceC84046b2.mo264432Z());
    }

    /* renamed from: d */
    public static final boolean m25803d(Throwable th4, Throwable th5) {
        return th5 != null && Intrinsics.m123810e(th5, th4);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC5604i<T> m25804e(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function4<? super InterfaceC5606j<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> function4) {
        return new d(interfaceC5604i, function4);
    }
}
