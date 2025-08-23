package fn2;

import bn2.ReviewsListData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d00.OverlayReviewsListQuery;
import du3.C23268a;
import f00.ProductReviews;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43179n0;
import p401l7.PagingState;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import vz2.AbstractC78634e;

/* compiled from: ReviewsPagingSource.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Bm\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J*\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010%\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020$2\u0006\u0010\u001f\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u001f\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b)\u0010*R$\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010-R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010.R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\"\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010,R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010,R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lfn2/b;", "Ll7/n0;", "", "Lf00/f0$a;", "Lkotlin/Function1;", "Lmd0/jx2;", "productIdentifierInput", "Lmd0/u40;", "context", "Lvz2/e;", "batching", "Luz2/n;", "sharedUIRepo", "Lbn2/a;", "", "updateReviewsData", "Lfn2/a;", "reviewListState", "Lkotlin/Function0;", "loadingMoreReviews", "<init>", "(Lkotlin/jvm/functions/Function1;Lmd0/u40;Lvz2/e;Luz2/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Ll7/o0;", "state", "getRefreshKey", "(Ll7/o0;)Ljava/lang/Integer;", "Ll7/n0$a;", Navigation.CAR_SEARCH_PARAMS, "Ll7/n0$b;", "load", "(Ll7/n0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "Lf00/f0$c;", "pagination", "", "reviewsReceived", "Lkotlin/Pair;", "b", "(ILf00/f0$c;Z)Lkotlin/Pair;", "Luz2/d;", "Ld00/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "Lmd0/u40;", "Lvz2/e;", "d", "Luz2/n;", "e", PhoneLaunchActivity.TAG, "g", "Lkotlin/jvm/functions/Function0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fn2.b */
/* loaded from: classes2.dex */
public final class C27659b extends AbstractC43179n0<Integer, ProductReviews.Detail> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Integer, ProductIdentifierInput> productIdentifierInput;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC78634e batching;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<ReviewsListData, Unit> updateReviewsData;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<AbstractC27658a, Unit> reviewListState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> loadingMoreReviews;

    /* compiled from: ReviewsPagingSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.data.paging.ReviewsPagingSource", m123675f = "ReviewsPagingSource.kt", m123676l = {102, 108}, m123677m = "getPagedData")
    /* renamed from: fn2.b$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f101959d;

        /* renamed from: f */
        public int f101961f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f101959d = obj;
            this.f101961f |= Integer.MIN_VALUE;
            return C27659b.this.m82235c(0, this);
        }
    }

    /* compiled from: ReviewsPagingSource.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Ld00/b$b;", "it", "", "<anonymous>", "(Luz2/d;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.data.paging.ReviewsPagingSource$getPagedData$response$1", m123675f = "ReviewsPagingSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fn2.b$b */
    public static final class b extends SuspendLambda implements Function2<AbstractC76863d<? extends OverlayReviewsListQuery.Data>, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f101962d;

        /* renamed from: e */
        public /* synthetic */ Object f101963e;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.f101963e = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends OverlayReviewsListQuery.Data> abstractC76863d, Continuation<? super Boolean> continuation) {
            return invoke2((AbstractC76863d<OverlayReviewsListQuery.Data>) abstractC76863d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f101962d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC76863d abstractC76863d = (AbstractC76863d) this.f101963e;
            return Boxing.m123669a((abstractC76863d instanceof AbstractC76863d.Success) || (abstractC76863d instanceof AbstractC76863d.Error));
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(AbstractC76863d<OverlayReviewsListQuery.Data> abstractC76863d, Continuation<? super Boolean> continuation) {
            return ((b) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewsPagingSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.data.paging.ReviewsPagingSource", m123675f = "ReviewsPagingSource.kt", m123676l = {52}, m123677m = "load")
    /* renamed from: fn2.b$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f101964d;

        /* renamed from: e */
        public int f101965e;

        /* renamed from: f */
        public /* synthetic */ Object f101966f;

        /* renamed from: h */
        public int f101968h;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f101966f = obj;
            this.f101968h |= Integer.MIN_VALUE;
            return C27659b.this.load(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C27659b(@NotNull Function1<? super Integer, ProductIdentifierInput> productIdentifierInput, @NotNull ContextInput context, @NotNull AbstractC78634e batching, @NotNull InterfaceC76873n sharedUIRepo, @NotNull Function1<? super ReviewsListData, Unit> updateReviewsData, @NotNull Function1<? super AbstractC27658a, Unit> reviewListState, @NotNull Function0<Unit> loadingMoreReviews) {
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(batching, "batching");
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(updateReviewsData, "updateReviewsData");
        Intrinsics.checkNotNullParameter(reviewListState, "reviewListState");
        Intrinsics.checkNotNullParameter(loadingMoreReviews, "loadingMoreReviews");
        this.productIdentifierInput = productIdentifierInput;
        this.context = context;
        this.batching = batching;
        this.sharedUIRepo = sharedUIRepo;
        this.updateReviewsData = updateReviewsData;
        this.reviewListState = reviewListState;
        this.loadingMoreReviews = loadingMoreReviews;
    }

    /* renamed from: b */
    public final Pair<Integer, Integer> m82234b(int page, ProductReviews.Pagination pagination, boolean reviewsReceived) {
        Integer numValueOf = (pagination == null || !reviewsReceived) ? null : Integer.valueOf(page + 1);
        int i14 = page - 1;
        return new Pair<>(numValueOf, i14 >= 0 ? Integer.valueOf(i14) : null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0089, code lost:
    
        if (r14 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m82235c(int r13, kotlin.coroutines.Continuation<? super uz2.AbstractC76863d<d00.OverlayReviewsListQuery.Data>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof fn2.C27659b.a
            if (r0 == 0) goto L13
            r0 = r14
            fn2.b$a r0 = (fn2.C27659b.a) r0
            int r1 = r0.f101961f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f101961f = r1
            goto L18
        L13:
            fn2.b$a r0 = new fn2.b$a
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f101959d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f101961f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r14)     // Catch: java.lang.Exception -> L8f
            goto L8c
        L2c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L34:
            kotlin.ResultKt.m122984b(r14)     // Catch: java.lang.Exception -> L8f
            goto L7b
        L38:
            kotlin.ResultKt.m122984b(r14)
            kotlin.jvm.functions.Function1<? super java.lang.Integer, md0.jx2> r14 = r12.productIdentifierInput
            java.lang.Integer r13 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r13)
            java.lang.Object r13 = r14.invoke(r13)
            md0.jx2 r13 = (md0.ProductIdentifierInput) r13
            if (r13 != 0) goto L5a
            uz2.d$a r5 = new uz2.d$a
            java.lang.Throwable r7 = new java.lang.Throwable
            r7.<init>()
            r10 = 12
            r11 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r5
        L5a:
            uz2.n r14 = r12.sharedUIRepo     // Catch: java.lang.Exception -> L8f
            d00.b r2 = new d00.b     // Catch: java.lang.Exception -> L8f
            md0.u40 r5 = r12.context     // Catch: java.lang.Exception -> L8f
            r2.<init>(r13, r5)     // Catch: java.lang.Exception -> L8f
            uz2.j$a r13 = new uz2.j$a     // Catch: java.lang.Exception -> L8f
            r13.<init>()     // Catch: java.lang.Exception -> L8f
            vz2.e r12 = r12.batching     // Catch: java.lang.Exception -> L8f
            uz2.j$a r12 = r13.m240780b(r12)     // Catch: java.lang.Exception -> L8f
            uz2.j r12 = r12.m240781c()     // Catch: java.lang.Exception -> L8f
            r0.f101961f = r4     // Catch: java.lang.Exception -> L8f
            java.lang.Object r14 = r14.mo240795a(r2, r12, r0)     // Catch: java.lang.Exception -> L8f
            if (r14 != r1) goto L7b
            goto L8b
        L7b:
            aw3.i r14 = (aw3.InterfaceC5604i) r14     // Catch: java.lang.Exception -> L8f
            fn2.b$b r12 = new fn2.b$b     // Catch: java.lang.Exception -> L8f
            r13 = 0
            r12.<init>(r13)     // Catch: java.lang.Exception -> L8f
            r0.f101961f = r3     // Catch: java.lang.Exception -> L8f
            java.lang.Object r14 = aw3.C5608k.m25654E(r14, r12, r0)     // Catch: java.lang.Exception -> L8f
            if (r14 != r1) goto L8c
        L8b:
            return r1
        L8c:
            uz2.d r14 = (uz2.AbstractC76863d) r14     // Catch: java.lang.Exception -> L8f
            return r14
        L8f:
            r0 = move-exception
            r12 = r0
            r2 = r12
            uz2.d$a r0 = new uz2.d$a
            r5 = 12
            r6 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fn2.C27659b.m82235c(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0080 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:34:0x007a, B:36:0x0080, B:38:0x008f, B:40:0x0095, B:42:0x009b, B:44:0x00a1, B:47:0x00a9, B:49:0x00af, B:52:0x00b7, B:54:0x00bd, B:55:0x00c1, B:57:0x00c9, B:59:0x00cf, B:61:0x00d5, B:63:0x0102, B:65:0x010d, B:67:0x0119, B:66:0x0114, B:19:0x0041, B:21:0x0049, B:26:0x0057, B:27:0x005c, B:29:0x0065, B:31:0x006a, B:30:0x0068), top: B:71:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010d A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:34:0x007a, B:36:0x0080, B:38:0x008f, B:40:0x0095, B:42:0x009b, B:44:0x00a1, B:47:0x00a9, B:49:0x00af, B:52:0x00b7, B:54:0x00bd, B:55:0x00c1, B:57:0x00c9, B:59:0x00cf, B:61:0x00d5, B:63:0x0102, B:65:0x010d, B:67:0x0119, B:66:0x0114, B:19:0x0041, B:21:0x0049, B:26:0x0057, B:27:0x005c, B:29:0x0065, B:31:0x006a, B:30:0x0068), top: B:71:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:34:0x007a, B:36:0x0080, B:38:0x008f, B:40:0x0095, B:42:0x009b, B:44:0x00a1, B:47:0x00a9, B:49:0x00af, B:52:0x00b7, B:54:0x00bd, B:55:0x00c1, B:57:0x00c9, B:59:0x00cf, B:61:0x00d5, B:63:0x0102, B:65:0x010d, B:67:0x0119, B:66:0x0114, B:19:0x0041, B:21:0x0049, B:26:0x0057, B:27:0x005c, B:29:0x0065, B:31:0x006a, B:30:0x0068), top: B:71:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // p401l7.AbstractC43179n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object load(@org.jetbrains.annotations.NotNull p401l7.AbstractC43179n0.a<java.lang.Integer> r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p401l7.AbstractC43179n0.b<java.lang.Integer, f00.ProductReviews.Detail>> r11) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fn2.C27659b.load(l7.n0$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p401l7.AbstractC43179n0
    public Integer getRefreshKey(@NotNull PagingState<Integer, ProductReviews.Detail> state) {
        Integer numM136295n;
        int iIntValue;
        Integer numM136296o;
        Intrinsics.checkNotNullParameter(state, "state");
        Integer anchorPosition = state.getAnchorPosition();
        if (anchorPosition != null) {
            AbstractC43179n0.b.C89925b<Integer, ProductReviews.Detail> c89925bM136312b = state.m136312b(anchorPosition.intValue());
            if (c89925bM136312b != null && (numM136296o = c89925bM136312b.m136296o()) != null) {
                iIntValue = numM136296o.intValue() + 1;
            } else if (c89925bM136312b != null && (numM136295n = c89925bM136312b.m136295n()) != null) {
                iIntValue = numM136295n.intValue() - 1;
            }
            return Integer.valueOf(iIntValue);
        }
        return null;
    }
}
