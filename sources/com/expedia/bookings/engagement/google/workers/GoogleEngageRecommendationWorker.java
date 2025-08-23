package com.expedia.bookings.engagement.google.workers;

import android.content.Context;
import androidx.work.AbstractC4956u;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.engagement.google.GoogleEngageRepository;
import com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase;
import com.expedia.bookings.webview.WebViewConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageRecommendationWorker.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/workers/GoogleEngageRecommendationWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "applicationContext", "Landroidx/work/WorkerParameters;", "workerParameters", "Lcom/expedia/bookings/engagement/google/GoogleEngageRepository;", "googleEngageRepository", "Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;", "googleEngageErrorHandler", "Lcom/expedia/bookings/engagement/google/usecase/PublishArticleEntitiesUseCase;", "publishArticleEntitiesUseCase", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/expedia/bookings/engagement/google/GoogleEngageRepository;Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;Lcom/expedia/bookings/engagement/google/usecase/PublishArticleEntitiesUseCase;)V", "Landroidx/work/u$a;", "publishRecommendationCluster", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doWork", "Lcom/expedia/bookings/engagement/google/GoogleEngageRepository;", "Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;", "Lcom/expedia/bookings/engagement/google/usecase/PublishArticleEntitiesUseCase;", "", "componentName", "Ljava/lang/String;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageRecommendationWorker extends CoroutineWorker {
    public static final int $stable = 8;

    @NotNull
    private final String componentName;

    @NotNull
    private final GoogleEngageErrorHandler googleEngageErrorHandler;

    @NotNull
    private final GoogleEngageRepository googleEngageRepository;

    @NotNull
    private final PublishArticleEntitiesUseCase publishArticleEntitiesUseCase;

    /* compiled from: GoogleEngageRecommendationWorker.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker$doWork$2 */
    public /* synthetic */ class C112042 extends FunctionReferenceImpl implements Function1<Continuation<? super AbstractC4956u.a>, Object>, SuspendFunction {
        public C112042(Object obj) {
            super(1, obj, GoogleEngageRecommendationWorker.class, "publishRecommendationCluster", "publishRecommendationCluster(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super AbstractC4956u.a> continuation) {
            return ((GoogleEngageRecommendationWorker) this.receiver).publishRecommendationCluster(continuation);
        }
    }

    /* compiled from: GoogleEngageRecommendationWorker.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker", m123675f = "GoogleEngageRecommendationWorker.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT, Presenter.FLAG_SKIP_ANIMATION_TIME, 36}, m123677m = "publishRecommendationCluster")
    /* renamed from: com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker$publishRecommendationCluster$1 */
    public static final class C112051 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C112051(Continuation<? super C112051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageRecommendationWorker.this.publishRecommendationCluster(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleEngageRecommendationWorker(@NotNull Context applicationContext, @NotNull WorkerParameters workerParameters, @NotNull GoogleEngageRepository googleEngageRepository, @NotNull GoogleEngageErrorHandler googleEngageErrorHandler, @NotNull PublishArticleEntitiesUseCase publishArticleEntitiesUseCase) {
        super(applicationContext, workerParameters);
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        Intrinsics.checkNotNullParameter(googleEngageRepository, "googleEngageRepository");
        Intrinsics.checkNotNullParameter(googleEngageErrorHandler, "googleEngageErrorHandler");
        Intrinsics.checkNotNullParameter(publishArticleEntitiesUseCase, "publishArticleEntitiesUseCase");
        this.googleEngageRepository = googleEngageRepository;
        this.googleEngageErrorHandler = googleEngageErrorHandler;
        this.publishArticleEntitiesUseCase = publishArticleEntitiesUseCase;
        this.componentName = "GoogleEngageRecommendationWorker";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object publishRecommendationCluster(kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker.C112051
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker$publishRecommendationCluster$1 r0 = (com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker.C112051) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker$publishRecommendationCluster$1 r0 = new com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker$publishRecommendationCluster$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.m122984b(r7)
            return r7
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            java.lang.Object r6 = r0.L$0
            com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker r6 = (com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker) r6
            kotlin.ResultKt.m122984b(r7)
            goto L66
        L3f:
            java.lang.Object r6 = r0.L$0
            com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker r6 = (com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker) r6
            kotlin.ResultKt.m122984b(r7)
            goto L57
        L47:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.bookings.engagement.google.GoogleEngageRepository r7 = r6.googleEngageRepository
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r7 = r7.getRecommendationCards(r0)
            if (r7 != r1) goto L57
            goto L81
        L57:
            java.util.List r7 = (java.util.List) r7
            com.expedia.bookings.engagement.google.GoogleEngageRepository r2 = r6.googleEngageRepository
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r2.mapToArticleEntities(r7, r0)
            if (r7 != r1) goto L66
            goto L81
        L66:
            java.util.List r7 = (java.util.List) r7
            com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase r2 = r6.publishArticleEntitiesUseCase
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.List r7 = kotlin.collections.C41062e.m123519f(r7)
            int r4 = r6.getRunAttemptCount()
            java.lang.String r6 = r6.componentName
            r5 = 0
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r2.execute(r7, r4, r6, r0)
            if (r6 != r1) goto L82
        L81:
            return r1
        L82:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker.publishRecommendationCluster(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public Object doWork(@NotNull Continuation<? super AbstractC4956u.a> continuation) {
        return this.googleEngageErrorHandler.validateConditionsForPublishing(getRunAttemptCount(), this.componentName, new C112042(this), continuation);
    }
}
