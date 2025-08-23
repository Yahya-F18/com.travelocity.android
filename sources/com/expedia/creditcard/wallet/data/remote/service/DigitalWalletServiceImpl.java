package com.expedia.creditcard.wallet.data.remote.service;

import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.creditcard.wallet.data.model.DigitalWalletRequest;
import com.expedia.creditcard.wallet.data.remote.api.DigitalWalletApi;
import com.expedia.creditcard.wallet.data.remote.service.DigitalWalletServiceImpl;
import com.google.gson.C19428f;
import com.salesforce.marketingcloud.config.C20116a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: DigitalWalletService.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/creditcard/wallet/data/remote/service/DigitalWalletServiceImpl;", "Lcom/expedia/creditcard/wallet/data/remote/service/DigitalWalletService;", C20116a.f68531i, "", "okHttpClient", "Lokhttp3/OkHttpClient;", "interceptor", "Lokhttp3/Interceptor;", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;)V", "api", "Lcom/expedia/creditcard/wallet/data/remote/api/DigitalWalletApi;", "getApi", "()Lcom/expedia/creditcard/wallet/data/remote/api/DigitalWalletApi;", "api$delegate", "Lkotlin/Lazy;", "getPassthruToIdiSdk", "Lokhttp3/ResponseBody;", "provisionData", "Lcom/expedia/creditcard/wallet/data/model/DigitalWalletRequest;", "(Lcom/expedia/creditcard/wallet/data/model/DigitalWalletRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DigitalWalletServiceImpl implements DigitalWalletService {
    public static final int $stable = 8;

    /* renamed from: api$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy api;

    public DigitalWalletServiceImpl(@BexUrl(url = BexUrls.f49119E3) @NotNull final String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final Interceptor interceptor) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.api = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: g73.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DigitalWalletServiceImpl.api_delegate$lambda$0(endpoint, okHttpClient, interceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigitalWalletApi api_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor) {
        return (DigitalWalletApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create(new C19428f().m53935c())).client(okHttpClient.newBuilder().addInterceptor(interceptor).build()).build().create(DigitalWalletApi.class);
    }

    private final DigitalWalletApi getApi() {
        Object value = this.api.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DigitalWalletApi) value;
    }

    @Override // com.expedia.creditcard.wallet.data.remote.service.DigitalWalletService
    public Object getPassthruToIdiSdk(@NotNull DigitalWalletRequest digitalWalletRequest, @NotNull Continuation<? super ResponseBody> continuation) {
        return getApi().getPassthruToIdiSdk(digitalWalletRequest, continuation);
    }
}
