package sa;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FetchPolicyInterceptors.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\r\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u0017\u0010\t\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u0017\u0010\f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0002\u001a\u0004\b\u0001\u0010\u0004¨\u0006\r"}, m122960d2 = {"Lbb/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbb/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lbb/a;", "CacheOnlyInterceptor", "b", "e", "NetworkOnlyInterceptor", "CacheFirstInterceptor", "d", "NetworkFirstInterceptor", "CacheAndNetworkInterceptor", "apollo-normalized-cache"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
/* renamed from: sa.l */
/* loaded from: classes12.dex */
public final class C68111l {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC6282a f272427a = new c();

    /* renamed from: b */
    @NotNull
    public static final InterfaceC6282a f272428b = new e();

    /* renamed from: c */
    @NotNull
    public static final InterfaceC6282a f272429c = new b();

    /* renamed from: d */
    @NotNull
    public static final InterfaceC6282a f272430d = new d();

    /* renamed from: e */
    @NotNull
    public static final InterfaceC6282a f272431e = new a();

    /* compiled from: FetchPolicyInterceptors.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J;\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"sa/l$a", "Lbb/a;", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sa.l$a */
    public static final class a implements InterfaceC6282a {

        /* JADX INFO: Add missing generic type declarations: [D] */
        /* compiled from: FetchPolicyInterceptors.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.FetchPolicyInterceptors$CacheAndNetworkInterceptor$1$intercept$1", m123675f = "FetchPolicyInterceptors.kt", m123676l = {122, 124, 127}, m123677m = "invokeSuspend")
        /* renamed from: sa.l$a$a, reason: collision with other inner class name */
        public static final class C90118a<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super C46469e<D>>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f272432d;

            /* renamed from: e */
            public /* synthetic */ Object f272433e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC6283b f272434f;

            /* renamed from: g */
            public final /* synthetic */ C46467d<D> f272435g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90118a(InterfaceC6283b interfaceC6283b, C46467d<D> c46467d, Continuation<? super C90118a> continuation) {
                super(2, continuation);
                this.f272434f = interfaceC6283b;
                this.f272435g = c46467d;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C90118a c90118a = new C90118a(this.f272434f, this.f272435g, continuation);
                c90118a.f272433e = obj;
                return c90118a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Continuation<? super Unit> continuation) {
                return ((C90118a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0082, code lost:
            
                if (aw3.C5608k.m25712y(r1, r8, r7) != r0) goto L22;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r7.f272432d
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L2e
                    if (r1 == r4) goto L26
                    if (r1 == r3) goto L1e
                    if (r1 != r2) goto L16
                    kotlin.ResultKt.m122984b(r8)
                    goto L85
                L16:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1e:
                    java.lang.Object r1 = r7.f272433e
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    kotlin.ResultKt.m122984b(r8)
                    goto L71
                L26:
                    java.lang.Object r1 = r7.f272433e
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    kotlin.ResultKt.m122984b(r8)
                    goto L57
                L2e:
                    kotlin.ResultKt.m122984b(r8)
                    java.lang.Object r8 = r7.f272433e
                    aw3.j r8 = (aw3.InterfaceC5606j) r8
                    bb.b r1 = r7.f272434f
                    ma.d<D> r5 = r7.f272435g
                    ma.d$a r5 = r5.m146381l()
                    ma.d$a r5 = sa.C68114o.m213792e(r5, r4)
                    ma.d r5 = r5.m146385d()
                    aw3.i r1 = r1.mo27580a(r5)
                    r7.f272433e = r8
                    r7.f272432d = r4
                    java.lang.Object r1 = aw3.C5608k.m25681c0(r1, r7)
                    if (r1 != r0) goto L54
                    goto L84
                L54:
                    r6 = r1
                    r1 = r8
                    r8 = r6
                L57:
                    ma.e r8 = (ma.C46469e) r8
                    ma.e$a r8 = r8.m146409b()
                    r4 = 0
                    ma.e$a r8 = r8.m146416g(r4)
                    ma.e r8 = r8.m146411b()
                    r7.f272433e = r1
                    r7.f272432d = r3
                    java.lang.Object r8 = r1.emit(r8, r7)
                    if (r8 != r0) goto L71
                    goto L84
                L71:
                    bb.b r8 = r7.f272434f
                    ma.d<D> r3 = r7.f272435g
                    aw3.i r8 = r8.mo27580a(r3)
                    r3 = 0
                    r7.f272433e = r3
                    r7.f272432d = r2
                    java.lang.Object r7 = aw3.C5608k.m25712y(r1, r8, r7)
                    if (r7 != r0) goto L85
                L84:
                    return r0
                L85:
                    kotlin.Unit r7 = kotlin.Unit.f159932a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: sa.C68111l.a.C90118a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Override // bb.InterfaceC6282a
        public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(C46467d<D> request, InterfaceC6283b chain) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(chain, "chain");
            return C5608k.m25659J(new C90118a(chain, request, null));
        }
    }

    /* compiled from: FetchPolicyInterceptors.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J;\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"sa/l$b", "Lbb/a;", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sa.l$b */
    public static final class b implements InterfaceC6282a {

        /* JADX INFO: Add missing generic type declarations: [D] */
        /* compiled from: FetchPolicyInterceptors.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.FetchPolicyInterceptors$CacheFirstInterceptor$1$intercept$1", m123675f = "FetchPolicyInterceptors.kt", m123676l = {59, 60, 66}, m123677m = "invokeSuspend")
        /* renamed from: sa.l$b$a */
        public static final class a<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super C46469e<D>>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f272436d;

            /* renamed from: e */
            public int f272437e;

            /* renamed from: f */
            public /* synthetic */ Object f272438f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC6283b f272439g;

            /* renamed from: h */
            public final /* synthetic */ C46467d<D> f272440h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC6283b interfaceC6283b, C46467d<D> c46467d, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f272439g = interfaceC6283b;
                this.f272440h = c46467d;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f272439g, this.f272440h, continuation);
                aVar.f272438f = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:29:0x0098, code lost:
            
                if (aw3.C5608k.m25712y(r3, r9, r8) == r0) goto L30;
             */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r8.f272437e
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L32
                    if (r1 == r4) goto L2a
                    if (r1 == r3) goto L1e
                    if (r1 != r2) goto L16
                    kotlin.ResultKt.m122984b(r9)
                    goto L9b
                L16:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L1e:
                    java.lang.Object r1 = r8.f272436d
                    ma.e r1 = (ma.C46469e) r1
                    java.lang.Object r3 = r8.f272438f
                    aw3.j r3 = (aw3.InterfaceC5606j) r3
                    kotlin.ResultKt.m122984b(r9)
                    goto L7e
                L2a:
                    java.lang.Object r1 = r8.f272438f
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    kotlin.ResultKt.m122984b(r9)
                    goto L5b
                L32:
                    kotlin.ResultKt.m122984b(r9)
                    java.lang.Object r9 = r8.f272438f
                    aw3.j r9 = (aw3.InterfaceC5606j) r9
                    bb.b r1 = r8.f272439g
                    ma.d<D> r5 = r8.f272440h
                    ma.d$a r5 = r5.m146381l()
                    ma.d$a r5 = sa.C68114o.m213792e(r5, r4)
                    ma.d r5 = r5.m146385d()
                    aw3.i r1 = r1.mo27580a(r5)
                    r8.f272438f = r9
                    r8.f272437e = r4
                    java.lang.Object r1 = aw3.C5608k.m25681c0(r1, r8)
                    if (r1 != r0) goto L58
                    goto L9a
                L58:
                    r7 = r1
                    r1 = r9
                    r9 = r7
                L5b:
                    ma.e r9 = (ma.C46469e) r9
                    ma.e$a r5 = r9.m146409b()
                    com.apollographql.apollo.exception.ApolloException r6 = r9.exception
                    if (r6 != 0) goto L66
                    goto L67
                L66:
                    r4 = 0
                L67:
                    ma.e$a r4 = r5.m146416g(r4)
                    ma.e r4 = r4.m146411b()
                    r8.f272438f = r1
                    r8.f272436d = r9
                    r8.f272437e = r3
                    java.lang.Object r3 = r1.emit(r4, r8)
                    if (r3 != r0) goto L7c
                    goto L9a
                L7c:
                    r3 = r1
                    r1 = r9
                L7e:
                    com.apollographql.apollo.exception.ApolloException r9 = r1.exception
                    if (r9 != 0) goto L85
                    kotlin.Unit r8 = kotlin.Unit.f159932a
                    return r8
                L85:
                    bb.b r9 = r8.f272439g
                    ma.d<D> r1 = r8.f272440h
                    aw3.i r9 = r9.mo27580a(r1)
                    r1 = 0
                    r8.f272438f = r1
                    r8.f272436d = r1
                    r8.f272437e = r2
                    java.lang.Object r8 = aw3.C5608k.m25712y(r3, r9, r8)
                    if (r8 != r0) goto L9b
                L9a:
                    return r0
                L9b:
                    kotlin.Unit r8 = kotlin.Unit.f159932a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: sa.C68111l.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Override // bb.InterfaceC6282a
        public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(C46467d<D> request, InterfaceC6283b chain) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(chain, "chain");
            return C5608k.m25659J(new a(chain, request, null));
        }
    }

    /* compiled from: FetchPolicyInterceptors.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J;\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"sa/l$c", "Lbb/a;", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sa.l$c */
    public static final class c implements InterfaceC6282a {
        @Override // bb.InterfaceC6282a
        public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(C46467d<D> request, InterfaceC6283b chain) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(chain, "chain");
            return chain.mo27580a(C68114o.m213792e(request.m146381l(), true).m146385d());
        }
    }

    /* compiled from: FetchPolicyInterceptors.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J;\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"sa/l$d", "Lbb/a;", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sa.l$d */
    public static final class d implements InterfaceC6282a {

        /* JADX INFO: Add missing generic type declarations: [D] */
        /* compiled from: FetchPolicyInterceptors.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.FetchPolicyInterceptors$NetworkFirstInterceptor$1$intercept$1", m123675f = "FetchPolicyInterceptors.kt", m123676l = {TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE, 105, 106}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: sa.l$d$a */
        public static final class a<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super C46469e<D>>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f272441d;

            /* renamed from: e */
            public int f272442e;

            /* renamed from: f */
            public /* synthetic */ Object f272443f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC6283b f272444g;

            /* renamed from: h */
            public final /* synthetic */ C46467d<D> f272445h;

            /* compiled from: SafeCollector.common.kt */
            @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: sa.l$d$a$a, reason: collision with other inner class name */
            public static final class C90119a implements InterfaceC5604i<C46469e<D>> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5604i f272446d;

                /* renamed from: e */
                public final /* synthetic */ Ref.ObjectRef f272447e;

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: sa.l$d$a$a$a, reason: collision with other inner class name */
                public static final class C90120a<T> implements InterfaceC5606j {

                    /* renamed from: d */
                    public final /* synthetic */ InterfaceC5606j f272448d;

                    /* renamed from: e */
                    public final /* synthetic */ Ref.ObjectRef f272449e;

                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.FetchPolicyInterceptors$NetworkFirstInterceptor$1$intercept$1$invokeSuspend$$inlined$map$1$2", m123675f = "FetchPolicyInterceptors.kt", m123676l = {50}, m123677m = "emit")
                    /* renamed from: sa.l$d$a$a$a$a, reason: collision with other inner class name */
                    public static final class C90121a extends ContinuationImpl {

                        /* renamed from: d */
                        public /* synthetic */ Object f272450d;

                        /* renamed from: e */
                        public int f272451e;

                        public C90121a(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.f272450d = obj;
                            this.f272451e |= Integer.MIN_VALUE;
                            return C90120a.this.emit(null, this);
                        }
                    }

                    public C90120a(InterfaceC5606j interfaceC5606j, Ref.ObjectRef objectRef) {
                        this.f272448d = interfaceC5606j;
                        this.f272449e = objectRef;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // aw3.InterfaceC5606j
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof sa.C68111l.d.a.C90119a.C90120a.C90121a
                            if (r0 == 0) goto L13
                            r0 = r6
                            sa.l$d$a$a$a$a r0 = (sa.C68111l.d.a.C90119a.C90120a.C90121a) r0
                            int r1 = r0.f272451e
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.f272451e = r1
                            goto L18
                        L13:
                            sa.l$d$a$a$a$a r0 = new sa.l$d$a$a$a$a
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.f272450d
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.f272451e
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m122984b(r6)
                            goto L54
                        L29:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L31:
                            kotlin.ResultKt.m122984b(r6)
                            aw3.j r6 = r4.f272448d
                            ma.e r5 = (ma.C46469e) r5
                            kotlin.jvm.internal.Ref$ObjectRef r4 = r4.f272449e
                            T r4 = r4.f160328d
                            if (r4 == 0) goto L4b
                            ma.e$a r4 = r5.m146409b()
                            r5 = 0
                            ma.e$a r4 = r4.m146416g(r5)
                            ma.e r5 = r4.m146411b()
                        L4b:
                            r0.f272451e = r3
                            java.lang.Object r4 = r6.emit(r5, r0)
                            if (r4 != r1) goto L54
                            return r1
                        L54:
                            kotlin.Unit r4 = kotlin.Unit.f159932a
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: sa.C68111l.d.a.C90119a.C90120a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                public C90119a(InterfaceC5604i interfaceC5604i, Ref.ObjectRef objectRef) {
                    this.f272446d = interfaceC5604i;
                    this.f272447e = objectRef;
                }

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
                    Object objCollect = this.f272446d.collect(new C90120a(interfaceC5606j, this.f272447e), continuation);
                    return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                }
            }

            /* compiled from: FetchPolicyInterceptors.kt */
            @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Lma/e;", ReqResponseLog.KEY_RESPONSE, "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.FetchPolicyInterceptors$NetworkFirstInterceptor$1$intercept$1$networkResponses$1", m123675f = "FetchPolicyInterceptors.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: sa.l$d$a$b */
            public static final class b extends SuspendLambda implements Function2<C46469e<D>, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f272453d;

                /* renamed from: e */
                public /* synthetic */ Object f272454e;

                /* renamed from: f */
                public final /* synthetic */ Ref.ObjectRef<ApolloException> f272455f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(Ref.ObjectRef<ApolloException> objectRef, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f272455f = objectRef;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    b bVar = new b(this.f272455f, continuation);
                    bVar.f272454e = obj;
                    return bVar;
                }

                /* JADX WARN: Type inference failed for: r2v4, types: [T, com.apollographql.apollo.exception.ApolloException] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f272453d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    ?? r24 = ((C46469e) this.f272454e).exception;
                    if (r24 != 0) {
                        Ref.ObjectRef<ApolloException> objectRef = this.f272455f;
                        if (objectRef.f160328d == null) {
                            objectRef.f160328d = r24;
                        }
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
                    return ((b) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC6283b interfaceC6283b, C46467d<D> c46467d, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f272444g = interfaceC6283b;
                this.f272445h = c46467d;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f272444g, this.f272445h, continuation);
                aVar.f272443f = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:24:0x0098, code lost:
            
                if (r1.emit((ma.C46469e) r10, r9) != r0) goto L26;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r9.f272442e
                    r2 = 3
                    r3 = 2
                    r4 = 0
                    r5 = 1
                    if (r1 == 0) goto L34
                    if (r1 == r5) goto L27
                    if (r1 == r3) goto L1f
                    if (r1 != r2) goto L17
                    kotlin.ResultKt.m122984b(r10)
                    goto L9b
                L17:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L1f:
                    java.lang.Object r1 = r9.f272443f
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    kotlin.ResultKt.m122984b(r10)
                    goto L8e
                L27:
                    java.lang.Object r1 = r9.f272441d
                    kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                    java.lang.Object r6 = r9.f272443f
                    aw3.j r6 = (aw3.InterfaceC5606j) r6
                    kotlin.ResultKt.m122984b(r10)
                    r10 = r6
                    goto L63
                L34:
                    kotlin.ResultKt.m122984b(r10)
                    java.lang.Object r10 = r9.f272443f
                    aw3.j r10 = (aw3.InterfaceC5606j) r10
                    kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                    r1.<init>()
                    bb.b r6 = r9.f272444g
                    ma.d<D> r7 = r9.f272445h
                    aw3.i r6 = r6.mo27580a(r7)
                    sa.l$d$a$b r7 = new sa.l$d$a$b
                    r7.<init>(r1, r4)
                    aw3.i r6 = aw3.C5608k.m25669T(r6, r7)
                    sa.l$d$a$a r7 = new sa.l$d$a$a
                    r7.<init>(r6, r1)
                    r9.f272443f = r10
                    r9.f272441d = r1
                    r9.f272442e = r5
                    java.lang.Object r6 = aw3.C5608k.m25712y(r10, r7, r9)
                    if (r6 != r0) goto L63
                    goto L9a
                L63:
                    T r1 = r1.f160328d
                    if (r1 != 0) goto L6a
                    kotlin.Unit r9 = kotlin.Unit.f159932a
                    return r9
                L6a:
                    bb.b r1 = r9.f272444g
                    ma.d<D> r6 = r9.f272445h
                    ma.d$a r6 = r6.m146381l()
                    ma.d$a r5 = sa.C68114o.m213792e(r6, r5)
                    ma.d r5 = r5.m146385d()
                    aw3.i r1 = r1.mo27580a(r5)
                    r9.f272443f = r10
                    r9.f272441d = r4
                    r9.f272442e = r3
                    java.lang.Object r1 = aw3.C5608k.m25681c0(r1, r9)
                    if (r1 != r0) goto L8b
                    goto L9a
                L8b:
                    r8 = r1
                    r1 = r10
                    r10 = r8
                L8e:
                    ma.e r10 = (ma.C46469e) r10
                    r9.f272443f = r4
                    r9.f272442e = r2
                    java.lang.Object r9 = r1.emit(r10, r9)
                    if (r9 != r0) goto L9b
                L9a:
                    return r0
                L9b:
                    kotlin.Unit r9 = kotlin.Unit.f159932a
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: sa.C68111l.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Override // bb.InterfaceC6282a
        public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(C46467d<D> request, InterfaceC6283b chain) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(chain, "chain");
            return C5608k.m25659J(new a(chain, request, null));
        }
    }

    /* compiled from: FetchPolicyInterceptors.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J;\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"sa/l$e", "Lbb/a;", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sa.l$e */
    public static final class e implements InterfaceC6282a {
        @Override // bb.InterfaceC6282a
        public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(C46467d<D> request, InterfaceC6283b chain) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(chain, "chain");
            return chain.mo27580a(request);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC6282a m213781a() {
        return f272431e;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC6282a m213782b() {
        return f272429c;
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC6282a m213783c() {
        return f272427a;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC6282a m213784d() {
        return f272430d;
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC6282a m213785e() {
        return f272428b;
    }
}
