package com.expedia.bookings.services.abandonedCheckout;

import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.services.repo.EGOfflineDataSource;
import com.expedia.bookings.services.repo.GraphDataParser;
import com.expedia.bookings.services.repo.GraphSourceRepo;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import ss.HomePrepareCheckoutMutation;

/* compiled from: PrepareCheckoutRepo.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004BA\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutRepoImpl;", "Lcom/expedia/bookings/services/repo/GraphSourceRepo;", "", "Lss/c$b;", "Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutRepo;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "offlineDataSource", "Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutDataSource;", "networkDataSource", "Lcom/expedia/bookings/cache/RateLimiter;", "rateLimiter", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/services/repo/EGOfflineDataSource;Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutDataSource;Lcom/expedia/bookings/cache/RateLimiter;)V", "Lus/f0;", "homePrepareCheckoutAction", "Lkotlin/Result;", "Lma/e;", "prepareCheckoutMutation-gIAlu-s", "(Lus/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareCheckoutMutation", "Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutDataSource;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PrepareCheckoutRepoImpl extends GraphSourceRepo<String, HomePrepareCheckoutMutation.Data, HomePrepareCheckoutMutation.Data> implements PrepareCheckoutRepo {

    @NotNull
    private final PrepareCheckoutDataSource networkDataSource;

    public /* synthetic */ PrepareCheckoutRepoImpl(CoroutineContext coroutineContext, EGOfflineDataSource eGOfflineDataSource, PrepareCheckoutDataSource prepareCheckoutDataSource, RateLimiter rateLimiter, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineContext, eGOfflineDataSource, prepareCheckoutDataSource, (i14 & 8) != 0 ? null : rateLimiter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HomePrepareCheckoutMutation.Data _init_$lambda$0(HomePrepareCheckoutMutation.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepo
    /* renamed from: prepareCheckoutMutation-gIAlu-s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279912prepareCheckoutMutationgIAlus(@org.jetbrains.annotations.NotNull us.HomePrepareCheckoutAction r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<ma.C46469e<ss.HomePrepareCheckoutMutation.Data>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepoImpl$prepareCheckoutMutation$1
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepoImpl$prepareCheckoutMutation$1 r0 = (com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepoImpl$prepareCheckoutMutation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepoImpl$prepareCheckoutMutation$1 r0 = new com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepoImpl$prepareCheckoutMutation$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L48
            com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutDataSource r4 = r4.networkDataSource     // Catch: java.lang.Throwable -> L48
            r0.label = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r6 = r4.prepareCheckout(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r6 != r1) goto L41
            return r1
        L41:
            ma.e r6 = (ma.C46469e) r6     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.m122974b(r6)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.ResultKt.m122983a(r4)
            java.lang.Object r4 = kotlin.Result.m122974b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutRepoImpl.mo279912prepareCheckoutMutationgIAlus(us.f0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrepareCheckoutRepoImpl(@NotNull CoroutineContext coroutineContext, @NotNull EGOfflineDataSource<String, HomePrepareCheckoutMutation.Data> offlineDataSource, @NotNull PrepareCheckoutDataSource networkDataSource, RateLimiter<String> rateLimiter) {
        super(coroutineContext, offlineDataSource, networkDataSource, new GraphDataParser() { // from class: com.expedia.bookings.services.abandonedCheckout.c
            @Override // com.expedia.bookings.services.repo.GraphDataParser
            public final Object parse(InterfaceC46502u0.a aVar) {
                return PrepareCheckoutRepoImpl._init_$lambda$0((HomePrepareCheckoutMutation.Data) aVar);
            }
        }, rateLimiter);
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }
}
