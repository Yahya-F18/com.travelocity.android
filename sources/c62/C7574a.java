package c62;

import a62.AbstractC0300e;
import a62.AbstractC0302g;
import a62.FlightListingsPagingConfig;
import a62.InterfaceC0299d;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import b62.C6108a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import h62.FlightListingsQueryInputs;
import java.util.List;
import kotlin.C7166j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tr.LoadingListingResultFragment;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: GetLoadedListingQueryUseCase.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0086B¢\u0006\u0004\b\u0011\u0010\u0012JB\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lc62/a;", "", "La62/d;", "loadedRepo", "<init>", "(La62/d;)V", "Lh62/c;", "queryInputs", "", "Ltr/k$c;", "paginationConfig", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Law3/i;", "La62/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lh62/c;Ljava/util/List;Lwz2/a;Luz2/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La62/j;", "pagingConfig", "", "totalSlices", "La62/g;", "b", "(Lh62/c;La62/j;ILwz2/a;Luz2/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La62/d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c62.a */
/* loaded from: classes19.dex */
public final class C7574a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0299d loadedRepo;

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c62.a$a */
    public static final class a implements InterfaceC5604i<AbstractC0302g> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f38959d;

        /* renamed from: e */
        public final /* synthetic */ int f38960e;

        /* renamed from: f */
        public final /* synthetic */ FlightListingsPagingConfig f38961f;

        /* renamed from: g */
        public final /* synthetic */ FlightListingsQueryInputs f38962g;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: c62.a$a$a, reason: collision with other inner class name */
        public static final class C89344a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f38963d;

            /* renamed from: e */
            public final /* synthetic */ int f38964e;

            /* renamed from: f */
            public final /* synthetic */ FlightListingsPagingConfig f38965f;

            /* renamed from: g */
            public final /* synthetic */ FlightListingsQueryInputs f38966g;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.domain.usecases.GetLoadedListingQueryUseCase$getSliceQuery$$inlined$map$1$2", m123675f = "GetLoadedListingQueryUseCase.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: c62.a$a$a$a, reason: collision with other inner class name */
            public static final class C89345a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f38967d;

                /* renamed from: e */
                public int f38968e;

                public C89345a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f38967d = obj;
                    this.f38968e |= Integer.MIN_VALUE;
                    return C89344a.this.emit(null, this);
                }
            }

            public C89344a(InterfaceC5606j interfaceC5606j, int i14, FlightListingsPagingConfig flightListingsPagingConfig, FlightListingsQueryInputs flightListingsQueryInputs) {
                this.f38963d = interfaceC5606j;
                this.f38964e = i14;
                this.f38965f = flightListingsPagingConfig;
                this.f38966g = flightListingsQueryInputs;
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
                    boolean r0 = r12 instanceof c62.C7574a.a.C89344a.C89345a
                    if (r0 == 0) goto L13
                    r0 = r12
                    c62.a$a$a$a r0 = (c62.C7574a.a.C89344a.C89345a) r0
                    int r1 = r0.f38968e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f38968e = r1
                    goto L18
                L13:
                    c62.a$a$a$a r0 = new c62.a$a$a$a
                    r0.<init>(r12)
                L18:
                    java.lang.Object r12 = r0.f38967d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f38968e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r12)
                    goto L98
                L29:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L31:
                    kotlin.ResultKt.m122984b(r12)
                    aw3.j r12 = r10.f38963d
                    uz2.d r11 = (uz2.AbstractC76863d) r11
                    a62.c r9 = new a62.c
                    int r2 = r10.f38964e
                    a62.j r4 = r10.f38965f
                    r9.<init>(r2, r4)
                    boolean r2 = r11 instanceof uz2.AbstractC76863d.Loading
                    if (r2 == 0) goto L51
                    a62.g$b r11 = new a62.g$b
                    h62.c r10 = r10.f38966g
                    int r10 = r10.getLegNumber()
                    r11.<init>(r10)
                    goto L8f
                L51:
                    boolean r2 = r11 instanceof uz2.AbstractC76863d.Success
                    if (r2 == 0) goto L6e
                    a62.g$c r2 = new a62.g$c
                    h62.c r10 = r10.f38966g
                    int r10 = r10.getLegNumber()
                    uz2.d$c r11 = (uz2.AbstractC76863d.Success) r11
                    java.lang.Object r4 = r11.mo240752a()
                    rr.a$b r4 = (p584rr.FlightListingsLoadedQuery.Data) r4
                    java.util.Map r11 = r11.mo240753b()
                    r2.<init>(r10, r4, r11, r9)
                    r11 = r2
                    goto L8f
                L6e:
                    boolean r2 = r11 instanceof uz2.AbstractC76863d.Error
                    if (r2 == 0) goto L9b
                    h62.c r10 = r10.f38966g
                    int r5 = r10.getLegNumber()
                    uz2.d$a r11 = (uz2.AbstractC76863d.Error) r11
                    java.util.List r8 = r11.m240754c()
                    java.util.Map r7 = r11.mo240753b()
                    java.lang.Object r10 = r11.mo240752a()
                    r6 = r10
                    rr.a$b r6 = (p584rr.FlightListingsLoadedQuery.Data) r6
                    a62.g$a r4 = new a62.g$a
                    r4.<init>(r5, r6, r7, r8, r9)
                    r11 = r4
                L8f:
                    r0.f38968e = r3
                    java.lang.Object r10 = r12.emit(r11, r0)
                    if (r10 != r1) goto L98
                    return r1
                L98:
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    return r10
                L9b:
                    kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
                    r10.<init>()
                    throw r10
                */
                throw new UnsupportedOperationException("Method not decompiled: c62.C7574a.a.C89344a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i, int i14, FlightListingsPagingConfig flightListingsPagingConfig, FlightListingsQueryInputs flightListingsQueryInputs) {
            this.f38959d = interfaceC5604i;
            this.f38960e = i14;
            this.f38961f = flightListingsPagingConfig;
            this.f38962g = flightListingsQueryInputs;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC0302g> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f38959d.collect(new C89344a(interfaceC5606j, this.f38960e, this.f38961f, this.f38962g), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: GetLoadedListingQueryUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.domain.usecases.GetLoadedListingQueryUseCase", m123675f = "GetLoadedListingQueryUseCase.kt", m123676l = {118}, m123677m = "getSliceQuery")
    /* renamed from: c62.a$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f38970d;

        /* renamed from: e */
        public Object f38971e;

        /* renamed from: f */
        public int f38972f;

        /* renamed from: g */
        public /* synthetic */ Object f38973g;

        /* renamed from: i */
        public int f38975i;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38973g = obj;
            this.f38975i |= Integer.MIN_VALUE;
            return C7574a.this.m31593b(null, null, 0, null, null, this);
        }
    }

    /* compiled from: GetLoadedListingQueryUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "La62/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.domain.usecases.GetLoadedListingQueryUseCase$invoke$2", m123675f = "GetLoadedListingQueryUseCase.kt", m123676l = {50, 68, 79, 103}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: c62.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC0300e>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f38976d;

        /* renamed from: e */
        public Object f38977e;

        /* renamed from: f */
        public Object f38978f;

        /* renamed from: g */
        public Object f38979g;

        /* renamed from: h */
        public Object f38980h;

        /* renamed from: i */
        public Object f38981i;

        /* renamed from: j */
        public Object f38982j;

        /* renamed from: k */
        public int f38983k;

        /* renamed from: l */
        public int f38984l;

        /* renamed from: m */
        public /* synthetic */ Object f38985m;

        /* renamed from: n */
        public final /* synthetic */ FlightListingsQueryInputs f38986n;

        /* renamed from: o */
        public final /* synthetic */ List<LoadingListingResultFragment.PaginationConfig> f38987o;

        /* renamed from: p */
        public final /* synthetic */ C7574a f38988p;

        /* renamed from: q */
        public final /* synthetic */ EnumC81214a f38989q;

        /* renamed from: r */
        public final /* synthetic */ EnumC76865f f38990r;

        /* compiled from: GetLoadedListingQueryUseCase.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: c62.a$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC0300e> f38991d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC5606j<? super AbstractC0300e> interfaceC5606j) {
                this.f38991d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC0300e abstractC0300e, Continuation<? super Unit> continuation) {
                if (abstractC0300e instanceof AbstractC0300e.Loading) {
                    return Unit.f159932a;
                }
                Object objEmit = this.f38991d.emit(abstractC0300e, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: c62.a$c$b */
        public static final class b implements InterfaceC5604i<AbstractC0300e> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i[] f38992d;

            /* renamed from: e */
            public final /* synthetic */ FlightListingsQueryInputs f38993e;

            /* renamed from: f */
            public final /* synthetic */ List f38994f;

            /* compiled from: Zip.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: c62.a$c$b$a */
            public static final class a implements Function0<AbstractC0302g[]> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5604i[] f38995d;

                public a(InterfaceC5604i[] interfaceC5604iArr) {
                    this.f38995d = interfaceC5604iArr;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final AbstractC0302g[] invoke() {
                    return new AbstractC0302g[this.f38995d.length];
                }
            }

            /* compiled from: Zip.kt */
            @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"R", "T", "Law3/j;", "", "it", "", "<anonymous>", "(Law3/j;Lkotlin/Array;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.domain.usecases.GetLoadedListingQueryUseCase$invoke$2$invokeSuspend$$inlined$combine$1$3", m123675f = "GetLoadedListingQueryUseCase.kt", m123676l = {288}, m123677m = "invokeSuspend")
            @SourceDebugExtension
            /* renamed from: c62.a$c$b$b, reason: collision with other inner class name */
            public static final class C89346b extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC0300e>, AbstractC0302g[], Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f38996d;

                /* renamed from: e */
                public /* synthetic */ Object f38997e;

                /* renamed from: f */
                public /* synthetic */ Object f38998f;

                /* renamed from: g */
                public final /* synthetic */ FlightListingsQueryInputs f38999g;

                /* renamed from: h */
                public final /* synthetic */ List f39000h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89346b(Continuation continuation, FlightListingsQueryInputs flightListingsQueryInputs, List list) {
                    super(3, continuation);
                    this.f38999g = flightListingsQueryInputs;
                    this.f39000h = list;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(InterfaceC5606j<? super AbstractC0300e> interfaceC5606j, AbstractC0302g[] abstractC0302gArr, Continuation<? super Unit> continuation) {
                    C89346b c89346b = new C89346b(continuation, this.f38999g, this.f39000h);
                    c89346b.f38997e = interfaceC5606j;
                    c89346b.f38998f = abstractC0302gArr;
                    return c89346b.invokeSuspend(Unit.f159932a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f38996d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f38997e;
                        AbstractC0302g[] abstractC0302gArr = (AbstractC0302g[]) ((Object[]) this.f38998f);
                        C6108a c6108a = C6108a.f31956a;
                        int legNumber = this.f38999g.getLegNumber();
                        List list = this.f39000h;
                        Integer num = null;
                        Integer numM123672d = list != null ? Boxing.m123672d(list.size()) : null;
                        if (numM123672d != null && numM123672d.intValue() > 0) {
                            num = numM123672d;
                        }
                        AbstractC0300e abstractC0300eM27093b = c6108a.m27093b(legNumber, abstractC0302gArr, num != null ? num.intValue() : 1);
                        this.f38996d = 1;
                        if (interfaceC5606j.emit(abstractC0300eM27093b, this) == objM68194g) {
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

            public b(InterfaceC5604i[] interfaceC5604iArr, FlightListingsQueryInputs flightListingsQueryInputs, List list) {
                this.f38992d = interfaceC5604iArr;
                this.f38993e = flightListingsQueryInputs;
                this.f38994f = list;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC0300e> interfaceC5606j, Continuation continuation) {
                InterfaceC5604i[] interfaceC5604iArr = this.f38992d;
                Object objM30397a = C7166j.m30397a(interfaceC5606j, interfaceC5604iArr, new a(interfaceC5604iArr), new C89346b(null, this.f38993e, this.f38994f), continuation);
                return objM30397a == C23268a.m68194g() ? objM30397a : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FlightListingsQueryInputs flightListingsQueryInputs, List<LoadingListingResultFragment.PaginationConfig> list, C7574a c7574a, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f38986n = flightListingsQueryInputs;
            this.f38987o = list;
            this.f38988p = c7574a;
            this.f38989q = enumC81214a;
            this.f38990r = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f38986n, this.f38987o, this.f38988p, this.f38989q, this.f38990r, continuation);
            cVar.f38985m = obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super AbstractC0300e> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0116, code lost:
        
            if (r2 == r7) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0187, code lost:
        
            if (r3.collect(r0, r17) == r7) goto L40;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0150 A[PHI: r14 r15
  0x0150: PHI (r14v3 java.util.ArrayList) = (r14v1 java.util.ArrayList), (r14v5 java.util.ArrayList) binds: [B:25:0x00bf, B:37:0x0147] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r15v3 aw3.j) = (r15v1 aw3.j), (r15v4 aw3.j) binds: [B:25:0x00bf, B:37:0x0147] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Type inference failed for: r0v24, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r13v6, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r1v16, types: [java.util.List] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0116 -> B:32:0x011a). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instructions count: 397
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: c62.C7574a.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C7574a(@NotNull InterfaceC0299d loadedRepo) {
        Intrinsics.checkNotNullParameter(loadedRepo, "loadedRepo");
        this.loadedRepo = loadedRepo;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m31593b(h62.FlightListingsQueryInputs r5, a62.FlightListingsPagingConfig r6, int r7, wz2.EnumC81214a r8, uz2.EnumC76865f r9, kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends a62.AbstractC0302g>> r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof c62.C7574a.b
            if (r0 == 0) goto L13
            r0 = r10
            c62.a$b r0 = (c62.C7574a.b) r0
            int r1 = r0.f38975i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38975i = r1
            goto L18
        L13:
            c62.a$b r0 = new c62.a$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f38973g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f38975i
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            int r7 = r0.f38972f
            java.lang.Object r4 = r0.f38971e
            r6 = r4
            a62.j r6 = (a62.FlightListingsPagingConfig) r6
            java.lang.Object r4 = r0.f38970d
            r5 = r4
            h62.c r5 = (h62.FlightListingsQueryInputs) r5
            kotlin.ResultKt.m122984b(r10)
            goto L56
        L35:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3d:
            kotlin.ResultKt.m122984b(r10)
            a62.d r4 = r4.loadedRepo
            h62.b r10 = new h62.b
            r10.<init>(r5, r6)
            r0.f38970d = r5
            r0.f38971e = r6
            r0.f38972f = r7
            r0.f38975i = r3
            java.lang.Object r10 = r4.mo855a(r10, r8, r9, r0)
            if (r10 != r1) goto L56
            return r1
        L56:
            aw3.i r10 = (aw3.InterfaceC5604i) r10
            c62.a$a r4 = new c62.a$a
            r4.<init>(r10, r7, r6, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: c62.C7574a.m31593b(h62.c, a62.j, int, wz2.a, uz2.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final Object m31594c(@NotNull FlightListingsQueryInputs flightListingsQueryInputs, List<LoadingListingResultFragment.PaginationConfig> list, @NotNull EnumC81214a enumC81214a, @NotNull EnumC76865f enumC76865f, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC0300e>> continuation) {
        return C5608k.m25659J(new c(flightListingsQueryInputs, list, this, enumC81214a, enumC76865f, null));
    }
}
