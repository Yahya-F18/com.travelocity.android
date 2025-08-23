package com.expedia.bookings.services.crash;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrashReportingService.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.services.crash.CrashReportingServiceImpl", m123675f = "CrashReportingService.kt", m123676l = {13}, m123677m = "reportCrash-gIAlu-s")
/* loaded from: classes5.dex */
public final class CrashReportingServiceImpl$reportCrash$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CrashReportingServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrashReportingServiceImpl$reportCrash$1(CrashReportingServiceImpl crashReportingServiceImpl, Continuation<? super CrashReportingServiceImpl$reportCrash$1> continuation) {
        super(continuation);
        this.this$0 = crashReportingServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo279913reportCrashgIAlus = this.this$0.mo279913reportCrashgIAlus(null, this);
        return objMo279913reportCrashgIAlus == C23268a.m68194g() ? objMo279913reportCrashgIAlus : Result.m122973a(objMo279913reportCrashgIAlus);
    }
}
