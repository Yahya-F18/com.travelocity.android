package com.expedia.packages.psr.sortAndFilter.compose;

import aw3.InterfaceC5597e0;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import p813zj.ShoppingTextInputField;
import xv3.InterfaceC84103o0;

/* compiled from: SortAndFilterScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.psr.sortAndFilter.compose.SortAndFilterScreenKt$SortAndFilterScreen$3$1$1", m123675f = "SortAndFilterScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SortAndFilterScreenKt$SortAndFilterScreen$3$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ShoppingSearchCriteriaInput $criteria;
    final /* synthetic */ InterfaceC5597e0<ShoppingTextInputField> $textInput;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortAndFilterScreenKt$SortAndFilterScreen$3$1$1(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0, Continuation<? super SortAndFilterScreenKt$SortAndFilterScreen$3$1$1> continuation) {
        super(2, continuation);
        this.$criteria = shoppingSearchCriteriaInput;
        this.$textInput = interfaceC5597e0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SortAndFilterScreenKt$SortAndFilterScreen$3$1$1(this.$criteria, this.$textInput, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numM123672d;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        List<SelectedValueInput> listM146515a = this.$criteria.m150482g().m146515a();
        if (listM146515a != null) {
            Iterator<SelectedValueInput> it = listM146515a.iterator();
            int i14 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i14 = -1;
                    break;
                }
                if (Intrinsics.m123810e(it.next().getId(), PSRSortAndFilterViewModel.PSRFilterConstants.HOTEL_NAME_FILTER)) {
                    break;
                }
                i14++;
            }
            numM123672d = Boxing.m123672d(i14);
        } else {
            numM123672d = null;
        }
        if (numM123672d == null || numM123672d.intValue() != -1) {
            this.$textInput.mo25601h(null);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SortAndFilterScreenKt$SortAndFilterScreen$3$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
