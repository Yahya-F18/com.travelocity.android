package com.expedia.bookings.engagement.google.workers;

import android.content.Context;
import androidx.work.AbstractC4956u;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.expedia.bookings.engagement.google.GoogleEngageRepository;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import el3.C25046a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageSignInWorker.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/workers/GoogleEngageSignInWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "applicationContext", "Landroidx/work/WorkerParameters;", "workerParameters", "Lel3/a;", "engageTravelClient", "Lcom/expedia/bookings/engagement/google/GoogleEngageRepository;", "googleEngageRepository", "Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;", "googleEngageErrorHandler", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lel3/a;Lcom/expedia/bookings/engagement/google/GoogleEngageRepository;Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;)V", "Landroidx/work/u$a;", "publishSignInCard", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doWork", "Lel3/a;", "Lcom/expedia/bookings/engagement/google/GoogleEngageRepository;", "Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;", "", "componentName", "Ljava/lang/String;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageSignInWorker extends CoroutineWorker {
    public static final int $stable = 8;

    @NotNull
    private final String componentName;

    @NotNull
    private final C25046a engageTravelClient;

    @NotNull
    private final GoogleEngageErrorHandler googleEngageErrorHandler;

    @NotNull
    private final GoogleEngageRepository googleEngageRepository;

    /* compiled from: GoogleEngageSignInWorker.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker$doWork$2 */
    public /* synthetic */ class C112062 extends FunctionReferenceImpl implements Function1<Continuation<? super AbstractC4956u.a>, Object>, SuspendFunction {
        public C112062(Object obj) {
            super(1, obj, GoogleEngageSignInWorker.class, "publishSignInCard", "publishSignInCard(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super AbstractC4956u.a> continuation) {
            return ((GoogleEngageSignInWorker) this.receiver).publishSignInCard(continuation);
        }
    }

    /* compiled from: GoogleEngageSignInWorker.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker", m123675f = "GoogleEngageSignInWorker.kt", m123676l = {PendingPointsDialogFragment.HOTEL_DAYS, 40}, m123677m = "publishSignInCard")
    /* renamed from: com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker$publishSignInCard$1 */
    public static final class C112071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C112071(Continuation<? super C112071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageSignInWorker.this.publishSignInCard(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleEngageSignInWorker(@NotNull Context applicationContext, @NotNull WorkerParameters workerParameters, @NotNull C25046a engageTravelClient, @NotNull GoogleEngageRepository googleEngageRepository, @NotNull GoogleEngageErrorHandler googleEngageErrorHandler) {
        super(applicationContext, workerParameters);
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        Intrinsics.checkNotNullParameter(engageTravelClient, "engageTravelClient");
        Intrinsics.checkNotNullParameter(googleEngageRepository, "googleEngageRepository");
        Intrinsics.checkNotNullParameter(googleEngageErrorHandler, "googleEngageErrorHandler");
        this.engageTravelClient = engageTravelClient;
        this.googleEngageRepository = googleEngageRepository;
        this.googleEngageErrorHandler = googleEngageErrorHandler;
        this.componentName = "GoogleEngageSignInWorker";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object publishSignInCard(kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker.C112071
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker$publishSignInCard$1 r0 = (com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker.C112071) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker$publishSignInCard$1 r0 = new com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker$publishSignInCard$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker r6 = (com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker) r6
            kotlin.ResultKt.m122984b(r7)
            goto L88
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.L$1
            dl3.e$a r6 = (dl3.C22402e.a) r6
            java.lang.Object r2 = r0.L$0
            com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker r2 = (com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker) r2
            kotlin.ResultKt.m122984b(r7)
            goto L5f
        L44:
            kotlin.ResultKt.m122984b(r7)
            dl3.e$a r7 = new dl3.e$a
            r7.<init>()
            com.expedia.bookings.engagement.google.GoogleEngageRepository r2 = r6.googleEngageRepository
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r2 = r2.getSignInCardEntity(r0)
            if (r2 != r1) goto L5b
            goto L86
        L5b:
            r5 = r2
            r2 = r6
            r6 = r7
            r7 = r5
        L5f:
            bl3.l r7 = (bl3.C6716l) r7
            dl3.e$a r6 = r6.m65546b(r7)
            dl3.e r6 = r6.m65545a()
            java.lang.String r7 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            el3.a r7 = r2.engageTravelClient
            com.google.android.gms.tasks.Task r6 = r7.m74411h(r6)
            java.lang.String r7 = "publishUserAccountManagementRequest(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            r0.L$0 = r2
            r7 = 0
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r7 = com.expedia.bookings.utils.TaskUtilKt.await(r6, r0)
            if (r7 != r1) goto L87
        L86:
            return r1
        L87:
            r6 = r2
        L88:
            com.google.android.gms.tasks.Task r7 = (com.google.android.gms.tasks.Task) r7
            com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler r0 = r6.googleEngageErrorHandler
            int r1 = r6.getRunAttemptCount()
            java.lang.String r6 = r6.componentName
            androidx.work.u$a r6 = r0.getPublishingResult(r1, r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker.publishSignInCard(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public Object doWork(@NotNull Continuation<? super AbstractC4956u.a> continuation) {
        return this.googleEngageErrorHandler.validateConditionsForPublishing(getRunAttemptCount(), this.componentName, new C112062(this), continuation);
    }
}
