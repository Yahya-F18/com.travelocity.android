package com.expedia.hotels.searchresults;

import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import md0.DestinationInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertySearchCriteriaInput;
import xv3.InterfaceC84103o0;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelResultsPresenter$LodgingStayOptionsSegmentedControlsComponent$1$1$1$1$1$1", m123675f = "HotelResultsPresenter.kt", m123676l = {}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.hotels.searchresults.HotelResultsPresenter$LodgingStayOptionsSegmentedControlsComponent$1$1$1$1$1$1 */
/* loaded from: classes5.dex */
public final class C15608xa0c527ea extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC53449i1<DestinationInput> $destination$delegate;
    final /* synthetic */ InterfaceC53449i1<PropertySearchCriteriaInput> $searchCriteriaInput$delegate;
    int label;
    final /* synthetic */ HotelResultsPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15608xa0c527ea(HotelResultsPresenter hotelResultsPresenter, InterfaceC53449i1<PropertySearchCriteriaInput> interfaceC53449i1, InterfaceC53449i1<DestinationInput> interfaceC53449i12, Continuation<? super C15608xa0c527ea> continuation) {
        super(2, continuation);
        this.this$0 = hotelResultsPresenter;
        this.$searchCriteriaInput$delegate = interfaceC53449i1;
        this.$destination$delegate = interfaceC53449i12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15608xa0c527ea(this.this$0, this.$searchCriteriaInput$delegate, this.$destination$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DestinationInput destinationInput;
        PrimaryPropertyCriteriaInput primary;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.$searchCriteriaInput$delegate.setValue(this.this$0.getViewModel().getPropertySearchCriteriaInput());
        InterfaceC53449i1<DestinationInput> interfaceC53449i1 = this.$destination$delegate;
        PropertySearchCriteriaInput propertySearchCriteriaInput = this.this$0.getViewModel().getPropertySearchCriteriaInput();
        if (propertySearchCriteriaInput == null || (primary = propertySearchCriteriaInput.getPrimary()) == null || (destinationInput = primary.getDestination()) == null) {
            destinationInput = new DestinationInput(null, null, null, null, null, null, null, 127, null);
        }
        interfaceC53449i1.setValue(destinationInput);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C15608xa0c527ea) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
