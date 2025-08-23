package com.expedia.bookings.services;

import com.expedia.bookings.data.chatbot.ChatBotUrlResponse;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;
import ws3.AbstractC80849q;

/* compiled from: ChatBotUrlApi.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001JG\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\u000bJH\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0002H§@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\f2\b\b\u0001\u0010\u000f\u001a\u00020\u0002H§@¢\u0006\u0004\b\n\u0010\u0010J~\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\f2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u00022\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/services/ChatBotUrlApi;", "", "", "action", "appType", "deviceType", "pageName", "pageLocation", "Lws3/q;", "Lcom/expedia/bookings/data/chatbot/ChatBotUrlResponse;", "getChatBotUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "Lretrofit2/Response;", "fetchChatBotUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tripFolderId", CancelUrlParams.intent, "product", CancelUrlParams.orderNumber, "orderLineId", "getChatBotUrlWithIntent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ChatBotUrlApi {
    @GET("/m/api/chatbot/chatBotUrl")
    Object fetchChatBotUrl(@NotNull @Query("action") String str, @NotNull @Query("appType") String str2, @NotNull @Query("deviceType") String str3, @NotNull @Query("pageName") String str4, @NotNull @Query("pageLocation") String str5, @NotNull Continuation<? super Response<ChatBotUrlResponse>> continuation);

    @GET
    Object getChatBotUrl(@Url @NotNull String str, @NotNull Continuation<? super Response<ChatBotUrlResponse>> continuation);

    @GET("/m/api/chatbot/chatBotUrl")
    @NotNull
    AbstractC80849q<ChatBotUrlResponse> getChatBotUrl(@NotNull @Query("action") String action, @NotNull @Query("appType") String appType, @NotNull @Query("deviceType") String deviceType, @NotNull @Query("pageName") String pageName, @NotNull @Query("pageLocation") String pageLocation);

    @GET("/m/api/chatbot/chatBotUrl")
    Object getChatBotUrlWithIntent(@Query("tripFolderId") String str, @NotNull @Query(CancelUrlParams.intent) String str2, @NotNull @Query("product") String str3, @NotNull @Query(CancelUrlParams.orderNumber) String str4, @Query("orderLineId") String str5, @NotNull @Query("action") String str6, @NotNull @Query("appType") String str7, @NotNull @Query("deviceType") String str8, @NotNull @Query("pageName") String str9, @NotNull @Query("pageLocation") String str10, @NotNull Continuation<? super Response<ChatBotUrlResponse>> continuation);
}
