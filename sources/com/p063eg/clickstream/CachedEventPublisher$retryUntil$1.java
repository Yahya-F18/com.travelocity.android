package com.p063eg.clickstream;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CachedEventPublisher.kt */
@Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.eg.clickstream.CachedEventPublisher", m123675f = "CachedEventPublisher.kt", m123676l = {170, 181, 181, 181, 181}, m123677m = "retryUntil$clickstream_sdk_android_release")
/* loaded from: classes12.dex */
public final class CachedEventPublisher$retryUntil$1<T> extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CachedEventPublisher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CachedEventPublisher$retryUntil$1(CachedEventPublisher cachedEventPublisher, Continuation<? super CachedEventPublisher$retryUntil$1> continuation) {
        super(continuation);
        this.this$0 = cachedEventPublisher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.retryUntil$clickstream_sdk_android_release(0, 0L, null, null, this);
    }
}
