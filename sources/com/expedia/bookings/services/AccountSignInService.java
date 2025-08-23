package com.expedia.bookings.services;

import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.services.AccountSignInApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import retrofit2.Response;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;

/* compiled from: AccountSignInService.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/services/AccountSignInService;", "", "Lcom/expedia/bookings/services/AccountSignInApi;", "accountSignInApi", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Lcom/expedia/bookings/services/AccountSignInApi;Lws3/y;Lws3/y;)V", "Lws3/x;", "Lretrofit2/Response;", "Lorg/json/JSONObject;", "observer", "", "signInWithCookies", "(Lws3/x;)V", "Lcom/expedia/bookings/services/AccountSignInApi;", "Lws3/y;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AccountSignInService {

    @NotNull
    private final AccountSignInApi accountSignInApi;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public AccountSignInService(@NotNull AccountSignInApi accountSignInApi, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.SINGLE) @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(accountSignInApi, "accountSignInApi");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.accountSignInApi = accountSignInApi;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
    }

    public final void signInWithCookies(@NotNull InterfaceC80856x<Response<JSONObject>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        AccountSignInApi.DefaultImpls.signInWithCookies$default(this.accountSignInApi, false, false, null, 7, null).observeOn(this.observeOn).subscribeOn(this.subscribeOn).subscribe(observer);
    }
}
