package com.p063eg.clickstream;

import com.google.gson.AbstractC19433k;
import com.p063eg.clickstream.android.ClickstreamApi;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* compiled from: CachedEventPublisher.kt */
@Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, m122960d2 = {"<anonymous>", "Lretrofit2/Response;", ""}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.eg.clickstream.CachedEventPublisher$send$result$1", m123675f = "CachedEventPublisher.kt", m123676l = {113}, m123677m = "invokeSuspend")
/* loaded from: classes12.dex */
public final class CachedEventPublisher$send$result$1 extends SuspendLambda implements Function1<Continuation<? super Response<Unit>>, Object> {
    final /* synthetic */ List<AbstractC19433k> $events;
    int label;
    final /* synthetic */ CachedEventPublisher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CachedEventPublisher$send$result$1(CachedEventPublisher cachedEventPublisher, List<? extends AbstractC19433k> list, Continuation<? super CachedEventPublisher$send$result$1> continuation) {
        super(1, continuation);
        this.this$0 = cachedEventPublisher;
        this.$events = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new CachedEventPublisher$send$result$1(this.this$0, this.$events, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 != 0) {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return obj;
        }
        ResultKt.m122984b(obj);
        ClickstreamApi clickstreamApi = this.this$0.api;
        List<AbstractC19433k> list = this.$events;
        this.label = 1;
        Object objPostEvent = clickstreamApi.postEvent(list, this);
        return objPostEvent == objM68194g ? objM68194g : objPostEvent;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Response<Unit>> continuation) {
        return ((CachedEventPublisher$send$result$1) create(continuation)).invokeSuspend(Unit.f159932a);
    }
}
