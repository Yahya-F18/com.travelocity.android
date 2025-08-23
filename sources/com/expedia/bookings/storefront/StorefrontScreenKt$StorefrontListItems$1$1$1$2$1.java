package com.expedia.bookings.storefront;

import androidx.compose.foundation.lazy.LazyListState;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: StorefrontScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontListItems$1$1$1$2$1", m123675f = "StorefrontScreen.kt", m123676l = {492}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class StorefrontScreenKt$StorefrontListItems$1$1$1$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ LazyListState $internalScrollState;
    final /* synthetic */ int $offset;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorefrontScreenKt$StorefrontListItems$1$1$1$2$1(LazyListState lazyListState, int i14, int i15, Continuation<? super StorefrontScreenKt$StorefrontListItems$1$1$1$2$1> continuation) {
        super(2, continuation);
        this.$internalScrollState = lazyListState;
        this.$index = i14;
        this.$offset = i15;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StorefrontScreenKt$StorefrontListItems$1$1$1$2$1(this.$internalScrollState, this.$index, this.$offset, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            LazyListState lazyListState = this.$internalScrollState;
            int i15 = this.$index + this.$offset;
            this.label = 1;
            if (LazyListState.m7687H(lazyListState, i15, 0, this, 2, null) == objM68194g) {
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
        return ((StorefrontScreenKt$StorefrontListItems$1$1$1$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
