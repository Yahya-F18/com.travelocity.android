package sa;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43330h;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46502u0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FetchPolicyInterceptors.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J;\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b\"\b\b\u0000\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lsa/m;", "Lbb/a;", "Lsa/b;", "<init>", "()V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sa.m */
/* loaded from: classes12.dex */
public final class C68112m implements InterfaceC6282a, InterfaceC68101b {

    /* renamed from: a */
    @NotNull
    public static final C68112m f272456a = new C68112m();

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: FetchPolicyInterceptors.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.FetchPolicyRouterInterceptor$intercept$1", m123675f = "FetchPolicyInterceptors.kt", m123676l = {148, 181}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: sa.m$a */
    public static final class a<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super C46469e<D>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f272457d;

        /* renamed from: e */
        public Object f272458e;

        /* renamed from: f */
        public int f272459f;

        /* renamed from: g */
        public /* synthetic */ Object f272460g;

        /* renamed from: h */
        public final /* synthetic */ C46467d<D> f272461h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC6283b f272462i;

        /* compiled from: FetchPolicyInterceptors.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: sa.m$a$a, reason: collision with other inner class name */
        public static final class C90122a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.BooleanRef f272463d;

            /* renamed from: e */
            public final /* synthetic */ List<ApolloException> f272464e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC5606j<C46469e<D>> f272465f;

            /* compiled from: FetchPolicyInterceptors.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.FetchPolicyRouterInterceptor$intercept$1$1", m123675f = "FetchPolicyInterceptors.kt", m123676l = {154}, m123677m = "emit")
            /* renamed from: sa.m$a$a$a, reason: collision with other inner class name */
            public static final class C90123a extends ContinuationImpl {

                /* renamed from: d */
                public Object f272466d;

                /* renamed from: e */
                public /* synthetic */ Object f272467e;

                /* renamed from: f */
                public final /* synthetic */ C90122a<T> f272468f;

                /* renamed from: g */
                public int f272469g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90123a(C90122a<? super T> c90122a, Continuation<? super C90123a> continuation) {
                    super(continuation);
                    this.f272468f = c90122a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f272467e = obj;
                    this.f272469g |= Integer.MIN_VALUE;
                    return this.f272468f.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C90122a(Ref.BooleanRef booleanRef, List<ApolloException> list, InterfaceC5606j<? super C46469e<D>> interfaceC5606j) {
                this.f272463d = booleanRef;
                this.f272464e = list;
                this.f272465f = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(ma.C46469e<D> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
                /*
                    r8 = this;
                    boolean r0 = r10 instanceof sa.C68112m.a.C90122a.C90123a
                    if (r0 == 0) goto L13
                    r0 = r10
                    sa.m$a$a$a r0 = (sa.C68112m.a.C90122a.C90123a) r0
                    int r1 = r0.f272469g
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f272469g = r1
                    goto L18
                L13:
                    sa.m$a$a$a r0 = new sa.m$a$a$a
                    r0.<init>(r8, r10)
                L18:
                    java.lang.Object r10 = r0.f272467e
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f272469g
                    r3 = 1
                    if (r2 == 0) goto L36
                    if (r2 != r3) goto L2e
                    java.lang.Object r8 = r0.f272466d
                    sa.m$a$a r8 = (sa.C68112m.a.C90122a) r8
                    kotlin.ResultKt.m122984b(r10)
                    goto Lc0
                L2e:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L36:
                    kotlin.ResultKt.m122984b(r10)
                    kotlin.jvm.internal.Ref$BooleanRef r10 = r8.f272463d
                    boolean r10 = r10.f160321d
                    if (r10 != 0) goto L4e
                    com.apollographql.apollo.exception.ApolloException r10 = r9.exception
                    if (r10 == 0) goto L4e
                    java.util.List<com.apollographql.apollo.exception.ApolloException> r8 = r8.f272464e
                    kotlin.jvm.internal.Intrinsics.m123812g(r10)
                    r8.add(r10)
                    kotlin.Unit r8 = kotlin.Unit.f159932a
                    return r8
                L4e:
                    aw3.j<ma.e<D>> r10 = r8.f272465f
                    ma.e$a r2 = r9.m146409b()
                    sa.g r9 = sa.C68114o.m213797j(r9)
                    kotlin.jvm.internal.Intrinsics.m123812g(r9)
                    sa.g$a r9 = r9.m213768g()
                    java.util.List<com.apollographql.apollo.exception.ApolloException> r4 = r8.f272464e
                    java.lang.Iterable r4 = (java.lang.Iterable) r4
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    java.util.Iterator r4 = r4.iterator()
                L6c:
                    boolean r6 = r4.hasNext()
                    if (r6 == 0) goto L7e
                    java.lang.Object r6 = r4.next()
                    boolean r7 = r6 instanceof com.apollographql.apollo.exception.CacheMissException
                    if (r7 == 0) goto L6c
                    r5.add(r6)
                    goto L6c
                L7e:
                    java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r5)
                    com.apollographql.apollo.exception.CacheMissException r4 = (com.apollographql.apollo.exception.CacheMissException) r4
                    sa.g$a r9 = r9.m213772d(r4)
                    java.util.List<com.apollographql.apollo.exception.ApolloException> r4 = r8.f272464e
                    java.lang.Iterable r4 = (java.lang.Iterable) r4
                    java.util.Iterator r4 = r4.iterator()
                L90:
                    boolean r5 = r4.hasNext()
                    if (r5 == 0) goto La2
                    java.lang.Object r5 = r4.next()
                    r6 = r5
                    com.apollographql.apollo.exception.ApolloException r6 = (com.apollographql.apollo.exception.ApolloException) r6
                    boolean r6 = r6 instanceof com.apollographql.apollo.exception.CacheMissException
                    if (r6 != 0) goto L90
                    goto La3
                La2:
                    r5 = 0
                La3:
                    com.apollographql.apollo.exception.ApolloException r5 = (com.apollographql.apollo.exception.ApolloException) r5
                    sa.g$a r9 = r9.m213775g(r5)
                    sa.g r9 = r9.m213769a()
                    ma.e$a r9 = sa.C68114o.m213789b(r2, r9)
                    ma.e r9 = r9.m146411b()
                    r0.f272466d = r8
                    r0.f272469g = r3
                    java.lang.Object r9 = r10.emit(r9, r0)
                    if (r9 != r1) goto Lc0
                    return r1
                Lc0:
                    kotlin.jvm.internal.Ref$BooleanRef r8 = r8.f272463d
                    r8.f160321d = r3
                    kotlin.Unit r8 = kotlin.Unit.f159932a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: sa.C68112m.a.C90122a.emit(ma.e, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C46467d<D> c46467d, InterfaceC6283b interfaceC6283b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f272461h = c46467d;
            this.f272462i = interfaceC6283b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f272461h, this.f272462i, continuation);
            aVar.f272460g = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00e1, code lost:
        
            if (r5.emit(r9, r8) == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f272459f
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r9)
                goto Le4
            L13:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1b:
                java.lang.Object r1 = r8.f272458e
                kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref.BooleanRef) r1
                java.lang.Object r4 = r8.f272457d
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r5 = r8.f272460g
                aw3.j r5 = (aw3.InterfaceC5606j) r5
                kotlin.ResultKt.m122984b(r9)
                goto L60
            L2b:
                kotlin.ResultKt.m122984b(r9)
                java.lang.Object r9 = r8.f272460g
                r5 = r9
                aw3.j r5 = (aw3.InterfaceC5606j) r5
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                kotlin.jvm.internal.Ref$BooleanRef r1 = new kotlin.jvm.internal.Ref$BooleanRef
                r1.<init>()
                ma.d<D> r9 = r8.f272461h
                bb.a r9 = sa.C68114o.m213800m(r9)
                ma.d<D> r6 = r8.f272461h
                bb.b r7 = r8.f272462i
                aw3.i r9 = r9.intercept(r6, r7)
                sa.m$a$a r6 = new sa.m$a$a
                r6.<init>(r1, r4, r5)
                r8.f272460g = r5
                r8.f272457d = r4
                r8.f272458e = r1
                r8.f272459f = r3
                java.lang.Object r9 = r9.collect(r6, r8)
                if (r9 != r0) goto L60
                goto Le3
            L60:
                boolean r9 = r1.f160321d
                if (r9 != 0) goto Le4
                int r9 = r4.size()
                r1 = 0
                if (r9 == 0) goto Lb5
                if (r9 == r3) goto Lae
                if (r9 == r2) goto L9c
                com.apollographql.apollo.exception.ApolloCompositeException r9 = new com.apollographql.apollo.exception.ApolloCompositeException
                java.lang.Object r6 = kotlin.collections.CollectionsKt.m123361v0(r4)
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                java.lang.Object r3 = r4.get(r3)
                java.lang.Throwable r3 = (java.lang.Throwable) r3
                r9.<init>(r6, r3)
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.List r3 = kotlin.collections.CollectionsKt.m123343m0(r4, r2)
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.Iterator r3 = r3.iterator()
            L8c:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto Lbc
                java.lang.Object r4 = r3.next()
                com.apollographql.apollo.exception.ApolloException r4 = (com.apollographql.apollo.exception.ApolloException) r4
                au3.C5427b.m25156a(r9, r4)
                goto L8c
            L9c:
                com.apollographql.apollo.exception.ApolloCompositeException r9 = new com.apollographql.apollo.exception.ApolloCompositeException
                java.lang.Object r6 = kotlin.collections.CollectionsKt.m123361v0(r4)
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                java.lang.Object r3 = r4.get(r3)
                java.lang.Throwable r3 = (java.lang.Throwable) r3
                r9.<init>(r6, r3)
                goto Lbc
            Lae:
                java.lang.Object r9 = kotlin.collections.CollectionsKt.m123361v0(r4)
                com.apollographql.apollo.exception.ApolloException r9 = (com.apollographql.apollo.exception.ApolloException) r9
                goto Lbc
            Lb5:
                com.apollographql.apollo.exception.DefaultApolloException r9 = new com.apollographql.apollo.exception.DefaultApolloException
                java.lang.String r3 = "No response emitted"
                r9.<init>(r3, r1, r2, r1)
            Lbc:
                ma.e$a r3 = new ma.e$a
                ma.d<D> r4 = r8.f272461h
                ma.u0 r4 = r4.m146376g()
                ma.d<D> r6 = r8.f272461h
                java.util.UUID r6 = r6.getRequestUuid()
                r3.<init>(r4, r6)
                ma.e$a r9 = r3.m146414e(r9)
                ma.e r9 = r9.m146411b()
                r8.f272460g = r1
                r8.f272457d = r1
                r8.f272458e = r1
                r8.f272459f = r2
                java.lang.Object r8 = r5.emit(r9, r8)
                if (r8 != r0) goto Le4
            Le3:
                return r0
            Le4:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: sa.C68112m.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        return !(request.m146376g() instanceof InterfaceC46510y0) ? chain.mo27580a(request) : !C43330h.m136727b(request) ? C68114o.m213800m(request).intercept(request, chain) : C5608k.m25659J(new a(request, chain, null));
    }
}
