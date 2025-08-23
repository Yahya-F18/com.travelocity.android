package va;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import du3.C23268a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import ma.C46466c0;
import ma.C46480j0;
import ma.InterfaceC46478i0;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;
import p616ta.AbstractC71950o;
import p616ta.AbstractC71951p;
import p616ta.C71937b;
import p616ta.C71952q;
import p616ta.C71954s;
import p616ta.InterfaceC71936a;
import p616ta.InterfaceC71939d;
import p616ta.InterfaceC71941f;
import sa.InterfaceC68100a;
import ua.C75308f;
import zv3.EnumC88742a;

/* compiled from: DefaultApolloStore.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001b0\u001a\"\b\b\u0000\u0010\u0014*\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010 \u001a\u00028\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!JN\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\"\b\b\u0000\u0010\u0014*\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\"\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b$\u0010%JE\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\"\b\b\u0000\u0010\u0014*\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\"\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b&\u0010'JR\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\"\b\b\u0000\u0010\u0014*\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\"\u001a\u00028\u00002\n\u0010*\u001a\u00060(j\u0002`)2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b+\u0010,JI\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\"\b\b\u0000\u0010\u0014*\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\"\u001a\u00028\u00002\n\u0010*\u001a\u00060(j\u0002`)2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b-\u0010.J*\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\u0010*\u001a\u00060(j\u0002`)2\u0006\u0010#\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b/\u00100J!\u00101\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\u0010*\u001a\u00060(j\u0002`)H\u0016¢\u0006\u0004\b1\u00102J+\u00104\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u000303\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001b0\u001a0\u001aH\u0016¢\u0006\u0004\b4\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00107R \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R&\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010=\u001a\u0004\b9\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010A\u001a\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010F¨\u0006H"}, m122960d2 = {"Lva/i;", "Lsa/a;", "Lta/p;", "normalizedCacheFactory", "Lta/d;", "cacheKeyGenerator", "Lta/f;", "cacheResolver", "<init>", "(Lta/p;Lta/d;Lta/f;)V", "", "", C20312i.a.f69511n, "", PhoneLaunchActivity.TAG, "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clearAll", "()Z", "Lma/u0$a;", "D", "Lma/u0;", "operation", "data", "Lma/c0;", "customScalarAdapters", "", "Lta/s;", "g", "(Lma/u0;Lma/u0$a;Lma/c0;)Ljava/util/Map;", "Lta/b;", "cacheHeaders", "e", "(Lma/u0;Lma/c0;Lta/b;)Lma/u0$a;", "operationData", "publish", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/u0;Lma/u0$a;Lma/c0;Lta/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "(Lma/u0;Lma/u0$a;Lma/c0;Lta/b;)Ljava/util/Set;", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "mutationId", "b", "(Lma/u0;Lma/u0$a;Ljava/util/UUID;Lma/c0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "(Lma/u0;Lma/u0$a;Ljava/util/UUID;Lma/c0;)Ljava/util/Set;", "h", "(Ljava/util/UUID;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Ljava/util/UUID;)Ljava/util/Set;", "Lkotlin/reflect/KClass;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "Lta/d;", "Lta/f;", "Law3/d0;", "d", "Law3/d0;", "changedKeysEvents", "Law3/i0;", "Law3/i0;", "()Law3/i0;", "changedKeys", "Lua/f;", "Lkotlin/Lazy;", "s", "()Lua/f;", "cache", "Lva/j;", "Lva/j;", "lock", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: va.i */
/* loaded from: classes12.dex */
public final class C77506i implements InterfaceC68100a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC71939d cacheKeyGenerator;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC71941f cacheResolver;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Set<String>> changedKeysEvents;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<Set<String>> changedKeys;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy cache;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C77507j lock;

    /* compiled from: DefaultApolloStore.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.DefaultApolloStore", m123675f = "DefaultApolloStore.kt", m123676l = {276}, m123677m = "rollbackOptimisticUpdates")
    /* renamed from: va.i$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f315982d;

        /* renamed from: e */
        public /* synthetic */ Object f315983e;

        /* renamed from: g */
        public int f315985g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f315983e = obj;
            this.f315985g |= Integer.MIN_VALUE;
            return C77506i.this.mo213757h(null, false, this);
        }
    }

    /* compiled from: DefaultApolloStore.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.DefaultApolloStore", m123675f = "DefaultApolloStore.kt", m123676l = {DateTimeConstants.HOURS_PER_WEEK}, m123677m = "writeOperation")
    /* renamed from: va.i$b */
    public static final class b<D extends InterfaceC46502u0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f315986d;

        /* renamed from: e */
        public /* synthetic */ Object f315987e;

        /* renamed from: g */
        public int f315989g;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f315987e = obj;
            this.f315989g |= Integer.MIN_VALUE;
            return C77506i.this.mo213752c(null, null, null, null, false, this);
        }
    }

    /* compiled from: DefaultApolloStore.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.DefaultApolloStore", m123675f = "DefaultApolloStore.kt", m123676l = {236}, m123677m = "writeOptimisticUpdates")
    /* renamed from: va.i$c */
    public static final class c<D extends InterfaceC46502u0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f315990d;

        /* renamed from: e */
        public /* synthetic */ Object f315991e;

        /* renamed from: g */
        public int f315993g;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f315991e = obj;
            this.f315993g |= Integer.MIN_VALUE;
            return C77506i.this.mo213751b(null, null, null, null, false, this);
        }
    }

    public C77506i(@NotNull final AbstractC71951p normalizedCacheFactory, @NotNull InterfaceC71939d cacheKeyGenerator, @NotNull InterfaceC71941f cacheResolver) {
        Intrinsics.checkNotNullParameter(normalizedCacheFactory, "normalizedCacheFactory");
        Intrinsics.checkNotNullParameter(cacheKeyGenerator, "cacheKeyGenerator");
        Intrinsics.checkNotNullParameter(cacheResolver, "cacheResolver");
        this.cacheKeyGenerator = cacheKeyGenerator;
        this.cacheResolver = cacheResolver;
        InterfaceC5595d0<Set<String>> interfaceC5595d0M25715b = C5609k0.m25715b(0, 64, EnumC88742a.f367004d, 1, null);
        this.changedKeysEvents = interfaceC5595d0M25715b;
        this.changedKeys = C5608k.m25676a(interfaceC5595d0M25715b);
        this.cache = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: va.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C77506i.m243218p(normalizedCacheFactory);
            }
        });
        this.lock = new C77507j();
    }

    /* renamed from: p */
    public static final C75308f m243218p(AbstractC71951p abstractC71951p) {
        AbstractC71950o abstractC71950oM224560d = new C75308f().m224560d(abstractC71951p.m224563c());
        Intrinsics.m123813h(abstractC71950oM224560d, "null cannot be cast to non-null type com.apollographql.apollo.cache.normalized.api.internal.OptimisticCache");
        return (C75308f) abstractC71950oM224560d;
    }

    /* renamed from: q */
    public static final Unit m243219q(C77506i c77506i) {
        c77506i.m243225s().mo224551e();
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Map m243220r(C77506i c77506i) {
        return c77506i.m243225s().mo224548a();
    }

    /* renamed from: t */
    public static final InterfaceC71936a m243221t(InterfaceC46502u0 interfaceC46502u0, C77506i c77506i, C71937b c71937b, InterfaceC46478i0.b bVar) {
        return C71952q.m224567d(interfaceC46502u0, c77506i.m243225s(), c77506i.cacheResolver, c71937b, bVar);
    }

    /* renamed from: v */
    public static final Set m243222v(C77506i c77506i, UUID uuid) {
        return c77506i.m243225s().m236153k(uuid);
    }

    /* renamed from: x */
    public static final Set m243223x(C77506i c77506i, Collection collection, C71937b c71937b) {
        return c77506i.m243225s().mo224552g(collection, c71937b);
    }

    /* renamed from: z */
    public static final Set m243224z(C77506i c77506i, List list) {
        return c77506i.m243225s().m236151i(list);
    }

    @Override // sa.InterfaceC68100a
    @NotNull
    /* renamed from: a */
    public Map<KClass<?>, Map<String, C71954s>> mo213750a() {
        return (Map) this.lock.m243229a(new Function0() { // from class: va.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C77506i.m243220r(this.f315975d);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // sa.InterfaceC68100a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46502u0.a> java.lang.Object mo213751b(@org.jetbrains.annotations.NotNull ma.InterfaceC46502u0<D> r5, @org.jetbrains.annotations.NotNull D r6, @org.jetbrains.annotations.NotNull java.util.UUID r7, @org.jetbrains.annotations.NotNull ma.C46466c0 r8, boolean r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Set<java.lang.String>> r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof va.C77506i.c
            if (r0 == 0) goto L13
            r0 = r10
            va.i$c r0 = (va.C77506i.c) r0
            int r1 = r0.f315993g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f315993g = r1
            goto L18
        L13:
            va.i$c r0 = new va.i$c
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f315991e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f315993g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f315990d
            java.util.Set r4 = (java.util.Set) r4
            kotlin.ResultKt.m122984b(r10)
            return r4
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r10)
            java.util.Set r5 = r4.m243228y(r5, r6, r7, r8)
            if (r9 == 0) goto L49
            r0.f315990d = r5
            r0.f315993g = r3
            java.lang.Object r4 = r4.mo213755f(r5, r0)
            if (r4 != r1) goto L49
            return r1
        L49:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: va.C77506i.mo213751b(ma.u0, ma.u0$a, java.util.UUID, ma.c0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // sa.InterfaceC68100a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46502u0.a> java.lang.Object mo213752c(@org.jetbrains.annotations.NotNull ma.InterfaceC46502u0<D> r5, @org.jetbrains.annotations.NotNull D r6, @org.jetbrains.annotations.NotNull ma.C46466c0 r7, @org.jetbrains.annotations.NotNull p616ta.C71937b r8, boolean r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Set<java.lang.String>> r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof va.C77506i.b
            if (r0 == 0) goto L13
            r0 = r10
            va.i$b r0 = (va.C77506i.b) r0
            int r1 = r0.f315989g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f315989g = r1
            goto L18
        L13:
            va.i$b r0 = new va.i$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f315987e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f315989g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f315986d
            java.util.Set r4 = (java.util.Set) r4
            kotlin.ResultKt.m122984b(r10)
            return r4
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r10)
            java.util.Set r5 = r4.m243227w(r5, r6, r7, r8)
            if (r9 == 0) goto L49
            r0.f315986d = r5
            r0.f315989g = r3
            java.lang.Object r4 = r4.mo213755f(r5, r0)
            if (r4 != r1) goto L49
            return r1
        L49:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: va.C77506i.mo213752c(ma.u0, ma.u0$a, ma.c0, ta.b, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // sa.InterfaceC68100a
    public boolean clearAll() {
        this.lock.m243230b(new Function0() { // from class: va.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C77506i.m243219q(this.f315971d);
            }
        });
        return true;
    }

    @Override // sa.InterfaceC68100a
    @NotNull
    /* renamed from: d */
    public InterfaceC5605i0<Set<String>> mo213753d() {
        return this.changedKeys;
    }

    @Override // sa.InterfaceC68100a
    @NotNull
    /* renamed from: e */
    public <D extends InterfaceC46502u0.a> D mo213754e(@NotNull final InterfaceC46502u0<D> operation, @NotNull C46466c0 customScalarAdapters, @NotNull final C71937b cacheHeaders) throws IOException {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        final InterfaceC46478i0.b bVarM146435d = C46480j0.m146435d(operation, customScalarAdapters, true);
        return (D) C71952q.m224569f((InterfaceC71936a) this.lock.m243229a(new Function0() { // from class: va.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C77506i.m243221t(operation, this, cacheHeaders, bVarM146435d);
            }
        }), operation.adapter(), customScalarAdapters, bVarM146435d);
    }

    @Override // sa.InterfaceC68100a
    /* renamed from: f */
    public Object mo213755f(@NotNull Set<String> set, @NotNull Continuation<? super Unit> continuation) {
        if (set.isEmpty() && set != InterfaceC68100a.INSTANCE.m213758a()) {
            return Unit.f159932a;
        }
        Object objEmit = this.changedKeysEvents.emit(set, continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    @Override // sa.InterfaceC68100a
    @NotNull
    /* renamed from: g */
    public <D extends InterfaceC46502u0.a> Map<String, C71954s> mo213756g(@NotNull InterfaceC46502u0<D> operation, @NotNull D data, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        return C71952q.m224566c(operation, data, customScalarAdapters, this.cacheKeyGenerator);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // sa.InterfaceC68100a
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo213757h(@org.jetbrains.annotations.NotNull java.util.UUID r5, boolean r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Set<java.lang.String>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof va.C77506i.a
            if (r0 == 0) goto L13
            r0 = r7
            va.i$a r0 = (va.C77506i.a) r0
            int r1 = r0.f315985g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f315985g = r1
            goto L18
        L13:
            va.i$a r0 = new va.i$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f315983e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f315985g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f315982d
            java.util.Set r4 = (java.util.Set) r4
            kotlin.ResultKt.m122984b(r7)
            return r4
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r7)
            java.util.Set r5 = r4.m243226u(r5)
            if (r6 == 0) goto L49
            r0.f315982d = r5
            r0.f315985g = r3
            java.lang.Object r4 = r4.mo213755f(r5, r0)
            if (r4 != r1) goto L49
            return r1
        L49:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: va.C77506i.mo213757h(java.util.UUID, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: s */
    public final C75308f m243225s() {
        return (C75308f) this.cache.getValue();
    }

    @NotNull
    /* renamed from: u */
    public Set<String> m243226u(@NotNull final UUID mutationId) {
        Intrinsics.checkNotNullParameter(mutationId, "mutationId");
        return (Set) this.lock.m243230b(new Function0() { // from class: va.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C77506i.m243222v(this.f315966d, mutationId);
            }
        });
    }

    @NotNull
    /* renamed from: w */
    public <D extends InterfaceC46502u0.a> Set<String> m243227w(@NotNull InterfaceC46502u0<D> operation, @NotNull D operationData, @NotNull C46466c0 customScalarAdapters, @NotNull final C71937b cacheHeaders) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(operationData, "operationData");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        final Collection<C71954s> collectionValues = C71952q.m224566c(operation, operationData, customScalarAdapters, this.cacheKeyGenerator).values();
        return (Set) this.lock.m243230b(new Function0() { // from class: va.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C77506i.m243223x(this.f315968d, collectionValues, cacheHeaders);
            }
        });
    }

    @NotNull
    /* renamed from: y */
    public <D extends InterfaceC46502u0.a> Set<String> m243228y(@NotNull InterfaceC46502u0<D> operation, @NotNull D operationData, @NotNull UUID mutationId, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(operationData, "operationData");
        Intrinsics.checkNotNullParameter(mutationId, "mutationId");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Collection<C71954s> collectionValues = C71952q.m224566c(operation, operationData, customScalarAdapters, this.cacheKeyGenerator).values();
        final ArrayList arrayList = new ArrayList(C41064g.m123540y(collectionValues, 10));
        for (C71954s c71954s : collectionValues) {
            arrayList.add(new C71954s(c71954s.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), c71954s.m224574f(), mutationId));
        }
        return (Set) this.lock.m243230b(new Function0() { // from class: va.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C77506i.m243224z(this.f315973d, arrayList);
            }
        });
    }
}
