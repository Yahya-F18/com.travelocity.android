package com.p063eg.clickstream;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CachedEventWorker.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/clickstream/CachedEventWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", Navigation.CAR_SEARCH_PARAMS, "Lcom/eg/clickstream/CachedWorkerDelegate;", "cachedWorkerDelegate", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/eg/clickstream/CachedWorkerDelegate;)V", "Landroidx/work/u$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/eg/clickstream/CachedWorkerDelegate;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class CachedEventWorker extends CoroutineWorker {

    @NotNull
    private final CachedWorkerDelegate cachedWorkerDelegate;

    /* compiled from: CachedEventWorker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.clickstream.CachedEventWorker", m123675f = "CachedEventWorker.kt", m123676l = {17}, m123677m = "doWork")
    /* renamed from: com.eg.clickstream.CachedEventWorker$doWork$1 */
    public static final class C89571 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C89571(Continuation<? super C89571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CachedEventWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CachedEventWorker(@NotNull Context appContext, @NotNull WorkerParameters params, @NotNull CachedWorkerDelegate cachedWorkerDelegate) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(cachedWorkerDelegate, "cachedWorkerDelegate");
        this.cachedWorkerDelegate = cachedWorkerDelegate;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.p063eg.clickstream.CachedEventWorker.C89571
            if (r0 == 0) goto L13
            r0 = r5
            com.eg.clickstream.CachedEventWorker$doWork$1 r0 = (com.p063eg.clickstream.CachedEventWorker.C89571) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.clickstream.CachedEventWorker$doWork$1 r0 = new com.eg.clickstream.CachedEventWorker$doWork$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r5)
            com.eg.clickstream.CachedWorkerDelegate r4 = r4.cachedWorkerDelegate
            r0.label = r3
            java.lang.Object r5 = r4.doWork(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            if (r4 == 0) goto L4f
            androidx.work.u$a r4 = androidx.work.AbstractC4956u.a.m23594c()
            kotlin.jvm.internal.Intrinsics.m123812g(r4)
            return r4
        L4f:
            androidx.work.u$a r4 = androidx.work.AbstractC4956u.a.m23593b()
            kotlin.jvm.internal.Intrinsics.m123812g(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.clickstream.CachedEventWorker.doWork(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
