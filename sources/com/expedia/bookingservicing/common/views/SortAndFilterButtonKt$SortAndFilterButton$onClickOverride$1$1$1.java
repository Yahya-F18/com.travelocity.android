package com.expedia.bookingservicing.common.views;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p813zj.UiFloatingActionButton;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: SortAndFilterButton.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookingservicing.common.views.SortAndFilterButtonKt$SortAndFilterButton$onClickOverride$1$1$1", m123675f = "SortAndFilterButton.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SortAndFilterButtonKt$SortAndFilterButton$onClickOverride$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC74590v $tracking;
    final /* synthetic */ UiFloatingActionButton $uiFloatingActionButton;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortAndFilterButtonKt$SortAndFilterButton$onClickOverride$1$1$1(UiFloatingActionButton uiFloatingActionButton, InterfaceC74590v interfaceC74590v, Continuation<? super SortAndFilterButtonKt$SortAndFilterButton$onClickOverride$1$1$1> continuation) {
        super(2, continuation);
        this.$uiFloatingActionButton = uiFloatingActionButton;
        this.$tracking = interfaceC74590v;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SortAndFilterButtonKt$SortAndFilterButton$onClickOverride$1$1$1(this.$uiFloatingActionButton, this.$tracking, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        UiFloatingActionButton.Analytics analytics = this.$uiFloatingActionButton.getAnalytics();
        if (analytics != null) {
            C68042r.m213549l(this.$tracking, analytics.getClientSideAnalytics());
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SortAndFilterButtonKt$SortAndFilterButton$onClickOverride$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
