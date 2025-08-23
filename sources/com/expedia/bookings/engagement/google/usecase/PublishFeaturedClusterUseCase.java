package com.expedia.bookings.engagement.google.usecase;

import com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import el3.C25046a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PublishFeaturedClusterUseCase.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u0010\u001a\u00020\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/usecase/PublishFeaturedClusterUseCase;", "", "Lel3/a;", "engageTravelClient", "Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;", "googleEngageErrorHandler", "<init>", "(Lel3/a;Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;)V", "", "Lbl3/i;", "featuredEntities", "", "runAttemptCount", "", "componentName", "Landroidx/work/u$a;", "execute", "(Ljava/util/List;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lel3/a;", "Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PublishFeaturedClusterUseCase {
    public static final int $stable = 8;

    @NotNull
    private final C25046a engageTravelClient;

    @NotNull
    private final GoogleEngageErrorHandler googleEngageErrorHandler;

    /* compiled from: PublishFeaturedClusterUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase", m123675f = "PublishFeaturedClusterUseCase.kt", m123676l = {PendingPointsDialogFragment.HOTEL_DAYS}, m123677m = "execute")
    /* renamed from: com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase$execute$1 */
    public static final class C111991 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C111991(Continuation<? super C111991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PublishFeaturedClusterUseCase.this.execute(null, 0, null, this);
        }
    }

    public PublishFeaturedClusterUseCase(@NotNull C25046a engageTravelClient, @NotNull GoogleEngageErrorHandler googleEngageErrorHandler) {
        Intrinsics.checkNotNullParameter(engageTravelClient, "engageTravelClient");
        Intrinsics.checkNotNullParameter(googleEngageErrorHandler, "googleEngageErrorHandler");
        this.engageTravelClient = engageTravelClient;
        this.googleEngageErrorHandler = googleEngageErrorHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object execute(@org.jetbrains.annotations.NotNull java.util.List<bl3.C6713i> r5, int r6, @org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase.C111991
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase$execute$1 r0 = (com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase.C111991) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase$execute$1 r0 = new com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase$execute$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            int r6 = r0.I$0
            java.lang.Object r4 = r0.L$1
            r7 = r4
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r4 = r0.L$0
            com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase r4 = (com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase) r4
            kotlin.ResultKt.m122984b(r8)
            goto L90
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            kotlin.ResultKt.m122984b(r8)
            bl3.h$a r8 = new bl3.h$a
            r8.<init>()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r5 = kotlin.collections.C41062e.m123519f(r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L50:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L60
            java.lang.Object r2 = r5.next()
            bl3.i r2 = (bl3.C6713i) r2
            r8.m29075a(r2)
            goto L50
        L60:
            dl3.b$a r5 = new dl3.b$a
            r5.<init>()
            bl3.h r8 = r8.m29076b()
            dl3.b$a r5 = r5.m65534b(r8)
            dl3.b r5 = r5.m65533a()
            java.lang.String r8 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r8)
            el3.a r8 = r4.engageTravelClient
            com.google.android.gms.tasks.Task r5 = r8.m74409f(r5)
            java.lang.String r8 = "publishFeaturedCluster(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r8)
            r0.L$0 = r4
            r0.L$1 = r7
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r8 = com.expedia.bookings.utils.TaskUtilKt.await(r5, r0)
            if (r8 != r1) goto L90
            return r1
        L90:
            com.google.android.gms.tasks.Task r8 = (com.google.android.gms.tasks.Task) r8
            com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler r4 = r4.googleEngageErrorHandler
            androidx.work.u$a r4 = r4.getPublishingResult(r6, r7, r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.usecase.PublishFeaturedClusterUseCase.execute(java.util.List, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
