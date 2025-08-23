package bb;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.apollographql.apollo.exception.AutoPersistedQueriesNotSupported;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import la.C43326d;
import ma.C46467d;
import ma.C46469e;
import ma.Error;
import ma.InterfaceC46494q0;
import ma.InterfaceC46502u0;
import na.EnumC53886h;
import org.jetbrains.annotations.NotNull;

/* compiled from: AutoPersistedQueryInterceptor.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\b\b\u0000\u0010\b*\u00020\u0007*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00112\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00112\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001f"}, m122960d2 = {"Lbb/c;", "Lbb/a;", "Lna/h;", "httpMethodForHashedQueries", "httpMethodForDocumentQueries", "<init>", "(Lna/h;Lna/h;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "", "hit", "g", "(Lma/e;Z)Lma/e;", "", "Lma/h0;", "errors", "e", "(Ljava/util/List;)Z", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lna/h;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bb.c */
/* loaded from: classes12.dex */
public final class C6284c implements InterfaceC6282a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC53886h httpMethodForHashedQueries;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC53886h httpMethodForDocumentQueries;

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: AutoPersistedQueryInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.interceptor.AutoPersistedQueryInterceptor$intercept$1", m123675f = "AutoPersistedQueryInterceptor.kt", m123676l = {40}, m123677m = "invokeSuspend")
    /* renamed from: bb.c$b */
    public static final class b<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super C46469e<D>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f32626d;

        /* renamed from: e */
        public /* synthetic */ Object f32627e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC6283b f32628f;

        /* renamed from: g */
        public final /* synthetic */ C46467d<D> f32629g;

        /* renamed from: h */
        public final /* synthetic */ C6284c f32630h;

        /* renamed from: i */
        public final /* synthetic */ boolean f32631i;

        /* compiled from: AutoPersistedQueryInterceptor.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: bb.c$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C6284c f32632d;

            /* renamed from: e */
            public final /* synthetic */ C46467d<D> f32633e;

            /* renamed from: f */
            public final /* synthetic */ boolean f32634f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC5606j<C46469e<D>> f32635g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC6283b f32636h;

            /* compiled from: SafeCollector.common.kt */
            @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: bb.c$b$a$a, reason: collision with other inner class name */
            public static final class C89315a implements InterfaceC5604i<C46469e<D>> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5604i f32637d;

                /* renamed from: e */
                public final /* synthetic */ C6284c f32638e;

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: bb.c$b$a$a$a, reason: collision with other inner class name */
                public static final class C89316a<T> implements InterfaceC5606j {

                    /* renamed from: d */
                    public final /* synthetic */ InterfaceC5606j f32639d;

                    /* renamed from: e */
                    public final /* synthetic */ C6284c f32640e;

                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @DebugMetadata(m123674c = "com.apollographql.apollo.interceptor.AutoPersistedQueryInterceptor$intercept$1$1$emit$$inlined$map$1$2", m123675f = "AutoPersistedQueryInterceptor.kt", m123676l = {50}, m123677m = "emit")
                    /* renamed from: bb.c$b$a$a$a$a, reason: collision with other inner class name */
                    public static final class C89317a extends ContinuationImpl {

                        /* renamed from: d */
                        public /* synthetic */ Object f32641d;

                        /* renamed from: e */
                        public int f32642e;

                        public C89317a(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.f32641d = obj;
                            this.f32642e |= Integer.MIN_VALUE;
                            return C89316a.this.emit(null, this);
                        }
                    }

                    public C89316a(InterfaceC5606j interfaceC5606j, C6284c c6284c) {
                        this.f32639d = interfaceC5606j;
                        this.f32640e = c6284c;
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
                            boolean r0 = r6 instanceof bb.C6284c.b.a.C89315a.C89316a.C89317a
                            if (r0 == 0) goto L13
                            r0 = r6
                            bb.c$b$a$a$a$a r0 = (bb.C6284c.b.a.C89315a.C89316a.C89317a) r0
                            int r1 = r0.f32642e
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.f32642e = r1
                            goto L18
                        L13:
                            bb.c$b$a$a$a$a r0 = new bb.c$b$a$a$a$a
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.f32641d
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.f32642e
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m122984b(r6)
                            goto L48
                        L29:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L31:
                            kotlin.ResultKt.m122984b(r6)
                            aw3.j r6 = r4.f32639d
                            ma.e r5 = (ma.C46469e) r5
                            bb.c r4 = r4.f32640e
                            r2 = 0
                            ma.e r4 = bb.C6284c.m27584d(r4, r5, r2)
                            r0.f32642e = r3
                            java.lang.Object r4 = r6.emit(r4, r0)
                            if (r4 != r1) goto L48
                            return r1
                        L48:
                            kotlin.Unit r4 = kotlin.Unit.f159932a
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: bb.C6284c.b.a.C89315a.C89316a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                public C89315a(InterfaceC5604i interfaceC5604i, C6284c c6284c) {
                    this.f32637d = interfaceC5604i;
                    this.f32638e = c6284c;
                }

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
                    Object objCollect = this.f32637d.collect(new C89316a(interfaceC5606j, this.f32638e), continuation);
                    return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(C6284c c6284c, C46467d<D> c46467d, boolean z14, InterfaceC5606j<? super C46469e<D>> interfaceC5606j, InterfaceC6283b interfaceC6283b) {
                this.f32632d = c6284c;
                this.f32633e = c46467d;
                this.f32634f = z14;
                this.f32635g = interfaceC5606j;
                this.f32636h = interfaceC6283b;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
                if (this.f32632d.m27585e(c46469e.errors)) {
                    Object objM25712y = C5608k.m25712y(this.f32635g, new C89315a(this.f32636h.mo27580a(this.f32633e.m146381l().m146402u(this.f32634f ? EnumC53886h.f215977e : this.f32632d.httpMethodForDocumentQueries).m146407z(Boxing.m123669a(true)).m146406y(Boxing.m123669a(true)).m146385d()), this.f32632d), continuation);
                    return objM25712y == C23268a.m68194g() ? objM25712y : Unit.f159932a;
                }
                if (this.f32632d.m27586f(c46469e.errors)) {
                    Object objEmit = this.f32635g.emit(new C46469e.a(this.f32633e.m146376g(), this.f32633e.getRequestUuid()).m146414e(new AutoPersistedQueriesNotSupported()).m146411b(), continuation);
                    return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                }
                Object objEmit2 = this.f32635g.emit(this.f32632d.m27587g(c46469e, true), continuation);
                return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC6283b interfaceC6283b, C46467d<D> c46467d, C6284c c6284c, boolean z14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f32628f = interfaceC6283b;
            this.f32629g = c46467d;
            this.f32630h = c6284c;
            this.f32631i = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f32628f, this.f32629g, this.f32630h, this.f32631i, continuation);
            bVar.f32627e = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f32626d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f32627e;
                InterfaceC5604i interfaceC5604iMo27580a = this.f32628f.mo27580a(this.f32629g);
                a aVar = new a(this.f32630h, this.f32629g, this.f32631i, interfaceC5606j, this.f32628f);
                this.f32626d = 1;
                if (interfaceC5604iMo27580a.collect(aVar, this) == objM68194g) {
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

    public C6284c(@NotNull EnumC53886h httpMethodForHashedQueries, @NotNull EnumC53886h httpMethodForDocumentQueries) {
        Intrinsics.checkNotNullParameter(httpMethodForHashedQueries, "httpMethodForHashedQueries");
        Intrinsics.checkNotNullParameter(httpMethodForDocumentQueries, "httpMethodForDocumentQueries");
        this.httpMethodForHashedQueries = httpMethodForHashedQueries;
        this.httpMethodForDocumentQueries = httpMethodForDocumentQueries;
    }

    /* renamed from: e */
    public final boolean m27585e(List<Error> errors) {
        if (errors != null) {
            List<Error> list = errors;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (C41405k.m130398A(((Error) it.next()).getMessage(), "PersistedQueryNotFound", true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m27586f(List<Error> errors) {
        if (errors != null) {
            List<Error> list = errors;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (C41405k.m130398A(((Error) it.next()).getMessage(), "PersistedQueryNotSupported", true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public final <D extends InterfaceC46502u0.a> C46469e<D> m27587g(C46469e<D> c46469e, boolean z14) {
        return c46469e.m146409b().m146410a(new C43326d(z14)).m146411b();
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Boolean enableAutoPersistedQueries = request.getEnableAutoPersistedQueries();
        if (!(enableAutoPersistedQueries != null ? enableAutoPersistedQueries.booleanValue() : true)) {
            return chain.mo27580a(request);
        }
        boolean z14 = request.m146376g() instanceof InterfaceC46494q0;
        return C5608k.m25659J(new b(chain, request.m146381l().m146402u(z14 ? EnumC53886h.f215977e : this.httpMethodForHashedQueries).m146407z(Boolean.FALSE).m146406y(Boolean.TRUE).m146385d(), this, z14, null));
    }
}
