package com.expedia.bookings.engagement.google.workers;

import android.content.Context;
import androidx.work.AbstractC4956u;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.expedia.bookings.engagement.google.GoogleEngageRepository;
import com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase;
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

/* compiled from: GoogleEngageFeaturedWorker.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/workers/GoogleEngageFeaturedWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "applicationContext", "Landroidx/work/WorkerParameters;", "workerParameters", "Lcom/expedia/bookings/engagement/google/GoogleEngageRepository;", "googleEngageRepository", "Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;", "googleEngageErrorHandler", "Lcom/expedia/bookings/engagement/google/usecase/PublishFeaturedClusterUseCase;", "publishFeaturedClusterUseCase", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/expedia/bookings/engagement/google/GoogleEngageRepository;Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;Lcom/expedia/bookings/engagement/google/usecase/PublishFeaturedClusterUseCase;)V", "Landroidx/work/u$a;", "publishFeaturedCluster", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doWork", "Lcom/expedia/bookings/engagement/google/GoogleEngageRepository;", "Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;", "Lcom/expedia/bookings/engagement/google/usecase/PublishFeaturedClusterUseCase;", "", "componentName", "Ljava/lang/String;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageFeaturedWorker extends CoroutineWorker {
    public static final int $stable = 8;

    @NotNull
    private final String componentName;

    @NotNull
    private final GoogleEngageErrorHandler googleEngageErrorHandler;

    @NotNull
    private final GoogleEngageRepository googleEngageRepository;

    @NotNull
    private final PublishFeaturedClusterUseCase publishFeaturedClusterUseCase;

    /* compiled from: GoogleEngageFeaturedWorker.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker$doWork$2 */
    public /* synthetic */ class C112022 extends FunctionReferenceImpl implements Function1<Continuation<? super AbstractC4956u.a>, Object>, SuspendFunction {
        public C112022(Object obj) {
            super(1, obj, GoogleEngageFeaturedWorker.class, "publishFeaturedCluster", "publishFeaturedCluster(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super AbstractC4956u.a> continuation) {
            return ((GoogleEngageFeaturedWorker) this.receiver).publishFeaturedCluster(continuation);
        }
    }

    /* compiled from: GoogleEngageFeaturedWorker.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker", m123675f = "GoogleEngageFeaturedWorker.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT, 32}, m123677m = "publishFeaturedCluster")
    /* renamed from: com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker$publishFeaturedCluster$1 */
    public static final class C112031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C112031(Continuation<? super C112031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageFeaturedWorker.this.publishFeaturedCluster(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleEngageFeaturedWorker(@NotNull Context applicationContext, @NotNull WorkerParameters workerParameters, @NotNull GoogleEngageRepository googleEngageRepository, @NotNull GoogleEngageErrorHandler googleEngageErrorHandler, @NotNull PublishFeaturedClusterUseCase publishFeaturedClusterUseCase) {
        super(applicationContext, workerParameters);
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        Intrinsics.checkNotNullParameter(googleEngageRepository, "googleEngageRepository");
        Intrinsics.checkNotNullParameter(googleEngageErrorHandler, "googleEngageErrorHandler");
        Intrinsics.checkNotNullParameter(publishFeaturedClusterUseCase, "publishFeaturedClusterUseCase");
        this.googleEngageRepository = googleEngageRepository;
        this.googleEngageErrorHandler = googleEngageErrorHandler;
        this.publishFeaturedClusterUseCase = publishFeaturedClusterUseCase;
        this.componentName = "GoogleEngageFeaturedWorker";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object publishFeaturedCluster(kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker.C112031
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker$publishFeaturedCluster$1 r0 = (com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker.C112031) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker$publishFeaturedCluster$1 r0 = new com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker$publishFeaturedCluster$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r8)
            return r8
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$1
            com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase r7 = (com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase) r7
            java.lang.Object r2 = r0.L$0
            com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker r2 = (com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker) r2
            kotlin.ResultKt.m122984b(r8)
            goto L58
        L40:
            kotlin.ResultKt.m122984b(r8)
            com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase r8 = r7.publishFeaturedClusterUseCase
            com.expedia.bookings.engagement.google.GoogleEngageRepository r2 = r7.googleEngageRepository
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r2 = r2.getGenericFeaturedEntities(r0)
            if (r2 != r1) goto L54
            goto L6d
        L54:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L58:
            java.util.List r8 = (java.util.List) r8
            int r4 = r2.getRunAttemptCount()
            java.lang.String r2 = r2.componentName
            r5 = 0
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = r7.execute(r8, r4, r2, r0)
            if (r7 != r1) goto L6e
        L6d:
            return r1
        L6e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker.publishFeaturedCluster(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public Object doWork(@NotNull Continuation<? super AbstractC4956u.a> continuation) {
        return this.googleEngageErrorHandler.validateConditionsForPublishing(getRunAttemptCount(), this.componentName, new C112022(this), continuation);
    }
}
