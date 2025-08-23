package com.expedia.bookings.crash;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.crash.CrashReport;
import com.expedia.bookings.services.crash.CrashReportingService;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84078i;
import xv3.C84086k;
import xv3.C84097m2;
import xv3.InterfaceC84103o0;

/* compiled from: CrashDataStreamReporter.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/crash/CrashDataStreamReporter;", "", "Lxv3/o0;", "backgroundScope", "Lcom/expedia/bookings/crash/CrashReportGenerator;", "crashReportGenerator", "Lcom/expedia/bookings/services/crash/CrashReportingService;", "crashReportingService", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "<init>", "(Lxv3/o0;Lcom/expedia/bookings/crash/CrashReportGenerator;Lcom/expedia/bookings/services/crash/CrashReportingService;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "", "eventName", "Lcom/expedia/bookings/services/crash/CrashReport;", "report", "", "exception", "", "logEvent", "(Ljava/lang/String;Lcom/expedia/bookings/services/crash/CrashReport;Ljava/lang/Throwable;)V", "reportCrash", "(Ljava/lang/Throwable;)V", "Lxv3/o0;", "Lcom/expedia/bookings/crash/CrashReportGenerator;", "Lcom/expedia/bookings/services/crash/CrashReportingService;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CrashDataStreamReporter {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC84103o0 backgroundScope;

    @NotNull
    private final CrashReportGenerator crashReportGenerator;

    @NotNull
    private final CrashReportingService crashReportingService;

    @NotNull
    private final SystemEventLogger logger;

    /* compiled from: CrashDataStreamReporter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.crash.CrashDataStreamReporter$reportCrash$1", m123675f = "CrashDataStreamReporter.kt", m123676l = {ConnectionResult.API_DISABLED}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.crash.CrashDataStreamReporter$reportCrash$1 */
    public static final class C107101 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Throwable $exception;
        int label;

        /* compiled from: CrashDataStreamReporter.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.crash.CrashDataStreamReporter$reportCrash$1$1", m123675f = "CrashDataStreamReporter.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.crash.CrashDataStreamReporter$reportCrash$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ Throwable $exception;
            Object L$0;
            int label;
            final /* synthetic */ CrashDataStreamReporter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CrashDataStreamReporter crashDataStreamReporter, Throwable th4, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = crashDataStreamReporter;
                this.$exception = th4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$exception, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CrashReport crashReport;
                Object value;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    CrashDataStreamReporter.logEvent$default(this.this$0, "CRASH_REPORTING_INITIATED", null, null, 6, null);
                    CrashReport crashReportGenerateReport = this.this$0.crashReportGenerator.generateReport(this.$exception);
                    CrashReportingService crashReportingService = this.this$0.crashReportingService;
                    this.L$0 = crashReportGenerateReport;
                    this.label = 1;
                    Object objMo279913reportCrashgIAlus = crashReportingService.mo279913reportCrashgIAlus(crashReportGenerateReport, this);
                    if (objMo279913reportCrashgIAlus == objM68194g) {
                        return objM68194g;
                    }
                    crashReport = crashReportGenerateReport;
                    value = objMo279913reportCrashgIAlus;
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    CrashReport crashReport2 = (CrashReport) this.L$0;
                    ResultKt.m122984b(obj);
                    value = ((Result) obj).getValue();
                    crashReport = crashReport2;
                }
                if (Result.m122980h(value)) {
                    CrashDataStreamReporter.logEvent$default(this.this$0, "CRASH_REPORTING_SUCCESS", crashReport, null, 4, null);
                } else {
                    this.this$0.logEvent("CRASH_REPORTING_FAILURE", crashReport, Result.m122977e(value));
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C107101(Throwable th4, Continuation<? super C107101> continuation) {
            super(2, continuation);
            this.$exception = th4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CrashDataStreamReporter.this.new C107101(this.$exception, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C84097m2 c84097m2 = C84097m2.f346790d;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CrashDataStreamReporter.this, this.$exception, null);
                this.label = 1;
                if (C84078i.m264606g(c84097m2, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C107101) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CrashDataStreamReporter(@NotNull InterfaceC84103o0 backgroundScope, @NotNull CrashReportGenerator crashReportGenerator, @NotNull CrashReportingService crashReportingService, @NotNull SystemEventLogger logger) {
        Intrinsics.checkNotNullParameter(backgroundScope, "backgroundScope");
        Intrinsics.checkNotNullParameter(crashReportGenerator, "crashReportGenerator");
        Intrinsics.checkNotNullParameter(crashReportingService, "crashReportingService");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.backgroundScope = backgroundScope;
        this.crashReportGenerator = crashReportGenerator;
        this.crashReportingService = crashReportingService;
        this.logger = logger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logEvent(String eventName, CrashReport report, Throwable exception) {
        Map mapM123581c = C41076s.m123581c();
        mapM123581c.put("event", eventName);
        if (report != null) {
            mapM123581c.put("crashEventUUID", report.getEventHeader().getEventUUID());
            mapM123581c.put("crashEventName", report.getEventHeader().getEventName());
        }
        if (exception != null) {
            mapM123581c.put("crashError", InterfaceC20301b.a.f69438p);
        }
        this.logger.log(new CrashReportingEvent(null, 1, null), C41076s.m123580b(mapM123581c), exception);
    }

    public static /* synthetic */ void logEvent$default(CrashDataStreamReporter crashDataStreamReporter, String str, CrashReport crashReport, Throwable th4, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            crashReport = null;
        }
        if ((i14 & 4) != 0) {
            th4 = null;
        }
        crashDataStreamReporter.logEvent(str, crashReport, th4);
    }

    public final void reportCrash(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        C84086k.m264625d(this.backgroundScope, null, null, new C107101(exception, null), 3, null);
    }
}
