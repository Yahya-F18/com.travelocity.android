package com.p063eg.shareduicomponents.common.typeahead.viewmodel;

import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRepository;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import od3.InterfaceC57374c;
import xv3.InterfaceC84103o0;

/* compiled from: TypeaheadViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.eg.shareduicomponents.common.typeahead.viewmodel.TypeaheadViewModel$fetchLocationOnMultiSelectionItemClick$1", m123675f = "TypeaheadViewModel.kt", m123676l = {189}, m123677m = "invokeSuspend")
/* loaded from: classes18.dex */
public final class TypeaheadViewModel$fetchLocationOnMultiSelectionItemClick$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $googlePlacesId;
    final /* synthetic */ InterfaceC57374c $typeaheadItem;
    int label;
    final /* synthetic */ TypeaheadViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypeaheadViewModel$fetchLocationOnMultiSelectionItemClick$1(TypeaheadViewModel typeaheadViewModel, String str, InterfaceC57374c interfaceC57374c, Continuation<? super TypeaheadViewModel$fetchLocationOnMultiSelectionItemClick$1> continuation) {
        super(2, continuation);
        this.this$0 = typeaheadViewModel;
        this.$googlePlacesId = str;
        this.$typeaheadItem = interfaceC57374c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TypeaheadViewModel$fetchLocationOnMultiSelectionItemClick$1(this.this$0, this.$googlePlacesId, this.$typeaheadItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            GooglePlacesRepository googlePlacesRepository = (GooglePlacesRepository) this.this$0.googlePlacesRepository.getValue();
            String str = this.$googlePlacesId;
            this.label = 1;
            obj = googlePlacesRepository.getAutocompleteLocation(str, this);
            if (obj == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        this.this$0.prefilledSelectedItemsLocations.put(this.$typeaheadItem, (Coordinates) obj);
        this.this$0.getPendingLatLongResolutions().decrementAndGet();
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TypeaheadViewModel$fetchLocationOnMultiSelectionItemClick$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
