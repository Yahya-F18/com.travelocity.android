package com.expedia.bookings.itin.confirmation.common;

import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletRepo;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: WalletListenerImpl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR&\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/WalletListenerImpl;", "Lcom/expedia/bookings/itin/confirmation/common/WalletListener;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "repository", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "confirmationTracking", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletRepo;", "walletRepo", "Lxv3/k0;", "ioCoroutineDispatcher", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Law3/d0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletResponse;", CancelUrlParams.flow, "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletRepo;Lxv3/k0;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Law3/d0;)V", "", "walletButtonClicked", "()V", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "Lcom/expedia/bookings/itin/confirmation/common/wallet/WalletRepo;", "Lxv3/k0;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Law3/d0;", "Law3/i;", "walletFLow", "Law3/i;", "getWalletFLow", "()Law3/i;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class WalletListenerImpl implements WalletListener {
    public static final int $stable = 8;

    @NotNull
    private final ItinConfirmationTracking confirmationTracking;

    @NotNull
    private final CoroutineHelper coroutineHelper;

    @NotNull
    private final InterfaceC5595d0<EGResult<WalletResponse>> flow;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private final InterfaceC5604i<EGResult<WalletResponse>> walletFLow;

    @NotNull
    private final WalletRepo walletRepo;

    /* compiled from: WalletListenerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.WalletListenerImpl$walletButtonClicked$1", m123675f = "WalletListenerImpl.kt", m123676l = {27, 31, 31, WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.confirmation.common.WalletListenerImpl$walletButtonClicked$1 */
    public static final class C114181 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C114181(Continuation<? super C114181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WalletListenerImpl.this.new C114181(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
        
            if (r1.emit(r8, r7) != r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
        
            if (r8.emit(r1, r7) == r0) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L2f
                if (r1 == r5) goto L2b
                if (r1 == r4) goto L23
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                goto L1e
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                kotlin.ResultKt.m122984b(r8)
                goto La5
            L23:
                java.lang.Object r1 = r7.L$0
                aw3.d0 r1 = (aw3.InterfaceC5595d0) r1
                kotlin.ResultKt.m122984b(r8)
                goto L7a
            L2b:
                kotlin.ResultKt.m122984b(r8)
                goto L46
            L2f:
                kotlin.ResultKt.m122984b(r8)
                com.expedia.bookings.itin.confirmation.common.WalletListenerImpl r8 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.this
                aw3.d0 r8 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.access$getFlow$p(r8)
                com.expedia.bookings.platformfeatures.result.EGResult$Loading r1 = new com.expedia.bookings.platformfeatures.result.EGResult$Loading
                r1.<init>(r6)
                r7.label = r5
                java.lang.Object r8 = r8.emit(r1, r7)
                if (r8 != r0) goto L46
                goto La4
            L46:
                com.expedia.bookings.itin.confirmation.common.WalletListenerImpl r8 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.this
                com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking r8 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.access$getConfirmationTracking$p(r8)
                r8.trackAddToWalletClick()
                com.expedia.bookings.itin.confirmation.common.WalletListenerImpl r8 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.this
                com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository r8 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.access$getRepository$p(r8)
                com.expedia.bookings.itin.tripstore.data.Itin r8 = r8.getItin()
                if (r8 == 0) goto L60
                java.lang.String r8 = r8.getTripNumber()
                goto L61
            L60:
                r8 = r6
            L61:
                if (r8 == 0) goto L85
                com.expedia.bookings.itin.confirmation.common.WalletListenerImpl r1 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.this
                aw3.d0 r1 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.access$getFlow$p(r1)
                com.expedia.bookings.itin.confirmation.common.WalletListenerImpl r2 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.this
                com.expedia.bookings.itin.confirmation.common.wallet.WalletRepo r2 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.access$getWalletRepo$p(r2)
                r7.L$0 = r1
                r7.label = r4
                java.lang.Object r8 = r2.fetchWalletInfo(r8, r7)
                if (r8 != r0) goto L7a
                goto La4
            L7a:
                r7.L$0 = r6
                r7.label = r3
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto La5
                goto La4
            L85:
                com.expedia.bookings.itin.confirmation.common.WalletListenerImpl r8 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.this
                aw3.d0 r8 = com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.access$getFlow$p(r8)
                com.expedia.bookings.platformfeatures.result.EGResult$Error r1 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse r3 = new com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse
                r3.<init>(r6, r5)
                com.expedia.bookings.itin.confirmation.common.WalletThrowable r4 = new com.expedia.bookings.itin.confirmation.common.WalletThrowable
                java.lang.String r5 = "Error with Wallet Api"
                r4.<init>(r5)
                r1.<init>(r3, r4)
                r7.label = r2
                java.lang.Object r7 = r8.emit(r1, r7)
                if (r7 != r0) goto La5
            La4:
                return r0
            La5:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.confirmation.common.WalletListenerImpl.C114181.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C114181) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public WalletListenerImpl(@NotNull ItinConfirmationRepository repository, @NotNull ItinConfirmationTracking confirmationTracking, @NotNull WalletRepo walletRepo, @NotNull AbstractC84087k0 ioCoroutineDispatcher, @NotNull CoroutineHelper coroutineHelper, @NotNull InterfaceC5595d0<EGResult<WalletResponse>> flow) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(confirmationTracking, "confirmationTracking");
        Intrinsics.checkNotNullParameter(walletRepo, "walletRepo");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.repository = repository;
        this.confirmationTracking = confirmationTracking;
        this.walletRepo = walletRepo;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
        this.coroutineHelper = coroutineHelper;
        this.flow = flow;
        this.walletFLow = flow;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.WalletListener
    @NotNull
    public InterfaceC5604i<EGResult<WalletResponse>> getWalletFLow() {
        return this.walletFLow;
    }

    @Override // com.expedia.bookings.itin.confirmation.common.WalletListener
    public void walletButtonClicked() {
        C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.ioCoroutineDispatcher, null, 2, null), null, null, new C114181(null), 3, null);
    }
}
