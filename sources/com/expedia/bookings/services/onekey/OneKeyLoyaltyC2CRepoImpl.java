package com.expedia.bookings.services.onekey;

import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyC2CRepo.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyC2CRepoImpl;", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyC2CRepo;", "client", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/IContextInputProvider;)V", "load", "Lkotlin/Result;", "Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$Data;", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", "load-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OneKeyLoyaltyC2CRepoImpl implements OneKeyLoyaltyC2CRepo {

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final IContextInputProvider contextInputProvider;

    public OneKeyLoyaltyC2CRepoImpl(@NotNull GraphQLCoroutinesClient client, @NotNull IContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepo
    /* renamed from: load-gIAlu-s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279914loadgIAlus(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<com.expedia.bookings.apollographql.AndroidClickToClaimToastQuery.Data>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl$load$1
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl$load$1 r0 = (com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl$load$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl$load$1 r0 = new com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl$load$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r7)
            goto L47
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.m122984b(r7)
            xv3.k0 r7 = xv3.C84060e1.m264495b()
            com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl$load$2 r2 = new com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl$load$2
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.label = r3
            java.lang.Object r7 = xv3.C84078i.m264606g(r7, r2, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r5 = r7.getValue()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl.mo279914loadgIAlus(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
