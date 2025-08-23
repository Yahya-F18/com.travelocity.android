package l03;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46502u0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import q03.InterfaceC61750a;
import t03.AbstractC71317s;

/* compiled from: RemoteDataSourceImp.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0096@¢\u0006\u0004\b\f\u0010\rJ4\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n\"\b\b\u0000\u0010\u0007*\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J.\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0096@¢\u0006\u0004\b\u0013\u0010\rJ9\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u001a\u0010\u001f\u001a\u00020\u001b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Ll03/b;", "Ll03/a;", "Lq03/a;", "graphQLClient", "<init>", "(Lq03/a;)V", "Lma/y0$a;", "D", "Lma/y0;", "query", "Law3/i;", "Lt03/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/y0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/q0$a;", "Lma/q0;", "mutation", "b", "(Lma/q0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/u0$a;", "T", "Lma/e;", "flowResponse", "d", "(Law3/i;)Law3/i;", "Lq03/a;", "", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "errorGenericMessage", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l03.b */
/* loaded from: classes3.dex */
public final class C42627b implements InterfaceC42626a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC61750a graphQLClient;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String errorGenericMessage;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: RemoteDataSourceImp.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Law3/j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.networking.datasource.RemoteDataSourceImp$generateResult$$inlined$filterWithPrevious$1", m123675f = "RemoteDataSourceImp.kt", m123676l = {81}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l03.b$a */
    public static final class a<T> extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC71317s<? extends T>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f169937d;

        /* renamed from: e */
        public /* synthetic */ Object f169938e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5604i f169939f;

        /* compiled from: RemoteDataSourceImp.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: l03.b$a$a, reason: collision with other inner class name */
        public static final class C89894a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<T> f169940d;

            /* renamed from: e */
            public final /* synthetic */ Ref.ObjectRef f169941e;

            /* compiled from: RemoteDataSourceImp.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.universal_login.networking.datasource.RemoteDataSourceImp$generateResult$$inlined$filterWithPrevious$1$1", m123675f = "RemoteDataSourceImp.kt", m123676l = {84}, m123677m = "emit")
            @SourceDebugExtension
            /* renamed from: l03.b$a$a$a, reason: collision with other inner class name */
            public static final class C89895a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f169942d;

                /* renamed from: e */
                public int f169943e;

                public C89895a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f169942d = obj;
                    this.f169943e |= Integer.MIN_VALUE;
                    return C89894a.this.emit(null, this);
                }
            }

            public C89894a(Ref.ObjectRef objectRef, InterfaceC5606j interfaceC5606j) {
                this.f169941e = objectRef;
                this.f169940d = interfaceC5606j;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof l03.C42627b.a.C89894a.C89895a
                    if (r0 == 0) goto L13
                    r0 = r6
                    l03.b$a$a$a r0 = (l03.C42627b.a.C89894a.C89895a) r0
                    int r1 = r0.f169943e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f169943e = r1
                    goto L18
                L13:
                    l03.b$a$a$a r0 = new l03.b$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f169942d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f169943e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L60
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    kotlin.jvm.internal.Ref$ObjectRef r6 = r4.f169941e
                    T r6 = r6.f160328d
                    r2 = r5
                    t03.s r2 = (t03.AbstractC71317s) r2
                    t03.s r6 = (t03.AbstractC71317s) r6
                    boolean r2 = r2 instanceof t03.AbstractC71317s.Error
                    if (r2 == 0) goto L51
                    boolean r2 = r6 instanceof t03.AbstractC71317s.Success
                    if (r2 == 0) goto L51
                    t03.s$c r6 = (t03.AbstractC71317s.Success) r6
                    boolean r6 = r6.getCached()
                    if (r6 != 0) goto L4e
                    goto L51
                L4e:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                L51:
                    kotlin.jvm.internal.Ref$ObjectRef r6 = r4.f169941e
                    r6.f160328d = r5
                    aw3.j<T> r4 = r4.f169940d
                    r0.f169943e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L60
                    return r1
                L60:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: l03.C42627b.a.C89894a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC5604i interfaceC5604i, Continuation continuation) {
            super(2, continuation);
            this.f169939f = interfaceC5604i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f169939f, continuation);
            aVar.f169938e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super AbstractC71317s<? extends T>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f169937d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f169938e;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                InterfaceC5604i interfaceC5604i = this.f169939f;
                C89894a c89894a = new C89894a(objectRef, interfaceC5606j);
                this.f169937d = 1;
                if (interfaceC5604i.collect(c89894a, this) == objM68194g) {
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l03.b$b */
    public static final class b<T> implements InterfaceC5604i<AbstractC71317s<? extends T>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f169945d;

        /* renamed from: e */
        public final /* synthetic */ C42627b f169946e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: l03.b$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f169947d;

            /* renamed from: e */
            public final /* synthetic */ C42627b f169948e;

            @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.universal_login.networking.datasource.RemoteDataSourceImp$generateResult$$inlined$map$1$2", m123675f = "RemoteDataSourceImp.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: l03.b$b$a$a, reason: collision with other inner class name */
            public static final class C89896a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f169949d;

                /* renamed from: e */
                public int f169950e;

                public C89896a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f169949d = obj;
                    this.f169950e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, C42627b c42627b) {
                this.f169947d = interfaceC5606j;
                this.f169948e = c42627b;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                /*
                    r12 = this;
                    boolean r0 = r14 instanceof l03.C42627b.b.a.C89896a
                    if (r0 == 0) goto L13
                    r0 = r14
                    l03.b$b$a$a r0 = (l03.C42627b.b.a.C89896a) r0
                    int r1 = r0.f169950e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f169950e = r1
                    goto L18
                L13:
                    l03.b$b$a$a r0 = new l03.b$b$a$a
                    r0.<init>(r14)
                L18:
                    java.lang.Object r14 = r0.f169949d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f169950e
                    r3 = 1
                    if (r2 == 0) goto L32
                    if (r2 != r3) goto L2a
                    kotlin.ResultKt.m122984b(r14)
                    goto La7
                L2a:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L32:
                    kotlin.ResultKt.m122984b(r14)
                    aw3.j r14 = r12.f169947d
                    ma.e r13 = (ma.C46469e) r13
                    D extends ma.u0$a r5 = r13.data
                    r2 = 0
                    if (r5 != 0) goto L54
                    boolean r4 = r13.m146408a()
                    if (r4 == 0) goto L54
                    t03.s$a r12 = new t03.s$a
                    java.util.List<ma.h0> r13 = r13.errors
                    if (r13 == 0) goto L4f
                    java.util.List r13 = t03.C71318t.m223031a(r13)
                    goto L50
                L4f:
                    r13 = r2
                L50:
                    r12.<init>(r2, r13, r3, r2)
                    goto L9e
                L54:
                    if (r5 != 0) goto L70
                    t03.s$a r13 = new t03.s$a
                    java.lang.Throwable r4 = new java.lang.Throwable
                    l03.b r12 = r12.f169948e
                    java.lang.String r12 = r12.getErrorGenericMessage()
                    r4.<init>(r12)
                    java.lang.Throwable[] r12 = new java.lang.Throwable[]{r4}
                    java.util.List r12 = kotlin.collections.C41063f.m123533t(r12)
                    r13.<init>(r2, r12, r3, r2)
                    r12 = r13
                    goto L9e
                L70:
                    t03.s$c r4 = new t03.s$c
                    boolean r6 = sa.C68114o.m213808u(r13)
                    r10 = 28
                    r11 = 0
                    r7 = 0
                    r8 = 0
                    r9 = 0
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                    java.util.Map<java.lang.String, java.lang.Object> r12 = r13.extensions
                    java.lang.String r13 = "trace"
                    java.lang.Object r12 = r12.getOrDefault(r13, r2)
                    boolean r13 = r12 instanceof java.util.Map
                    if (r13 == 0) goto L9d
                    java.util.Map r12 = (java.util.Map) r12
                    java.lang.String r13 = "Trace-ID"
                    java.lang.Object r12 = r12.getOrDefault(r13, r2)
                    boolean r13 = r12 instanceof java.lang.String
                    if (r13 == 0) goto L9d
                    java.lang.String r12 = (java.lang.String) r12
                    r4.m223030i(r12)
                L9d:
                    r12 = r4
                L9e:
                    r0.f169950e = r3
                    java.lang.Object r12 = r14.emit(r12, r0)
                    if (r12 != r1) goto La7
                    return r1
                La7:
                    kotlin.Unit r12 = kotlin.Unit.f159932a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: l03.C42627b.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(InterfaceC5604i interfaceC5604i, C42627b c42627b) {
            this.f169945d = interfaceC5604i;
            this.f169946e = c42627b;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f169945d.collect(new a(interfaceC5606j, this.f169946e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: RemoteDataSourceImp.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lma/u0$a;", "T", "Law3/j;", "Lt03/s;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.networking.datasource.RemoteDataSourceImp$generateResult$2", m123675f = "RemoteDataSourceImp.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: l03.b$c */
    public static final class c<T> extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC71317s<? extends T>>, Throwable, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f169952d;

        /* renamed from: e */
        public /* synthetic */ Object f169953e;

        /* renamed from: f */
        public /* synthetic */ Object f169954f;

        public c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(@NotNull InterfaceC5606j<? super AbstractC71317s<? extends T>> interfaceC5606j, @NotNull Throwable th4, Continuation<? super Unit> continuation) {
            c cVar = new c(continuation);
            cVar.f169953e = interfaceC5606j;
            cVar.f169954f = th4;
            return cVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f169952d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f169953e;
                AbstractC71317s.Error error = new AbstractC71317s.Error(null, C41063f.m123533t((Throwable) this.f169954f));
                this.f169953e = null;
                this.f169952d = 1;
                if (interfaceC5606j.emit(error, this) == objM68194g) {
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

    /* compiled from: RemoteDataSourceImp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.universal_login.networking.datasource.RemoteDataSourceImp", m123675f = "RemoteDataSourceImp.kt", m123676l = {31}, m123677m = "mutation")
    /* renamed from: l03.b$d */
    public static final class d<D extends InterfaceC46494q0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f169955d;

        /* renamed from: e */
        public /* synthetic */ Object f169956e;

        /* renamed from: g */
        public int f169958g;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f169956e = obj;
            this.f169958g |= Integer.MIN_VALUE;
            return C42627b.this.mo134299b(null, this);
        }
    }

    /* compiled from: RemoteDataSourceImp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.universal_login.networking.datasource.RemoteDataSourceImp", m123675f = "RemoteDataSourceImp.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP}, m123677m = "oneShotQuery")
    /* renamed from: l03.b$e */
    public static final class e<D extends InterfaceC46510y0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f169959d;

        /* renamed from: e */
        public /* synthetic */ Object f169960e;

        /* renamed from: g */
        public int f169962g;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f169960e = obj;
            this.f169962g |= Integer.MIN_VALUE;
            return C42627b.this.mo134300c(null, this);
        }
    }

    /* compiled from: RemoteDataSourceImp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.universal_login.networking.datasource.RemoteDataSourceImp", m123675f = "RemoteDataSourceImp.kt", m123676l = {27}, m123677m = "query")
    /* renamed from: l03.b$f */
    public static final class f<D extends InterfaceC46510y0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f169963d;

        /* renamed from: e */
        public /* synthetic */ Object f169964e;

        /* renamed from: g */
        public int f169966g;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f169964e = obj;
            this.f169966g |= Integer.MIN_VALUE;
            return C42627b.this.mo134298a(null, this);
        }
    }

    public C42627b(@NotNull InterfaceC61750a graphQLClient) {
        Intrinsics.checkNotNullParameter(graphQLClient, "graphQLClient");
        this.graphQLClient = graphQLClient;
        this.errorGenericMessage = "No data on GraphQL Result";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // l03.InterfaceC42626a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46510y0.a> java.lang.Object mo134298a(@org.jetbrains.annotations.NotNull ma.InterfaceC46510y0<D> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends t03.AbstractC71317s<? extends D>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof l03.C42627b.f
            if (r0 == 0) goto L13
            r0 = r6
            l03.b$f r0 = (l03.C42627b.f) r0
            int r1 = r0.f169966g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169966g = r1
            goto L18
        L13:
            l03.b$f r0 = new l03.b$f
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f169964e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f169966g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f169963d
            l03.b r4 = (l03.C42627b) r4
            kotlin.ResultKt.m122984b(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            q03.a r6 = r4.graphQLClient
            r0.f169963d = r4
            r0.f169966g = r3
            java.lang.Object r6 = r6.mo192572a(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            aw3.i r6 = (aw3.InterfaceC5604i) r6
            aw3.i r4 = r4.m134301d(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: l03.C42627b.mo134298a(ma.y0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // l03.InterfaceC42626a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46494q0.a> java.lang.Object mo134299b(@org.jetbrains.annotations.NotNull ma.InterfaceC46494q0<D> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends t03.AbstractC71317s<? extends D>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof l03.C42627b.d
            if (r0 == 0) goto L13
            r0 = r6
            l03.b$d r0 = (l03.C42627b.d) r0
            int r1 = r0.f169958g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169958g = r1
            goto L18
        L13:
            l03.b$d r0 = new l03.b$d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f169956e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f169958g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f169955d
            l03.b r4 = (l03.C42627b) r4
            kotlin.ResultKt.m122984b(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            q03.a r6 = r4.graphQLClient
            r0.f169955d = r4
            r0.f169958g = r3
            java.lang.Object r6 = r6.mo192573b(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            aw3.i r6 = (aw3.InterfaceC5604i) r6
            aw3.i r4 = r4.m134301d(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: l03.C42627b.mo134299b(ma.q0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // l03.InterfaceC42626a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46510y0.a> java.lang.Object mo134300c(@org.jetbrains.annotations.NotNull ma.InterfaceC46510y0<D> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super t03.AbstractC71317s<? extends D>> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof l03.C42627b.e
            if (r0 == 0) goto L13
            r0 = r15
            l03.b$e r0 = (l03.C42627b.e) r0
            int r1 = r0.f169962g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f169962g = r1
            goto L18
        L13:
            l03.b$e r0 = new l03.b$e
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f169960e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f169962g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r13 = r0.f169959d
            l03.b r13 = (l03.C42627b) r13
            kotlin.ResultKt.m122984b(r15)     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            goto L49
        L2e:
            r0 = move-exception
            r13 = r0
            goto L8c
        L31:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L39:
            kotlin.ResultKt.m122984b(r15)
            q03.a r15 = r13.graphQLClient     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            r0.f169959d = r13     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            r0.f169962g = r3     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            java.lang.Object r15 = r15.mo192574c(r14, r0)     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            if (r15 != r1) goto L49
            return r1
        L49:
            ma.e r15 = (ma.C46469e) r15     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            D extends ma.u0$a r14 = r15.data     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            r6 = r14
            ma.y0$a r6 = (ma.InterfaceC46510y0.a) r6     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            if (r6 != 0) goto L68
            boolean r14 = r15.m146408a()     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            if (r14 == 0) goto L68
            t03.s$a r13 = new t03.s$a     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            java.util.List<ma.h0> r14 = r15.errors     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            if (r14 == 0) goto L63
            java.util.List r14 = t03.C71318t.m223031a(r14)     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            goto L64
        L63:
            r14 = r4
        L64:
            r13.<init>(r4, r14, r3, r4)     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            return r13
        L68:
            if (r6 != 0) goto L7f
            t03.s$a r14 = new t03.s$a     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            java.lang.Throwable r15 = new java.lang.Throwable     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            java.lang.String r13 = r13.errorGenericMessage     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            r15.<init>(r13)     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            java.lang.Throwable[] r13 = new java.lang.Throwable[]{r15}     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            java.util.List r13 = kotlin.collections.C41063f.m123533t(r13)     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            r14.<init>(r4, r13, r3, r4)     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            return r14
        L7f:
            t03.s$c r5 = new t03.s$c     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            r11 = 30
            r12 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)     // Catch: com.apollographql.apollo.exception.ApolloException -> L2e
            return r5
        L8c:
            t03.s$a r14 = new t03.s$a
            com.apollographql.apollo.exception.ApolloException[] r13 = new com.apollographql.apollo.exception.ApolloException[]{r13}
            java.util.List r13 = kotlin.collections.C41063f.m123533t(r13)
            r14.<init>(r4, r13, r3, r4)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: l03.C42627b.mo134300c(ma.y0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d */
    public final <T extends InterfaceC46502u0.a> InterfaceC5604i<AbstractC71317s<T>> m134301d(InterfaceC5604i<C46469e<T>> flowResponse) {
        return C5608k.m25659J(new a(C5608k.m25688g(new b(flowResponse, this), new c(null)), null));
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getErrorGenericMessage() {
        return this.errorGenericMessage;
    }
}
