package com.expedia.bookingservicing.search.reshop.view;

import com.expedia.bookingservicing.common.action.BookingServicingSearchInputs;
import com.expedia.bookingservicing.search.reshop.p103vm.FlightSearchListingsVm;
import com.expedia.bookingservicing.search.reshop.p103vm.SearchResultsScreenVm;
import du3.C23268a;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import md0.ContextInput;
import md0.EnumC50544sr;
import md0.ShoppingSearchCriteriaInput;
import xv3.InterfaceC84103o0;

/* compiled from: SearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookingservicing.search.reshop.view.SearchResultsScreenKt$SearchResultsScreenContent$5$1$1", m123675f = "SearchResultsScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SearchResultsScreenKt$SearchResultsScreenContent$5$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ContextInput $context;
    final /* synthetic */ FlightSearchListingsVm $flightSearchListingsVm;
    final /* synthetic */ InterfaceC53449i1<Boolean> $hasDoneListingsQuery$delegate;
    final /* synthetic */ BookingServicingSearchInputs $input;
    final /* synthetic */ InterfaceC53426d3<ShoppingSearchCriteriaInput> $sortAndFilterInputs$delegate;
    final /* synthetic */ SearchResultsScreenVm $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultsScreenKt$SearchResultsScreenContent$5$1$1(BookingServicingSearchInputs bookingServicingSearchInputs, SearchResultsScreenVm searchResultsScreenVm, ContextInput contextInput, FlightSearchListingsVm flightSearchListingsVm, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53426d3<ShoppingSearchCriteriaInput> interfaceC53426d3, Continuation<? super SearchResultsScreenKt$SearchResultsScreenContent$5$1$1> continuation) {
        super(2, continuation);
        this.$input = bookingServicingSearchInputs;
        this.$viewModel = searchResultsScreenVm;
        this.$context = contextInput;
        this.$flightSearchListingsVm = flightSearchListingsVm;
        this.$hasDoneListingsQuery$delegate = interfaceC53449i1;
        this.$sortAndFilterInputs$delegate = interfaceC53426d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchResultsScreenKt$SearchResultsScreenContent$5$1$1(this.$input, this.$viewModel, this.$context, this.$flightSearchListingsVm, this.$hasDoneListingsQuery$delegate, this.$sortAndFilterInputs$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        if (this.$input.getStrategyType().getIntent() == EnumC50544sr.f200995i && !SearchResultsScreenKt.SearchResultsScreenContent$lambda$5(this.$hasDoneListingsQuery$delegate)) {
            SearchResultsScreenKt.SearchResultsScreenContent$lambda$6(this.$hasDoneListingsQuery$delegate, true);
            SearchResultsScreenVm.makeSearch$default(this.$viewModel, this.$input, this.$context, SearchResultsScreenKt.SearchResultsScreenContent$lambda$8(this.$sortAndFilterInputs$delegate), this.$flightSearchListingsVm, false, 16, null);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SearchResultsScreenKt$SearchResultsScreenContent$5$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
