package com.expedia.packages.psr.sortAndFilter.compose;

import aw3.InterfaceC5597e0;
import com.expedia.bookings.utils.Constants;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import p813zj.ShoppingTextInputField;
import xv3.InterfaceC84103o0;

/* compiled from: SortAndFilterScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreenKt$SortAndFilterScreen$3$2$1$1$2$1$1", m123675f = "SortAndFilterScreen.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class SortAndFilterScreenKt$SortAndFilterScreen$3$2$1$1$2$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onBackPressed;
    final /* synthetic */ AbstractC46506w0<ShoppingSearchCriteriaInput> $searchCriteria;
    final /* synthetic */ InterfaceC5597e0<ShoppingTextInputField> $textInput;
    final /* synthetic */ PSRSortAndFilterViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortAndFilterScreenKt$SortAndFilterScreen$3$2$1$1$2$1$1(PSRSortAndFilterViewModel pSRSortAndFilterViewModel, AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0, InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0, Function0<Unit> function0, Continuation<? super SortAndFilterScreenKt$SortAndFilterScreen$3$2$1$1$2$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = pSRSortAndFilterViewModel;
        this.$searchCriteria = abstractC46506w0;
        this.$textInput = interfaceC5597e0;
        this.$onBackPressed = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SortAndFilterScreenKt$SortAndFilterScreen$3$2$1$1$2$1$1(this.$viewModel, this.$searchCriteria, this.$textInput, this.$onBackPressed, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            this.$viewModel.filtersApplied(this.$searchCriteria.m146515a());
            InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0 = this.$textInput;
            this.label = 1;
            if (interfaceC5597e0.emit(null, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        this.$onBackPressed.invoke();
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SortAndFilterScreenKt$SortAndFilterScreen$3$2$1$1$2$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
