package com.expedia.analytics.uisprime;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.expedia.analytics.tracking.uisPrime.UISPrimeAPI;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeOfflineWorkManager.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/analytics/uisprime/UISPrimeOfflineWorkManager;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;", "eventStorage", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeAPI;", "uisPrimeAPI", "Lcom/google/gson/e;", "gson", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeAPI;Lcom/google/gson/e;)V", "Landroidx/work/u$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeAPI;", "Lcom/google/gson/e;", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UISPrimeOfflineWorkManager extends CoroutineWorker {

    @NotNull
    public static final String WORK_NAME = "UISPrime Offline Analytics";

    @NotNull
    private final UISPrimeEventStorage eventStorage;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final UISPrimeAPI uisPrimeAPI;

    /* compiled from: UISPrimeOfflineWorkManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.analytics.uisprime.UISPrimeOfflineWorkManager", m123675f = "UISPrimeOfflineWorkManager.kt", m123676l = {24}, m123677m = "doWork")
    /* renamed from: com.expedia.analytics.uisprime.UISPrimeOfflineWorkManager$doWork$1 */
    public static final class C96701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C96701(Continuation<? super C96701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UISPrimeOfflineWorkManager.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UISPrimeOfflineWorkManager(@NotNull Context appContext, @NotNull WorkerParameters workerParams, @NotNull UISPrimeEventStorage eventStorage, @NotNull UISPrimeAPI uisPrimeAPI, @NotNull C19427e gson) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        Intrinsics.checkNotNullParameter(eventStorage, "eventStorage");
        Intrinsics.checkNotNullParameter(uisPrimeAPI, "uisPrimeAPI");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.eventStorage = eventStorage;
        this.uisPrimeAPI = uisPrimeAPI;
        this.gson = gson;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.expedia.analytics.uisprime.UISPrimeOfflineWorkManager.C96701
            if (r0 == 0) goto L13
            r0 = r10
            com.expedia.analytics.uisprime.UISPrimeOfflineWorkManager$doWork$1 r0 = (com.expedia.analytics.uisprime.UISPrimeOfflineWorkManager.C96701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.analytics.uisprime.UISPrimeOfflineWorkManager$doWork$1 r0 = new com.expedia.analytics.uisprime.UISPrimeOfflineWorkManager$doWork$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L36
            java.lang.Object r9 = r0.L$1
            androidx.work.u$a r9 = (androidx.work.AbstractC4956u.a) r9
            java.lang.Object r0 = r0.L$0
            com.expedia.analytics.uisprime.UISPrimeOfflineWorkManager r0 = (com.expedia.analytics.uisprime.UISPrimeOfflineWorkManager) r0
            kotlin.ResultKt.m122984b(r10)
            r8 = r10
            r10 = r9
            r9 = r0
            r0 = r8
            goto L63
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            kotlin.ResultKt.m122984b(r10)
            vx3.a$a r10 = vx3.C78546a.INSTANCE
            java.lang.String r2 = "UISPrime WorkManager started"
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r10.mo246636a(r2, r5)
            androidx.work.u$a r10 = androidx.work.AbstractC4956u.a.m23594c()
            java.lang.String r2 = "success(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r2)
            com.expedia.analytics.uisprime.UISPrimeEventStorage r2 = r9.eventStorage
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r4
            java.lang.Object r0 = r2.getAllCachedFiles(r0)
            if (r0 != r1) goto L63
            return r1
        L63:
            java.util.List r0 = (java.util.List) r0
            vx3.a$a r1 = vx3.C78546a.INSTANCE
            int r2 = r0.size()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "UISPrime WorkManager processing "
            r5.append(r6)
            r5.append(r2)
            java.lang.String r2 = " events"
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r1.mo246636a(r2, r5)
            java.util.Iterator r0 = r0.iterator()
        L8a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Ldc
            java.lang.Object r1 = r0.next()
            java.io.File r1 = (java.io.File) r1
            r2 = 0
            java.lang.String r2 = gu3.C30750c.m91797i(r1, r2, r4, r2)     // Catch: java.lang.Exception -> Ld7
            com.google.gson.e r5 = r9.gson     // Catch: java.lang.Exception -> Ld7
            java.lang.Class<com.expedia.analytics.uisprime.UISPrimeEventStorageModel> r6 = com.expedia.analytics.uisprime.UISPrimeEventStorageModel.class
            java.lang.Object r2 = r5.m53906l(r2, r6)     // Catch: java.lang.Exception -> Ld7
            com.expedia.analytics.uisprime.UISPrimeEventStorageModel r2 = (com.expedia.analytics.uisprime.UISPrimeEventStorageModel) r2     // Catch: java.lang.Exception -> Ld7
            vx3.a$a r5 = vx3.C78546a.INSTANCE     // Catch: java.lang.Exception -> Ld7
            java.lang.String r6 = "UISPrime WorkManager Sending event"
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> Ld7
            r5.mo246636a(r6, r7)     // Catch: java.lang.Exception -> Ld7
            com.expedia.analytics.tracking.uisPrime.UISPrimeAPI r5 = r9.uisPrimeAPI     // Catch: java.lang.Exception -> Ld7
            com.expedia.analytics.tracking.uisPrime.UISPrimePayload r6 = r2.getPayload()     // Catch: java.lang.Exception -> Ld7
            java.lang.String r7 = r2.getPageId()     // Catch: java.lang.Exception -> Ld7
            java.lang.String r2 = r2.getViewId()     // Catch: java.lang.Exception -> Ld7
            retrofit2.Call r2 = r5.logOffline(r6, r7, r2)     // Catch: java.lang.Exception -> Ld7
            retrofit2.Response r2 = r2.execute()     // Catch: java.lang.Exception -> Ld7
            boolean r2 = r2.isSuccessful()     // Catch: java.lang.Exception -> Ld7
            if (r2 == 0) goto Ld2
            boolean r1 = r1.delete()     // Catch: java.lang.Exception -> Ld7
            kotlin.coroutines.jvm.internal.Boxing.m123669a(r1)     // Catch: java.lang.Exception -> Ld7
            goto L8a
        Ld2:
            androidx.work.u$a r10 = androidx.work.AbstractC4956u.a.m23593b()     // Catch: java.lang.Exception -> Ld7
            goto L8a
        Ld7:
            androidx.work.u$a r10 = androidx.work.AbstractC4956u.a.m23593b()
            goto L8a
        Ldc:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.analytics.uisprime.UISPrimeOfflineWorkManager.doWork(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
