package com.expedia.bookings.stories;

import androidx.compose.foundation.pager.PagerState;
import androidx.media3.exoplayer.InterfaceC4371k;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: StoriesComposables.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.stories.StoriesComposablesKt$Story$2$5$1", m123675f = "StoriesComposables.kt", m123676l = {180}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class StoriesComposablesKt$Story$2$5$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $pageIndex;
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ InterfaceC4371k $player;
    final /* synthetic */ StoriesActivityViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesComposablesKt$Story$2$5$1(StoriesActivityViewModel storiesActivityViewModel, InterfaceC4371k interfaceC4371k, int i14, PagerState pagerState, Continuation<? super StoriesComposablesKt$Story$2$5$1> continuation) {
        super(2, continuation);
        this.$viewModel = storiesActivityViewModel;
        this.$player = interfaceC4371k;
        this.$pageIndex = i14;
        this.$pagerState = pagerState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoriesComposablesKt$Story$2$5$1(this.$viewModel, this.$player, this.$pageIndex, this.$pagerState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            final PagerState pagerState = this.$pagerState;
            InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: com.expedia.bookings.stories.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(pagerState.getSettledPage());
                }
            }));
            InterfaceC5606j<Integer> interfaceC5606jCreatePageFlowCollector = this.$viewModel.createPageFlowCollector(this.$player, this.$pageIndex);
            this.label = 1;
            if (interfaceC5604iM25707t.collect(interfaceC5606jCreatePageFlowCollector, this) == objM68194g) {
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
        return ((StoriesComposablesKt$Story$2$5$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
