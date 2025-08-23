package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Emitters.kt */
@Metadata(m122959d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001aR\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\n\u001ai\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012D\u0010\b\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aR\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u0012\u0010\n\u001a\u0017\u0010\u0013\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001ap\u0010\u0015\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032D\u0010\b\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b¢\u0006\u0002\b\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"T", "Law3/i;", "Lkotlin/Function2;", "Law3/j;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", PhoneLaunchActivity.TAG, "(Law3/i;Lkotlin/jvm/functions/Function2;)Law3/i;", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "d", "(Law3/i;Lkotlin/jvm/functions/Function3;)Law3/i;", "e", "b", "(Law3/j;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Law3/j;Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
/* renamed from: aw3.v */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5630v {

    /* compiled from: Emitters.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", m123675f = "Emitters.kt", m123676l = {212}, m123677m = "invokeSafely$FlowKt__EmittersKt")
    /* renamed from: aw3.v$a */
    public static final class a<T> extends ContinuationImpl {

        /* renamed from: d */
        public Object f29927d;

        /* renamed from: e */
        public /* synthetic */ Object f29928e;

        /* renamed from: f */
        public int f29929f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f29928e = obj;
            this.f29929f |= Integer.MIN_VALUE;
            return C5630v.m25790c(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/v$b", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.v$b */
    public static final class b<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f29930d;

        /* renamed from: e */
        public final /* synthetic */ Function3 f29931e;

        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", m123675f = "Emitters.kt", m123676l = {110, 117, 124}, m123677m = "collect")
        /* renamed from: aw3.v$b$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f29932d;

            /* renamed from: e */
            public int f29933e;

            /* renamed from: g */
            public Object f29935g;

            /* renamed from: h */
            public Object f29936h;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29932d = obj;
                this.f29933e |= Integer.MIN_VALUE;
                return b.this.collect(null, this);
            }
        }

        public b(InterfaceC5604i interfaceC5604i, Function3 function3) {
            this.f29930d = interfaceC5604i;
            this.f29931e = function3;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5604i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(aw3.InterfaceC5606j<? super T> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
            /*
                r8 = this;
                boolean r0 = r10 instanceof aw3.C5630v.b.a
                if (r0 == 0) goto L13
                r0 = r10
                aw3.v$b$a r0 = (aw3.C5630v.b.a) r0
                int r1 = r0.f29933e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f29933e = r1
                goto L18
            L13:
                aw3.v$b$a r0 = new aw3.v$b$a
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.f29932d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f29933e
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L58
                if (r2 == r5) goto L46
                if (r2 == r4) goto L3e
                if (r2 != r3) goto L36
                java.lang.Object r8 = r0.f29935g
                bw3.t r8 = (kotlin.C7176t) r8
                kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Throwable -> L34
                goto L8b
            L34:
                r9 = move-exception
                goto L93
            L36:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3e:
                java.lang.Object r8 = r0.f29935g
                java.lang.Throwable r8 = (java.lang.Throwable) r8
                kotlin.ResultKt.m122984b(r10)
                goto Lab
            L46:
                java.lang.Object r8 = r0.f29936h
                r9 = r8
                aw3.j r9 = (aw3.InterfaceC5606j) r9
                java.lang.Object r8 = r0.f29935g
                aw3.v$b r8 = (aw3.C5630v.b) r8
                kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Throwable -> L53
                goto L6a
            L53:
                r9 = move-exception
                r7 = r9
                r9 = r8
                r8 = r7
                goto L97
            L58:
                kotlin.ResultKt.m122984b(r10)
                aw3.i r10 = r8.f29930d     // Catch: java.lang.Throwable -> L53
                r0.f29935g = r8     // Catch: java.lang.Throwable -> L53
                r0.f29936h = r9     // Catch: java.lang.Throwable -> L53
                r0.f29933e = r5     // Catch: java.lang.Throwable -> L53
                java.lang.Object r10 = r10.collect(r9, r0)     // Catch: java.lang.Throwable -> L53
                if (r10 != r1) goto L6a
                goto Laa
            L6a:
                bw3.t r10 = new bw3.t
                kotlin.coroutines.CoroutineContext r2 = r0.getContext()
                r10.<init>(r9, r2)
                kotlin.jvm.functions.Function3 r8 = r8.f29931e     // Catch: java.lang.Throwable -> L91
                r0.f29935g = r10     // Catch: java.lang.Throwable -> L91
                r0.f29936h = r6     // Catch: java.lang.Throwable -> L91
                r0.f29933e = r3     // Catch: java.lang.Throwable -> L91
                r9 = 6
                kotlin.jvm.internal.InlineMarker.m123805c(r9)     // Catch: java.lang.Throwable -> L91
                java.lang.Object r8 = r8.invoke(r10, r6, r0)     // Catch: java.lang.Throwable -> L91
                r9 = 7
                kotlin.jvm.internal.InlineMarker.m123805c(r9)     // Catch: java.lang.Throwable -> L91
                if (r8 != r1) goto L8a
                goto Laa
            L8a:
                r8 = r10
            L8b:
                r8.releaseIntercepted()
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            L91:
                r9 = move-exception
                r8 = r10
            L93:
                r8.releaseIntercepted()
                throw r9
            L97:
                aw3.y0 r10 = new aw3.y0
                r10.<init>(r8)
                kotlin.jvm.functions.Function3 r9 = r9.f29931e
                r0.f29935g = r8
                r0.f29936h = r6
                r0.f29933e = r4
                java.lang.Object r9 = aw3.C5630v.m25788a(r10, r9, r8, r0)
                if (r9 != r1) goto Lab
            Laa:
                return r1
            Lab:
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5630v.b.collect(aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/v$c", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.v$c */
    public static final class c<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f29937d;

        /* renamed from: e */
        public final /* synthetic */ Function2 f29938e;

        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1", m123675f = "Emitters.kt", m123676l = {110, 118}, m123677m = "collect")
        /* renamed from: aw3.v$c$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f29939d;

            /* renamed from: e */
            public int f29940e;

            /* renamed from: g */
            public Object f29942g;

            /* renamed from: h */
            public Object f29943h;

            /* renamed from: i */
            public Object f29944i;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29939d = obj;
                this.f29940e |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(InterfaceC5604i interfaceC5604i, Function2 function2) {
            this.f29937d = interfaceC5604i;
            this.f29938e = function2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0090, code lost:
        
            if (r7 == r1) goto L29;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r6v0, types: [aw3.v$c, aw3.v$c<T>, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v1, types: [bw3.t] */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v7, types: [bw3.t] */
        @Override // aw3.InterfaceC5604i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(aw3.InterfaceC5606j<? super T> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof aw3.C5630v.c.a
                if (r0 == 0) goto L13
                r0 = r8
                aw3.v$c$a r0 = (aw3.C5630v.c.a) r0
                int r1 = r0.f29940e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f29940e = r1
                goto L18
            L13:
                aw3.v$c$a r0 = new aw3.v$c$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f29939d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f29940e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L4a
                if (r2 == r4) goto L3a
                if (r2 != r3) goto L32
                java.lang.Object r6 = r0.f29942g
                bw3.t r6 = (kotlin.C7176t) r6
                kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Throwable -> L30
                goto L93
            L30:
                r7 = move-exception
                goto L97
            L32:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3a:
                java.lang.Object r6 = r0.f29944i
                kotlin.jvm.internal.Ref$BooleanRef r6 = (kotlin.jvm.internal.Ref.BooleanRef) r6
                java.lang.Object r7 = r0.f29943h
                aw3.j r7 = (aw3.InterfaceC5606j) r7
                java.lang.Object r2 = r0.f29942g
                aw3.v$c r2 = (aw3.C5630v.c) r2
                kotlin.ResultKt.m122984b(r8)
                goto L6c
            L4a:
                kotlin.ResultKt.m122984b(r8)
                kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
                r8.<init>()
                r8.f160321d = r4
                aw3.i r2 = r6.f29937d
                aw3.v$d r5 = new aw3.v$d
                r5.<init>(r8, r7)
                r0.f29942g = r6
                r0.f29943h = r7
                r0.f29944i = r8
                r0.f29940e = r4
                java.lang.Object r2 = r2.collect(r5, r0)
                if (r2 != r1) goto L6a
                goto L92
            L6a:
                r2 = r6
                r6 = r8
            L6c:
                boolean r6 = r6.f160321d
                if (r6 == 0) goto L9b
                bw3.t r6 = new bw3.t
                kotlin.coroutines.CoroutineContext r8 = r0.getContext()
                r6.<init>(r7, r8)
                kotlin.jvm.functions.Function2 r7 = r2.f29938e     // Catch: java.lang.Throwable -> L30
                r0.f29942g = r6     // Catch: java.lang.Throwable -> L30
                r8 = 0
                r0.f29943h = r8     // Catch: java.lang.Throwable -> L30
                r0.f29944i = r8     // Catch: java.lang.Throwable -> L30
                r0.f29940e = r3     // Catch: java.lang.Throwable -> L30
                r8 = 6
                kotlin.jvm.internal.InlineMarker.m123805c(r8)     // Catch: java.lang.Throwable -> L30
                java.lang.Object r7 = r7.invoke(r6, r0)     // Catch: java.lang.Throwable -> L30
                r8 = 7
                kotlin.jvm.internal.InlineMarker.m123805c(r8)     // Catch: java.lang.Throwable -> L30
                if (r7 != r1) goto L93
            L92:
                return r1
            L93:
                r6.releaseIntercepted()
                goto L9b
            L97:
                r6.releaseIntercepted()
                throw r7
            L9b:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5630v.c.collect(aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: Emitters.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw3.v$d */
    public static final class d<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ Ref.BooleanRef f29945d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5606j<T> f29946e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$1$1", m123675f = "Emitters.kt", m123676l = {181}, m123677m = "emit")
        /* renamed from: aw3.v$d$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f29947d;

            /* renamed from: e */
            public final /* synthetic */ d<T> f29948e;

            /* renamed from: f */
            public int f29949f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d<? super T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f29948e = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29947d = obj;
                this.f29949f |= Integer.MIN_VALUE;
                return this.f29948e.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(Ref.BooleanRef booleanRef, InterfaceC5606j<? super T> interfaceC5606j) {
            this.f29945d = booleanRef;
            this.f29946e = interfaceC5606j;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof aw3.C5630v.d.a
                if (r0 == 0) goto L13
                r0 = r6
                aw3.v$d$a r0 = (aw3.C5630v.d.a) r0
                int r1 = r0.f29949f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f29949f = r1
                goto L18
            L13:
                aw3.v$d$a r0 = new aw3.v$d$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f29947d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f29949f
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.m122984b(r6)
                goto L44
            L29:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L31:
                kotlin.ResultKt.m122984b(r6)
                kotlin.jvm.internal.Ref$BooleanRef r6 = r4.f29945d
                r2 = 0
                r6.f160321d = r2
                aw3.j<T> r4 = r4.f29946e
                r0.f29949f = r3
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L44
                return r1
            L44:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5630v.d.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/v$e", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.v$e */
    public static final class e<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f29950d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5604i f29951e;

        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", m123675f = "Emitters.kt", m123676l = {112, 116}, m123677m = "collect")
        /* renamed from: aw3.v$e$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f29952d;

            /* renamed from: e */
            public int f29953e;

            /* renamed from: g */
            public Object f29955g;

            /* renamed from: h */
            public Object f29956h;

            /* renamed from: i */
            public Object f29957i;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29952d = obj;
                this.f29953e |= Integer.MIN_VALUE;
                return e.this.collect(null, this);
            }
        }

        public e(Function2 function2, InterfaceC5604i interfaceC5604i) {
            this.f29950d = function2;
            this.f29951e = interfaceC5604i;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
        
            if (r5.collect(r6, r0) != r1) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5604i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(aw3.InterfaceC5606j<? super T> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws java.lang.Throwable {
            /*
                r5 = this;
                boolean r0 = r7 instanceof aw3.C5630v.e.a
                if (r0 == 0) goto L13
                r0 = r7
                aw3.v$e$a r0 = (aw3.C5630v.e.a) r0
                int r1 = r0.f29953e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f29953e = r1
                goto L18
            L13:
                aw3.v$e$a r0 = new aw3.v$e$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f29952d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f29953e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.m122984b(r7)
                goto L82
            L2c:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L34:
                java.lang.Object r5 = r0.f29957i
                bw3.t r5 = (kotlin.C7176t) r5
                java.lang.Object r6 = r0.f29956h
                aw3.j r6 = (aw3.InterfaceC5606j) r6
                java.lang.Object r2 = r0.f29955g
                aw3.v$e r2 = (aw3.C5630v.e) r2
                kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L44
                goto L6d
            L44:
                r6 = move-exception
                goto L87
            L46:
                kotlin.ResultKt.m122984b(r7)
                bw3.t r7 = new bw3.t
                kotlin.coroutines.CoroutineContext r2 = r0.getContext()
                r7.<init>(r6, r2)
                kotlin.jvm.functions.Function2 r2 = r5.f29950d     // Catch: java.lang.Throwable -> L85
                r0.f29955g = r5     // Catch: java.lang.Throwable -> L85
                r0.f29956h = r6     // Catch: java.lang.Throwable -> L85
                r0.f29957i = r7     // Catch: java.lang.Throwable -> L85
                r0.f29953e = r4     // Catch: java.lang.Throwable -> L85
                r4 = 6
                kotlin.jvm.internal.InlineMarker.m123805c(r4)     // Catch: java.lang.Throwable -> L85
                java.lang.Object r2 = r2.invoke(r7, r0)     // Catch: java.lang.Throwable -> L85
                r4 = 7
                kotlin.jvm.internal.InlineMarker.m123805c(r4)     // Catch: java.lang.Throwable -> L85
                if (r2 != r1) goto L6b
                goto L81
            L6b:
                r2 = r5
                r5 = r7
            L6d:
                r5.releaseIntercepted()
                aw3.i r5 = r2.f29951e
                r7 = 0
                r0.f29955g = r7
                r0.f29956h = r7
                r0.f29957i = r7
                r0.f29953e = r3
                java.lang.Object r5 = r5.collect(r6, r0)
                if (r5 != r1) goto L82
            L81:
                return r1
            L82:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            L85:
                r6 = move-exception
                r5 = r7
            L87:
                r5.releaseIntercepted()
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5630v.e.collect(aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* renamed from: b */
    public static final void m25789b(@NotNull InterfaceC5606j<?> interfaceC5606j) {
        if (interfaceC5606j instanceof C5637y0) {
            throw ((C5637y0) interfaceC5606j).e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object m25790c(aw3.InterfaceC5606j<? super T> r4, kotlin.jvm.functions.Function3<? super aw3.InterfaceC5606j<? super T>, ? super java.lang.Throwable, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, java.lang.Throwable r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof aw3.C5630v.a
            if (r0 == 0) goto L13
            r0 = r7
            aw3.v$a r0 = (aw3.C5630v.a) r0
            int r1 = r0.f29929f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f29929f = r1
            goto L18
        L13:
            aw3.v$a r0 = new aw3.v$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f29928e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f29929f
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.f29927d
            r6 = r4
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L46
        L2e:
            r4 = move-exception
            goto L49
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.m122984b(r7)
            r0.f29927d = r6     // Catch: java.lang.Throwable -> L2e
            r0.f29929f = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L46
            return r1
        L46:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L49:
            if (r6 == 0) goto L50
            if (r6 == r4) goto L50
            au3.C5427b.m25156a(r4, r6)
        L50:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5630v.m25790c(aw3.j, kotlin.jvm.functions.Function3, java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC5604i<T> m25791d(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function3<? super InterfaceC5606j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new b(interfaceC5604i, function3);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC5604i<T> m25792e(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function2<? super InterfaceC5606j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new c(interfaceC5604i, function2);
    }

    @NotNull
    /* renamed from: f */
    public static final <T> InterfaceC5604i<T> m25793f(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function2<? super InterfaceC5606j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new e(function2, interfaceC5604i);
    }
}
