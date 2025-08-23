package com.expedia.shopping.repository.suggestions.datasource.network;

import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* compiled from: SuggestionService.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0087\u0001\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/shopping/repository/suggestions/datasource/network/SuggestionService;", "", "", "query", "", "suggestionResultType", "", Navigation.NAV_IS_DEST_KEY, "features", CarConstants.KEY_LINE_OF_BUSINESS, "maxResults", "packageType", "regionId", "abTest", "personalize", "Lws3/q;", "Lcom/expedia/bookings/data/SuggestionV4Response;", "suggestV4", "(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lws3/q;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface SuggestionService {

    /* compiled from: SuggestionService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80849q suggestV4$default(SuggestionService suggestionService, String str, int i14, boolean z14, String str2, String str3, Integer num, String str4, String str5, String str6, Boolean bool, int i15, Object obj) {
            if (obj == null) {
                return suggestionService.suggestV4(str, i14, z14, str2, str3, num, str4, str5, str6, (i15 & 512) != 0 ? null : bool);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: suggestV4");
        }
    }

    @GET("/api/v4/typeahead/{query}")
    @NotNull
    AbstractC80849q<SuggestionV4Response> suggestV4(@Path("query") @NotNull String query, @Query("regiontype") int suggestionResultType, @Query("dest") boolean isDest, @Query("features") String features, @Query("lob") String lineOfBusiness, @Query("maxresults") Integer maxResults, @Query("pt") String packageType, @Query("rid") String regionId, @Query("ab") String abTest, @Query("personalize") Boolean personalize);
}
