package com.expedia.cars.network.carapi.service;

import com.expedia.cars.data.feedback.CarFeedBackRequest;
import com.expedia.cars.data.feedback.CarFeedBackResponse;
import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* compiled from: CarApiService.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/cars/network/carapi/service/CarInterface;", "", "sendFeedBack", "Lretrofit2/Response;", "Lcom/expedia/cars/data/feedback/CarFeedBackResponse;", "url", "", ReqResponseLog.KEY_REQUEST, "Lcom/expedia/cars/data/feedback/CarFeedBackRequest;", "(Ljava/lang/String;Lcom/expedia/cars/data/feedback/CarFeedBackRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CarInterface {
    Object sendFeedBack(@NotNull String str, @NotNull CarFeedBackRequest carFeedBackRequest, @NotNull Continuation<? super Response<CarFeedBackResponse>> continuation);
}
