package com.expedia.bookings.storefront;

import com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$2$1;
import com.expedia.bookings.storefront.effect.StorefrontEffect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: StorefrontScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.storefront.StorefrontScreenKt$StorefrontScreen$2$1$1", m123675f = "StorefrontScreen.kt", m123676l = {216}, m123677m = "emit")
/* loaded from: classes5.dex */
public final class StorefrontScreenKt$StorefrontScreen$2$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StorefrontScreenKt$StorefrontScreen$2$1.C126481<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StorefrontScreenKt$StorefrontScreen$2$1$1$emit$1(StorefrontScreenKt$StorefrontScreen$2$1.C126481<? super T> c126481, Continuation<? super StorefrontScreenKt$StorefrontScreen$2$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c126481;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((StorefrontEffect) null, (Continuation<? super Unit>) this);
    }
}
