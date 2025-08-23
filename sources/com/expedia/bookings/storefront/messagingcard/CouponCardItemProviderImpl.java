package com.expedia.bookings.storefront.messagingcard;

import com.expedia.bookings.data.couponcredits.SDUICouponAndCredits;
import com.expedia.bookings.services.EGRepo;
import com.expedia.bookings.storefront.coupon.CouponCardItemFactory;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponCardItemProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010\rR\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/storefront/messagingcard/CouponCardItemProviderImpl;", "Lcom/expedia/bookings/storefront/messagingcard/CouponCardItemProvider;", "couponAndCreditsRepo", "Lcom/expedia/bookings/services/EGRepo;", "", "Lcom/expedia/bookings/data/couponcredits/SDUICouponAndCredits;", "couponCardItemFactory", "Lcom/expedia/bookings/storefront/coupon/CouponCardItemFactory;", "<init>", "(Lcom/expedia/bookings/services/EGRepo;Lcom/expedia/bookings/storefront/coupon/CouponCardItemFactory;)V", "couponCard", "Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;", "userId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CouponCardItemProviderImpl implements CouponCardItemProvider {
    public static final int $stable = 8;

    @NotNull
    private final EGRepo<String, SDUICouponAndCredits> couponAndCreditsRepo;

    @NotNull
    private final CouponCardItemFactory couponCardItemFactory;

    /* compiled from: CouponCardItemProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.storefront.messagingcard.CouponCardItemProviderImpl", m123675f = "CouponCardItemProvider.kt", m123676l = {20}, m123677m = "couponCard")
    /* renamed from: com.expedia.bookings.storefront.messagingcard.CouponCardItemProviderImpl$couponCard$1 */
    public static final class C126701 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C126701(Continuation<? super C126701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CouponCardItemProviderImpl.this.couponCard(null, this);
        }
    }

    public CouponCardItemProviderImpl(@NotNull EGRepo<String, SDUICouponAndCredits> couponAndCreditsRepo, @NotNull CouponCardItemFactory couponCardItemFactory) {
        Intrinsics.checkNotNullParameter(couponAndCreditsRepo, "couponAndCreditsRepo");
        Intrinsics.checkNotNullParameter(couponCardItemFactory, "couponCardItemFactory");
        this.couponAndCreditsRepo = couponAndCreditsRepo;
        this.couponCardItemFactory = couponCardItemFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.storefront.messagingcard.CouponCardItemProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object couponCard(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.androidcommon.uilistitem.CouponCardItem> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.storefront.messagingcard.CouponCardItemProviderImpl.C126701
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.storefront.messagingcard.CouponCardItemProviderImpl$couponCard$1 r0 = (com.expedia.bookings.storefront.messagingcard.CouponCardItemProviderImpl.C126701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.storefront.messagingcard.CouponCardItemProviderImpl$couponCard$1 r0 = new com.expedia.bookings.storefront.messagingcard.CouponCardItemProviderImpl$couponCard$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.L$0
            com.expedia.bookings.storefront.messagingcard.CouponCardItemProviderImpl r4 = (com.expedia.bookings.storefront.messagingcard.CouponCardItemProviderImpl) r4
            kotlin.ResultKt.m122984b(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r5 = r6.getValue()
            goto L4b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.bookings.services.EGRepo<java.lang.String, com.expedia.bookings.data.couponcredits.SDUICouponAndCredits> r6 = r4.couponAndCreditsRepo
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r6.mo279911loadDatagIAlus(r5, r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            boolean r6 = kotlin.Result.m122979g(r5)
            r0 = 0
            if (r6 == 0) goto L53
            r5 = r0
        L53:
            com.expedia.bookings.data.couponcredits.SDUICouponAndCredits r5 = (com.expedia.bookings.data.couponcredits.SDUICouponAndCredits) r5
            if (r5 == 0) goto L5e
            com.expedia.bookings.storefront.coupon.CouponCardItemFactory r4 = r4.couponCardItemFactory
            com.expedia.bookings.androidcommon.uilistitem.CouponCardItem r4 = r4.couponCardItem(r5)
            return r4
        L5e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.storefront.messagingcard.CouponCardItemProviderImpl.couponCard(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
