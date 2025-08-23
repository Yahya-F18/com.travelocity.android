package com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead;

import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* compiled from: DealsTypeaheadDataSource.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b`\u0018\u00002\u00020\u0001Jò\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u00062\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\b\b\u0001\u0010\u0012\u001a\u00020\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u00062\b\b\u0001\u0010\u0014\u001a\u00020\u00062\b\b\u0001\u0010\u0015\u001a\u00020\u00062\b\b\u0001\u0010\u0016\u001a\u00020\u000b2\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0018\u001a\u00020\r2\b\b\u0001\u0010\u0019\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\r2\b\b\u0001\u0010\u001b\u001a\u00020\r2\b\b\u0001\u0010\u001c\u001a\u00020\rH§@¢\u0006\u0002\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadDataSource;", "", "getTypeAhead", "Lretrofit2/Response;", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadResponse;", "query", "", Defaults.ABLY_AGENT_PARAM, "cookie", "client", "suggestionResultType", "", Navigation.NAV_IS_DEST_KEY, "", "expuserId", "features", CarConstants.KEY_LINE_OF_BUSINESS, "maxResults", "device", "guid", C20314k.a.f69542n, "format", "siteId", "lsLatLong", "alternate", "personalize", "trending", "drivable", "popularFilter", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZZZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public interface DealsTypeaheadDataSource {

    /* compiled from: DealsTypeaheadDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getTypeAhead$default(DealsTypeaheadDataSource dealsTypeaheadDataSource, String str, String str2, String str3, String str4, int i14, boolean z14, String str5, String str6, String str7, Integer num, String str8, String str9, String str10, String str11, int i15, String str12, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, Continuation continuation, int i16, Object obj) {
            if (obj == null) {
                return dealsTypeaheadDataSource.getTypeAhead(str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : str3, str4, i14, z14, str5, str6, str7, num, str8, str9, str10, str11, i15, str12, z15, z16, z17, z18, z19, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTypeAhead");
        }
    }

    @GET("/api/v4/typeahead/{query}")
    Object getTypeAhead(@Path("query") @NotNull String str, @Header("User-Agent") String str2, @Header("Cookie") String str3, @NotNull @Query("client") String str4, @Query("regiontype") int i14, @Query("dest") boolean z14, @NotNull @Query("expuserid") String str5, @Query("features") String str6, @Query("lob") String str7, @Query("maxresults") Integer num, @NotNull @Query("device") String str8, @NotNull @Query("guid") String str9, @NotNull @Query(C20314k.a.f69542n) String str10, @NotNull @Query("format") String str11, @Query("siteid") int i15, @Query("lslatlong") String str12, @Query("alternate") boolean z15, @Query("personalize") boolean z16, @Query("trending") boolean z17, @Query("drivable") boolean z18, @Query("popularFilter") boolean z19, @NotNull Continuation<? super Response<DealsTypeaheadResponse>> continuation);
}
