package com.expedia.hotels.searchresults.splitview;

import androidx.compose.p019ui.focus.C3143y;
import du3.C23268a;
import kotlin.C76888c1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: SearchResultsSplitView.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.SearchResultsSplitViewKt$FloatingMapButton$1$3$2$1", m123675f = "SearchResultsSplitView.kt", m123676l = {169}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SearchResultsSplitViewKt$FloatingMapButton$1$3$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C3143y $focusRequester;
    final /* synthetic */ C76888c1<Boolean> $mapButtonVisibleState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultsSplitViewKt$FloatingMapButton$1$3$2$1(C76888c1<Boolean> c76888c1, C3143y c3143y, Continuation<? super SearchResultsSplitViewKt$FloatingMapButton$1$3$2$1> continuation) {
        super(2, continuation);
        this.$mapButtonVisibleState = c76888c1;
        this.$focusRequester = c3143y;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchResultsSplitViewKt$FloatingMapButton$1$3$2$1(this.$mapButtonVisibleState, this.$focusRequester, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            this.label = 1;
            if (C84143y0.m264760b(500L, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        if (this.$mapButtonVisibleState.mo240897a().booleanValue() && this.$mapButtonVisibleState.mo240898b().booleanValue()) {
            this.$focusRequester.m13095g();
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SearchResultsSplitViewKt$FloatingMapButton$1$3$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
