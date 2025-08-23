package com.expedia.hotels.searchresults.splitview;

import androidx.compose.p019ui.focus.C3143y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: SearchResultsSplitView.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.SearchResultsSplitViewKt$SearchResultsSplitView$showMap$1", m123675f = "SearchResultsSplitView.kt", m123676l = {72, 73}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SearchResultsSplitViewKt$SearchResultsSplitView$showMap$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SheetState $bottomSheetState;
    final /* synthetic */ C3143y $dragHandleFocusRequester;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultsSplitViewKt$SearchResultsSplitView$showMap$1(SheetState sheetState, C3143y c3143y, Continuation<? super SearchResultsSplitViewKt$SearchResultsSplitView$showMap$1> continuation) {
        super(2, continuation);
        this.$bottomSheetState = sheetState;
        this.$dragHandleFocusRequester = c3143y;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchResultsSplitViewKt$SearchResultsSplitView$showMap$1(this.$bottomSheetState, this.$dragHandleFocusRequester, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (xv3.C84143y0.m264760b(500, r4) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.m122984b(r5)
            goto L37
        L12:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1a:
            kotlin.ResultKt.m122984b(r5)
            goto L2c
        L1e:
            kotlin.ResultKt.m122984b(r5)
            com.expedia.hotels.searchresults.splitview.SheetState r5 = r4.$bottomSheetState
            r4.label = r3
            java.lang.Object r5 = r5.partialExpand(r4)
            if (r5 != r0) goto L2c
            goto L36
        L2c:
            r4.label = r2
            r1 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r5 = xv3.C84143y0.m264760b(r1, r4)
            if (r5 != r0) goto L37
        L36:
            return r0
        L37:
            androidx.compose.ui.focus.y r4 = r4.$dragHandleFocusRequester
            r4.m13095g()
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.splitview.SearchResultsSplitViewKt$SearchResultsSplitView$showMap$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SearchResultsSplitViewKt$SearchResultsSplitView$showMap$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
