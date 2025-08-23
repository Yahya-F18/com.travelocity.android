package com.expedia.bookings.sdui.bottomSheet;

import com.expedia.bookings.itin.confirmation.common.wallet.WalletRepo;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsAddToWalletActionHandler.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsAddToWalletActionHandlerImpl;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsAddToWalletActionHandler;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletRepo;", "walletRepo", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletRepo;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "action", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletResponse;", "handle", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletRepo;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsAddToWalletActionHandlerImpl implements TripsAddToWalletActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final WalletRepo walletRepo;

    /* compiled from: TripsAddToWalletActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.bottomSheet.TripsAddToWalletActionHandlerImpl", m123675f = "TripsAddToWalletActionHandler.kt", m123676l = {21}, m123677m = "handle")
    /* renamed from: com.expedia.bookings.sdui.bottomSheet.TripsAddToWalletActionHandlerImpl$handle$1 */
    public static final class C122081 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C122081(Continuation<? super C122081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsAddToWalletActionHandlerImpl.this.handle(null, this);
        }
    }

    public TripsAddToWalletActionHandlerImpl(@NotNull WalletRepo walletRepo) {
        Intrinsics.checkNotNullParameter(walletRepo, "walletRepo");
        this.walletRepo = walletRepo;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.sdui.bottomSheet.TripsAddToWalletActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(@org.jetbrains.annotations.NotNull com.expedia.bookings.androidcommon.navigation.TripsAction r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends com.expedia.bookings.platformfeatures.result.EGResult<com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.sdui.bottomSheet.TripsAddToWalletActionHandlerImpl.C122081
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.sdui.bottomSheet.TripsAddToWalletActionHandlerImpl$handle$1 r0 = (com.expedia.bookings.sdui.bottomSheet.TripsAddToWalletActionHandlerImpl.C122081) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.sdui.bottomSheet.TripsAddToWalletActionHandlerImpl$handle$1 r0 = new com.expedia.bookings.sdui.bottomSheet.TripsAddToWalletActionHandlerImpl$handle$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            boolean r6 = r5 instanceof com.expedia.bookings.androidcommon.navigation.TripsAction.TripsAddToWalletAction
            if (r6 == 0) goto L4e
            com.expedia.bookings.itin.confirmation.common.wallet.WalletRepo r4 = r4.walletRepo
            com.expedia.bookings.androidcommon.navigation.TripsAction$TripsAddToWalletAction r5 = (com.expedia.bookings.androidcommon.navigation.TripsAction.TripsAddToWalletAction) r5
            java.lang.String r5 = r5.getPointOfSaleOrderReferenceNumber()
            r0.label = r3
            java.lang.Object r6 = r4.fetchWalletInfo(r5, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            aw3.i r4 = aw3.C5608k.m25661L(r6)
            return r4
        L4e:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.bottomSheet.TripsAddToWalletActionHandlerImpl.handle(com.expedia.bookings.androidcommon.navigation.TripsAction, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
