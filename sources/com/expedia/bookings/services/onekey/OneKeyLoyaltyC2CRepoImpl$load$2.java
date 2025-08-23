package com.expedia.bookings.services.onekey;

import com.expedia.bookings.apollographql.AndroidClickToClaimToastQuery;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import xv3.InterfaceC84103o0;

/* compiled from: OneKeyLoyaltyC2CRepo.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/Result;", "Lcom/expedia/bookings/apollographql/AndroidClickToClaimToastQuery$Data;", "<anonymous>", "(Lxv3/o0;)Lkotlin/Result;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.services.onekey.OneKeyLoyaltyC2CRepoImpl$load$2", m123675f = "OneKeyLoyaltyC2CRepo.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class OneKeyLoyaltyC2CRepoImpl$load$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Result<? extends AndroidClickToClaimToastQuery.Data>>, Object> {
    final /* synthetic */ String $code;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OneKeyLoyaltyC2CRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyLoyaltyC2CRepoImpl$load$2(OneKeyLoyaltyC2CRepoImpl oneKeyLoyaltyC2CRepoImpl, String str, Continuation<? super OneKeyLoyaltyC2CRepoImpl$load$2> continuation) {
        super(2, continuation);
        this.this$0 = oneKeyLoyaltyC2CRepoImpl;
        this.$code = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OneKeyLoyaltyC2CRepoImpl$load$2 oneKeyLoyaltyC2CRepoImpl$load$2 = new OneKeyLoyaltyC2CRepoImpl$load$2(this.this$0, this.$code, continuation);
        oneKeyLoyaltyC2CRepoImpl$load$2.L$0 = obj;
        return oneKeyLoyaltyC2CRepoImpl$load$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<? extends AndroidClickToClaimToastQuery.Data>> continuation) {
        return invoke2(interfaceC84103o0, (Continuation<? super Result<AndroidClickToClaimToastQuery.Data>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM122974b;
        D d14;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        try {
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                OneKeyLoyaltyC2CRepoImpl oneKeyLoyaltyC2CRepoImpl = this.this$0;
                String str = this.$code;
                Result.Companion companion = Result.INSTANCE;
                AndroidClickToClaimToastQuery androidClickToClaimToastQuery = new AndroidClickToClaimToastQuery(oneKeyLoyaltyC2CRepoImpl.contextInputProvider.getContextInput(), str);
                GraphQLCoroutinesClient graphQLCoroutinesClient = oneKeyLoyaltyC2CRepoImpl.client;
                this.label = 1;
                obj = GraphQLCoroutinesClient.DefaultImpls.query$default(graphQLCoroutinesClient, androidClickToClaimToastQuery, null, null, this, 6, null);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            d14 = ((C46469e) obj).data;
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (d14 == 0) {
            throw new IllegalStateException("Empty response");
        }
        Intrinsics.m123812g(d14);
        objM122974b = Result.m122974b((AndroidClickToClaimToastQuery.Data) d14);
        return Result.m122973a(objM122974b);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<AndroidClickToClaimToastQuery.Data>> continuation) {
        return ((OneKeyLoyaltyC2CRepoImpl$load$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
