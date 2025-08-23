package com.expedia.creditcard.wallet.data.repository;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.creditcard.wallet.data.model.DigitalWalletRequest;
import com.expedia.creditcard.wallet.data.remote.service.DigitalWalletService;
import com.expedia.creditcard.wallet.domain.repository.CreditCardWalletRepository;
import com.google.android.gms.common.ConnectionResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;

/* compiled from: DigitalWalletRepository.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/creditcard/wallet/data/repository/DigitalWalletRepository;", "Lcom/expedia/creditcard/wallet/domain/repository/CreditCardWalletRepository;", "Lcom/expedia/creditcard/wallet/data/remote/service/DigitalWalletService;", "apiService", "<init>", "(Lcom/expedia/creditcard/wallet/data/remote/service/DigitalWalletService;)V", "Lcom/expedia/creditcard/wallet/data/model/DigitalWalletRequest;", "provisionData", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "fetchCreditCardData", "(Lcom/expedia/creditcard/wallet/data/model/DigitalWalletRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/creditcard/wallet/data/remote/service/DigitalWalletService;", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DigitalWalletRepository implements CreditCardWalletRepository {
    public static final int $stable = 8;

    @NotNull
    private final DigitalWalletService apiService;

    /* compiled from: DigitalWalletRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.creditcard.wallet.data.repository.DigitalWalletRepository$fetchCreditCardData$2", m123675f = "DigitalWalletRepository.kt", m123676l = {22, ConnectionResult.API_DISABLED, 25, 27}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.creditcard.wallet.data.repository.DigitalWalletRepository$fetchCreditCardData$2 */
    public static final class C142742 extends SuspendLambda implements Function2<InterfaceC5606j<? super EGResult<? extends String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ DigitalWalletRequest $provisionData;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142742(DigitalWalletRequest digitalWalletRequest, Continuation<? super C142742> continuation) {
            super(2, continuation);
            this.$provisionData = digitalWalletRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C142742 c142742 = DigitalWalletRepository.this.new C142742(this.$provisionData, continuation);
            c142742.L$0 = obj;
            return c142742;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<String>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C142742) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
        
            if (r1.emit(r6, r8) == r0) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
        
            if (r1.emit(r4, r8) != r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a5, code lost:
        
            if (r1.emit(r3, r8) != r0) goto L34;
         */
        /* JADX WARN: Type inference failed for: r1v0, types: [aw3.j, int] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.label
                r2 = 0
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L37
                if (r1 == r6) goto L2f
                if (r1 == r5) goto L22
                if (r1 == r4) goto L15
                if (r1 != r3) goto L1a
            L15:
                kotlin.ResultKt.m122984b(r9)
                goto La8
            L1a:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L22:
                java.lang.Object r1 = r8.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                goto La8
            L2b:
                r9 = move-exception
                goto L68
            L2d:
                r9 = move-exception
                goto L7c
            L2f:
                java.lang.Object r1 = r8.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                goto L52
            L37:
                kotlin.ResultKt.m122984b(r9)
                java.lang.Object r9 = r8.L$0
                r1 = r9
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                com.expedia.creditcard.wallet.data.repository.DigitalWalletRepository r9 = com.expedia.creditcard.wallet.data.repository.DigitalWalletRepository.this     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                com.expedia.creditcard.wallet.data.remote.service.DigitalWalletService r9 = com.expedia.creditcard.wallet.data.repository.DigitalWalletRepository.access$getApiService$p(r9)     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                com.expedia.creditcard.wallet.data.model.DigitalWalletRequest r7 = r8.$provisionData     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                r8.L$0 = r1     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                r8.label = r6     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                java.lang.Object r9 = r9.getPassthruToIdiSdk(r7, r8)     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                if (r9 != r0) goto L52
                goto La7
            L52:
                okhttp3.ResponseBody r9 = (okhttp3.ResponseBody) r9     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Success     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                java.lang.String r9 = r9.string()     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                r6.<init>(r9)     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                r8.L$0 = r1     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                r8.label = r5     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                java.lang.Object r8 = r1.emit(r6, r8)     // Catch: java.lang.Exception -> L2b retrofit2.HttpException -> L2d
                if (r8 != r0) goto La8
                goto La7
            L68:
                com.expedia.bookings.platformfeatures.result.EGResult$Error r4 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                java.lang.String r5 = r9.getMessage()
                r4.<init>(r5, r9)
                r8.L$0 = r2
                r8.label = r3
                java.lang.Object r8 = r1.emit(r4, r8)
                if (r8 != r0) goto La8
                goto La7
            L7c:
                com.expedia.bookings.platformfeatures.result.EGResult$Error r3 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                java.lang.String r5 = r9.getMessage()
                int r6 = r9.code()
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                r7.append(r5)
                java.lang.String r5 = ", code: "
                r7.append(r5)
                r7.append(r6)
                java.lang.String r5 = r7.toString()
                r3.<init>(r5, r9)
                r8.L$0 = r2
                r8.label = r4
                java.lang.Object r8 = r1.emit(r3, r8)
                if (r8 != r0) goto La8
            La7:
                return r0
            La8:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.creditcard.wallet.data.repository.DigitalWalletRepository.C142742.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends String>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<String>>) interfaceC5606j, continuation);
        }
    }

    public DigitalWalletRepository(@NotNull DigitalWalletService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    @Override // com.expedia.creditcard.wallet.domain.repository.CreditCardWalletRepository
    public Object fetchCreditCardData(@NotNull DigitalWalletRequest digitalWalletRequest, @NotNull Continuation<? super InterfaceC5604i<? extends EGResult<String>>> continuation) {
        return C5608k.m25663N(C5608k.m25659J(new C142742(digitalWalletRequest, null)), C84060e1.m264495b());
    }
}
