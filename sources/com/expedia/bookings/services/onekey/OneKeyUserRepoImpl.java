package com.expedia.bookings.services.onekey;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* compiled from: OneKeyUserRepo.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/services/onekey/OneKeyUserRepoImpl;", "Lcom/expedia/bookings/services/onekey/OneKeyUserRepo;", "oneKeyUserApi", "Lcom/expedia/bookings/services/onekey/OneKeyUserApi;", "<init>", "(Lcom/expedia/bookings/services/onekey/OneKeyUserApi;)V", "fetchOneKeyUserData", "Lretrofit2/Response;", "Lcom/expedia/bookings/services/onekey/OneKeyUserApiResponse;", "siteId", "", "tuid", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OneKeyUserRepoImpl implements OneKeyUserRepo {

    @NotNull
    private final OneKeyUserApi oneKeyUserApi;

    public OneKeyUserRepoImpl(@NotNull OneKeyUserApi oneKeyUserApi) {
        Intrinsics.checkNotNullParameter(oneKeyUserApi, "oneKeyUserApi");
        this.oneKeyUserApi = oneKeyUserApi;
    }

    @Override // com.expedia.bookings.services.onekey.OneKeyUserRepo
    public Object fetchOneKeyUserData(int i14, int i15, @NotNull Continuation<? super Response<OneKeyUserApiResponse>> continuation) {
        return this.oneKeyUserApi.fetchOneKeyUserData(i14, i15, continuation);
    }
}
