package dj1;

import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ej1.C24952a;
import fj1.ActivityListTile;
import fj1.ActivitySearchResult;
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
import sk.ActivityNewSearchResultsQuery;
import uz2.InterfaceC76873n;

/* compiled from: LXSearchResultPagingSource.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010#\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Ldj1/b;", "Ll7/n0;", "", "Lfj1/d;", "Luz2/n;", "repo", "Lsk/d;", "query", "Lej1/a;", "mapper", "<init>", "(Luz2/n;Lsk/d;Lej1/a;)V", "Ll7/o0;", "state", "getRefreshKey", "(Ll7/o0;)Ljava/lang/Integer;", "Ll7/n0$a;", Navigation.CAR_SEARCH_PARAMS, "Ll7/n0$b;", "load", "(Ll7/n0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageNumber", "b", "(I)Lsk/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luz2/n;", "Lsk/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lej1/a;", "d", "I", "getActivitySize", "()I", "setActivitySize", "(I)V", "activitySize", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dj1.b */
/* loaded from: classes18.dex */
public final class C22117b extends AbstractC43179n0<Integer, ActivityListTile> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n repo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ActivityNewSearchResultsQuery query;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C24952a mapper;

    /* renamed from: d, reason: from kotlin metadata */
    public int activitySize;

    /* compiled from: LXSearchResultPagingSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.srp.searchresults.data.LXSearchResultPagingSource", m123675f = "LXSearchResultPagingSource.kt", m123676l = {PendingPointsDialogFragment.HOTEL_DAYS, PendingPointsDialogFragment.HOTEL_DAYS}, m123677m = "load")
    /* renamed from: dj1.b$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f76391d;

        /* renamed from: e */
        public Object f76392e;

        /* renamed from: f */
        public int f76393f;

        /* renamed from: g */
        public /* synthetic */ Object f76394g;

        /* renamed from: i */
        public int f76396i;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f76394g = obj;
            this.f76396i |= Integer.MIN_VALUE;
            return C22117b.this.load(null, this);
        }
    }

    public C22117b(@NotNull InterfaceC76873n repo, @NotNull ActivityNewSearchResultsQuery query, @NotNull C24952a mapper) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.repo = repo;
        this.query = query;
        this.mapper = mapper;
    }

    /* renamed from: c */
    public static final ActivitySearchResult m64782c(C22117b c22117b, ActivityNewSearchResultsQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c22117b.mapper.mo28671a(it);
    }

    @NotNull
    /* renamed from: b */
    public final ActivityNewSearchResultsQuery m64783b(int pageNumber) {
        ActivityNewSearchResultsQuery activityNewSearchResultsQuery = this.query;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return ActivityNewSearchResultsQuery.m215366b(activityNewSearchResultsQuery, null, null, null, companion.m146518b(new PaginationInput(companion.m146518b(50), companion.m146518b(Integer.valueOf(pageNumber)))), null, null, null, null, null, companion.m146518b(Boolean.valueOf(pageNumber == 0)), 503, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0199  */
    @Override // p401l7.AbstractC43179n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object load(@org.jetbrains.annotations.NotNull p401l7.AbstractC43179n0.a<java.lang.Integer> r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p401l7.AbstractC43179n0.b<java.lang.Integer, fj1.ActivityListTile>> r20) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dj1.C22117b.load(l7.n0$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p401l7.AbstractC43179n0
    public Integer getRefreshKey(@NotNull PagingState<Integer, ActivityListTile> state) {
        Integer numM136295n;
        int iIntValue;
        Integer numM136296o;
        Intrinsics.checkNotNullParameter(state, "state");
        Integer anchorPosition = state.getAnchorPosition();
        if (anchorPosition != null) {
            AbstractC43179n0.b.C89925b<Integer, ActivityListTile> c89925bM136312b = state.m136312b(anchorPosition.intValue());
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
