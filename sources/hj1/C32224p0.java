package hj1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import cj1.C8287a;
import com.expedia.bookings.utils.Constants;
import fj1.ActivityListTile;
import fj1.ActivitySearchSummary;
import fj1.C27351k;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivitySearchFiltersInput;
import md0.ContextInput;
import md0.EnumC49377n4;
import md0.EnumC50008q4;
import md0.EnumC50603t1;
import md0.EnumC51026v4;
import md0.PaginationInput;
import org.jetbrains.annotations.NotNull;
import p401l7.C43175l0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LXSearchResultViewModel.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Ju\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00122\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0012¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0019\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0$8F¢\u0006\u0006\u001a\u0004\b)\u0010&¨\u0006+"}, m122960d2 = {"Lhj1/p0;", "Landroidx/lifecycle/d1;", "Lfj1/k;", "lxSearchResultUseCase", "<init>", "(Lfj1/k;)V", "Lmd0/u40;", "contextInput", "Lmd0/d1;", "dateRange", "Lmd0/m4;", "filters", "Lmd0/fm2;", "pagination", "Lmd0/e1;", "destination", "Lmd0/v4;", Constants.HOTEL_FILTER_SORT_KEY, "", "Lmd0/n4;", "searchOptions", "Lmd0/t1;", "activityGroupTypes", "Lmd0/q4;", "searchViewOptions", "", "s3", "(Lmd0/u40;Lmd0/d1;Lmd0/m4;Lmd0/fm2;Lmd0/e1;Lmd0/v4;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "d", "Lfj1/k;", "Law3/e0;", "Ll7/l0;", "Lfj1/d;", "e", "Law3/e0;", "_lxSearchResultState", "Law3/s0;", "q3", "()Law3/s0;", "lxSearchResultState", "Lfj1/g;", "r3", "lxSearchSummeryState", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hj1.p0 */
/* loaded from: classes18.dex */
public final class C32224p0 extends AbstractC4086d1 {

    /* renamed from: f */
    public static final int f121145f = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C27351k lxSearchResultUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<C43175l0<ActivityListTile>> _lxSearchResultState;

    /* compiled from: LXSearchResultViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.srp.searchresults.presentation.LXSearchResultViewModel$getSearchResult$1", m123675f = "LXSearchResultViewModel.kt", m123676l = {48, 58}, m123677m = "invokeSuspend")
    /* renamed from: hj1.p0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f121148d;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f121150f;

        /* renamed from: g */
        public final /* synthetic */ ActivityDateRangeInput f121151g;

        /* renamed from: h */
        public final /* synthetic */ ActivitySearchFiltersInput f121152h;

        /* renamed from: i */
        public final /* synthetic */ PaginationInput f121153i;

        /* renamed from: j */
        public final /* synthetic */ ActivityDestinationInput f121154j;

        /* renamed from: k */
        public final /* synthetic */ EnumC51026v4 f121155k;

        /* renamed from: l */
        public final /* synthetic */ List<EnumC49377n4> f121156l;

        /* renamed from: m */
        public final /* synthetic */ List<EnumC50603t1> f121157m;

        /* renamed from: n */
        public final /* synthetic */ List<EnumC50008q4> f121158n;

        /* compiled from: LXSearchResultViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hj1.p0$a$a, reason: collision with other inner class name */
        public static final class C89761a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C32224p0 f121159d;

            public C89761a(C32224p0 c32224p0) {
                this.f121159d = c32224p0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C43175l0<ActivityListTile> c43175l0, Continuation<? super Unit> continuation) {
                this.f121159d._lxSearchResultState.setValue(c43175l0);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ContextInput contextInput, ActivityDateRangeInput activityDateRangeInput, ActivitySearchFiltersInput activitySearchFiltersInput, PaginationInput paginationInput, ActivityDestinationInput activityDestinationInput, EnumC51026v4 enumC51026v4, List<? extends EnumC49377n4> list, List<? extends EnumC50603t1> list2, List<? extends EnumC50008q4> list3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f121150f = contextInput;
            this.f121151g = activityDateRangeInput;
            this.f121152h = activitySearchFiltersInput;
            this.f121153i = paginationInput;
            this.f121154j = activityDestinationInput;
            this.f121155k = enumC51026v4;
            this.f121156l = list;
            this.f121157m = list2;
            this.f121158n = list3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C32224p0.this.new a(this.f121150f, this.f121151g, this.f121152h, this.f121153i, this.f121154j, this.f121155k, this.f121156l, this.f121157m, this.f121158n, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
        
            if (((aw3.InterfaceC5604i) r0).collect(r1, r14) == r11) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r11 = du3.C23268a.m68194g()
                int r0 = r14.f121148d
                r12 = 2
                r1 = 1
                if (r0 == 0) goto L1f
                if (r0 == r1) goto L1a
                if (r0 != r12) goto L12
                kotlin.ResultKt.m122984b(r15)
                goto L5f
            L12:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1a:
                kotlin.ResultKt.m122984b(r15)
                r0 = r15
                goto L4d
            L1f:
                kotlin.ResultKt.m122984b(r15)
                hj1.p0 r0 = hj1.C32224p0.this
                fj1.k r0 = hj1.C32224p0.m95428o3(r0)
                md0.u40 r2 = r14.f121150f
                r3 = r2
                md0.d1 r2 = r14.f121151g
                r4 = r3
                md0.m4 r3 = r14.f121152h
                r5 = r4
                md0.fm2 r4 = r14.f121153i
                r6 = r5
                md0.e1 r5 = r14.f121154j
                r7 = r6
                md0.v4 r6 = r14.f121155k
                r8 = r7
                java.util.List<md0.n4> r7 = r14.f121156l
                r9 = r8
                java.util.List<md0.t1> r8 = r14.f121157m
                r13 = r9
                java.util.List<md0.q4> r9 = r14.f121158n
                r14.f121148d = r1
                r10 = r14
                r1 = r13
                java.lang.Object r0 = r0.m81302a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                if (r0 != r11) goto L4d
                goto L5e
            L4d:
                aw3.i r0 = (aw3.InterfaceC5604i) r0
                hj1.p0$a$a r1 = new hj1.p0$a$a
                hj1.p0 r2 = hj1.C32224p0.this
                r1.<init>(r2)
                r14.f121148d = r12
                java.lang.Object r0 = r0.collect(r1, r14)
                if (r0 != r11) goto L5f
            L5e:
                return r11
            L5f:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: hj1.C32224p0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C32224p0(@NotNull C27351k lxSearchResultUseCase) {
        Intrinsics.checkNotNullParameter(lxSearchResultUseCase, "lxSearchResultUseCase");
        this.lxSearchResultUseCase = lxSearchResultUseCase;
        this._lxSearchResultState = C5629u0.m25784a(C43175l0.INSTANCE.m136251a());
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5625s0<C43175l0<ActivityListTile>> m95430q3() {
        return this._lxSearchResultState;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5625s0<ActivitySearchSummary> m95431r3() {
        return C8287a.f42513a.m33983a();
    }

    /* renamed from: s3 */
    public final void m95432s3(@NotNull ContextInput contextInput, @NotNull ActivityDateRangeInput dateRange, ActivitySearchFiltersInput filters, PaginationInput pagination, ActivityDestinationInput destination, EnumC51026v4 sort, List<? extends EnumC49377n4> searchOptions, List<? extends EnumC50603t1> activityGroupTypes, List<? extends EnumC50008q4> searchViewOptions) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(contextInput, dateRange, filters, pagination, destination, sort, searchOptions, activityGroupTypes, searchViewOptions, null), 3, null);
    }
}
