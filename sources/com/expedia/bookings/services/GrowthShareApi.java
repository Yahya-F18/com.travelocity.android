package com.expedia.bookings.services;

import com.expedia.bookings.data.ShareResponse;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ws3.AbstractC80849q;

/* compiled from: GrowthSharingService.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JË\u0001\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00022\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\t\u001a\u00020\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u00022\b\b\u0001\u0010\u0010\u001a\u00020\u00022\b\b\u0001\u0010\u0011\u001a\u00020\u00022\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0014\b\u0001\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0013H'¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/services/GrowthShareApi;", "", "", C20116a.f68531i, "screenType", C20314k.a.f69542n, "title", "brand", GrowthMobileProviderImpl.MESSAGE, "imageUrl", "urlParams", "mcicidParams", "", "hasScreenshot", "lob", C20314k.a.f69530b, "siteId", "pos", "evaluatedBucketId", "", "deeplinkParams", "Lws3/q;", "Lcom/expedia/bookings/data/ShareResponse;", TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM.DEEPLINK_ACTION_FLAG_VALUE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface GrowthShareApi {
    @POST("api/share")
    @NotNull
    AbstractC80849q<ShareResponse> share(@NotNull @Query(C20116a.f68531i) String endpoint, @NotNull @Query("screenType") String screenType, @NotNull @Query(C20314k.a.f69542n) String locale, @Query("titleParams") String title, @NotNull @Query("brand") String brand, @Query("messageParams") String message, @NotNull @Query("imageURL") String imageUrl, @Query("urlParams") String urlParams, @Query("mcicidParams") String mcicidParams, @Query("hasScreenshot") boolean hasScreenshot, @NotNull @Query("lob") String lob, @NotNull @Query(C20314k.a.f69530b) String platform, @NotNull @Query("siteid") String siteId, @NotNull @Query("pos") String pos, @Query("evaluatedBucketId") String evaluatedBucketId, @Body @NotNull Map<String, String> deeplinkParams);
}
