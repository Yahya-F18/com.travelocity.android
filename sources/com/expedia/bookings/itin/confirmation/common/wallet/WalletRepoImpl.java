package com.expedia.bookings.itin.confirmation.common.wallet;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WalletRepo.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletRepoImpl;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletRepo;", "walletApi", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletApi;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletApi;)V", "fetchWalletInfo", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletResponse;", "itineraryNumber", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class WalletRepoImpl implements WalletRepo {
    public static final int $stable = 8;

    @NotNull
    private final WalletApi walletApi;

    /* compiled from: WalletRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.wallet.WalletRepoImpl", m123675f = "WalletRepo.kt", m123676l = {17}, m123677m = "fetchWalletInfo")
    /* renamed from: com.expedia.bookings.itin.confirmation.common.wallet.WalletRepoImpl$fetchWalletInfo$1 */
    public static final class C114491 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C114491(Continuation<? super C114491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WalletRepoImpl.this.fetchWalletInfo(null, this);
        }
    }

    public WalletRepoImpl(@NotNull WalletApi walletApi) {
        Intrinsics.checkNotNullParameter(walletApi, "walletApi");
        this.walletApi = walletApi;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.itin.confirmation.common.wallet.WalletRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetchWalletInfo(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.platformfeatures.result.EGResult<com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.itin.confirmation.common.wallet.WalletRepoImpl.C114491
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.itin.confirmation.common.wallet.WalletRepoImpl$fetchWalletInfo$1 r0 = (com.expedia.bookings.itin.confirmation.common.wallet.WalletRepoImpl.C114491) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.itin.confirmation.common.wallet.WalletRepoImpl$fetchWalletInfo$1 r0 = new com.expedia.bookings.itin.confirmation.common.wallet.WalletRepoImpl$fetchWalletInfo$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Exception -> L73
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.bookings.itin.confirmation.common.wallet.WalletApi r4 = r4.walletApi     // Catch: java.lang.Exception -> L73
            r0.label = r3     // Catch: java.lang.Exception -> L73
            java.lang.Object r6 = r4.getWalletToken(r5, r0)     // Catch: java.lang.Exception -> L73
            if (r6 != r1) goto L3f
            return r1
        L3f:
            retrofit2.Response r6 = (retrofit2.Response) r6     // Catch: java.lang.Exception -> L73
            java.lang.Object r4 = r6.body()     // Catch: java.lang.Exception -> L73
            com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse r4 = (com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse) r4     // Catch: java.lang.Exception -> L73
            boolean r5 = r6.isSuccessful()     // Catch: java.lang.Exception -> L73
            java.lang.String r6 = "Error with Wallet Api"
            if (r5 == 0) goto L68
            if (r4 == 0) goto L68
            boolean r5 = r4.isError()     // Catch: java.lang.Exception -> L73
            if (r5 != 0) goto L5d
            com.expedia.bookings.platformfeatures.result.EGResult$Success r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Success     // Catch: java.lang.Exception -> L73
            r5.<init>(r4)     // Catch: java.lang.Exception -> L73
            return r5
        L5d:
            com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error     // Catch: java.lang.Exception -> L73
            java.lang.Throwable r0 = new java.lang.Throwable     // Catch: java.lang.Exception -> L73
            r0.<init>(r6)     // Catch: java.lang.Exception -> L73
            r5.<init>(r4, r0)     // Catch: java.lang.Exception -> L73
            return r5
        L68:
            com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error     // Catch: java.lang.Exception -> L73
            java.lang.Throwable r0 = new java.lang.Throwable     // Catch: java.lang.Exception -> L73
            r0.<init>(r6)     // Catch: java.lang.Exception -> L73
            r5.<init>(r4, r0)     // Catch: java.lang.Exception -> L73
            return r5
        L73:
            r4 = move-exception
            com.expedia.bookings.platformfeatures.result.EGResult$Error r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
            r6 = 0
            r5.<init>(r6, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.confirmation.common.wallet.WalletRepoImpl.fetchWalletInfo(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
