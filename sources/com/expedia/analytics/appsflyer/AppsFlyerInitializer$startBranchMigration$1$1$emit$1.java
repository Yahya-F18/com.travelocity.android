package com.expedia.analytics.appsflyer;

import com.expedia.analytics.appsflyer.AppsFlyerInitializer;
import com.expedia.analytics.legacy.branch.BranchInitResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AppsFlyerInitializer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.analytics.appsflyer.AppsFlyerInitializer$startBranchMigration$1$1", m123675f = "AppsFlyerInitializer.kt", m123676l = {117, 118}, m123677m = "emit")
/* loaded from: classes3.dex */
public final class AppsFlyerInitializer$startBranchMigration$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppsFlyerInitializer.C96551.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AppsFlyerInitializer$startBranchMigration$1$1$emit$1(AppsFlyerInitializer.C96551.AnonymousClass1<? super T> anonymousClass1, Continuation<? super AppsFlyerInitializer$startBranchMigration$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((BranchInitResult) null, (Continuation<? super Unit>) this);
    }
}
