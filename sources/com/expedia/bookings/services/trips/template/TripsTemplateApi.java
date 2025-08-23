package com.expedia.bookings.services.trips.template;

import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.template.TemplateContext;
import com.expedia.bookings.services.template.TemplateApi;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* compiled from: TripsTemplateApi.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/services/trips/template/TripsTemplateApi;", "Lcom/expedia/bookings/services/template/TemplateApi;", "fetchTemplate", "Lretrofit2/Response;", "Lcom/expedia/bookings/data/template/Template;", "context", "Lcom/expedia/bookings/data/template/TemplateContext;", "(Lcom/expedia/bookings/data/template/TemplateContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TripsTemplateApi extends TemplateApi {
    @Override // com.expedia.bookings.services.template.TemplateApi
    @Headers({"Content-Type: application/json"})
    @POST("/api/trips/experience/template")
    Object fetchTemplate(@Body @NotNull TemplateContext templateContext, @NotNull Continuation<? super Response<Template>> continuation);
}
