package va;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import du3.C23268a;
import java.util.Set;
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
import ma.C46466c0;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46484l0;
import ma.InterfaceC46502u0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import p616ta.C71952q;
import sa.C68114o;
import sa.C68118s;
import sa.InterfaceC68100a;
import sa.InterfaceC68101b;

/* compiled from: WatcherInterceptor.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lva/k;", "Lbb/a;", "Lsa/b;", "Lsa/a;", PlaceTypes.STORE, "<init>", "(Lsa/a;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsa/a;", "()Lsa/a;", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: va.k */
/* loaded from: classes12.dex */
public final class C77508k implements InterfaceC6282a, InterfaceC68101b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68100a store;

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: va.k$a */
    public static final class a implements InterfaceC5604i<Object> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f315996d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef f315997e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: va.k$a$a, reason: collision with other inner class name */
        public static final class C90234a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f315998d;

            /* renamed from: e */
            public final /* synthetic */ Ref.ObjectRef f315999e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.WatcherInterceptor$intercept$$inlined$filter$1$2", m123675f = "WatcherInterceptor.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: va.k$a$a$a, reason: collision with other inner class name */
            public static final class C90235a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f316000d;

                /* renamed from: e */
                public int f316001e;

                public C90235a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f316000d = obj;
                    this.f316001e |= Integer.MIN_VALUE;
                    return C90234a.this.emit(null, this);
                }
            }

            public C90234a(InterfaceC5606j interfaceC5606j, Ref.ObjectRef objectRef) {
                this.f315998d = interfaceC5606j;
                this.f315999e = objectRef;
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof va.C77508k.a.C90234a.C90235a
                    if (r0 == 0) goto L13
                    r0 = r6
                    va.k$a$a$a r0 = (va.C77508k.a.C90234a.C90235a) r0
                    int r1 = r0.f316001e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f316001e = r1
                    goto L18
                L13:
                    va.k$a$a$a r0 = new va.k$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f316000d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f316001e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L65
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r6 = r4.f315998d
                    boolean r2 = r5 instanceof java.util.Set
                    if (r2 == 0) goto L5c
                    sa.a$a r2 = sa.InterfaceC68100a.INSTANCE
                    kotlin.collections.AbstractSet r2 = r2.m213758a()
                    if (r5 == r2) goto L5c
                    kotlin.jvm.internal.Ref$ObjectRef r4 = r4.f315999e
                    T r4 = r4.f160328d
                    if (r4 == 0) goto L5c
                    r2 = r5
                    java.lang.Iterable r2 = (java.lang.Iterable) r2
                    kotlin.jvm.internal.Intrinsics.m123812g(r4)
                    java.lang.Iterable r4 = (java.lang.Iterable) r4
                    java.util.Set r4 = kotlin.collections.CollectionsKt.m123296A0(r2, r4)
                    java.util.Collection r4 = (java.util.Collection) r4
                    boolean r4 = r4.isEmpty()
                    if (r4 != 0) goto L65
                L5c:
                    r0.f316001e = r3
                    java.lang.Object r4 = r6.emit(r5, r0)
                    if (r4 != r1) goto L65
                    return r1
                L65:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: va.C77508k.a.C90234a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i, Ref.ObjectRef objectRef) {
            this.f315996d = interfaceC5604i;
            this.f315997e = objectRef;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super Object> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f315996d.collect(new C90234a(interfaceC5606j, this.f315997e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: va.k$b */
    public static final class b<D> implements InterfaceC5604i<InterfaceC5604i<? extends C46469e<D>>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f316003d;

        /* renamed from: e */
        public final /* synthetic */ C46467d f316004e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC6283b f316005f;

        /* renamed from: g */
        public final /* synthetic */ Ref.ObjectRef f316006g;

        /* renamed from: h */
        public final /* synthetic */ C77508k f316007h;

        /* renamed from: i */
        public final /* synthetic */ C46466c0 f316008i;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: va.k$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f316009d;

            /* renamed from: e */
            public final /* synthetic */ C46467d f316010e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC6283b f316011f;

            /* renamed from: g */
            public final /* synthetic */ Ref.ObjectRef f316012g;

            /* renamed from: h */
            public final /* synthetic */ C77508k f316013h;

            /* renamed from: i */
            public final /* synthetic */ C46466c0 f316014i;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.WatcherInterceptor$intercept$$inlined$map$1$2", m123675f = "WatcherInterceptor.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: va.k$b$a$a, reason: collision with other inner class name */
            public static final class C90236a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f316015d;

                /* renamed from: e */
                public int f316016e;

                public C90236a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f316015d = obj;
                    this.f316016e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, C46467d c46467d, InterfaceC6283b interfaceC6283b, Ref.ObjectRef objectRef, C77508k c77508k, C46466c0 c46466c0) {
                this.f316009d = interfaceC5606j;
                this.f316010e = c46467d;
                this.f316011f = interfaceC6283b;
                this.f316012g = objectRef;
                this.f316013h = c77508k;
                this.f316014i = c46466c0;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                /*
                    r10 = this;
                    boolean r0 = r12 instanceof va.C77508k.b.a.C90236a
                    if (r0 == 0) goto L13
                    r0 = r12
                    va.k$b$a$a r0 = (va.C77508k.b.a.C90236a) r0
                    int r1 = r0.f316016e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f316016e = r1
                    goto L18
                L13:
                    va.k$b$a$a r0 = new va.k$b$a$a
                    r0.<init>(r12)
                L18:
                    java.lang.Object r12 = r0.f316015d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f316016e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r12)
                    goto L83
                L29:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L31:
                    kotlin.ResultKt.m122984b(r12)
                    aw3.j r12 = r10.f316009d
                    kotlin.Unit r2 = kotlin.Unit.f159932a
                    boolean r11 = kotlin.jvm.internal.Intrinsics.m123810e(r11, r2)
                    if (r11 == 0) goto L60
                    ma.e$a r11 = new ma.e$a
                    ma.d r2 = r10.f316010e
                    ma.u0 r2 = r2.m146376g()
                    ma.d r10 = r10.f316010e
                    java.util.UUID r10 = r10.getRequestUuid()
                    r11.<init>(r2, r10)
                    com.apollographql.apollo.exception.DefaultApolloException r10 = va.C77509l.m243234c()
                    ma.e$a r10 = r11.m146414e(r10)
                    ma.e r10 = r10.m146411b()
                    aw3.i r10 = aw3.C5608k.m25661L(r10)
                    goto L7a
                L60:
                    bb.b r11 = r10.f316011f
                    ma.d r2 = r10.f316010e
                    aw3.i r11 = r11.mo27580a(r2)
                    va.k$d r4 = new va.k$d
                    kotlin.jvm.internal.Ref$ObjectRef r5 = r10.f316012g
                    va.k r6 = r10.f316013h
                    ma.d r7 = r10.f316010e
                    ma.c0 r8 = r10.f316014i
                    r9 = 0
                    r4.<init>(r5, r6, r7, r8, r9)
                    aw3.i r10 = aw3.C5608k.m25669T(r11, r4)
                L7a:
                    r0.f316016e = r3
                    java.lang.Object r10 = r12.emit(r10, r0)
                    if (r10 != r1) goto L83
                    return r1
                L83:
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: va.C77508k.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(InterfaceC5604i interfaceC5604i, C46467d c46467d, InterfaceC6283b interfaceC6283b, Ref.ObjectRef objectRef, C77508k c77508k, C46466c0 c46466c0) {
            this.f316003d = interfaceC5604i;
            this.f316004e = c46467d;
            this.f316005f = interfaceC6283b;
            this.f316006g = objectRef;
            this.f316007h = c77508k;
            this.f316008i = c46466c0;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f316003d.collect(new a(interfaceC5606j, this.f316004e, this.f316005f, this.f316006g, this.f316007h, this.f316008i), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: WatcherInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.WatcherInterceptor$intercept$2", m123675f = "WatcherInterceptor.kt", m123676l = {42}, m123677m = "invokeSuspend")
    /* renamed from: va.k$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC5606j<? super Object>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316018d;

        /* renamed from: e */
        public /* synthetic */ Object f316019e;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(continuation);
            cVar.f316019e = obj;
            return cVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<Object> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f316018d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f316019e;
                Unit unit = Unit.f159932a;
                this.f316018d = 1;
                if (interfaceC5606j.emit(unit, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super Object> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<Object>) interfaceC5606j, continuation);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: WatcherInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Lma/e;", ReqResponseLog.KEY_RESPONSE, "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.WatcherInterceptor$intercept$4$1", m123675f = "WatcherInterceptor.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: va.k$d */
    public static final class d<D> extends SuspendLambda implements Function2<C46469e<D>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316020d;

        /* renamed from: e */
        public /* synthetic */ Object f316021e;

        /* renamed from: f */
        public final /* synthetic */ Ref.ObjectRef<Set<String>> f316022f;

        /* renamed from: g */
        public final /* synthetic */ C77508k f316023g;

        /* renamed from: h */
        public final /* synthetic */ C46467d<D> f316024h;

        /* renamed from: i */
        public final /* synthetic */ C46466c0 f316025i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<Set<String>> objectRef, C77508k c77508k, C46467d<D> c46467d, C46466c0 c46466c0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f316022f = objectRef;
            this.f316023g = c77508k;
            this.f316024h = c46467d;
            this.f316025i = c46466c0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f316022f, this.f316023g, this.f316024h, this.f316025i, continuation);
            dVar.f316021e = obj;
            return dVar;
        }

        /* JADX WARN: Type inference failed for: r3v6, types: [T, java.util.Set] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f316020d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C46469e c46469e = (C46469e) this.f316021e;
            if (c46469e.data != 0) {
                Ref.ObjectRef<Set<String>> objectRef = this.f316022f;
                InterfaceC68100a store = this.f316023g.getStore();
                Object objM146376g = this.f316024h.m146376g();
                D d14 = c46469e.data;
                Intrinsics.m123812g(d14);
                objectRef.f160328d = C71952q.m224564a(store.mo213756g(objM146376g, d14, this.f316025i).values());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
            return ((d) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C77508k(@NotNull InterfaceC68100a store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC68100a getStore() {
        return this.store;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C68118s c68118sM213805r = C68114o.m213805r(request);
        if (c68118sM213805r == null) {
            return chain.mo27580a(request);
        }
        if (!(request.m146376g() instanceof InterfaceC46510y0)) {
            throw new IllegalStateException("It's impossible to watch a mutation or subscription");
        }
        InterfaceC46484l0.b bVarMo146420b = request.getExecutionContext().mo146420b(C46466c0.INSTANCE);
        Intrinsics.m123812g(bVarMo146420b);
        C46466c0 c46466c0 = (C46466c0) bVarMo146420b;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC46510y0.a data = c68118sM213805r.getData();
        objectRef.f160328d = data != null ? C71952q.m224564a(this.store.mo213756g(request.m146376g(), data, c46466c0).values()) : 0;
        InterfaceC5605i0<Set<String>> interfaceC5605i0Mo213753d = this.store.mo213753d();
        Intrinsics.m123813h(interfaceC5605i0Mo213753d, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlow<kotlin.Any>");
        return C77509l.m243233b(new b(new a(C5608k.m25672W(interfaceC5605i0Mo213753d, new c(null)), objectRef), request, chain, objectRef, this, c46466c0));
    }
}
