package com.expedia.bookings.services.crash;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrashReportingService.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/services/crash/CrashReportingServiceImpl;", "Lcom/expedia/bookings/services/crash/CrashReportingService;", "crashReportingApi", "Lcom/expedia/bookings/services/crash/CrashReportingApi;", "<init>", "(Lcom/expedia/bookings/services/crash/CrashReportingApi;)V", "reportCrash", "Lkotlin/Result;", "", "crashReport", "Lcom/expedia/bookings/services/crash/CrashReport;", "reportCrash-gIAlu-s", "(Lcom/expedia/bookings/services/crash/CrashReport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CrashReportingServiceImpl implements CrashReportingService {

    @NotNull
    private final CrashReportingApi crashReportingApi;

    public CrashReportingServiceImpl(@NotNull CrashReportingApi crashReportingApi) {
        Intrinsics.checkNotNullParameter(crashReportingApi, "crashReportingApi");
        this.crashReportingApi = crashReportingApi;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.services.crash.CrashReportingService
    /* renamed from: reportCrash-gIAlu-s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279913reportCrashgIAlus(@org.jetbrains.annotations.NotNull com.expedia.bookings.services.crash.CrashReport r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.services.crash.CrashReportingServiceImpl$reportCrash$1
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.services.crash.CrashReportingServiceImpl$reportCrash$1 r0 = (com.expedia.bookings.services.crash.CrashReportingServiceImpl$reportCrash$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.crash.CrashReportingServiceImpl$reportCrash$1 r0 = new com.expedia.bookings.services.crash.CrashReportingServiceImpl$reportCrash$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L77
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L77
            com.expedia.bookings.services.crash.CrashReportingApi r4 = r4.crashReportingApi     // Catch: java.lang.Throwable -> L77
            r0.label = r3     // Catch: java.lang.Throwable -> L77
            java.lang.Object r6 = r4.reportCrash(r5, r0)     // Catch: java.lang.Throwable -> L77
            if (r6 != r1) goto L41
            return r1
        L41:
            retrofit2.Response r6 = (retrofit2.Response) r6     // Catch: java.lang.Throwable -> L77
            boolean r4 = r6.isSuccessful()     // Catch: java.lang.Throwable -> L77
            if (r4 == 0) goto L52
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L77
            kotlin.Unit r4 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L77
            java.lang.Object r4 = kotlin.Result.m122974b(r4)     // Catch: java.lang.Throwable -> L77
            return r4
        L52:
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L77
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L77
            int r5 = r6.code()     // Catch: java.lang.Throwable -> L77
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L77
            r6.<init>()     // Catch: java.lang.Throwable -> L77
            java.lang.String r0 = "Report failed with error code: "
            r6.append(r0)     // Catch: java.lang.Throwable -> L77
            r6.append(r5)     // Catch: java.lang.Throwable -> L77
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L77
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r4 = kotlin.ResultKt.m122983a(r4)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r4 = kotlin.Result.m122974b(r4)     // Catch: java.lang.Throwable -> L77
            return r4
        L77:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.ResultKt.m122983a(r4)
            java.lang.Object r4 = kotlin.Result.m122974b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.crash.CrashReportingServiceImpl.mo279913reportCrashgIAlus(com.expedia.bookings.services.crash.CrashReport, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
