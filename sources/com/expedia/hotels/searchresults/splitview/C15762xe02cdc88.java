package com.expedia.hotels.searchresults.splitview;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: BottomSheetScaffoldExtended.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt$StandardBottomSheet$anchorChangeHandler$1$2$1", m123675f = "BottomSheetScaffoldExtended.kt", m123676l = {191}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.hotels.searchresults.splitview.BottomSheetScaffoldExtendedKt$StandardBottomSheet$anchorChangeHandler$1$2$1 */
/* loaded from: classes5.dex */
public final class C15762xe02cdc88 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SheetState $state;
    final /* synthetic */ SheetValue $target;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15762xe02cdc88(SheetState sheetState, SheetValue sheetValue, Continuation<? super C15762xe02cdc88> continuation) {
        super(2, continuation);
        this.$state = sheetState;
        this.$target = sheetValue;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15762xe02cdc88(this.$state, this.$target, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            SwipeableV2State<SheetValue> swipeableState$hotels_release = this.$state.getSwipeableState$hotels_release();
            SheetValue sheetValue = this.$target;
            this.label = 1;
            if (swipeableState$hotels_release.snapTo(sheetValue, this) == objM68194g) {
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
        return ((C15762xe02cdc88) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
