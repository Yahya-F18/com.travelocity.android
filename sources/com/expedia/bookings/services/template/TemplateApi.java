package com.expedia.bookings.services.template;

import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.template.TemplateContext;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* compiled from: TemplateApi.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/services/template/TemplateApi;", "", "fetchTemplate", "Lretrofit2/Response;", "Lcom/expedia/bookings/data/template/Template;", "context", "Lcom/expedia/bookings/data/template/TemplateContext;", "(Lcom/expedia/bookings/data/template/TemplateContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchExternal", "templateId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TemplateApi {
    @Headers({"Content-Type: application/json"})
    @GET("/experience-template/external")
    Object fetchExternal(@NotNull @Query("templateId") String str, @NotNull Continuation<? super Response<Template>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("/experience-template/template")
    Object fetchTemplate(@Body @NotNull TemplateContext templateContext, @NotNull Continuation<? super Response<Template>> continuation);
}
