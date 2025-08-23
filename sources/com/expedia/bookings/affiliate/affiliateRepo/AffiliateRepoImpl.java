package com.expedia.bookings.affiliate.affiliateRepo;

import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.C36723b4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateRepo.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/affiliate/affiliateRepo/AffiliateRepoImpl;", "Lcom/expedia/bookings/affiliate/affiliateRepo/AffiliateRepo;", "Ljj1/b4;", "affiliateViewModel", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "affiliateTokenSource", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlTestEvaluator", "<init>", "(Ljj1/b4;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "getAffiliateToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAffiliateToken", "Ljj1/b4;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AffiliateRepoImpl implements AffiliateRepo {
    public static final int $stable = 8;

    @NotNull
    private final AffiliateTokenSource affiliateTokenSource;

    @NotNull
    private final C36723b4 affiliateViewModel;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final TnLEvaluator tnlTestEvaluator;

    /* compiled from: AffiliateRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepoImpl", m123675f = "AffiliateRepo.kt", m123676l = {PendingPointsDialogFragment.HOTEL_DAYS}, m123677m = "getAffiliateToken")
    /* renamed from: com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepoImpl$getAffiliateToken$1 */
    public static final class C99771 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C99771(Continuation<? super C99771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AffiliateRepoImpl.this.getAffiliateToken(this);
        }
    }

    public AffiliateRepoImpl(@NotNull C36723b4 affiliateViewModel, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull AffiliateTokenSource affiliateTokenSource, @NotNull TnLEvaluator tnlTestEvaluator) {
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(affiliateTokenSource, "affiliateTokenSource");
        Intrinsics.checkNotNullParameter(tnlTestEvaluator, "tnlTestEvaluator");
        this.affiliateViewModel = affiliateViewModel;
        this.contextInputProvider = contextInputProvider;
        this.affiliateTokenSource = affiliateTokenSource;
        this.tnlTestEvaluator = tnlTestEvaluator;
    }

    @Override // com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepo
    public Object deleteAffiliateToken(@NotNull Continuation<? super Unit> continuation) {
        this.affiliateTokenSource.deleteAffiliateToken();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getAffiliateToken(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepoImpl.C99771
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepoImpl$getAffiliateToken$1 r0 = (com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepoImpl.C99771) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepoImpl$getAffiliateToken$1 r0 = new com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepoImpl$getAffiliateToken$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            kotlin.ResultKt.m122984b(r6)
            goto L6a
        L31:
            kotlin.ResultKt.m122984b(r6)
            jj1.f4 r6 = kotlin.C36771f4.f141304a
            com.expedia.bookings.services.graphql.BexApiContextInputProvider r2 = r5.contextInputProvider
            md0.u40 r2 = r2.getContextInput()
            r6.m110182m(r2)
            com.expedia.bookings.tnl.TnLEvaluator r2 = r5.tnlTestEvaluator
            com.expedia.bookings.data.tnl.TnLMVTValue r4 = com.expedia.bookings.data.tnl.TnLMVTValue.AFFILIATE_ANDROID
            boolean r2 = r2.isVariant(r4, r3)
            if (r2 == 0) goto L70
            com.expedia.bookings.tnl.TnLEvaluator r2 = r5.tnlTestEvaluator
            com.expedia.bookings.data.tnl.TnLMVTValue r4 = com.expedia.bookings.data.tnl.TnLMVTValue.AFFILIATE_POINT_OF_SALE_ANDROID
            boolean r2 = r2.isVariant(r4, r3)
            if (r2 == 0) goto L70
            jj1.b4 r2 = r5.affiliateViewModel
            r2.m109783Z3()
            aw3.s0 r6 = r6.m110175f()
            com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepoImpl$getAffiliateToken$2 r2 = new com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepoImpl$getAffiliateToken$2
            r2.<init>()
            r0.label = r3
            java.lang.Object r5 = r6.collect(r2, r0)
            if (r5 != r1) goto L6a
            return r1
        L6a:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        L70:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.affiliate.affiliateRepo.AffiliateRepoImpl.getAffiliateToken(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
