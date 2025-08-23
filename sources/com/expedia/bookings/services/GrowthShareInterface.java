package com.expedia.bookings.services;

import com.expedia.bookings.data.ShareResponse;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: GrowthSharingService.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J³\u0001\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/services/GrowthShareInterface;", "", "", C20116a.f68531i, "screenType", C20314k.a.f69542n, "title", "brand", GrowthMobileProviderImpl.MESSAGE, "imageUrl", "urlParams", "mcicidParams", "", "deeplinkParams", "", "hasScreenshot", "lob", C20314k.a.f69530b, "siteId", "pos", "evaluatedBucketId", "Lws3/x;", "Lcom/expedia/bookings/data/ShareResponse;", "observer", "Lxs3/c;", TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM.DEEPLINK_ACTION_FLAG_VALUE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lws3/x;)Lxs3/c;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface GrowthShareInterface {
    @NotNull
    InterfaceC83962c share(@NotNull String endpoint, @NotNull String screenType, @NotNull String locale, String title, @NotNull String brand, String message, @NotNull String imageUrl, String urlParams, String mcicidParams, @NotNull Map<String, String> deeplinkParams, boolean hasScreenshot, @NotNull String lob, @NotNull String platform, @NotNull String siteId, @NotNull String pos, String evaluatedBucketId, @NotNull InterfaceC80856x<ShareResponse> observer);
}
