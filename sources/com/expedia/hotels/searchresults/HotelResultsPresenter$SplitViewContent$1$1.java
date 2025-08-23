package com.expedia.hotels.searchresults;

import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.hotels.searchresults.splitview.SheetState;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelResultsPresenter$SplitViewContent$1$1", m123675f = "HotelResultsPresenter.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$SplitViewContent$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC84103o0 $scope;
    final /* synthetic */ SheetState $sheetState;
    int label;
    final /* synthetic */ HotelResultsPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelResultsPresenter$SplitViewContent$1$1(HotelResultsPresenter hotelResultsPresenter, InterfaceC84103o0 interfaceC84103o0, SheetState sheetState, Continuation<? super HotelResultsPresenter$SplitViewContent$1$1> continuation) {
        super(2, continuation);
        this.this$0 = hotelResultsPresenter;
        this.$scope = interfaceC84103o0;
        this.$sheetState = sheetState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotelResultsPresenter$SplitViewContent$1$1(this.this$0, this.$scope, this.$sheetState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SuggestionV4 suggestion;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        HotelSearchParams cachedParams = this.this$0.getViewModel().getCachedParams();
        if (cachedParams != null && (suggestion = cachedParams.getSuggestion()) != null) {
            InterfaceC84103o0 interfaceC84103o0 = this.$scope;
            SheetState sheetState = this.$sheetState;
            if (!suggestion.isSearchThisArea && !suggestion.isFilteredSearch) {
                C84086k.m264625d(interfaceC84103o0, null, null, new HotelResultsPresenter$SplitViewContent$1$1$1$1(sheetState, null), 3, null);
            }
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((HotelResultsPresenter$SplitViewContent$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
