package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20877d0;
import du3.C23268a;
import kotlin.BuilderInference;
import kotlin.C7164h;
import kotlin.C7165i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u001ad\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000227\u0010\t\u001a3\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u001e\u0010\u0012\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0011\"\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001aq\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022D\b\u0001\u0010\t\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0016\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0015¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a`\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u000223\b\u0001\u0010\t\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003H\u0007¢\u0006\u0004\b\u001b\u0010\u000b\" \u0010\"\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, m122960d2 = {"T", "R", "Law3/i;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "transform", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/i;Lkotlin/jvm/functions/Function2;)Law3/i;", "b", "(Law3/i;)Law3/i;", "", "d", "(Ljava/lang/Iterable;)Law3/i;", "", "flows", "e", "([Law3/i;)Law3/i;", "Lkotlin/Function3;", "Law3/j;", "", "Lkotlin/ExtensionFunctionType;", PhoneLaunchActivity.TAG, "(Law3/i;Lkotlin/jvm/functions/Function3;)Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "I", "getDEFAULT_CONCURRENCY", "()I", "getDEFAULT_CONCURRENCY$annotations", "()V", "DEFAULT_CONCURRENCY", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
/* renamed from: aw3.y */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5636y {

    /* renamed from: a */
    public static final int f30044a = C20877d0.m61047b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.y$a */
    public static final class a<R> implements InterfaceC5604i<InterfaceC5604i<? extends R>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f30045d;

        /* renamed from: e */
        public final /* synthetic */ Function2 f30046e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: aw3.y$a$a, reason: collision with other inner class name */
        public static final class C89306a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f30047d;

            /* renamed from: e */
            public final /* synthetic */ Function2 f30048e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2", m123675f = "Merge.kt", m123676l = {50, 50}, m123677m = "emit")
            /* renamed from: aw3.y$a$a$a, reason: collision with other inner class name */
            public static final class C89307a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f30049d;

                /* renamed from: e */
                public int f30050e;

                /* renamed from: f */
                public Object f30051f;

                public C89307a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f30049d = obj;
                    this.f30050e |= Integer.MIN_VALUE;
                    return C89306a.this.emit(null, this);
                }
            }

            public C89306a(InterfaceC5606j interfaceC5606j, Function2 function2) {
                this.f30047d = interfaceC5606j;
                this.f30048e = function2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
            
                if (r6.emit(r8, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof aw3.C5636y.a.C89306a.C89307a
                    if (r0 == 0) goto L13
                    r0 = r8
                    aw3.y$a$a$a r0 = (aw3.C5636y.a.C89306a.C89307a) r0
                    int r1 = r0.f30050e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f30050e = r1
                    goto L18
                L13:
                    aw3.y$a$a$a r0 = new aw3.y$a$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.f30049d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f30050e
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.m122984b(r8)
                    goto L5d
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.f30051f
                    aw3.j r6 = (aw3.InterfaceC5606j) r6
                    kotlin.ResultKt.m122984b(r8)
                    goto L51
                L3c:
                    kotlin.ResultKt.m122984b(r8)
                    aw3.j r8 = r6.f30047d
                    kotlin.jvm.functions.Function2 r6 = r6.f30048e
                    r0.f30051f = r8
                    r0.f30050e = r4
                    java.lang.Object r6 = r6.invoke(r7, r0)
                    if (r6 != r1) goto L4e
                    goto L5c
                L4e:
                    r5 = r8
                    r8 = r6
                    r6 = r5
                L51:
                    r7 = 0
                    r0.f30051f = r7
                    r0.f30050e = r3
                    java.lang.Object r6 = r6.emit(r8, r0)
                    if (r6 != r1) goto L5d
                L5c:
                    return r1
                L5d:
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: aw3.C5636y.a.C89306a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i, Function2 function2) {
            this.f30045d = interfaceC5604i;
            this.f30046e = function2;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f30045d.collect(new C89306a(interfaceC5606j, this.f30046e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/y$b", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.y$b */
    public static final class b<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f30053d;

        public b(InterfaceC5604i interfaceC5604i) {
            this.f30053d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
            Object objCollect = this.f30053d.collect(new c(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: Merge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw3.y$c */
    public static final class c<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5606j<T> f30054d;

        /* compiled from: Merge.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flattenConcat$1$1", m123675f = "Merge.kt", m123676l = {79}, m123677m = "emit")
        /* renamed from: aw3.y$c$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f30055d;

            /* renamed from: e */
            public final /* synthetic */ c<T> f30056e;

            /* renamed from: f */
            public int f30057f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(c<? super T> cVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f30056e = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f30055d = obj;
                this.f30057f |= Integer.MIN_VALUE;
                return this.f30056e.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC5606j<? super T> interfaceC5606j) {
            this.f30054d = interfaceC5606j;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(aw3.InterfaceC5604i<? extends T> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof aw3.C5636y.c.a
                if (r0 == 0) goto L13
                r0 = r6
                aw3.y$c$a r0 = (aw3.C5636y.c.a) r0
                int r1 = r0.f30057f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f30057f = r1
                goto L18
            L13:
                aw3.y$c$a r0 = new aw3.y$c$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f30055d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f30057f
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.m122984b(r6)
                goto L3f
            L29:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L31:
                kotlin.ResultKt.m122984b(r6)
                aw3.j<T> r4 = r4.f30054d
                r0.f30057f = r3
                java.lang.Object r4 = aw3.C5608k.m25712y(r4, r5, r0)
                if (r4 != r1) goto L3f
                return r1
            L3f:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5636y.c.emit(aw3.i, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* compiled from: Merge.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", m123675f = "Merge.kt", m123676l = {213, 213}, m123677m = "invokeSuspend")
    /* renamed from: aw3.y$d */
    public static final class d<R, T> extends SuspendLambda implements Function3<InterfaceC5606j<? super R>, T, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f30058d;

        /* renamed from: e */
        public /* synthetic */ Object f30059e;

        /* renamed from: f */
        public /* synthetic */ Object f30060f;

        /* renamed from: g */
        public final /* synthetic */ Function2<T, Continuation<? super R>, Object> f30061g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super d> continuation) {
            super(3, continuation);
            this.f30061g = function2;
        }

        public final Object invoke(InterfaceC5606j<? super R> interfaceC5606j, T t14, Continuation<? super Unit> continuation) {
            d dVar = new d(this.f30061g, continuation);
            dVar.f30059e = interfaceC5606j;
            dVar.f30060f = t14;
            return dVar.invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f30058d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                java.lang.Object r1 = r5.f30059e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r6)
                goto L39
            L22:
                kotlin.ResultKt.m122984b(r6)
                java.lang.Object r6 = r5.f30059e
                r1 = r6
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                java.lang.Object r6 = r5.f30060f
                kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r4 = r5.f30061g
                r5.f30059e = r1
                r5.f30058d = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L39
                goto L44
            L39:
                r3 = 0
                r5.f30059e = r3
                r5.f30058d = r2
                java.lang.Object r5 = r1.emit(r6, r5)
                if (r5 != r0) goto L45
            L44:
                return r0
            L45:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5636y.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Continuation<? super Unit> continuation) {
            return invoke((InterfaceC5606j) obj, (InterfaceC5606j<? super R>) obj2, continuation);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T, R> InterfaceC5604i<R> m25812a(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function2<? super T, ? super Continuation<? super InterfaceC5604i<? extends R>>, ? extends Object> function2) {
        return C5608k.m25658I(new a(interfaceC5604i, function2));
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC5604i<T> m25813b(@NotNull InterfaceC5604i<? extends InterfaceC5604i<? extends T>> interfaceC5604i) {
        return new b(interfaceC5604i);
    }

    @NotNull
    /* renamed from: c */
    public static final <T, R> InterfaceC5604i<R> m25814c(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @BuilderInference @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        return C5608k.m25697k0(interfaceC5604i, new d(function2, null));
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC5604i<T> m25815d(@NotNull Iterable<? extends InterfaceC5604i<? extends T>> iterable) {
        return new C7165i(iterable, null, 0, null, 14, null);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC5604i<T> m25816e(@NotNull InterfaceC5604i<? extends T>... interfaceC5604iArr) {
        return C5608k.m25666Q(ArraysKt___ArraysKt.m123209I(interfaceC5604iArr));
    }

    @NotNull
    /* renamed from: f */
    public static final <T, R> InterfaceC5604i<R> m25817f(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @BuilderInference @NotNull Function3<? super InterfaceC5606j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new C7164h(function3, interfaceC5604i, null, 0, null, 28, null);
    }
}
