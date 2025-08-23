package com.expedia.cars.search;

import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.LazyListState;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.cars.search.CarSearchResultsEvent;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: SearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.search.SearchResultsScreenKt$LastVisibleItemInCarResultList$2$1", m123675f = "SearchResultsScreen.kt", m123676l = {742}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SearchResultsScreenKt$LastVisibleItemInCarResultList$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<CarSearchResultsEvent, Unit> $action;
    final /* synthetic */ InterfaceC53434f1 $adjustmentItemCount$delegate;
    final /* synthetic */ LazyListState $listState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchResultsScreenKt$LastVisibleItemInCarResultList$2$1(LazyListState lazyListState, Function1<? super CarSearchResultsEvent, Unit> function1, InterfaceC53434f1 interfaceC53434f1, Continuation<? super SearchResultsScreenKt$LastVisibleItemInCarResultList$2$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$action = function1;
        this.$adjustmentItemCount$delegate = interfaceC53434f1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer invokeSuspend$lambda$0(LazyListState lazyListState) {
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123306I0(lazyListState.m7718t().mo7673h());
        if (interfaceC2135l != null) {
            return Integer.valueOf(interfaceC2135l.getIndex());
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchResultsScreenKt$LastVisibleItemInCarResultList$2$1(this.$listState, this.$action, this.$adjustmentItemCount$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            final LazyListState lazyListState = this.$listState;
            InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: com.expedia.cars.search.n0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SearchResultsScreenKt$LastVisibleItemInCarResultList$2$1.invokeSuspend$lambda$0(lazyListState);
                }
            }));
            final Function1<CarSearchResultsEvent, Unit> function1 = this.$action;
            final InterfaceC53434f1 interfaceC53434f1 = this.$adjustmentItemCount$delegate;
            InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.cars.search.SearchResultsScreenKt$LastVisibleItemInCarResultList$2$1.2
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Integer num, Continuation<? super Unit> continuation) {
                    if (num != null) {
                        function1.invoke(new CarSearchResultsEvent.OnLastVisibleItemChange(num.intValue() - interfaceC53434f1.getIntValue()));
                    }
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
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
        return ((SearchResultsScreenKt$LastVisibleItemInCarResultList$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
