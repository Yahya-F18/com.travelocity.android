package pi1;

import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PaginationInput;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43179n0;
import p401l7.PagingState;
import qi1.C62439c;
import ri1.LXReviewsListData;
import ri1.ReviewItem;
import sk.ActivityReviewsCommentQuery;
import uz2.InterfaceC76873n;

/* compiled from: LXReviewsPagingSource.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lpi1/b;", "Ll7/n0;", "", "Lri1/e;", "Luz2/n;", "sharedUIRepo", "Lsk/h;", "reviewsListQuery", "Lqi1/c;", "mapper", "<init>", "(Luz2/n;Lsk/h;Lqi1/c;)V", "Ll7/o0;", "state", "getRefreshKey", "(Ll7/o0;)Ljava/lang/Integer;", "Ll7/n0$a;", Navigation.CAR_SEARCH_PARAMS, "Ll7/n0$b;", "load", "(Ll7/n0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageNumber", "b", "(I)Lsk/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luz2/n;", "Lsk/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lqi1/c;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pi1.b */
/* loaded from: classes18.dex */
public final class C60265b extends AbstractC43179n0<Integer, ReviewItem> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ActivityReviewsCommentQuery reviewsListQuery;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C62439c mapper;

    /* compiled from: LXReviewsPagingSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.reviews.data.LXReviewsPagingSource", m123675f = "LXReviewsPagingSource.kt", m123676l = {31, 31}, m123677m = "load")
    /* renamed from: pi1.b$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public int f239554d;

        /* renamed from: e */
        public Object f239555e;

        /* renamed from: f */
        public /* synthetic */ Object f239556f;

        /* renamed from: h */
        public int f239558h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f239556f = obj;
            this.f239558h |= Integer.MIN_VALUE;
            return C60265b.this.load(null, this);
        }
    }

    public C60265b(@NotNull InterfaceC76873n sharedUIRepo, @NotNull ActivityReviewsCommentQuery reviewsListQuery, @NotNull C62439c mapper) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(reviewsListQuery, "reviewsListQuery");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.sharedUIRepo = sharedUIRepo;
        this.reviewsListQuery = reviewsListQuery;
        this.mapper = mapper;
    }

    /* renamed from: c */
    public static final LXReviewsListData m188166c(C60265b c60265b, ActivityReviewsCommentQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c60265b.mapper.mo28671a(it);
    }

    /* renamed from: b */
    public final ActivityReviewsCommentQuery m188167b(int pageNumber) {
        ActivityReviewsCommentQuery activityReviewsCommentQuery = this.reviewsListQuery;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return ActivityReviewsCommentQuery.m215455b(activityReviewsCommentQuery, null, null, companion.m146518b(new PaginationInput(companion.m146518b(10), companion.m146518b(Integer.valueOf(pageNumber)))), null, null, 27, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // p401l7.AbstractC43179n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object load(@org.jetbrains.annotations.NotNull p401l7.AbstractC43179n0.a<java.lang.Integer> r17, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p401l7.AbstractC43179n0.b<java.lang.Integer, ri1.ReviewItem>> r18) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pi1.C60265b.load(l7.n0$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p401l7.AbstractC43179n0
    public Integer getRefreshKey(@NotNull PagingState<Integer, ReviewItem> state) {
        Integer numM136295n;
        int iIntValue;
        Integer numM136296o;
        Intrinsics.checkNotNullParameter(state, "state");
        Integer anchorPosition = state.getAnchorPosition();
        if (anchorPosition != null) {
            AbstractC43179n0.b.C89925b<Integer, ReviewItem> c89925bM136312b = state.m136312b(anchorPosition.intValue());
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
