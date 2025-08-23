package com.expedia.bookings.engagement.google.workers;

import androidx.work.AbstractC4956u;
import com.expedia.android.maps.logger.LogExceptionEvents;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.engagement.google.extensions.AppEngageTravelClientKt;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.google.android.engage.service.AppEngageException;
import com.google.android.gms.tasks.Task;
import el3.C25046a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageErrorHandler.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 )2\u00020\u0001:\u0001)B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ6\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u001c\u0010\u0012\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014JC\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ>\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\r2\u001c\u0010\u0012\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0086@¢\u0006\u0004\b \u0010!J)\u0010$\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\r2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030\"¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;", "", "Lel3/a;", "engageTravelClient", "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;", "googleEngageTelemetry", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lel3/a;Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "isExperimentEnabled", "()Z", "", "componentName", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Landroidx/work/u$a;", "onSuccess", "publishIfServiceAvailable", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageEventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "extraDetails", "", "error", "", "logEvent", "(Ljava/lang/String;Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageEventType;Ljava/util/Map;Ljava/lang/Throwable;)V", "", "runAttemptCount", "validateConditionsForPublishing", "(ILjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/gms/tasks/Task;", "task", "getPublishingResult", "(ILjava/lang/String;Lcom/google/android/gms/tasks/Task;)Landroidx/work/u$a;", "Lel3/a;", "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageTelemetry;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Companion", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageErrorHandler {

    @Deprecated
    @NotNull
    public static final String ERROR_CODE = "error_code";

    @Deprecated
    @NotNull
    public static final String RETRY_COUNT = "retry_count";

    @NotNull
    private final C25046a engageTravelClient;

    @NotNull
    private final GoogleEngageTelemetry googleEngageTelemetry;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: GoogleEngageErrorHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler$Companion;", "", "<init>", "()V", LogExceptionEvents.RETRY_COUNT, "", "ERROR_CODE", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: GoogleEngageErrorHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler", m123675f = "GoogleEngageErrorHandler.kt", m123676l = {72, 93}, m123677m = "publishIfServiceAvailable")
    /* renamed from: com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler$publishIfServiceAvailable$1 */
    public static final class C112001 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C112001(Continuation<? super C112001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageErrorHandler.this.publishIfServiceAvailable(null, null, this);
        }
    }

    /* compiled from: GoogleEngageErrorHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler", m123675f = "GoogleEngageErrorHandler.kt", m123676l = {38}, m123677m = "validateConditionsForPublishing")
    /* renamed from: com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler$validateConditionsForPublishing$1 */
    public static final class C112011 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C112011(Continuation<? super C112011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageErrorHandler.this.validateConditionsForPublishing(0, null, null, this);
        }
    }

    public GoogleEngageErrorHandler(@NotNull C25046a engageTravelClient, @NotNull GoogleEngageTelemetry googleEngageTelemetry, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(engageTravelClient, "engageTravelClient");
        Intrinsics.checkNotNullParameter(googleEngageTelemetry, "googleEngageTelemetry");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.engageTravelClient = engageTravelClient;
        this.googleEngageTelemetry = googleEngageTelemetry;
        this.tnLEvaluator = tnLEvaluator;
    }

    private final boolean isExperimentEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ENGAGE_SDK_GOOGLE_PLAY_STORE_COLLECTIONS, false, 2, null);
    }

    private final void logEvent(String componentName, GoogleEngageEventType eventType, Map<String, String> extraDetails, Throwable error) {
        this.googleEngageTelemetry.logEvent(componentName, eventType, extraDetails, error);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logEvent$default(GoogleEngageErrorHandler googleEngageErrorHandler, String str, GoogleEngageEventType googleEngageEventType, Map map, Throwable th4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            map = null;
        }
        if ((i14 & 8) != 0) {
            th4 = null;
        }
        googleEngageErrorHandler.logEvent(str, googleEngageEventType, map, th4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object publishIfServiceAvailable(java.lang.String r12, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a>, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler.C112001
            if (r0 == 0) goto L13
            r0 = r14
            com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler$publishIfServiceAvailable$1 r0 = (com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler.C112001) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler$publishIfServiceAvailable$1 r0 = new com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler$publishIfServiceAvailable$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r14)
            return r14
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            java.lang.Object r11 = r0.L$2
            r13 = r11
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            java.lang.Object r11 = r0.L$1
            r12 = r11
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r11 = r0.L$0
            com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler r11 = (com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler) r11
            kotlin.ResultKt.m122984b(r14)
        L45:
            r4 = r11
            r5 = r12
            goto L65
        L48:
            kotlin.ResultKt.m122984b(r14)
            el3.a r14 = r11.engageTravelClient
            com.google.android.gms.tasks.Task r14 = r14.m74408e()
            java.lang.String r2 = "isServiceAvailable(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r2)
            r0.L$0 = r11
            r0.L$1 = r12
            r0.L$2 = r13
            r0.label = r4
            java.lang.Object r14 = com.expedia.bookings.utils.TaskUtilKt.await(r14, r0)
            if (r14 != r1) goto L45
            goto Lb0
        L65:
            com.google.android.gms.tasks.Task r14 = (com.google.android.gms.tasks.Task) r14
            boolean r11 = r14.isSuccessful()
            if (r11 != 0) goto L81
            com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType r6 = com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType.TRANSIENT_FAILURE_RETRY
            java.lang.Exception r8 = r14.getException()
            r9 = 4
            r10 = 0
            r7 = 0
            logEvent$default(r4, r5, r6, r7, r8, r9, r10)
            androidx.work.u$a r11 = androidx.work.AbstractC4956u.a.m23593b()
            kotlin.jvm.internal.Intrinsics.m123812g(r11)
            return r11
        L81:
            java.lang.Object r11 = r14.getResult()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto La1
            com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType r6 = com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType.ENGAGE_SERVICE_NOT_AVAILABLE
            java.lang.Exception r8 = r14.getException()
            r9 = 4
            r10 = 0
            r7 = 0
            logEvent$default(r4, r5, r6, r7, r8, r9, r10)
            androidx.work.u$a r11 = androidx.work.AbstractC4956u.a.m23592a()
            kotlin.jvm.internal.Intrinsics.m123812g(r11)
            return r11
        La1:
            r11 = 0
            r0.L$0 = r11
            r0.L$1 = r11
            r0.L$2 = r11
            r0.label = r3
            java.lang.Object r11 = r13.invoke(r0)
            if (r11 != r1) goto Lb1
        Lb0:
            return r1
        Lb1:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler.publishIfServiceAvailable(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final AbstractC4956u.a getPublishingResult(int runAttemptCount, @NotNull String componentName, @NotNull Task<?> task) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            GoogleEngageTelemetry.logFeatureFlaggedEvent$default(this.googleEngageTelemetry, componentName, GoogleEngageEventType.WORK_SUCCEEDED, null, null, 12, null);
            AppEngageTravelClientKt.updateStatus(this.engageTravelClient, 0);
            AbstractC4956u.a aVarM23594c = AbstractC4956u.a.m23594c();
            Intrinsics.m123812g(aVarM23594c);
            return aVarM23594c;
        }
        Exception exception = task.getException();
        if (exception instanceof AppEngageException) {
            AppEngageException appEngageException = (AppEngageException) exception;
            if (appEngageException.m49526a() != 3) {
                logEvent(componentName, GoogleEngageEventType.SDK_INTERNAL_ERROR, C41076s.m123584f(TuplesKt.m122991a("error_code", String.valueOf(appEngageException.m49526a()))), exception);
                AbstractC4956u.a aVarM23592a = AbstractC4956u.a.m23592a();
                Intrinsics.m123812g(aVarM23592a);
                return aVarM23592a;
            }
        }
        logEvent(componentName, GoogleEngageEventType.TRANSIENT_FAILURE_RETRY, C41076s.m123584f(TuplesKt.m122991a(RETRY_COUNT, String.valueOf(runAttemptCount))), exception);
        AbstractC4956u.a aVarM23593b = AbstractC4956u.a.m23593b();
        Intrinsics.m123812g(aVarM23593b);
        return aVarM23593b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object validateConditionsForPublishing(int r12, @org.jetbrains.annotations.NotNull java.lang.String r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a>, ? extends java.lang.Object> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a> r15) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler.validateConditionsForPublishing(int, java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
