package com.expedia.hotels.searchresults;

import com.expedia.hotels.searchresults.splitview.SheetState;
import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelResultsPresenter$SplitViewContent$4$2$1$2$1$1", m123675f = "HotelResultsPresenter.kt", m123676l = {552}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$SplitViewContent$4$2$1$2$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC53449i1<Boolean> $isCardVisible$delegate;
    final /* synthetic */ SheetState $sheetState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelResultsPresenter$SplitViewContent$4$2$1$2$1$1(SheetState sheetState, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super HotelResultsPresenter$SplitViewContent$4$2$1$2$1$1> continuation) {
        super(2, continuation);
        this.$sheetState = sheetState;
        this.$isCardVisible$delegate = interfaceC53449i1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotelResultsPresenter$SplitViewContent$4$2$1$2$1$1(this.$sheetState, this.$isCardVisible$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            SheetState sheetState = this.$sheetState;
            this.label = 1;
            if (sheetState.hide(this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        HotelResultsPresenter.SplitViewContent$lambda$13(this.$isCardVisible$delegate, true);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((HotelResultsPresenter$SplitViewContent$4$2$1$2$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
