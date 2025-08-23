package uz2;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;

/* compiled from: SharedUIRepo.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\\\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00190\u0018\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0097@¢\u0006\u0004\b\u001a\u0010\u001bJ<\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00190\u0018\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJF\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00190\u0018\"\b\b\u0000\u0010\f*\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0010\u0010$\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0#H\u0097@¢\u0006\u0004\b%\u0010&JP\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00190\u0018\"\b\b\u0000\u0010\f*\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0010\u0010$\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0#2\b\u0010(\u001a\u0004\u0018\u00010'H\u0096@¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010,R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010-¨\u0006."}, m122960d2 = {"Luz2/o;", "Luz2/n;", "Luz2/k;", "remoteDataSource", "Ltz2/u;", "telemetryProvider", "<init>", "(Luz2/k;Ltz2/u;)V", "Ltz2/o;", "experimentProvider", "(Luz2/k;Ltz2/u;Ltz2/o;)V", "Lma/y0$a;", "D", "Lma/y0;", "query", "Lvz2/e;", "batching", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "allowPartialSuccess", "enableAutoPersistedQueries", "Law3/i;", "Luz2/d;", "d", "(Lma/y0;Lvz2/e;Lwz2/a;Luz2/f;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/j;", "queryConfig", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/y0;Luz2/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/q0$a;", "Lma/q0;", "mutation", "", "refetchQueries", "b", "(Lma/q0;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbk0/d;", "viewMetadata", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/q0;Ljava/util/List;Lbk0/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/k;", "Ltz2/u;", "Ltz2/o;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uz2.o */
/* loaded from: classes2.dex */
public final class C76874o implements InterfaceC76873n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76870k remoteDataSource;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: c, reason: from kotlin metadata */
    public AbstractC74583o experimentProvider;

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: SharedUIRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Law3/j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.SharedUIRepoImpl$getData$$inlined$filterWithPrevious$1", m123675f = "SharedUIRepo.kt", m123676l = {319}, m123677m = "invokeSuspend")
    /* renamed from: uz2.o$a */
    public static final class a<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends D>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311964d;

        /* renamed from: e */
        public /* synthetic */ Object f311965e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5604i f311966f;

        /* compiled from: SharedUIRepo.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: uz2.o$a$a, reason: collision with other inner class name */
        public static final class C90202a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<T> f311967d;

            /* renamed from: e */
            public final /* synthetic */ Ref.ObjectRef f311968e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicore.services.SharedUIRepoImpl$getData$$inlined$filterWithPrevious$1$1", m123675f = "SharedUIRepo.kt", m123676l = {321}, m123677m = "emit")
            /* renamed from: uz2.o$a$a$a, reason: collision with other inner class name */
            public static final class C90203a extends ContinuationImpl {

                /* renamed from: d */
                public Object f311969d;

                /* renamed from: e */
                public Object f311970e;

                /* renamed from: f */
                public /* synthetic */ Object f311971f;

                /* renamed from: g */
                public int f311972g;

                public C90203a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f311971f = obj;
                    this.f311972g |= Integer.MIN_VALUE;
                    return C90202a.this.emit(null, this);
                }
            }

            public C90202a(Ref.ObjectRef objectRef, InterfaceC5606j interfaceC5606j) {
                this.f311968e = objectRef;
                this.f311967d = interfaceC5606j;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof uz2.C76874o.a.C90202a.C90203a
                    if (r0 == 0) goto L13
                    r0 = r6
                    uz2.o$a$a$a r0 = (uz2.C76874o.a.C90202a.C90203a) r0
                    int r1 = r0.f311972g
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f311972g = r1
                    goto L18
                L13:
                    uz2.o$a$a$a r0 = new uz2.o$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f311971f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f311972g
                    r3 = 1
                    if (r2 == 0) goto L37
                    if (r2 != r3) goto L2f
                    java.lang.Object r5 = r0.f311970e
                    java.lang.Object r4 = r0.f311969d
                    uz2.o$a$a r4 = (uz2.C76874o.a.C90202a) r4
                    kotlin.ResultKt.m122984b(r6)
                    goto L62
                L2f:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L37:
                    kotlin.ResultKt.m122984b(r6)
                    kotlin.jvm.internal.Ref$ObjectRef r6 = r4.f311968e
                    T r6 = r6.f160328d
                    r2 = r5
                    uz2.d r2 = (uz2.AbstractC76863d) r2
                    uz2.d r6 = (uz2.AbstractC76863d) r6
                    boolean r2 = r2 instanceof uz2.AbstractC76863d.Error
                    if (r2 == 0) goto L53
                    boolean r2 = r6 instanceof uz2.AbstractC76863d.Success
                    if (r2 == 0) goto L53
                    uz2.d$c r6 = (uz2.AbstractC76863d.Success) r6
                    boolean r6 = r6.getCached()
                    if (r6 != 0) goto L62
                L53:
                    aw3.j<T> r6 = r4.f311967d
                    r0.f311969d = r4
                    r0.f311970e = r5
                    r0.f311972g = r3
                    java.lang.Object r6 = r6.emit(r5, r0)
                    if (r6 != r1) goto L62
                    return r1
                L62:
                    kotlin.jvm.internal.Ref$ObjectRef r4 = r4.f311968e
                    r4.f160328d = r5
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: uz2.C76874o.a.C90202a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC5604i interfaceC5604i, Continuation continuation) {
            super(2, continuation);
            this.f311966f = interfaceC5604i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f311966f, continuation);
            aVar.f311965e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends D>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f311964d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f311965e;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                InterfaceC5604i interfaceC5604i = this.f311966f;
                C90202a c90202a = new C90202a(objectRef, interfaceC5606j);
                this.f311964d = 1;
                if (interfaceC5604i.collect(c90202a, this) == objM68194g) {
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
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: SharedUIRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Law3/j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.SharedUIRepoImpl$getData$$inlined$filterWithPrevious$2", m123675f = "SharedUIRepo.kt", m123676l = {319}, m123677m = "invokeSuspend")
    /* renamed from: uz2.o$b */
    public static final class b<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends D>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f311974d;

        /* renamed from: e */
        public /* synthetic */ Object f311975e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5604i f311976f;

        /* compiled from: SharedUIRepo.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: uz2.o$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<T> f311977d;

            /* renamed from: e */
            public final /* synthetic */ Ref.ObjectRef f311978e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicore.services.SharedUIRepoImpl$getData$$inlined$filterWithPrevious$2$1", m123675f = "SharedUIRepo.kt", m123676l = {321}, m123677m = "emit")
            /* renamed from: uz2.o$b$a$a, reason: collision with other inner class name */
            public static final class C90204a extends ContinuationImpl {

                /* renamed from: d */
                public Object f311979d;

                /* renamed from: e */
                public Object f311980e;

                /* renamed from: f */
                public /* synthetic */ Object f311981f;

                /* renamed from: g */
                public int f311982g;

                public C90204a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f311981f = obj;
                    this.f311982g |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(Ref.ObjectRef objectRef, InterfaceC5606j interfaceC5606j) {
                this.f311978e = objectRef;
                this.f311977d = interfaceC5606j;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof uz2.C76874o.b.a.C90204a
                    if (r0 == 0) goto L13
                    r0 = r6
                    uz2.o$b$a$a r0 = (uz2.C76874o.b.a.C90204a) r0
                    int r1 = r0.f311982g
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f311982g = r1
                    goto L18
                L13:
                    uz2.o$b$a$a r0 = new uz2.o$b$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f311981f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f311982g
                    r3 = 1
                    if (r2 == 0) goto L37
                    if (r2 != r3) goto L2f
                    java.lang.Object r5 = r0.f311980e
                    java.lang.Object r4 = r0.f311979d
                    uz2.o$b$a r4 = (uz2.C76874o.b.a) r4
                    kotlin.ResultKt.m122984b(r6)
                    goto L62
                L2f:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L37:
                    kotlin.ResultKt.m122984b(r6)
                    kotlin.jvm.internal.Ref$ObjectRef r6 = r4.f311978e
                    T r6 = r6.f160328d
                    r2 = r5
                    uz2.d r2 = (uz2.AbstractC76863d) r2
                    uz2.d r6 = (uz2.AbstractC76863d) r6
                    boolean r2 = r2 instanceof uz2.AbstractC76863d.Error
                    if (r2 == 0) goto L53
                    boolean r2 = r6 instanceof uz2.AbstractC76863d.Success
                    if (r2 == 0) goto L53
                    uz2.d$c r6 = (uz2.AbstractC76863d.Success) r6
                    boolean r6 = r6.getCached()
                    if (r6 != 0) goto L62
                L53:
                    aw3.j<T> r6 = r4.f311977d
                    r0.f311979d = r4
                    r0.f311980e = r5
                    r0.f311982g = r3
                    java.lang.Object r6 = r6.emit(r5, r0)
                    if (r6 != r1) goto L62
                    return r1
                L62:
                    kotlin.jvm.internal.Ref$ObjectRef r4 = r4.f311978e
                    r4.f160328d = r5
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: uz2.C76874o.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC5604i interfaceC5604i, Continuation continuation) {
            super(2, continuation);
            this.f311976f = interfaceC5604i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f311976f, continuation);
            bVar.f311975e = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends D>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f311974d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f311975e;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                InterfaceC5604i interfaceC5604i = this.f311976f;
                a aVar = new a(objectRef, interfaceC5606j);
                this.f311974d = 1;
                if (interfaceC5604i.collect(aVar, this) == objM68194g) {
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
    }

    /* compiled from: SharedUIRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.SharedUIRepoImpl", m123675f = "SharedUIRepo.kt", m123676l = {138}, m123677m = "getData")
    /* renamed from: uz2.o$c */
    public static final class c<D extends InterfaceC46510y0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f311984d;

        /* renamed from: e */
        public Object f311985e;

        /* renamed from: f */
        public boolean f311986f;

        /* renamed from: g */
        public long f311987g;

        /* renamed from: h */
        public /* synthetic */ Object f311988h;

        /* renamed from: j */
        public int f311990j;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f311988h = obj;
            this.f311990j |= Integer.MIN_VALUE;
            return C76874o.this.mo240798d(null, null, null, null, false, false, this);
        }
    }

    /* compiled from: SharedUIRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.SharedUIRepoImpl", m123675f = "SharedUIRepo.kt", m123676l = {156}, m123677m = "getData")
    /* renamed from: uz2.o$d */
    public static final class d<D extends InterfaceC46510y0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f311991d;

        /* renamed from: e */
        public Object f311992e;

        /* renamed from: f */
        public Object f311993f;

        /* renamed from: g */
        public long f311994g;

        /* renamed from: h */
        public /* synthetic */ Object f311995h;

        /* renamed from: j */
        public int f311997j;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f311995h = obj;
            this.f311997j |= Integer.MIN_VALUE;
            return C76874o.this.mo240795a(null, null, this);
        }
    }

    /* compiled from: SharedUIRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.SharedUIRepoImpl", m123675f = "SharedUIRepo.kt", m123676l = {197}, m123677m = "putData")
    /* renamed from: uz2.o$e */
    public static final class e<D extends InterfaceC46494q0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f311998d;

        /* renamed from: e */
        public Object f311999e;

        /* renamed from: f */
        public long f312000f;

        /* renamed from: g */
        public /* synthetic */ Object f312001g;

        /* renamed from: i */
        public int f312003i;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f312001g = obj;
            this.f312003i |= Integer.MIN_VALUE;
            return C76874o.this.mo240796b(null, null, this);
        }
    }

    /* compiled from: SharedUIRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.SharedUIRepoImpl", m123675f = "SharedUIRepo.kt", m123676l = {224}, m123677m = "putData")
    /* renamed from: uz2.o$f */
    public static final class f<D extends InterfaceC46494q0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f312004d;

        /* renamed from: e */
        public Object f312005e;

        /* renamed from: f */
        public long f312006f;

        /* renamed from: g */
        public /* synthetic */ Object f312007g;

        /* renamed from: i */
        public int f312009i;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f312007g = obj;
            this.f312009i |= Integer.MIN_VALUE;
            return C76874o.this.mo240797c(null, null, null, this);
        }
    }

    public C76874o(@NotNull InterfaceC76870k remoteDataSource, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.remoteDataSource = remoteDataSource;
        this.telemetryProvider = telemetryProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // uz2.InterfaceC76873n
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46510y0.a> java.lang.Object mo240795a(@org.jetbrains.annotations.NotNull ma.InterfaceC46510y0<D> r8, @org.jetbrains.annotations.NotNull uz2.C76869j r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<? extends D>>> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof uz2.C76874o.d
            if (r0 == 0) goto L13
            r0 = r10
            uz2.o$d r0 = (uz2.C76874o.d) r0
            int r1 = r0.f311997j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f311997j = r1
            goto L18
        L13:
            uz2.o$d r0 = new uz2.o$d
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f311995h
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f311997j
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            long r7 = r0.f311994g
            java.lang.Object r9 = r0.f311993f
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r1 = r0.f311992e
            uz2.j r1 = (uz2.C76869j) r1
            java.lang.Object r0 = r0.f311991d
            uz2.o r0 = (uz2.C76874o) r0
            kotlin.ResultKt.m122984b(r10)
            r4 = r7
            r2 = r9
            r7 = r0
            r9 = r1
            goto L74
        L3b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L43:
            kotlin.ResultKt.m122984b(r10)
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.String r10 = r8.name()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r10)
            java.lang.String r10 = ".SharedUIRepoImpl"
            r2.append(r10)
            java.lang.String r10 = r2.toString()
            uz2.k r2 = r7.remoteDataSource
            r0.f311991d = r7
            r0.f311992e = r9
            r0.f311993f = r10
            r0.f311994g = r4
            r0.f311997j = r3
            java.lang.Object r8 = r2.mo240786a(r8, r9, r0)
            if (r8 != r1) goto L72
            return r1
        L72:
            r2 = r10
            r10 = r8
        L74:
            r0 = r10
            aw3.i r0 = (aw3.InterfaceC5604i) r0
            tz2.u r1 = r7.telemetryProvider
            boolean r3 = r9.getAllowPartialSuccess()
            tz2.o r7 = r7.experimentProvider
            r8 = 0
            if (r7 != 0) goto L89
            java.lang.String r7 = "experimentProvider"
            kotlin.jvm.internal.Intrinsics.m123828w(r7)
            r6 = r8
            goto L8a
        L89:
            r6 = r7
        L8a:
            aw3.i r7 = uz2.C76876q.m240805a(r0, r1, r2, r3, r4, r6)
            uz2.o$b r9 = new uz2.o$b
            r9.<init>(r7, r8)
            aw3.i r7 = aw3.C5608k.m25659J(r9)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: uz2.C76874o.mo240795a(ma.y0, uz2.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // uz2.InterfaceC76873n
    @kotlin.Deprecated
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46494q0.a> java.lang.Object mo240796b(@org.jetbrains.annotations.NotNull ma.InterfaceC46494q0<D> r11, @org.jetbrains.annotations.NotNull java.util.List<? extends ma.InterfaceC46510y0<?>> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<? extends D>>> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof uz2.C76874o.e
            if (r0 == 0) goto L14
            r0 = r13
            uz2.o$e r0 = (uz2.C76874o.e) r0
            int r1 = r0.f312003i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f312003i = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            uz2.o$e r0 = new uz2.o$e
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r5.f312001g
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r5.f312003i
            r2 = 1
            if (r1 == 0) goto L40
            if (r1 != r2) goto L38
            long r10 = r5.f312000f
            java.lang.Object r12 = r5.f311999e
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r0 = r5.f311998d
            uz2.o r0 = (uz2.C76874o) r0
            kotlin.ResultKt.m122984b(r13)
            r4 = r10
            r2 = r12
            r10 = r0
            goto L75
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L40:
            kotlin.ResultKt.m122984b(r13)
            long r8 = java.lang.System.currentTimeMillis()
            java.lang.String r13 = r11.name()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r13)
            java.lang.String r13 = ".SharedUIRepoImpl"
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            uz2.k r1 = r10.remoteDataSource
            r5.f311998d = r10
            r5.f311999e = r13
            r5.f312000f = r8
            r5.f312003i = r2
            r4 = 0
            r6 = 4
            r7 = 0
            r2 = r11
            r3 = r12
            java.lang.Object r11 = uz2.InterfaceC76870k.a.m240791b(r1, r2, r3, r4, r5, r6, r7)
            if (r11 != r0) goto L72
            return r0
        L72:
            r2 = r13
            r4 = r8
            r13 = r11
        L75:
            r0 = r13
            aw3.i r0 = (aw3.InterfaceC5604i) r0
            tz2.u r1 = r10.telemetryProvider
            tz2.o r10 = r10.experimentProvider
            if (r10 != 0) goto L84
            java.lang.String r10 = "experimentProvider"
            kotlin.jvm.internal.Intrinsics.m123828w(r10)
            r10 = 0
        L84:
            r6 = r10
            r3 = 0
            aw3.i r10 = uz2.C76876q.m240805a(r0, r1, r2, r3, r4, r6)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: uz2.C76874o.mo240796b(ma.q0, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // uz2.InterfaceC76873n
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46494q0.a> java.lang.Object mo240797c(@org.jetbrains.annotations.NotNull ma.InterfaceC46494q0<D> r12, @org.jetbrains.annotations.NotNull java.util.List<? extends ma.InterfaceC46510y0<?>> r13, bk0.ViewMetadata r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<? extends D>>> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof uz2.C76874o.f
            if (r0 == 0) goto L14
            r0 = r15
            uz2.o$f r0 = (uz2.C76874o.f) r0
            int r1 = r0.f312009i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f312009i = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            uz2.o$f r0 = new uz2.o$f
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r6.f312007g
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.f312009i
            r2 = 1
            if (r1 == 0) goto L40
            if (r1 != r2) goto L38
            long r11 = r6.f312006f
            java.lang.Object r13 = r6.f312005e
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r6.f312004d
            uz2.o r14 = (uz2.C76874o) r14
            kotlin.ResultKt.m122984b(r15)
            r4 = r11
            r2 = r13
            r11 = r14
            goto L76
        L38:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L40:
            kotlin.ResultKt.m122984b(r15)
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.String r15 = r12.name()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r15)
            java.lang.String r15 = ".SharedUIRepoImpl"
            r1.append(r15)
            java.lang.String r15 = r1.toString()
            uz2.k r1 = r11.remoteDataSource
            r6.f312004d = r11
            r6.f312005e = r15
            r6.f312006f = r9
            r6.f312009i = r2
            r4 = 0
            r7 = 4
            r8 = 0
            r2 = r12
            r3 = r13
            r5 = r14
            java.lang.Object r12 = uz2.InterfaceC76870k.a.m240790a(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r12 != r0) goto L73
            return r0
        L73:
            r2 = r15
            r4 = r9
            r15 = r12
        L76:
            r0 = r15
            aw3.i r0 = (aw3.InterfaceC5604i) r0
            tz2.u r1 = r11.telemetryProvider
            tz2.o r11 = r11.experimentProvider
            if (r11 != 0) goto L85
            java.lang.String r11 = "experimentProvider"
            kotlin.jvm.internal.Intrinsics.m123828w(r11)
            r11 = 0
        L85:
            r6 = r11
            r3 = 0
            aw3.i r11 = uz2.C76876q.m240805a(r0, r1, r2, r3, r4, r6)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: uz2.C76874o.mo240797c(ma.q0, java.util.List, bk0.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // uz2.InterfaceC76873n
    @kotlin.Deprecated
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46510y0.a> java.lang.Object mo240798d(@org.jetbrains.annotations.NotNull ma.InterfaceC46510y0<D> r13, @org.jetbrains.annotations.NotNull vz2.AbstractC78634e r14, @org.jetbrains.annotations.NotNull wz2.EnumC81214a r15, @org.jetbrains.annotations.NotNull uz2.EnumC76865f r16, boolean r17, boolean r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<? extends D>>> r19) {
        /*
            r12 = this;
            r0 = r19
            boolean r1 = r0 instanceof uz2.C76874o.c
            if (r1 == 0) goto L16
            r1 = r0
            uz2.o$c r1 = (uz2.C76874o.c) r1
            int r2 = r1.f311990j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f311990j = r2
        L14:
            r8 = r1
            goto L1c
        L16:
            uz2.o$c r1 = new uz2.o$c
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r8.f311988h
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r8.f311990j
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            long r12 = r8.f311987g
            boolean r14 = r8.f311986f
            java.lang.Object r1 = r8.f311985e
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r8.f311984d
            uz2.o r2 = (uz2.C76874o) r2
            kotlin.ResultKt.m122984b(r0)
            r9 = r12
            r12 = r2
            goto L7e
        L3b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L43:
            kotlin.ResultKt.m122984b(r0)
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.String r0 = r13.name()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = ".SharedUIRepoImpl"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            uz2.k r2 = r12.remoteDataSource
            r8.f311984d = r12
            r8.f311985e = r0
            r11 = r17
            r8.f311986f = r11
            r8.f311987g = r9
            r8.f311990j = r3
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r18
            java.lang.Object r13 = r2.mo240787b(r3, r4, r5, r6, r7, r8)
            if (r13 != r1) goto L7b
            return r1
        L7b:
            r1 = r0
            r14 = r11
            r0 = r13
        L7e:
            r13 = r0
            aw3.i r13 = (aw3.InterfaceC5604i) r13
            tz2.u r0 = r12.telemetryProvider
            tz2.o r12 = r12.experimentProvider
            r2 = 0
            if (r12 != 0) goto L96
            java.lang.String r12 = "experimentProvider"
            kotlin.jvm.internal.Intrinsics.m123828w(r12)
            r19 = r2
        L8f:
            r16 = r14
            r14 = r0
            r15 = r1
            r17 = r9
            goto L99
        L96:
            r19 = r12
            goto L8f
        L99:
            aw3.i r12 = uz2.C76876q.m240805a(r13, r14, r15, r16, r17, r19)
            uz2.o$a r13 = new uz2.o$a
            r13.<init>(r12, r2)
            aw3.i r12 = aw3.C5608k.m25659J(r13)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: uz2.C76874o.mo240798d(ma.y0, vz2.e, wz2.a, uz2.f, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C76874o(@NotNull InterfaceC76870k remoteDataSource, @NotNull InterfaceC74589u telemetryProvider, @NotNull AbstractC74583o experimentProvider) {
        this(remoteDataSource, telemetryProvider);
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        this.experimentProvider = experimentProvider;
    }
}
