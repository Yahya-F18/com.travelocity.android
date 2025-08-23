package com.expedia.creditcard.wallet.data.remote.api;

import com.expedia.creditcard.wallet.data.model.DigitalWalletRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* compiled from: DigitalWalletApi.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/creditcard/wallet/data/remote/api/DigitalWalletApi;", "", "getPassthruToIdiSdk", "Lokhttp3/ResponseBody;", "provisionData", "Lcom/expedia/creditcard/wallet/data/model/DigitalWalletRequest;", "(Lcom/expedia/creditcard/wallet/data/model/DigitalWalletRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface DigitalWalletApi {
    @POST("/v1/creditcard/digital-wallet/provision")
    Object getPassthruToIdiSdk(@Body @NotNull DigitalWalletRequest digitalWalletRequest, @NotNull Continuation<? super ResponseBody> continuation);
}
