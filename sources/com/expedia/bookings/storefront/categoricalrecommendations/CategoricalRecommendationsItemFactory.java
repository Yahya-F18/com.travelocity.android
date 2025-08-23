package com.expedia.bookings.storefront.categoricalrecommendations;

import com.expedia.bookings.androidcommon.uilistitem.EmptyStickyHeaderItem;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.bookings.launch.HomeCollectionsAndRecommendations;
import com.expedia.bookings.launch.HomeContinueUserStateModules;
import com.expedia.bookings.services.categoricalrecommendations.CategoricalRecommendationsQueryParams;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CategoricalRecommendationsItemFactory.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH&JR\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\rH&¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/storefront/categoricalrecommendations/CategoricalRecommendationsItemFactory;", "", "buildQueryParams", "Lcom/expedia/bookings/services/categoricalrecommendations/CategoricalRecommendationsQueryParams;", "showCategoricalRecommendations", "", "shouldReport", "createEmptyStickyHeader", "Lcom/expedia/bookings/androidcommon/uilistitem/EmptyStickyHeaderItem;", "id", "", "createCatRecsSequence", "", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "isSignedIn", "marqueeItem", "oneKeyBannerItem", "homeContinueUserStateModules", "Lcom/expedia/bookings/launch/HomeContinueUserStateModules;", "homeCollectionsAndRecommendations", "Lcom/expedia/bookings/launch/HomeCollectionsAndRecommendations;", "bookedSavedTripsItem", "partnerGalleryItem", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CategoricalRecommendationsItemFactory {

    /* compiled from: CategoricalRecommendationsItemFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ boolean showCategoricalRecommendations$default(CategoricalRecommendationsItemFactory categoricalRecommendationsItemFactory, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showCategoricalRecommendations");
            }
            if ((i14 & 1) != 0) {
                z14 = false;
            }
            return categoricalRecommendationsItemFactory.showCategoricalRecommendations(z14);
        }
    }

    @NotNull
    CategoricalRecommendationsQueryParams buildQueryParams();

    @NotNull
    List<StorefrontItem> createCatRecsSequence(boolean isSignedIn, StorefrontItem marqueeItem, StorefrontItem oneKeyBannerItem, HomeContinueUserStateModules homeContinueUserStateModules, HomeCollectionsAndRecommendations homeCollectionsAndRecommendations, StorefrontItem bookedSavedTripsItem, StorefrontItem partnerGalleryItem);

    EmptyStickyHeaderItem createEmptyStickyHeader(@NotNull String id4);

    boolean showCategoricalRecommendations(boolean shouldReport);
}
