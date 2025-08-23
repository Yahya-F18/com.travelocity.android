package com.expedia.profile.personalinfo;

import com.expedia.profile.personalinfo.GQLFragmentCollectorImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GQLFragmentCollector.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.profile.personalinfo.GQLFragmentCollectorImpl$collect$1$1", m123675f = "GQLFragmentCollector.kt", m123676l = {43, 43}, m123677m = "invokeSuspend$doCollect")
/* loaded from: classes6.dex */
public final class GQLFragmentCollectorImpl$collect$1$1$doCollect$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public GQLFragmentCollectorImpl$collect$1$1$doCollect$1(Continuation<? super GQLFragmentCollectorImpl$collect$1$1$doCollect$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return GQLFragmentCollectorImpl.C177101.AnonymousClass1.invokeSuspend$doCollect(null, null, null, this);
    }
}
