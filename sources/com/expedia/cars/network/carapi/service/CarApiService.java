package com.expedia.cars.network.carapi.service;

import com.expedia.cars.data.feedback.CarFeedBackRequest;
import com.expedia.cars.data.feedback.CarFeedBackResponse;
import com.expedia.cars.network.carapi.service.CarApiService;
import com.expedia.cars.utils.ReqResponseLog;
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
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: CarApiService.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017R#\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/cars/network/carapi/service/CarApiService;", "Lcom/expedia/cars/network/carapi/service/CarInterface;", "interceptor", "Lokhttp3/Interceptor;", C20116a.f68531i, "", "okHttpClient", "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/Interceptor;Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "carInterfaceApi", "Lcom/expedia/cars/network/carapi/service/CarInterfaceApi;", "kotlin.jvm.PlatformType", "getCarInterfaceApi", "()Lcom/expedia/cars/network/carapi/service/CarInterfaceApi;", "carInterfaceApi$delegate", "Lkotlin/Lazy;", "sendFeedBack", "Lretrofit2/Response;", "Lcom/expedia/cars/data/feedback/CarFeedBackResponse;", "url", ReqResponseLog.KEY_REQUEST, "Lcom/expedia/cars/data/feedback/CarFeedBackRequest;", "(Ljava/lang/String;Lcom/expedia/cars/data/feedback/CarFeedBackRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class CarApiService implements CarInterface {
    public static final int $stable = 8;

    /* renamed from: carInterfaceApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carInterfaceApi;

    public CarApiService(@NotNull final Interceptor interceptor, @NotNull final String endpoint, @NotNull final OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        this.carInterfaceApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: c73.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarApiService.carInterfaceApi_delegate$lambda$0(endpoint, okHttpClient, interceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarInterfaceApi carInterfaceApi_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor) {
        return (CarInterfaceApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create(new C19428f().m53935c())).client(okHttpClient.newBuilder().addInterceptor(interceptor).build()).build().create(CarInterfaceApi.class);
    }

    private final CarInterfaceApi getCarInterfaceApi() {
        return (CarInterfaceApi) this.carInterfaceApi.getValue();
    }

    public static /* synthetic */ Object sendFeedBack$suspendImpl(CarApiService carApiService, String str, CarFeedBackRequest carFeedBackRequest, Continuation<? super Response<CarFeedBackResponse>> continuation) {
        return carApiService.getCarInterfaceApi().sendFeedBack(str, carFeedBackRequest, continuation);
    }

    @Override // com.expedia.cars.network.carapi.service.CarInterface
    public Object sendFeedBack(@NotNull String str, @NotNull CarFeedBackRequest carFeedBackRequest, @NotNull Continuation<? super Response<CarFeedBackResponse>> continuation) {
        return sendFeedBack$suspendImpl(this, str, carFeedBackRequest, continuation);
    }
}
