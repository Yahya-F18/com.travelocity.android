package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* compiled from: TypeAheadDataSource.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J¼\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0014\u001a\u00020\u00062\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\b\u0001\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u00062\b\b\u0001\u0010\u001a\u001a\u00020\u00062\b\b\u0001\u0010\u001b\u001a\u00020\u00062\b\b\u0001\u0010\u001c\u001a\u00020\u00112\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u001e\u001a\u00020\u00132\b\b\u0001\u0010\u001f\u001a\u00020\u00132\b\b\u0001\u0010 \u001a\u00020\u00132\b\b\u0001\u0010!\u001a\u00020\u00132\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010#JZ\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00032\b\b\u0001\u0010&\u001a\u00020'2\b\b\u0001\u0010\u0016\u001a\u00020\u00062\b\b\u0001\u0010\u001a\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u00062\b\b\u0001\u0010\u0014\u001a\u00020\u00062\b\b\u0001\u0010\u001c\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u0013H§@¢\u0006\u0002\u0010(¨\u0006)"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadDataSource;", "", "getTypeAhead", "Lretrofit2/Response;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/TypeAheadResponse;", "query", "", Defaults.ABLY_AGENT_PARAM, "cookie", "xEbClient", "xClientId", "xClientVersion", "xHaClient", "xHaCtxMobileAppname", "xHaAndroidVersion", "client", "suggestionResultType", "", Navigation.NAV_IS_DEST_KEY, "", "expuserId", "features", CarConstants.KEY_LINE_OF_BUSINESS, "maxResults", "device", "guid", C20314k.a.f69542n, "format", "siteId", "lsLatLong", "alternate", "personalize", "trending", "popularFilter", "packageType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZZZZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRecentSearches", "Ljava/lang/Void;", "gaiaIdsList", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/GaiaIdsList;", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/GaiaIdsList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public interface TypeAheadDataSource {

    /* compiled from: TypeAheadDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getTypeAhead$default(TypeAheadDataSource typeAheadDataSource, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i14, boolean z14, String str11, String str12, String str13, Integer num, String str14, String str15, String str16, String str17, int i15, String str18, boolean z15, boolean z16, boolean z17, boolean z18, String str19, Continuation continuation, int i16, Object obj) {
            if (obj == null) {
                return typeAheadDataSource.getTypeAhead(str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : str3, (i16 & 8) != 0 ? null : str4, (i16 & 16) != 0 ? null : str5, (i16 & 32) != 0 ? null : str6, (i16 & 64) != 0 ? null : str7, (i16 & 128) != 0 ? null : str8, (i16 & 256) != 0 ? null : str9, str10, i14, z14, str11, str12, str13, num, str14, str15, str16, str17, i15, str18, z15, z16, z17, z18, (i16 & 67108864) != 0 ? null : str19, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTypeAhead");
        }
    }

    @POST("/api/v1/deletehistory")
    Object deleteRecentSearches(@Body @NotNull GaiaIdsList gaiaIdsList, @NotNull @Query("lob") String str, @NotNull @Query(C20314k.a.f69542n) String str2, @NotNull @Query("guid") String str3, @NotNull @Query("expuserid") String str4, @Query("siteid") int i14, @Query("dest") boolean z14, @NotNull Continuation<? super Response<Void>> continuation);

    @GET("/api/v4/typeahead/{query}")
    Object getTypeAhead(@Path("query") @NotNull String str, @Header("User-Agent") String str2, @Header("Cookie") String str3, @Header("x-eb-client") String str4, @Header("X-Client-Id") String str5, @Header("X-Client-Version") String str6, @Header("x-homeaway-client") String str7, @Header("x-ha-ctx-mobile-appname") String str8, @Header("x-homeaway-androidversion") String str9, @NotNull @Query("client") String str10, @Query("regiontype") int i14, @Query("dest") boolean z14, @NotNull @Query("expuserid") String str11, @Query("features") String str12, @Query("lob") String str13, @Query("maxresults") Integer num, @NotNull @Query("device") String str14, @NotNull @Query("guid") String str15, @NotNull @Query(C20314k.a.f69542n) String str16, @NotNull @Query("format") String str17, @Query("siteid") int i15, @Query("lslatlong") String str18, @Query("alternate") boolean z15, @Query("personalize") boolean z16, @Query("trending") boolean z17, @Query("popularFilter") boolean z18, @Query("pt") String str19, @NotNull Continuation<? super Response<TypeAheadResponse>> continuation);
}
