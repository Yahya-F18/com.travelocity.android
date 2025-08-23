package p401l7;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43159d0;
import xv3.C84086k;
import xv3.EnumC84111q0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.EnumC88742a;

/* compiled from: CachedPageEventFlow.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR#\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Ll7/b;", "", "T", "Law3/i;", "Ll7/d0;", "src", "Lxv3/o0;", "scope", "<init>", "(Law3/i;Lxv3/o0;)V", "", "e", "()V", "Ll7/d0$b;", PhoneLaunchActivity.TAG, "()Ll7/d0$b;", "Ll7/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/k;", "pageController", "Law3/d0;", "Lkotlin/collections/IndexedValue;", "b", "Law3/d0;", "mutableSharedSrc", "Law3/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Law3/i0;", "sharedForDownstream", "Lxv3/b2;", "d", "Lxv3/b2;", "job", "Law3/i;", "g", "()Law3/i;", "downstreamFlow", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.b */
/* loaded from: classes12.dex */
public final class C43154b<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C43172k<T> pageController;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<IndexedValue<AbstractC43159d0<T>>> mutableSharedSrc;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<IndexedValue<AbstractC43159d0<T>>> sharedForDownstream;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84046b2 job;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<AbstractC43159d0<T>> downstreamFlow;

    /* compiled from: CachedPageEventFlow.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "T", "Law3/j;", "Ll7/d0;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", m123675f = "CachedPageEventFlow.kt", m123676l = {103}, m123677m = "invokeSuspend")
    /* renamed from: l7.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC43159d0<T>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172149d;

        /* renamed from: e */
        public /* synthetic */ Object f172150e;

        /* renamed from: f */
        public final /* synthetic */ C43154b<T> f172151f;

        /* compiled from: CachedPageEventFlow.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "T", "Lkotlin/collections/IndexedValue;", "Ll7/d0;", "it", "", "<anonymous>", "(Lkotlin/collections/IndexedValue;)Z"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$1", m123675f = "CachedPageEventFlow.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: l7.b$a$a, reason: collision with other inner class name */
        public static final class C89902a extends SuspendLambda implements Function2<IndexedValue<? extends AbstractC43159d0<T>>, Continuation<? super Boolean>, Object> {

            /* renamed from: d */
            public int f172152d;

            /* renamed from: e */
            public /* synthetic */ Object f172153e;

            public C89902a(Continuation<? super C89902a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                C89902a c89902a = new C89902a(continuation);
                c89902a.f172153e = obj;
                return c89902a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f172152d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Boxing.m123669a(((IndexedValue) this.f172153e) != null);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(IndexedValue<? extends AbstractC43159d0<T>> indexedValue, Continuation<? super Boolean> continuation) {
                return ((C89902a) create(indexedValue, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: CachedPageEventFlow.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "T", "Lkotlin/collections/IndexedValue;", "Ll7/d0;", "indexedValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: l7.b$a$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.IntRef f172154d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC5606j<AbstractC43159d0<T>> f172155e;

            /* compiled from: CachedPageEventFlow.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$2", m123675f = "CachedPageEventFlow.kt", m123676l = {106}, m123677m = "emit")
            /* renamed from: l7.b$a$b$a, reason: collision with other inner class name */
            public static final class C89903a extends ContinuationImpl {

                /* renamed from: d */
                public Object f172156d;

                /* renamed from: e */
                public Object f172157e;

                /* renamed from: f */
                public /* synthetic */ Object f172158f;

                /* renamed from: g */
                public final /* synthetic */ b<T> f172159g;

                /* renamed from: h */
                public int f172160h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89903a(b<? super T> bVar, Continuation<? super C89903a> continuation) {
                    super(continuation);
                    this.f172159g = bVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f172158f = obj;
                    this.f172160h |= Integer.MIN_VALUE;
                    return this.f172159g.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b(Ref.IntRef intRef, InterfaceC5606j<? super AbstractC43159d0<T>> interfaceC5606j) {
                this.f172154d = intRef;
                this.f172155e = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(kotlin.collections.IndexedValue<? extends p401l7.AbstractC43159d0<T>> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof p401l7.C43154b.a.b.C89903a
                    if (r0 == 0) goto L13
                    r0 = r6
                    l7.b$a$b$a r0 = (p401l7.C43154b.a.b.C89903a) r0
                    int r1 = r0.f172160h
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f172160h = r1
                    goto L18
                L13:
                    l7.b$a$b$a r0 = new l7.b$a$b$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f172158f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f172160h
                    r3 = 1
                    if (r2 == 0) goto L3a
                    if (r2 != r3) goto L32
                    java.lang.Object r4 = r0.f172157e
                    r5 = r4
                    kotlin.collections.IndexedValue r5 = (kotlin.collections.IndexedValue) r5
                    java.lang.Object r4 = r0.f172156d
                    l7.b$a$b r4 = (p401l7.C43154b.a.b) r4
                    kotlin.ResultKt.m122984b(r6)
                    goto L5d
                L32:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L3a:
                    kotlin.ResultKt.m122984b(r6)
                    kotlin.jvm.internal.Intrinsics.m123812g(r5)
                    int r6 = r5.m123384c()
                    kotlin.jvm.internal.Ref$IntRef r2 = r4.f172154d
                    int r2 = r2.f160326d
                    if (r6 <= r2) goto L65
                    aw3.j<l7.d0<T>> r6 = r4.f172155e
                    java.lang.Object r2 = r5.m123385d()
                    r0.f172156d = r4
                    r0.f172157e = r5
                    r0.f172160h = r3
                    java.lang.Object r6 = r6.emit(r2, r0)
                    if (r6 != r1) goto L5d
                    return r1
                L5d:
                    kotlin.jvm.internal.Ref$IntRef r4 = r4.f172154d
                    int r5 = r5.m123384c()
                    r4.f160326d = r5
                L65:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: p401l7.C43154b.a.b.emit(kotlin.collections.IndexedValue, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C43154b<T> c43154b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f172151f = c43154b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f172151f, continuation);
            aVar.f172150e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super AbstractC43159d0<T>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172149d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f172150e;
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.f160326d = Integer.MIN_VALUE;
                InterfaceC5604i interfaceC5604iM25687f0 = C5608k.m25687f0(this.f172151f.sharedForDownstream, new C89902a(null));
                b bVar = new b(intRef, interfaceC5606j);
                this.f172149d = 1;
                if (interfaceC5604iM25687f0.collect(bVar, this) == objM68194g) {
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

    /* compiled from: CachedPageEventFlow.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.CachedPageEventFlow$job$1", m123675f = "CachedPageEventFlow.kt", m123676l = {77}, m123677m = "invokeSuspend")
    /* renamed from: l7.b$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172161d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5604i<AbstractC43159d0<T>> f172162e;

        /* renamed from: f */
        public final /* synthetic */ C43154b<T> f172163f;

        /* compiled from: CachedPageEventFlow.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "T", "Lkotlin/collections/IndexedValue;", "Ll7/d0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: l7.b$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C43154b<T> f172164d;

            /* compiled from: CachedPageEventFlow.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.paging.CachedPageEventFlow$job$1$1", m123675f = "CachedPageEventFlow.kt", m123676l = {78, 79}, m123677m = "emit")
            /* renamed from: l7.b$b$a$a, reason: collision with other inner class name */
            public static final class C89904a extends ContinuationImpl {

                /* renamed from: d */
                public Object f172165d;

                /* renamed from: e */
                public Object f172166e;

                /* renamed from: f */
                public /* synthetic */ Object f172167f;

                /* renamed from: g */
                public final /* synthetic */ a<T> f172168g;

                /* renamed from: h */
                public int f172169h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89904a(a<? super T> aVar, Continuation<? super C89904a> continuation) {
                    super(continuation);
                    this.f172168g = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f172167f = obj;
                    this.f172169h |= Integer.MIN_VALUE;
                    return this.f172168g.emit(null, this);
                }
            }

            public a(C43154b<T> c43154b) {
                this.f172164d = c43154b;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
            
                if (r5.m136237c(r6, r0) == r1) goto L21;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(@org.jetbrains.annotations.NotNull kotlin.collections.IndexedValue<? extends p401l7.AbstractC43159d0<T>> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof p401l7.C43154b.b.a.C89904a
                    if (r0 == 0) goto L13
                    r0 = r7
                    l7.b$b$a$a r0 = (p401l7.C43154b.b.a.C89904a) r0
                    int r1 = r0.f172169h
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f172169h = r1
                    goto L18
                L13:
                    l7.b$b$a$a r0 = new l7.b$b$a$a
                    r0.<init>(r5, r7)
                L18:
                    java.lang.Object r7 = r0.f172167f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f172169h
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L41
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.m122984b(r7)
                    goto L6b
                L2c:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L34:
                    java.lang.Object r5 = r0.f172166e
                    r6 = r5
                    kotlin.collections.IndexedValue r6 = (kotlin.collections.IndexedValue) r6
                    java.lang.Object r5 = r0.f172165d
                    l7.b$b$a r5 = (p401l7.C43154b.b.a) r5
                    kotlin.ResultKt.m122984b(r7)
                    goto L57
                L41:
                    kotlin.ResultKt.m122984b(r7)
                    l7.b<T> r7 = r5.f172164d
                    aw3.d0 r7 = p401l7.C43154b.m136068b(r7)
                    r0.f172165d = r5
                    r0.f172166e = r6
                    r0.f172169h = r4
                    java.lang.Object r7 = r7.emit(r6, r0)
                    if (r7 != r1) goto L57
                    goto L6a
                L57:
                    l7.b<T> r5 = r5.f172164d
                    l7.k r5 = p401l7.C43154b.m136069c(r5)
                    r7 = 0
                    r0.f172165d = r7
                    r0.f172166e = r7
                    r0.f172169h = r3
                    java.lang.Object r5 = r5.m136237c(r6, r0)
                    if (r5 != r1) goto L6b
                L6a:
                    return r1
                L6b:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: p401l7.C43154b.b.a.emit(kotlin.collections.IndexedValue, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC5604i<? extends AbstractC43159d0<T>> interfaceC5604i, C43154b<T> c43154b, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f172162e = interfaceC5604i;
            this.f172163f = c43154b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f172162e, this.f172163f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172161d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25699l0 = C5608k.m25699l0(this.f172162e);
                a aVar = new a(this.f172163f);
                this.f172161d = 1;
                if (interfaceC5604iM25699l0.collect(aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CachedPageEventFlow.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, m122960d2 = {"<anonymous>", "", "T", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.b$c */
    public static final class c extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C43154b<T> f172170d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C43154b<T> c43154b) {
            super(1);
            this.f172170d = c43154b;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            this.f172170d.mutableSharedSrc.mo25601h(null);
        }
    }

    /* compiled from: CachedPageEventFlow.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00030\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "T", "Law3/j;", "Lkotlin/collections/IndexedValue;", "Ll7/d0;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.CachedPageEventFlow$sharedForDownstream$1", m123675f = "CachedPageEventFlow.kt", m123676l = {Constants.MERCH_WEB_VIEW_REQUEST_CODE, 68}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l7.b$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC5606j<? super IndexedValue<? extends AbstractC43159d0<T>>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f172171d;

        /* renamed from: e */
        public int f172172e;

        /* renamed from: f */
        public /* synthetic */ Object f172173f;

        /* renamed from: g */
        public final /* synthetic */ C43154b<T> f172174g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C43154b<T> c43154b, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f172174g = c43154b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.f172174g, continuation);
            dVar.f172173f = obj;
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super IndexedValue<? extends AbstractC43159d0<T>>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
        
            if (r5 == r0) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f172172e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r4.f172171d
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r4.f172173f
                aw3.j r3 = (aw3.InterfaceC5606j) r3
                kotlin.ResultKt.m122984b(r5)
                goto L56
            L1a:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L22:
                java.lang.Object r1 = r4.f172173f
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r5)
                goto L43
            L2a:
                kotlin.ResultKt.m122984b(r5)
                java.lang.Object r5 = r4.f172173f
                r1 = r5
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                l7.b<T> r5 = r4.f172174g
                l7.k r5 = p401l7.C43154b.m136069c(r5)
                r4.f172173f = r1
                r4.f172172e = r3
                java.lang.Object r5 = r5.m136236b(r4)
                if (r5 != r0) goto L43
                goto L6e
            L43:
                java.util.List r5 = (java.util.List) r5
                l7.b<T> r3 = r4.f172174g
                xv3.b2 r3 = p401l7.C43154b.m136067a(r3)
                r3.start()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.Iterator r5 = r5.iterator()
                r3 = r1
                r1 = r5
            L56:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L6f
                java.lang.Object r5 = r1.next()
                kotlin.collections.IndexedValue r5 = (kotlin.collections.IndexedValue) r5
                r4.f172173f = r3
                r4.f172171d = r1
                r4.f172172e = r2
                java.lang.Object r5 = r3.emit(r5, r4)
                if (r5 != r0) goto L56
            L6e:
                return r0
            L6f:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p401l7.C43154b.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C43154b(@NotNull InterfaceC5604i<? extends AbstractC43159d0<T>> src, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.pageController = new C43172k<>();
        InterfaceC5595d0<IndexedValue<AbstractC43159d0<T>>> interfaceC5595d0M25714a = C5609k0.m25714a(1, Integer.MAX_VALUE, EnumC88742a.f367004d);
        this.mutableSharedSrc = interfaceC5595d0M25714a;
        this.sharedForDownstream = C5608k.m25672W(interfaceC5595d0M25714a, new d(this, null));
        InterfaceC84046b2 interfaceC84046b2M264625d = C84086k.m264625d(scope, null, EnumC84111q0.f346804e, new b(src, this, null), 1, null);
        interfaceC84046b2M264625d.mo264438x(new c(this));
        this.job = interfaceC84046b2M264625d;
        this.downstreamFlow = C5608k.m25659J(new a(this, null));
    }

    /* renamed from: e */
    public final void m136071e() {
        InterfaceC84046b2.a.m264439a(this.job, null, 1, null);
    }

    /* renamed from: f */
    public final AbstractC43159d0.b<T> m136072f() {
        return this.pageController.m136235a();
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC5604i<AbstractC43159d0<T>> m136073g() {
        return this.downstreamFlow;
    }
}
