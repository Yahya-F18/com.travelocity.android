package com.expedia.bookings.androidcommon.location;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocationProvider.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.location.LocationProviderImpl", m123675f = "LocationProvider.kt", m123676l = {104}, m123677m = "fetchLastLocation-IoAF18A")
/* loaded from: classes3.dex */
public final class LocationProviderImpl$fetchLastLocation$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LocationProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationProviderImpl$fetchLastLocation$1(LocationProviderImpl locationProviderImpl, Continuation<? super LocationProviderImpl$fetchLastLocation$1> continuation) {
        super(continuation);
        this.this$0 = locationProviderImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo279861fetchLastLocationIoAF18A = this.this$0.mo279861fetchLastLocationIoAF18A(this);
        return objMo279861fetchLastLocationIoAF18A == C23268a.m68194g() ? objMo279861fetchLastLocationIoAF18A : Result.m122973a(objMo279861fetchLastLocationIoAF18A);
    }
}
