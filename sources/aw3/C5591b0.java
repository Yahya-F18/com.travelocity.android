package aw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Transform.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a)\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0006\u0010\u0004\u001aG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "T", "Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/i;)Law3/i;", "Lkotlin/collections/IndexedValue;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "action", "b", "(Law3/i;Lkotlin/jvm/functions/Function2;)Law3/i;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
/* renamed from: aw3.b0 */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5591b0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.b0$a */
    public static final class a<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f29736d;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: aw3.b0$a$a, reason: collision with other inner class name */
        public static final class C89292a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f29737d;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", m123675f = "Transform.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: aw3.b0$a$a$a, reason: collision with other inner class name */
            public static final class C89293a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f29738d;

                /* renamed from: e */
                public int f29739e;

                public C89293a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f29738d = obj;
                    this.f29739e |= Integer.MIN_VALUE;
                    return C89292a.this.emit(null, this);
                }
            }

            public C89292a(InterfaceC5606j interfaceC5606j) {
                this.f29737d = interfaceC5606j;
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
                    boolean r0 = r6 instanceof aw3.C5591b0.a.C89292a.C89293a
                    if (r0 == 0) goto L13
                    r0 = r6
                    aw3.b0$a$a$a r0 = (aw3.C5591b0.a.C89292a.C89293a) r0
                    int r1 = r0.f29739e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f29739e = r1
                    goto L18
                L13:
                    aw3.b0$a$a$a r0 = new aw3.b0$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f29738d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f29739e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L41
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f29737d
                    if (r5 == 0) goto L41
                    r0.f29739e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L41
                    return r1
                L41:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: aw3.C5591b0.a.C89292a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i) {
            this.f29736d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f29736d.collect(new C89292a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.b0$b */
    public static final class b<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f29741d;

        /* renamed from: e */
        public final /* synthetic */ Function2 f29742e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: aw3.b0$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f29743d;

            /* renamed from: e */
            public final /* synthetic */ Function2 f29744e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", m123675f = "Transform.kt", m123676l = {50, 51}, m123677m = "emit")
            /* renamed from: aw3.b0$b$a$a, reason: collision with other inner class name */
            public static final class C89294a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f29745d;

                /* renamed from: e */
                public int f29746e;

                /* renamed from: g */
                public Object f29748g;

                /* renamed from: h */
                public Object f29749h;

                public C89294a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f29745d = obj;
                    this.f29746e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, Function2 function2) {
                this.f29743d = interfaceC5606j;
                this.f29744e = function2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
            
                if (r5.emit(r6, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof aw3.C5591b0.b.a.C89294a
                    if (r0 == 0) goto L13
                    r0 = r7
                    aw3.b0$b$a$a r0 = (aw3.C5591b0.b.a.C89294a) r0
                    int r1 = r0.f29746e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f29746e = r1
                    goto L18
                L13:
                    aw3.b0$b$a$a r0 = new aw3.b0$b$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f29745d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f29746e
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.m122984b(r7)
                    goto L69
                L2c:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L34:
                    java.lang.Object r5 = r0.f29749h
                    aw3.j r5 = (aw3.InterfaceC5606j) r5
                    java.lang.Object r6 = r0.f29748g
                    kotlin.ResultKt.m122984b(r7)
                    goto L5b
                L3e:
                    kotlin.ResultKt.m122984b(r7)
                    aw3.j r7 = r5.f29743d
                    kotlin.jvm.functions.Function2 r5 = r5.f29744e
                    r0.f29748g = r6
                    r0.f29749h = r7
                    r0.f29746e = r4
                    r2 = 6
                    kotlin.jvm.internal.InlineMarker.m123805c(r2)
                    java.lang.Object r5 = r5.invoke(r6, r0)
                    r2 = 7
                    kotlin.jvm.internal.InlineMarker.m123805c(r2)
                    if (r5 != r1) goto L5a
                    goto L68
                L5a:
                    r5 = r7
                L5b:
                    r7 = 0
                    r0.f29748g = r7
                    r0.f29749h = r7
                    r0.f29746e = r3
                    java.lang.Object r5 = r5.emit(r6, r0)
                    if (r5 != r1) goto L69
                L68:
                    return r1
                L69:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: aw3.C5591b0.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(InterfaceC5604i interfaceC5604i, Function2 function2) {
            this.f29741d = interfaceC5604i;
            this.f29742e = function2;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f29741d.collect(new a(interfaceC5606j, this.f29742e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/b0$c", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.b0$c */
    public static final class c<T> implements InterfaceC5604i<IndexedValue<? extends T>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f29750d;

        public c(InterfaceC5604i interfaceC5604i) {
            this.f29750d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super IndexedValue<? extends T>> interfaceC5606j, Continuation<? super Unit> continuation) {
            Object objCollect = this.f29750d.collect(new d(interfaceC5606j, new Ref.IntRef()), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: Transform.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.b0$d */
    public static final class d<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5606j<IndexedValue<? extends T>> f29751d;

        /* renamed from: e */
        public final /* synthetic */ Ref.IntRef f29752e;

        /* compiled from: Transform.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1", m123675f = "Transform.kt", m123676l = {67}, m123677m = "emit")
        /* renamed from: aw3.b0$d$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f29753d;

            /* renamed from: e */
            public final /* synthetic */ d<T> f29754e;

            /* renamed from: f */
            public int f29755f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d<? super T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f29754e = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29753d = obj;
                this.f29755f |= Integer.MIN_VALUE;
                return this.f29754e.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC5606j<? super IndexedValue<? extends T>> interfaceC5606j, Ref.IntRef intRef) {
            this.f29751d = interfaceC5606j;
            this.f29752e = intRef;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof aw3.C5591b0.d.a
                if (r0 == 0) goto L13
                r0 = r8
                aw3.b0$d$a r0 = (aw3.C5591b0.d.a) r0
                int r1 = r0.f29755f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f29755f = r1
                goto L18
            L13:
                aw3.b0$d$a r0 = new aw3.b0$d$a
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f29753d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f29755f
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.m122984b(r8)
                goto L4e
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                kotlin.ResultKt.m122984b(r8)
                aw3.j<kotlin.collections.IndexedValue<? extends T>> r8 = r6.f29751d
                kotlin.collections.IndexedValue r2 = new kotlin.collections.IndexedValue
                kotlin.jvm.internal.Ref$IntRef r6 = r6.f29752e
                int r4 = r6.f160326d
                int r5 = r4 + 1
                r6.f160326d = r5
                if (r4 < 0) goto L51
                r2.<init>(r4, r7)
                r0.f29755f = r3
                java.lang.Object r6 = r8.emit(r2, r0)
                if (r6 != r1) goto L4e
                return r1
            L4e:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            L51:
                java.lang.ArithmeticException r6 = new java.lang.ArithmeticException
                java.lang.String r7 = "Index overflow has happened"
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5591b0.d.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5604i<T> m25589a(@NotNull InterfaceC5604i<? extends T> interfaceC5604i) {
        return new a(interfaceC5604i);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC5604i<T> m25590b(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new b(interfaceC5604i, function2);
    }

    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC5604i<IndexedValue<T>> m25591c(@NotNull InterfaceC5604i<? extends T> interfaceC5604i) {
        return new c(interfaceC5604i);
    }
}
