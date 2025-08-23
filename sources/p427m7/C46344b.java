package p427m7;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43192u;
import p401l7.C43175l0;
import p401l7.LoadStates;
import xv3.InterfaceC84103o0;

/* compiled from: LazyPagingItems.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"", "T", "Law3/i;", "Ll7/l0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lm7/a;", "b", "(Law3/i;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/a;II)Lm7/a;", "Ll7/u$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/u$c;", "IncompleteLoadState", "Ll7/v;", "Ll7/v;", "InitialLoadStates", "paging-compose_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m7.b */
/* loaded from: classes12.dex */
public final class C46344b {

    /* renamed from: a */
    @NotNull
    public static final AbstractC43192u.NotLoading f185829a;

    /* renamed from: b */
    @NotNull
    public static final LoadStates f185830b;

    /* compiled from: LazyPagingItems.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$1", m123675f = "LazyPagingItems.kt", m123676l = {273, 275}, m123677m = "invokeSuspend")
    /* renamed from: m7.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f185831d;

        /* renamed from: e */
        public final /* synthetic */ CoroutineContext f185832e;

        /* renamed from: f */
        public final /* synthetic */ C46343a<T> f185833f;

        /* compiled from: LazyPagingItems.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$1$1", m123675f = "LazyPagingItems.kt", m123676l = {276}, m123677m = "invokeSuspend")
        /* renamed from: m7.b$a$a, reason: collision with other inner class name */
        public static final class C89956a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f185834d;

            /* renamed from: e */
            public final /* synthetic */ C46343a<T> f185835e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89956a(C46343a<T> c46343a, Continuation<? super C89956a> continuation) {
                super(2, continuation);
                this.f185835e = c46343a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89956a(this.f185835e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f185834d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C46343a<T> c46343a = this.f185835e;
                    this.f185834d = 1;
                    if (c46343a.m145984e(this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89956a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoroutineContext coroutineContext, C46343a<T> c46343a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f185832e = coroutineContext;
            this.f185833f = c46343a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f185832e, this.f185833f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        
            if (r6.m145984e(r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
        
            if (xv3.C84078i.m264606g(r6, r1, r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f185831d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                kotlin.ResultKt.m122984b(r6)
                goto L46
            L1b:
                kotlin.ResultKt.m122984b(r6)
                kotlin.coroutines.CoroutineContext r6 = r5.f185832e
                kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.f160155d
                boolean r6 = kotlin.jvm.internal.Intrinsics.m123810e(r6, r1)
                if (r6 == 0) goto L33
                m7.a<T> r6 = r5.f185833f
                r5.f185831d = r3
                java.lang.Object r5 = r6.m145984e(r5)
                if (r5 != r0) goto L46
                goto L45
            L33:
                kotlin.coroutines.CoroutineContext r6 = r5.f185832e
                m7.b$a$a r1 = new m7.b$a$a
                m7.a<T> r3 = r5.f185833f
                r4 = 0
                r1.<init>(r3, r4)
                r5.f185831d = r2
                java.lang.Object r5 = xv3.C84078i.m264606g(r6, r1, r5)
                if (r5 != r0) goto L46
            L45:
                return r0
            L46:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: p427m7.C46344b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyPagingItems.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$2", m123675f = "LazyPagingItems.kt", m123676l = {283, 285}, m123677m = "invokeSuspend")
    /* renamed from: m7.b$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f185836d;

        /* renamed from: e */
        public final /* synthetic */ CoroutineContext f185837e;

        /* renamed from: f */
        public final /* synthetic */ C46343a<T> f185838f;

        /* compiled from: LazyPagingItems.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$2$1", m123675f = "LazyPagingItems.kt", m123676l = {286}, m123677m = "invokeSuspend")
        /* renamed from: m7.b$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f185839d;

            /* renamed from: e */
            public final /* synthetic */ C46343a<T> f185840e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C46343a<T> c46343a, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f185840e = c46343a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f185840e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f185839d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C46343a<T> c46343a = this.f185840e;
                    this.f185839d = 1;
                    if (c46343a.m145983d(this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoroutineContext coroutineContext, C46343a<T> c46343a, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f185837e = coroutineContext;
            this.f185838f = c46343a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f185837e, this.f185838f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        
            if (r6.m145983d(r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
        
            if (xv3.C84078i.m264606g(r6, r1, r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f185836d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                kotlin.ResultKt.m122984b(r6)
                goto L46
            L1b:
                kotlin.ResultKt.m122984b(r6)
                kotlin.coroutines.CoroutineContext r6 = r5.f185837e
                kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.f160155d
                boolean r6 = kotlin.jvm.internal.Intrinsics.m123810e(r6, r1)
                if (r6 == 0) goto L33
                m7.a<T> r6 = r5.f185838f
                r5.f185836d = r3
                java.lang.Object r5 = r6.m145983d(r5)
                if (r5 != r0) goto L46
                goto L45
            L33:
                kotlin.coroutines.CoroutineContext r6 = r5.f185837e
                m7.b$b$a r1 = new m7.b$b$a
                m7.a<T> r3 = r5.f185838f
                r4 = 0
                r1.<init>(r3, r4)
                r5.f185836d = r2
                java.lang.Object r5 = xv3.C84078i.m264606g(r6, r1, r5)
                if (r5 != r0) goto L46
            L45:
                return r0
            L46:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: p427m7.C46344b.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    static {
        AbstractC43192u.NotLoading notLoading = new AbstractC43192u.NotLoading(false);
        f185829a = notLoading;
        f185830b = new LoadStates(AbstractC43192u.Loading.f172642b, notLoading, notLoading);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> C46343a<T> m145996b(@NotNull InterfaceC5604i<C43175l0<T>> interfaceC5604i, CoroutineContext coroutineContext, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(interfaceC5604i, "<this>");
        interfaceC3048a.mo12197N(388053246);
        if ((i15 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f160155d;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(388053246, i14, -1, "androidx.paging.compose.collectAsLazyPagingItems (LazyPagingItems.kt:264)");
        }
        interfaceC3048a.mo12197N(1157296644);
        boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC5604i);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C46343a(interfaceC5604i);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        C46343a<T> c46343a = (C46343a) objMo12199O;
        C90423g0.m167427g(c46343a, new a(coroutineContext, c46343a, null), interfaceC3048a, 72);
        C90423g0.m167427g(c46343a, new b(coroutineContext, c46343a, null), interfaceC3048a, 72);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return c46343a;
    }
}
