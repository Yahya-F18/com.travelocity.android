package mh2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import hh2.AbstractC32104b;
import hh2.ReviewFilterState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p556qy.ReviewsListFilterQuery;
import sy.TravelerSortAndFilter;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ReviewsFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0011JA\u0010\u001a\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017*\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u0019*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020 0$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lmh2/a;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Lqy/t$b;", "data", "", "y3", "(Lqy/t$b;)V", "p3", "Lhh2/b;", "action", "s3", "(Lhh2/b;)V", "", "value", "u3", "(Ljava/lang/String;)V", "v3", "t3", "r3", Constants.HOTEL_FILTER_SORT_KEY, "filter", "Lkotlin/Pair;", "", "Lsy/jz$g;", "z3", "(Lqy/t$b;Ljava/lang/String;Ljava/lang/String;)Lkotlin/Pair;", "x3", "(Lqy/t$b;)Lsy/jz$g;", "w3", "Law3/e0;", "Lhh2/a;", "d", "Law3/e0;", "_reviewsFilterState", "Law3/s0;", "q3", "()Law3/s0;", "reviewFilterState", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mh2.a */
/* loaded from: classes19.dex */
public final class C52260a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ReviewFilterState> _reviewsFilterState = C5629u0.m25784a(new ReviewFilterState(null, null, null, null, null, 31, null));

    /* compiled from: ReviewsFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.viewmodel.ReviewsFilterViewModel$handlePopularMentionsFilter$1", m123675f = "ReviewsFilterViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mh2.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f209219d;

        /* renamed from: f */
        public final /* synthetic */ String f209221f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f209221f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52260a.this.new a(this.f209221f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TravelerSortAndFilter.SortAndFilter sortAndFilterM220563b;
            TravelerSortAndFilter.SortAndFilter sortAndFilterM220563b2;
            List<TravelerSortAndFilter.Option> listM220569g;
            C23268a.m68194g();
            if (this.f209219d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52260a.this._reviewsFilterState;
            TravelerSortAndFilter.SortAndFilter popularMentionsData = ((ReviewFilterState) interfaceC5597e0.getValue()).getPopularMentionsData();
            C52260a c52260a = C52260a.this;
            String str = this.f209221f;
            ArrayList arrayList = new ArrayList();
            if (popularMentionsData != null && (listM220569g = popularMentionsData.m220569g()) != null) {
                for (TravelerSortAndFilter.Option option : listM220569g) {
                    arrayList.add(TravelerSortAndFilter.Option.m220553b(option, null, null, Intrinsics.m123810e(option.getOptionValue(), str), null, null, null, 59, null));
                }
            }
            InterfaceC5597e0 interfaceC5597e02 = c52260a._reviewsFilterState;
            ReviewFilterState reviewFilterState = (ReviewFilterState) interfaceC5597e0.getValue();
            TravelerSortAndFilter.SortAndFilter sortSections = ((ReviewFilterState) interfaceC5597e0.getValue()).getSortSections();
            if (sortSections != null) {
                List<TravelerSortAndFilter.Option> listM220569g2 = sortSections.m220569g();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM220569g2, 10));
                Iterator<T> it = listM220569g2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(TravelerSortAndFilter.Option.m220553b((TravelerSortAndFilter.Option) it.next(), null, null, false, null, null, null, 59, null));
                }
                sortAndFilterM220563b = TravelerSortAndFilter.SortAndFilter.m220563b(sortSections, null, null, null, arrayList2, null, null, null, null, null, 503, null);
            } else {
                sortAndFilterM220563b = null;
            }
            TravelerSortAndFilter.SortAndFilter filters = ((ReviewFilterState) interfaceC5597e0.getValue()).getFilters();
            if (filters != null) {
                List<TravelerSortAndFilter.Option> listM220569g3 = filters.m220569g();
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM220569g3, 10));
                Iterator<T> it4 = listM220569g3.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(TravelerSortAndFilter.Option.m220553b((TravelerSortAndFilter.Option) it4.next(), null, null, false, null, null, null, 59, null));
                }
                sortAndFilterM220563b2 = TravelerSortAndFilter.SortAndFilter.m220563b(filters, null, null, null, arrayList3, null, null, null, null, null, 503, null);
            } else {
                sortAndFilterM220563b2 = null;
            }
            interfaceC5597e02.setValue(ReviewFilterState.m95040b(reviewFilterState, sortAndFilterM220563b2, sortAndFilterM220563b, null, "", popularMentionsData != null ? TravelerSortAndFilter.SortAndFilter.m220563b(popularMentionsData, null, null, null, arrayList, null, null, null, null, null, 503, null) : null, 4, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewsFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.viewmodel.ReviewsFilterViewModel$handleSearchTerm$1", m123675f = "ReviewsFilterViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mh2.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f209222d;

        /* renamed from: f */
        public final /* synthetic */ String f209224f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f209224f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52260a.this.new b(this.f209224f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i14;
            TravelerSortAndFilter.SortAndFilter sortAndFilterM220563b;
            TravelerSortAndFilter.SortAndFilter sortAndFilterM220563b2;
            TravelerSortAndFilter.SortAndFilter sortAndFilterM220563b3;
            C23268a.m68194g();
            if (this.f209222d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52260a.this._reviewsFilterState;
            InterfaceC5597e0 interfaceC5597e02 = C52260a.this._reviewsFilterState;
            ReviewFilterState reviewFilterState = (ReviewFilterState) interfaceC5597e0.getValue();
            TravelerSortAndFilter.SortAndFilter sortSections = ((ReviewFilterState) interfaceC5597e0.getValue()).getSortSections();
            if (sortSections != null) {
                List<TravelerSortAndFilter.Option> listM220569g = sortSections.m220569g();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM220569g, 10));
                Iterator<T> it = listM220569g.iterator();
                while (it.hasNext()) {
                    arrayList.add(TravelerSortAndFilter.Option.m220553b((TravelerSortAndFilter.Option) it.next(), null, null, false, null, null, null, 59, null));
                }
                i14 = 10;
                sortAndFilterM220563b = TravelerSortAndFilter.SortAndFilter.m220563b(sortSections, null, null, null, arrayList, null, null, null, null, null, 503, null);
            } else {
                i14 = 10;
                sortAndFilterM220563b = null;
            }
            TravelerSortAndFilter.SortAndFilter filters = ((ReviewFilterState) interfaceC5597e0.getValue()).getFilters();
            if (filters != null) {
                List<TravelerSortAndFilter.Option> listM220569g2 = filters.m220569g();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM220569g2, i14));
                Iterator<T> it4 = listM220569g2.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(TravelerSortAndFilter.Option.m220553b((TravelerSortAndFilter.Option) it4.next(), null, null, false, null, null, null, 59, null));
                }
                sortAndFilterM220563b2 = TravelerSortAndFilter.SortAndFilter.m220563b(filters, null, null, null, arrayList2, null, null, null, null, null, 503, null);
            } else {
                sortAndFilterM220563b2 = null;
            }
            TravelerSortAndFilter.SortAndFilter popularMentionsData = ((ReviewFilterState) interfaceC5597e0.getValue()).getPopularMentionsData();
            if (popularMentionsData != null) {
                List<TravelerSortAndFilter.Option> listM220569g3 = popularMentionsData.m220569g();
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM220569g3, i14));
                Iterator<T> it5 = listM220569g3.iterator();
                while (it5.hasNext()) {
                    arrayList3.add(TravelerSortAndFilter.Option.m220553b((TravelerSortAndFilter.Option) it5.next(), null, null, false, null, null, null, 59, null));
                }
                sortAndFilterM220563b3 = TravelerSortAndFilter.SortAndFilter.m220563b(popularMentionsData, null, null, null, arrayList3, null, null, null, null, null, 503, null);
            } else {
                sortAndFilterM220563b3 = null;
            }
            interfaceC5597e02.setValue(ReviewFilterState.m95040b(reviewFilterState, sortAndFilterM220563b2, sortAndFilterM220563b, null, this.f209224f, sortAndFilterM220563b3, 4, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewsFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.viewmodel.ReviewsFilterViewModel$handleSortFilterUpdate$1", m123675f = "ReviewsFilterViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mh2.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f209225d;

        /* renamed from: f */
        public final /* synthetic */ String f209227f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f209227f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52260a.this.new c(this.f209227f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<TravelerSortAndFilter.Option> listM220569g;
            C23268a.m68194g();
            if (this.f209225d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52260a.this._reviewsFilterState;
            TravelerSortAndFilter.SortAndFilter sortSections = ((ReviewFilterState) interfaceC5597e0.getValue()).getSortSections();
            C52260a c52260a = C52260a.this;
            String str = this.f209227f;
            ArrayList arrayList = new ArrayList();
            if (sortSections != null && (listM220569g = sortSections.m220569g()) != null) {
                for (TravelerSortAndFilter.Option option : listM220569g) {
                    arrayList.add(TravelerSortAndFilter.Option.m220553b(option, null, null, Intrinsics.m123810e(option.getOptionValue(), str), null, null, null, 59, null));
                }
            }
            InterfaceC5597e0 interfaceC5597e02 = c52260a._reviewsFilterState;
            ReviewFilterState reviewFilterState = (ReviewFilterState) interfaceC5597e0.getValue();
            TravelerSortAndFilter.SortAndFilter sortAndFilterM220563b = null;
            TravelerSortAndFilter.SortAndFilter sortAndFilterM220563b2 = sortSections != null ? TravelerSortAndFilter.SortAndFilter.m220563b(sortSections, null, null, null, arrayList, null, null, null, null, null, 503, null) : null;
            TravelerSortAndFilter.SortAndFilter popularMentionsData = ((ReviewFilterState) interfaceC5597e0.getValue()).getPopularMentionsData();
            if (popularMentionsData != null) {
                TravelerSortAndFilter.Option option2 = (TravelerSortAndFilter.Option) CollectionsKt.m123365x0(popularMentionsData.m220569g(), 0);
                String optionValue = option2 != null ? option2.getOptionValue() : null;
                List<TravelerSortAndFilter.Option> listM220569g2 = popularMentionsData.m220569g();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM220569g2, 10));
                for (TravelerSortAndFilter.Option option3 : listM220569g2) {
                    arrayList2.add(TravelerSortAndFilter.Option.m220553b(option3, null, null, Intrinsics.m123810e(option3.getOptionValue(), optionValue), null, null, null, 59, null));
                }
                sortAndFilterM220563b = TravelerSortAndFilter.SortAndFilter.m220563b(popularMentionsData, null, null, null, arrayList2, null, null, null, null, null, 503, null);
            }
            interfaceC5597e02.setValue(ReviewFilterState.m95040b(reviewFilterState, null, sortAndFilterM220563b2, null, "", sortAndFilterM220563b, 5, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReviewsFilterViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.reviews.viewmodel.ReviewsFilterViewModel$handleTravelerTypeFilterUpdate$1", m123675f = "ReviewsFilterViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mh2.a$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f209228d;

        /* renamed from: f */
        public final /* synthetic */ String f209230f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f209230f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52260a.this.new d(this.f209230f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<TravelerSortAndFilter.Option> listM220569g;
            C23268a.m68194g();
            if (this.f209228d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52260a.this._reviewsFilterState;
            TravelerSortAndFilter.SortAndFilter filters = ((ReviewFilterState) interfaceC5597e0.getValue()).getFilters();
            C52260a c52260a = C52260a.this;
            String str = this.f209230f;
            ArrayList arrayList = new ArrayList();
            if (filters != null && (listM220569g = filters.m220569g()) != null) {
                for (TravelerSortAndFilter.Option option : listM220569g) {
                    arrayList.add(TravelerSortAndFilter.Option.m220553b(option, null, null, Intrinsics.m123810e(option.getOptionValue(), str), null, null, null, 59, null));
                }
            }
            InterfaceC5597e0 interfaceC5597e02 = c52260a._reviewsFilterState;
            ReviewFilterState reviewFilterState = (ReviewFilterState) interfaceC5597e0.getValue();
            TravelerSortAndFilter.SortAndFilter sortAndFilterM220563b = null;
            TravelerSortAndFilter.SortAndFilter sortAndFilterM220563b2 = filters != null ? TravelerSortAndFilter.SortAndFilter.m220563b(filters, null, null, null, arrayList, null, null, null, null, null, 503, null) : null;
            TravelerSortAndFilter.SortAndFilter popularMentionsData = ((ReviewFilterState) interfaceC5597e0.getValue()).getPopularMentionsData();
            if (popularMentionsData != null) {
                List<TravelerSortAndFilter.Option> listM220569g2 = popularMentionsData.m220569g();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM220569g2, 10));
                Iterator<T> it = listM220569g2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(TravelerSortAndFilter.Option.m220553b((TravelerSortAndFilter.Option) it.next(), null, null, false, null, null, null, 59, null));
                }
                sortAndFilterM220563b = TravelerSortAndFilter.SortAndFilter.m220563b(popularMentionsData, null, null, null, arrayList2, null, null, null, null, null, 503, null);
            }
            interfaceC5597e02.setValue(ReviewFilterState.m95040b(reviewFilterState, sortAndFilterM220563b2, null, null, "", sortAndFilterM220563b, 6, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A3 */
    public static /* synthetic */ Pair m164350A3(C52260a c52260a, ReviewsListFilterQuery.Data data, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = Constants.HOTEL_RECENT_REVIEWS_SORT_KEY;
        }
        if ((i14 & 2) != 0) {
            str2 = Constants.HOTEL_FILTER_TRAVELER_TYPE;
        }
        return c52260a.m164362z3(data, str, str2);
    }

    /* renamed from: p3 */
    public final void m164352p3() {
        this._reviewsFilterState.setValue(new ReviewFilterState(null, null, null, null, null, 31, null));
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5625s0<ReviewFilterState> m164353q3() {
        return this._reviewsFilterState;
    }

    /* renamed from: r3 */
    public final void m164354r3(String value) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(value, null), 3, null);
    }

    /* renamed from: s3 */
    public final void m164355s3(@NotNull AbstractC32104b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC32104b.a) {
            m164354r3(((AbstractC32104b.a) action).getValue());
            return;
        }
        if (action instanceof AbstractC32104b.b) {
            m164356t3(((AbstractC32104b.b) action).getSearchTerm());
        } else if (action instanceof AbstractC32104b.c) {
            m164357u3(((AbstractC32104b.c) action).getValue());
        } else {
            if (!(action instanceof AbstractC32104b.d)) {
                throw new NoWhenBranchMatchedException();
            }
            m164358v3(((AbstractC32104b.d) action).getValue());
        }
    }

    /* renamed from: t3 */
    public final void m164356t3(String value) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(value, null), 3, null);
    }

    /* renamed from: u3 */
    public final void m164357u3(String value) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(value, null), 3, null);
    }

    /* renamed from: v3 */
    public final void m164358v3(String value) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(value, null), 3, null);
    }

    /* renamed from: w3 */
    public final TravelerSortAndFilter.SortAndFilter m164359w3(ReviewsListFilterQuery.Data data) {
        ReviewsListFilterQuery.PropertyInfo propertyInfo;
        ReviewsListFilterQuery.ReviewInfo reviewInfo;
        ReviewsListFilterQuery.SortAndFilter sortAndFilter;
        TravelerSortAndFilter travelerSortAndFilter;
        List<TravelerSortAndFilter.SortAndFilter> listM220544a;
        Object obj = null;
        if (data == null || (propertyInfo = data.getPropertyInfo()) == null || (reviewInfo = propertyInfo.getReviewInfo()) == null || (sortAndFilter = reviewInfo.getSortAndFilter()) == null || (travelerSortAndFilter = sortAndFilter.getTravelerSortAndFilter()) == null || (listM220544a = travelerSortAndFilter.m220544a()) == null) {
            return null;
        }
        Iterator<T> it = listM220544a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(((TravelerSortAndFilter.SortAndFilter) next).getTitle(), "popularMentions")) {
                obj = next;
                break;
            }
        }
        return (TravelerSortAndFilter.SortAndFilter) obj;
    }

    /* renamed from: x3 */
    public final TravelerSortAndFilter.SortAndFilter m164360x3(ReviewsListFilterQuery.Data data) {
        ReviewsListFilterQuery.PropertyInfo propertyInfo;
        ReviewsListFilterQuery.ReviewInfo reviewInfo;
        ReviewsListFilterQuery.SortAndFilter sortAndFilter;
        TravelerSortAndFilter travelerSortAndFilter;
        List<TravelerSortAndFilter.SortAndFilter> listM220544a;
        Object obj = null;
        if (data == null || (propertyInfo = data.getPropertyInfo()) == null || (reviewInfo = propertyInfo.getReviewInfo()) == null || (sortAndFilter = reviewInfo.getSortAndFilter()) == null || (travelerSortAndFilter = sortAndFilter.getTravelerSortAndFilter()) == null || (listM220544a = travelerSortAndFilter.m220544a()) == null) {
            return null;
        }
        Iterator<T> it = listM220544a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(((TravelerSortAndFilter.SortAndFilter) next).getTitle(), "reviewsSearch")) {
                obj = next;
                break;
            }
        }
        return (TravelerSortAndFilter.SortAndFilter) obj;
    }

    /* renamed from: y3 */
    public final void m164361y3(ReviewsListFilterQuery.Data data) {
        Pair pairM164350A3 = m164350A3(this, data, null, null, 3, null);
        List list = (List) pairM164350A3.m122967a();
        List list2 = (List) pairM164350A3.m122968b();
        TravelerSortAndFilter.SortAndFilter sortAndFilterM164360x3 = m164360x3(data);
        TravelerSortAndFilter.SortAndFilter sortAndFilterM164359w3 = data != null ? m164359w3(data) : null;
        InterfaceC5597e0<ReviewFilterState> interfaceC5597e0 = this._reviewsFilterState;
        interfaceC5597e0.setValue(ReviewFilterState.m95040b(interfaceC5597e0.getValue(), (TravelerSortAndFilter.SortAndFilter) CollectionsKt.firstOrNull(list2), (TravelerSortAndFilter.SortAndFilter) CollectionsKt.firstOrNull(list), sortAndFilterM164360x3, null, sortAndFilterM164359w3, 8, null));
    }

    /* renamed from: z3 */
    public final Pair<List<TravelerSortAndFilter.SortAndFilter>, List<TravelerSortAndFilter.SortAndFilter>> m164362z3(ReviewsListFilterQuery.Data data, String str, String str2) {
        ReviewsListFilterQuery.PropertyInfo propertyInfo;
        ReviewsListFilterQuery.ReviewInfo reviewInfo;
        ReviewsListFilterQuery.SortAndFilter sortAndFilter;
        TravelerSortAndFilter travelerSortAndFilter;
        List<TravelerSortAndFilter.SortAndFilter> listM220544a;
        if (data != null && (propertyInfo = data.getPropertyInfo()) != null && (reviewInfo = propertyInfo.getReviewInfo()) != null && (sortAndFilter = reviewInfo.getSortAndFilter()) != null && (travelerSortAndFilter = sortAndFilter.getTravelerSortAndFilter()) != null && (listM220544a = travelerSortAndFilter.m220544a()) != null) {
            List<TravelerSortAndFilter.SortAndFilter> list = listM220544a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.m123810e(((TravelerSortAndFilter.SortAndFilter) obj).getTitle(), str)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (Intrinsics.m123810e(((TravelerSortAndFilter.SortAndFilter) obj2).getTitle(), str2)) {
                    arrayList2.add(obj2);
                }
            }
            Pair<List<TravelerSortAndFilter.SortAndFilter>, List<TravelerSortAndFilter.SortAndFilter>> pairM122991a = TuplesKt.m122991a(arrayList, arrayList2);
            if (pairM122991a != null) {
                return pairM122991a;
            }
        }
        return TuplesKt.m122991a(C41063f.m123527n(), C41063f.m123527n());
    }
}
