package com.expedia.bookings.loyalty;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.services.onekey.OneKeyUserRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import du3.C23268a;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import retrofit2.Response;
import xv3.InterfaceC84103o0;

/* compiled from: OneKeyUser.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/Result;", "", "<anonymous>", "(Lxv3/o0;)Lkotlin/Result;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.loyalty.OneKeyUserImpl$fetchOneKeyUserData$2", m123675f = "OneKeyUser.kt", m123676l = {44}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class OneKeyUserImpl$fetchOneKeyUserData$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Result<? extends Boolean>>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OneKeyUserImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyUserImpl$fetchOneKeyUserData$2(OneKeyUserImpl oneKeyUserImpl, Continuation<? super OneKeyUserImpl$fetchOneKeyUserData$2> continuation) {
        super(2, continuation);
        this.this$0 = oneKeyUserImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OneKeyUserImpl$fetchOneKeyUserData$2 oneKeyUserImpl$fetchOneKeyUserData$2 = new OneKeyUserImpl$fetchOneKeyUserData$2(this.this$0, continuation);
        oneKeyUserImpl$fetchOneKeyUserData$2.L$0 = obj;
        return oneKeyUserImpl$fetchOneKeyUserData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<? extends Boolean>> continuation) {
        return invoke2(interfaceC84103o0, (Continuation<? super Result<Boolean>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM122974b;
        OneKeyUserImpl oneKeyUserImpl;
        OneKeyUserImpl oneKeyUserImpl2;
        String tuidString;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        try {
        } catch (Throwable th4) {
            Result.Companion companion = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            oneKeyUserImpl = this.this$0;
            Result.Companion companion2 = Result.INSTANCE;
            int i15 = 0;
            if (!oneKeyUserImpl.userStateManager.isUserAuthenticated() || oneKeyUserImpl.userStateManager.getUserSource().getUser() == null || !TnLEvaluator.DefaultImpls.isVariant$default(oneKeyUserImpl.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
                oneKeyUserImpl._isUserOneKey.setValue(Boxing.m123669a(false));
                objM122974b = Result.m122974b(Boxing.m123669a(((Boolean) oneKeyUserImpl._isUserOneKey.getValue()).booleanValue()));
                return Result.m122973a(objM122974b);
            }
            OneKeyUserRepo oneKeyUserRepo = oneKeyUserImpl.oneKeyUserRepo;
            int siteId = oneKeyUserImpl.pointOfSaleSource.getPointOfSale().getSiteId();
            IUser user = oneKeyUserImpl.userStateManager.getUserSource().getUser();
            if (user != null && (tuidString = user.getTuidString()) != null) {
                i15 = Integer.parseInt(tuidString);
            }
            this.L$0 = oneKeyUserImpl;
            this.label = 1;
            Object objFetchOneKeyUserData = oneKeyUserRepo.fetchOneKeyUserData(siteId, i15, this);
            if (objFetchOneKeyUserData == objM68194g) {
                return objM68194g;
            }
            obj = objFetchOneKeyUserData;
            oneKeyUserImpl2 = oneKeyUserImpl;
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oneKeyUserImpl2 = (OneKeyUserImpl) this.L$0;
            ResultKt.m122984b(obj);
        }
        Response response = (Response) obj;
        oneKeyUserImpl2.handleResponse(response);
        if (response.isSuccessful()) {
            oneKeyUserImpl = oneKeyUserImpl2;
            objM122974b = Result.m122974b(Boxing.m123669a(((Boolean) oneKeyUserImpl._isUserOneKey.getValue()).booleanValue()));
            return Result.m122973a(objM122974b);
        }
        throw new IOException("Failed to fetch OneKey user data. Response code: " + response.code());
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<Boolean>> continuation) {
        return ((OneKeyUserImpl$fetchOneKeyUserData$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
