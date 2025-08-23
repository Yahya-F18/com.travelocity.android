package com.expedia.hotels.searchresults;

import com.expedia.hotels.searchresults.splitview.SheetState;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.hotels.searchresults.HotelResultsPresenter$SplitViewContent$4$2$1$2$1$2", m123675f = "HotelResultsPresenter.kt", m123676l = {559, 561}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$SplitViewContent$4$2$1$2$1$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayDuration;
    final /* synthetic */ InterfaceC53449i1<Boolean> $isCardVisible$delegate;
    final /* synthetic */ SheetState $sheetState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelResultsPresenter$SplitViewContent$4$2$1$2$1$2(long j14, SheetState sheetState, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super HotelResultsPresenter$SplitViewContent$4$2$1$2$1$2> continuation) {
        super(2, continuation);
        this.$delayDuration = j14;
        this.$sheetState = sheetState;
        this.$isCardVisible$delegate = interfaceC53449i1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotelResultsPresenter$SplitViewContent$4$2$1$2$1$2(this.$delayDuration, this.$sheetState, this.$isCardVisible$delegate, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r7.partialExpand(r6) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.m122984b(r7)
            goto L3f
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            kotlin.ResultKt.m122984b(r7)
            goto L34
        L1e:
            kotlin.ResultKt.m122984b(r7)
            n0.i1<java.lang.Boolean> r7 = r6.$isCardVisible$delegate
            boolean r7 = com.expedia.hotels.searchresults.HotelResultsPresenter.access$SplitViewContent$lambda$12(r7)
            if (r7 == 0) goto L34
            long r4 = r6.$delayDuration
            r6.label = r3
            java.lang.Object r7 = xv3.C84143y0.m264760b(r4, r6)
            if (r7 != r0) goto L34
            goto L3e
        L34:
            com.expedia.hotels.searchresults.splitview.SheetState r7 = r6.$sheetState
            r6.label = r2
            java.lang.Object r7 = r7.partialExpand(r6)
            if (r7 != r0) goto L3f
        L3e:
            return r0
        L3f:
            n0.i1<java.lang.Boolean> r6 = r6.$isCardVisible$delegate
            r7 = 0
            com.expedia.hotels.searchresults.HotelResultsPresenter.access$SplitViewContent$lambda$13(r6, r7)
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.searchresults.HotelResultsPresenter$SplitViewContent$4$2$1$2$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((HotelResultsPresenter$SplitViewContent$4$2$1$2$1$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
