package com.expedia.bookings.services;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: EGRepo.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "Lkotlin/Result;", "<anonymous>", "(Lxv3/o0;)Lkotlin/Result;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.services.AbstractEGRepo$loadData$2", m123675f = "EGRepo.kt", m123676l = {22, Constants.MAX_NUMBER_OF_DAYS_SELECTED}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class AbstractEGRepo$loadData$2<T> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Result<? extends T>>, Object> {
    final /* synthetic */ P $params;
    int label;
    final /* synthetic */ AbstractEGRepo<P, R, T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractEGRepo$loadData$2(AbstractEGRepo<P, R, T> abstractEGRepo, P p14, Continuation<? super AbstractEGRepo$loadData$2> continuation) {
        super(2, continuation);
        this.this$0 = abstractEGRepo;
        this.$params = p14;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbstractEGRepo$loadData$2(this.this$0, this.$params, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (r5 == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r5 == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            kotlin.ResultKt.m122984b(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r5 = r6.getValue()
            goto L69
        L21:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.bookings.services.AbstractEGRepo<P, R, T> r6 = r5.this$0
            P r1 = r5.$params
            java.lang.Object r6 = r6.loadOfflineData(r1)
            com.expedia.bookings.services.AbstractEGRepo<P, R, T> r1 = r5.this$0
            P r4 = r5.$params
            boolean r1 = r1.shouldFetch(r4, r6)
            if (r1 == 0) goto L43
            com.expedia.bookings.services.AbstractEGRepo<P, R, T> r6 = r5.this$0
            P r1 = r5.$params
            r5.label = r3
            java.lang.Object r5 = com.expedia.bookings.services.AbstractEGRepo.m279907access$fetchAndParsegIAlus(r6, r1, r5)
            if (r5 != r0) goto L69
            goto L64
        L43:
            if (r6 != 0) goto L65
            com.expedia.bookings.services.AbstractEGRepo<P, R, T> r6 = r5.this$0
            P r1 = r5.$params
            boolean r6 = r6.allowNullResult(r1)
            if (r6 == 0) goto L58
            com.expedia.bookings.services.AbstractEGRepo<P, R, T> r6 = r5.this$0
            P r5 = r5.$params
            java.lang.Object r5 = r6.m279910handleNullResultIoAF18A(r5)
            goto L69
        L58:
            com.expedia.bookings.services.AbstractEGRepo<P, R, T> r6 = r5.this$0
            P r1 = r5.$params
            r5.label = r2
            java.lang.Object r5 = com.expedia.bookings.services.AbstractEGRepo.m279907access$fetchAndParsegIAlus(r6, r1, r5)
            if (r5 != r0) goto L69
        L64:
            return r0
        L65:
            java.lang.Object r5 = kotlin.Result.m122974b(r6)
        L69:
            kotlin.Result r5 = kotlin.Result.m122973a(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.AbstractEGRepo$loadData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<? extends T>> continuation) {
        return ((AbstractEGRepo$loadData$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
