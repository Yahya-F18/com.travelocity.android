package com.expedia.bookings.loyalty;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.services.onekey.OneKeyUserApiResponse;
import com.expedia.bookings.services.onekey.OneKeyUserRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* compiled from: OneKeyUser.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/OneKeyUserImpl;", "Lcom/expedia/bookings/loyalty/OneKeyUser;", "Lcom/expedia/bookings/services/onekey/OneKeyUserRepo;", "oneKeyUserRepo", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lkotlin/coroutines/CoroutineContext;", "dispatcher", "<init>", "(Lcom/expedia/bookings/services/onekey/OneKeyUserRepo;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/tnl/TnLEvaluator;Lkotlin/coroutines/CoroutineContext;)V", "Lretrofit2/Response;", "Lcom/expedia/bookings/services/onekey/OneKeyUserApiResponse;", ReqResponseLog.KEY_RESPONSE, "", "handleResponse", "(Lretrofit2/Response;)V", "Lkotlin/Result;", "", "fetchOneKeyUserData-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchOneKeyUserData", "Lcom/expedia/bookings/services/onekey/OneKeyUserRepo;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lkotlin/coroutines/CoroutineContext;", "Law3/e0;", "_isUserOneKey", "Law3/e0;", "Law3/i;", "isUserOneKey", "Law3/i;", "()Law3/i;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OneKeyUserImpl implements OneKeyUser {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> _isUserOneKey;

    @NotNull
    private final CoroutineContext dispatcher;

    @NotNull
    private final InterfaceC5604i<Boolean> isUserOneKey;

    @NotNull
    private final OneKeyUserRepo oneKeyUserRepo;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final IUserStateManager userStateManager;

    public OneKeyUserImpl(@NotNull OneKeyUserRepo oneKeyUserRepo, @NotNull IUserStateManager userStateManager, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull TnLEvaluator tnLEvaluator, @BexDispatcher(BexDispatchers.f48983IO) @NotNull CoroutineContext dispatcher) {
        Intrinsics.checkNotNullParameter(oneKeyUserRepo, "oneKeyUserRepo");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.oneKeyUserRepo = oneKeyUserRepo;
        this.userStateManager = userStateManager;
        this.pointOfSaleSource = pointOfSaleSource;
        this.tnLEvaluator = tnLEvaluator;
        this.dispatcher = dispatcher;
        IUser user = userStateManager.getUserSource().getUser();
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.valueOf(user != null ? user.getOneKeyUserInfo() : false));
        this._isUserOneKey = interfaceC5597e0M25784a;
        this.isUserOneKey = interfaceC5597e0M25784a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleResponse(Response<OneKeyUserApiResponse> response) {
        if (response.isSuccessful()) {
            OneKeyUserApiResponse oneKeyUserApiResponseBody = response.body();
            boolean zIsUserOneKey = oneKeyUserApiResponseBody != null ? oneKeyUserApiResponseBody.isUserOneKey() : false;
            IUser user = this.userStateManager.getUserSource().getUser();
            if (user != null) {
                user.setOneKeyUserInfo(zIsUserOneKey);
            }
        } else {
            IUser user2 = this.userStateManager.getUserSource().getUser();
            if (user2 != null) {
                user2.setOneKeyUserInfo(false);
            }
        }
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this._isUserOneKey;
        IUser user3 = this.userStateManager.getUserSource().getUser();
        interfaceC5597e0.setValue(Boolean.valueOf(user3 != null ? user3.getOneKeyUserInfo() : false));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.loyalty.OneKeyUser
    /* renamed from: fetchOneKeyUserData-IoAF18A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279880fetchOneKeyUserDataIoAF18A(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Boolean>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.loyalty.OneKeyUserImpl$fetchOneKeyUserData$1
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.loyalty.OneKeyUserImpl$fetchOneKeyUserData$1 r0 = (com.expedia.bookings.loyalty.OneKeyUserImpl$fetchOneKeyUserData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.loyalty.OneKeyUserImpl$fetchOneKeyUserData$1 r0 = new com.expedia.bookings.loyalty.OneKeyUserImpl$fetchOneKeyUserData$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)
            goto L45
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.m122984b(r6)
            kotlin.coroutines.CoroutineContext r6 = r5.dispatcher
            com.expedia.bookings.loyalty.OneKeyUserImpl$fetchOneKeyUserData$2 r2 = new com.expedia.bookings.loyalty.OneKeyUserImpl$fetchOneKeyUserData$2
            r4 = 0
            r2.<init>(r5, r4)
            r0.label = r3
            java.lang.Object r6 = xv3.C84078i.m264606g(r6, r2, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r5 = r6.getValue()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.loyalty.OneKeyUserImpl.mo279880fetchOneKeyUserDataIoAF18A(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.loyalty.OneKeyUser
    @NotNull
    public InterfaceC5604i<Boolean> isUserOneKey() {
        return this.isUserOneKey;
    }
}
