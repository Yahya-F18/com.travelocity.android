package com.expedia.bookings.services.trips;

import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.services.repo.EGOfflineDataSource;
import com.expedia.bookings.services.repo.GraphDataParser;
import com.expedia.bookings.services.repo.GraphSourceRepo;
import com.expedia.bookings.webview.WebViewConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import p703wg.DeleteRecentSearchMutation;

/* compiled from: DeleteRecentSearchRepo.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004BA\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/services/trips/DeleteRecentSearchRepoImpl;", "Lcom/expedia/bookings/services/repo/GraphSourceRepo;", "", "Lwg/g$b;", "Lcom/expedia/bookings/services/trips/DeleteRecentSearchRepo;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "offlineDataSource", "Lcom/expedia/bookings/services/trips/DeleteRecentSearchDataSource;", "networkDataSource", "Lcom/expedia/bookings/cache/RateLimiter;", "rateLimiter", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/services/repo/EGOfflineDataSource;Lcom/expedia/bookings/services/trips/DeleteRecentSearchDataSource;Lcom/expedia/bookings/cache/RateLimiter;)V", "recentSearchId", "", "deleteRecentSearchMutation", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/trips/DeleteRecentSearchDataSource;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DeleteRecentSearchRepoImpl extends GraphSourceRepo<String, DeleteRecentSearchMutation.Data, DeleteRecentSearchMutation.Data> implements DeleteRecentSearchRepo {

    @NotNull
    private final DeleteRecentSearchDataSource networkDataSource;

    /* compiled from: DeleteRecentSearchRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.services.trips.DeleteRecentSearchRepoImpl", m123675f = "DeleteRecentSearchRepo.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "deleteRecentSearchMutation")
    /* renamed from: com.expedia.bookings.services.trips.DeleteRecentSearchRepoImpl$deleteRecentSearchMutation$1 */
    public static final class C125981 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C125981(Continuation<? super C125981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeleteRecentSearchRepoImpl.this.deleteRecentSearchMutation(null, this);
        }
    }

    public /* synthetic */ DeleteRecentSearchRepoImpl(CoroutineContext coroutineContext, EGOfflineDataSource eGOfflineDataSource, DeleteRecentSearchDataSource deleteRecentSearchDataSource, RateLimiter rateLimiter, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineContext, eGOfflineDataSource, deleteRecentSearchDataSource, (i14 & 8) != 0 ? null : rateLimiter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeleteRecentSearchMutation.Data _init_$lambda$0(DeleteRecentSearchMutation.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.services.trips.DeleteRecentSearchRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object deleteRecentSearchMutation(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.services.trips.DeleteRecentSearchRepoImpl.C125981
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.services.trips.DeleteRecentSearchRepoImpl$deleteRecentSearchMutation$1 r0 = (com.expedia.bookings.services.trips.DeleteRecentSearchRepoImpl.C125981) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.trips.DeleteRecentSearchRepoImpl$deleteRecentSearchMutation$1 r0 = new com.expedia.bookings.services.trips.DeleteRecentSearchRepoImpl$deleteRecentSearchMutation$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L2a
            goto L44
        L2a:
            r5 = move-exception
            goto L4b
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.m122984b(r7)
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2a
            com.expedia.bookings.services.trips.DeleteRecentSearchDataSource r5 = r5.networkDataSource     // Catch: java.lang.Throwable -> L2a
            r0.label = r4     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r7 = r5.removeItem(r6, r0)     // Catch: java.lang.Throwable -> L2a
            if (r7 != r1) goto L44
            return r1
        L44:
            ma.e r7 = (ma.C46469e) r7     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r5 = kotlin.Result.m122974b(r7)     // Catch: java.lang.Throwable -> L2a
            goto L55
        L4b:
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Exception -> L71
            java.lang.Object r5 = kotlin.ResultKt.m122983a(r5)     // Catch: java.lang.Exception -> L71
            java.lang.Object r5 = kotlin.Result.m122974b(r5)     // Catch: java.lang.Exception -> L71
        L55:
            boolean r6 = kotlin.Result.m122979g(r5)     // Catch: java.lang.Exception -> L71
            if (r6 == 0) goto L5c
            r5 = 0
        L5c:
            ma.e r5 = (ma.C46469e) r5     // Catch: java.lang.Exception -> L71
            if (r5 == 0) goto L7b
            D extends ma.u0$a r5 = r5.data     // Catch: java.lang.Exception -> L71
            wg.g$b r5 = (p703wg.DeleteRecentSearchMutation.Data) r5     // Catch: java.lang.Exception -> L71
            if (r5 == 0) goto L7b
            wg.g$c r5 = r5.getDeleteRecentSearch()     // Catch: java.lang.Exception -> L71
            if (r5 == 0) goto L7b
            boolean r3 = r5.getIsSuccessful()     // Catch: java.lang.Exception -> L71
            goto L7b
        L71:
            r5 = move-exception
            java.lang.String r6 = "clear failure in abandonedCheckoutRepo"
            java.lang.String r5 = r5.toString()
            com.expedia.bookings.platformfeatures.Log.m41490e(r6, r5)
        L7b:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.trips.DeleteRecentSearchRepoImpl.deleteRecentSearchMutation(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteRecentSearchRepoImpl(@NotNull CoroutineContext coroutineContext, @NotNull EGOfflineDataSource<String, DeleteRecentSearchMutation.Data> offlineDataSource, @NotNull DeleteRecentSearchDataSource networkDataSource, RateLimiter<String> rateLimiter) {
        super(coroutineContext, offlineDataSource, networkDataSource, new GraphDataParser() { // from class: com.expedia.bookings.services.trips.a
            @Override // com.expedia.bookings.services.repo.GraphDataParser
            public final Object parse(InterfaceC46502u0.a aVar) {
                return DeleteRecentSearchRepoImpl._init_$lambda$0((DeleteRecentSearchMutation.Data) aVar);
            }
        }, rateLimiter);
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }
}
