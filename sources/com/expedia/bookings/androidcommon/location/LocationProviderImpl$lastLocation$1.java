package com.expedia.bookings.androidcommon.location;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: LocationProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.location.LocationProviderImpl$lastLocation$1", m123675f = "LocationProvider.kt", m123676l = {44, 46}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class LocationProviderImpl$lastLocation$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LocationProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationProviderImpl$lastLocation$1(LocationProviderImpl locationProviderImpl, Continuation<? super LocationProviderImpl$lastLocation$1> continuation) {
        super(2, continuation);
        this.this$0 = locationProviderImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocationProviderImpl$lastLocation$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        if (r5.mo279862getCurrentLocationIoAF18A(r4) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L29
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.m122984b(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            r5.getValue()
            goto L48
        L17:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1f:
            kotlin.ResultKt.m122984b(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r5 = r5.getValue()
            goto L37
        L29:
            kotlin.ResultKt.m122984b(r5)
            com.expedia.bookings.androidcommon.location.LocationProviderImpl r5 = r4.this$0
            r4.label = r3
            java.lang.Object r5 = r5.mo279861fetchLastLocationIoAF18A(r4)
            if (r5 != r0) goto L37
            goto L47
        L37:
            boolean r5 = kotlin.Result.m122979g(r5)
            if (r5 == 0) goto L48
            com.expedia.bookings.androidcommon.location.LocationProviderImpl r5 = r4.this$0
            r4.label = r2
            java.lang.Object r4 = r5.mo279862getCurrentLocationIoAF18A(r4)
            if (r4 != r0) goto L48
        L47:
            return r0
        L48:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.location.LocationProviderImpl$lastLocation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((LocationProviderImpl$lastLocation$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
