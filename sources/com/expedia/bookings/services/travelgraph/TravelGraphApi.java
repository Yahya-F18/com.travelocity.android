package com.expedia.bookings.services.travelgraph;

import com.expedia.bookings.data.EmptyResponse;
import com.expedia.bookings.data.travelgraph.TravelGraphUserHistoryResponse;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* compiled from: TravelGraphApi.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JY\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0002H'¢\u0006\u0004\b\f\u0010\rJJ\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\u0002H'¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/services/travelgraph/TravelGraphApi;", "", "", "siteId", C20314k.a.f69542n, "expUserId", "transactionGUID", "", "lobs", "guid", "Lws3/q;", "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse;", "fetchUserHistory", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lws3/q;", "fetchTravelGraphUserHistory", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lretrofit2/Response;", "Lcom/expedia/bookings/data/EmptyResponse;", "hideUserHistory", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TravelGraphApi {
    @GET("api/travelgraph/v1/travelGraphUserHistory/{siteId}/{locale}")
    Object fetchTravelGraphUserHistory(@Path("siteId") @NotNull String str, @Path(C20314k.a.f69542n) @NotNull String str2, @Query("expUserId") String str3, @NotNull @Query("lobs") List<String> list, @NotNull @Query("guid") String str4, @NotNull Continuation<? super TravelGraphUserHistoryResponse> continuation);

    @GET("api/travelgraph/v1/travelGraphUserHistory/{siteId}/{locale}")
    @NotNull
    AbstractC80849q<TravelGraphUserHistoryResponse> fetchUserHistory(@Path("siteId") @NotNull String siteId, @Path(C20314k.a.f69542n) @NotNull String locale, @Query("expUserId") String expUserId, @NotNull @Query("transactionGUID") String transactionGUID, @NotNull @Query("lobs") List<String> lobs, @NotNull @Query("guid") String guid);

    @POST("api/travelgraph/v1/travelGraphUserHistory/hide/{siteId}")
    @NotNull
    AbstractC80849q<Response<EmptyResponse>> hideUserHistory(@Path("siteId") @NotNull String siteId, @NotNull @Query("transactionGUID") String transactionGUID, @NotNull @Query("expUserId") String expUserId, @NotNull @Query("guid") String guid);
}
