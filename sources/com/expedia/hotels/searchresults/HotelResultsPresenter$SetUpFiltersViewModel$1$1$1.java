package com.expedia.hotels.searchresults;

import a03.C0074a;
import aw3.C5608k;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.services.NonFatalLogger;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p325iv.PropertySearchUniversalFiltersQuery;
import p813zj.ShoppingSortAndFilters;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelResultsPresenter$SetUpFiltersViewModel$1$1$1", m123675f = "HotelResultsPresenter.kt", m123676l = {814}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$SetUpFiltersViewModel$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C0074a<PropertySearchUniversalFiltersQuery.PropertySearch, ShoppingSortAndFilters> $quickFilterViewModel;
    int label;
    final /* synthetic */ HotelResultsPresenter this$0;

    /* compiled from: HotelResultsPresenter.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Liv/c$c;", "it", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelResultsPresenter$SetUpFiltersViewModel$1$1$1$1", m123675f = "HotelResultsPresenter.kt", m123676l = {839}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.hotels.searchresults.HotelResultsPresenter$SetUpFiltersViewModel$1$1$1$1 */
    public static final class C156101 extends SuspendLambda implements Function2<AbstractC76863d<? extends PropertySearchUniversalFiltersQuery.Data>, Continuation<? super Unit>, Object> {
        final /* synthetic */ C0074a<PropertySearchUniversalFiltersQuery.PropertySearch, ShoppingSortAndFilters> $quickFilterViewModel;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HotelResultsPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C156101(C0074a<PropertySearchUniversalFiltersQuery.PropertySearch, ShoppingSortAndFilters> c0074a, HotelResultsPresenter hotelResultsPresenter, Continuation<? super C156101> continuation) {
            super(2, continuation);
            this.$quickFilterViewModel = c0074a;
            this.this$0 = hotelResultsPresenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C156101 c156101 = new C156101(this.$quickFilterViewModel, this.this$0, continuation);
            c156101.L$0 = obj;
            return c156101;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends PropertySearchUniversalFiltersQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return invoke2((AbstractC76863d<PropertySearchUniversalFiltersQuery.Data>) abstractC76863d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC76863d abstractC76863d = (AbstractC76863d) this.L$0;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                    PropertySearchUniversalFiltersQuery.UniversalSortAndFilter universalSortAndFilter = ((PropertySearchUniversalFiltersQuery.Data) success.mo240752a()).getPropertySearch().getUniversalSortAndFilter();
                    HotelResultsPresenter hotelResultsPresenter = this.this$0;
                    C0074a<PropertySearchUniversalFiltersQuery.PropertySearch, ShoppingSortAndFilters> c0074a = this.$quickFilterViewModel;
                    ShoppingSortAndFilters shoppingSortAndFilters = universalSortAndFilter.getShoppingSortAndFilters();
                    hotelResultsPresenter.getViewModel().getHotelSearchManager().getFiltersObserver().onNext(shoppingSortAndFilters);
                    hotelResultsPresenter.getViewModel().publishFilterState(shoppingSortAndFilters);
                    C0074a.m212s3(c0074a, ((PropertySearchUniversalFiltersQuery.Data) success.mo240752a()).getPropertySearch(), null, null, null, C41077t.m123590j(), 14, null);
                    hotelResultsPresenter.setQuickFiltersSetOrFailed(true);
                } else {
                    NonFatalLogger nonFatalLogger = null;
                    if (abstractC76863d instanceof AbstractC76863d.Error) {
                        C0074a.m211r3(this.$quickFilterViewModel, null, null, null, null, 14, null);
                        NonFatalLogger nonFatalLogger2 = this.this$0.nonFatalLogger;
                        if (nonFatalLogger2 == null) {
                            Intrinsics.m123828w("nonFatalLogger");
                        } else {
                            nonFatalLogger = nonFatalLogger2;
                        }
                        nonFatalLogger.logException(((AbstractC76863d.Error) abstractC76863d).getThrowable());
                        this.this$0.getFloatingPill().setShowFiltersOnMapMode(true);
                        this.this$0.getFloatingPill().setShowFiltersOnListMode(true);
                        this.this$0.getFloatingPill().setFiltersSectionVisibility(false);
                        this.this$0.setQuickFiltersSetOrFailed(true);
                    } else {
                        if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        InterfaceC5597e0<AbstractC76863d<PropertySearchUniversalFiltersQuery.PropertySearch>> interfaceC5597e0M213o3 = this.$quickFilterViewModel.m213o3();
                        AbstractC76863d.Loading loading = new AbstractC76863d.Loading(null, null, 2, null);
                        this.label = 1;
                        if (interfaceC5597e0M213o3.emit(loading, this) == objM68194g) {
                            return objM68194g;
                        }
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(AbstractC76863d<PropertySearchUniversalFiltersQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return ((C156101) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelResultsPresenter$SetUpFiltersViewModel$1$1$1(HotelResultsPresenter hotelResultsPresenter, C0074a<PropertySearchUniversalFiltersQuery.PropertySearch, ShoppingSortAndFilters> c0074a, Continuation<? super HotelResultsPresenter$SetUpFiltersViewModel$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = hotelResultsPresenter;
        this.$quickFilterViewModel = c0074a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotelResultsPresenter$SetUpFiltersViewModel$1$1$1(this.this$0, this.$quickFilterViewModel, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5605i0 state = this.this$0.getFilterViewModel().getState();
            C156101 c156101 = new C156101(this.$quickFilterViewModel, this.this$0, null);
            this.label = 1;
            if (C5608k.m25696k(state, c156101, this) == objM68194g) {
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
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((HotelResultsPresenter$SetUpFiltersViewModel$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
