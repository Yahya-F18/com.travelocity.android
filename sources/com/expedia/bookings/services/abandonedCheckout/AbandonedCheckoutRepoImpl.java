package com.expedia.bookings.services.abandonedCheckout;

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
import ss.AbandonedCheckoutQuery;

/* compiled from: AbandonedCheckoutRepo.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004BA\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutRepoImpl;", "Lcom/expedia/bookings/services/repo/GraphSourceRepo;", "", "Lss/b$d;", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutRepo;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "offlineDataSource", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutDataSource;", "networkDataSource", "Lcom/expedia/bookings/cache/RateLimiter;", "rateLimiter", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/services/repo/EGOfflineDataSource;Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutDataSource;Lcom/expedia/bookings/cache/RateLimiter;)V", "userId", "", "clear", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "Lcom/expedia/bookings/services/abandonedCheckout/AbandonedCheckoutDataSource;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AbandonedCheckoutRepoImpl extends GraphSourceRepo<String, AbandonedCheckoutQuery.Data, AbandonedCheckoutQuery.Data> implements AbandonedCheckoutRepo {

    @NotNull
    private final AbandonedCheckoutDataSource networkDataSource;

    @NotNull
    private final EGOfflineDataSource<String, AbandonedCheckoutQuery.Data> offlineDataSource;

    /* compiled from: AbandonedCheckoutRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepoImpl", m123675f = "AbandonedCheckoutRepo.kt", m123676l = {31, WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "clear")
    /* renamed from: com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepoImpl$clear$1 */
    public static final class C125261 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C125261(Continuation<? super C125261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbandonedCheckoutRepoImpl.this.clear(null, this);
        }
    }

    public /* synthetic */ AbandonedCheckoutRepoImpl(CoroutineContext coroutineContext, EGOfflineDataSource eGOfflineDataSource, AbandonedCheckoutDataSource abandonedCheckoutDataSource, RateLimiter rateLimiter, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineContext, eGOfflineDataSource, abandonedCheckoutDataSource, (i14 & 8) != 0 ? null : rateLimiter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbandonedCheckoutQuery.Data _init_$lambda$0(AbandonedCheckoutQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
    
        if (r9 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object clear(@org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepoImpl.C125261
            if (r0 == 0) goto L13
            r0 = r9
            com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepoImpl$clear$1 r0 = (com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepoImpl.C125261) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepoImpl$clear$1 r0 = new com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepoImpl$clear$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L42
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L2e
            goto L66
        L2e:
            r7 = move-exception
            goto L6d
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            java.lang.Object r7 = r0.L$0
            com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepoImpl r7 = (com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepoImpl) r7
            kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Exception -> L40
            goto L57
        L40:
            r7 = move-exception
            goto L94
        L42:
            kotlin.ResultKt.m122984b(r9)
            com.expedia.bookings.services.repo.EGOfflineDataSource<java.lang.String, ss.b$d> r9 = r7.offlineDataSource     // Catch: java.lang.Exception -> L40
            ss.b$d r2 = new ss.b$d     // Catch: java.lang.Exception -> L40
            r2.<init>(r6)     // Catch: java.lang.Exception -> L40
            r0.L$0 = r7     // Catch: java.lang.Exception -> L40
            r0.label = r5     // Catch: java.lang.Exception -> L40
            java.lang.Object r8 = r9.save(r8, r2, r0)     // Catch: java.lang.Exception -> L40
            if (r8 != r1) goto L57
            goto L65
        L57:
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2e
            com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutDataSource r7 = r7.networkDataSource     // Catch: java.lang.Throwable -> L2e
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L2e
            r0.label = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = r7.clear(r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L66
        L65:
            return r1
        L66:
            ma.e r9 = (ma.C46469e) r9     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r7 = kotlin.Result.m122974b(r9)     // Catch: java.lang.Throwable -> L2e
            goto L77
        L6d:
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE     // Catch: java.lang.Exception -> L40
            java.lang.Object r7 = kotlin.ResultKt.m122983a(r7)     // Catch: java.lang.Exception -> L40
            java.lang.Object r7 = kotlin.Result.m122974b(r7)     // Catch: java.lang.Exception -> L40
        L77:
            boolean r8 = kotlin.Result.m122979g(r7)     // Catch: java.lang.Exception -> L40
            if (r8 == 0) goto L7e
            goto L7f
        L7e:
            r6 = r7
        L7f:
            ma.e r6 = (ma.C46469e) r6     // Catch: java.lang.Exception -> L40
            if (r6 == 0) goto L9d
            D extends ma.u0$a r7 = r6.data     // Catch: java.lang.Exception -> L40
            xs.a$b r7 = (p751xs.DiscardAbandonedCheckoutMutation.Data) r7     // Catch: java.lang.Exception -> L40
            if (r7 == 0) goto L9d
            xs.a$c r7 = r7.getDiscardAbandonedCheckout()     // Catch: java.lang.Exception -> L40
            if (r7 == 0) goto L9d
            boolean r3 = r7.getIsSuccessful()     // Catch: java.lang.Exception -> L40
            goto L9d
        L94:
            java.lang.String r8 = "clear failure in abandonedCheckoutRepo"
            java.lang.String r7 = r7.toString()
            com.expedia.bookings.platformfeatures.Log.m41490e(r8, r7)
        L9d:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.abandonedCheckout.AbandonedCheckoutRepoImpl.clear(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbandonedCheckoutRepoImpl(@NotNull CoroutineContext coroutineContext, @NotNull EGOfflineDataSource<String, AbandonedCheckoutQuery.Data> offlineDataSource, @NotNull AbandonedCheckoutDataSource networkDataSource, RateLimiter<String> rateLimiter) {
        super(coroutineContext, offlineDataSource, networkDataSource, new GraphDataParser() { // from class: com.expedia.bookings.services.abandonedCheckout.b
            @Override // com.expedia.bookings.services.repo.GraphDataParser
            public final Object parse(InterfaceC46502u0.a aVar) {
                return AbandonedCheckoutRepoImpl._init_$lambda$0((AbandonedCheckoutQuery.Data) aVar);
            }
        }, rateLimiter);
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.offlineDataSource = offlineDataSource;
        this.networkDataSource = networkDataSource;
    }
}
