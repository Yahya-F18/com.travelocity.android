package com.expedia.bookings.account;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.analytics.UISPrimeUserTraceIdFetcher;
import com.expedia.bookings.androidcommon.Clearable;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.itin.utils.PrivateDataUtil;
import com.expedia.bookings.services.travelgraph.TravelGraphServices;
import com.expedia.bookings.utils.IToaster;
import com.expedia.profile.settings.IClearRecentSearchesTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClearSearchAndSavedData.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/account/ClearSearchAndSavedData;", "Lcom/expedia/bookings/androidcommon/Clearable;", "travelGraphServices", "Lcom/expedia/bookings/services/travelgraph/TravelGraphServices;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "suggestionUtils", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "uisPrimeUserTraceIdFetcher", "Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;", "toaster", "Lcom/expedia/bookings/utils/IToaster;", "privateDataUtil", "Lcom/expedia/bookings/itin/utils/PrivateDataUtil;", "clearRecentSearchesTracking", "Lcom/expedia/profile/settings/IClearRecentSearchesTracking;", "<init>", "(Lcom/expedia/bookings/services/travelgraph/TravelGraphServices;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;Lcom/expedia/bookings/analytics/UISPrimeUserTraceIdFetcher;Lcom/expedia/bookings/utils/IToaster;Lcom/expedia/bookings/itin/utils/PrivateDataUtil;Lcom/expedia/profile/settings/IClearRecentSearchesTracking;)V", "clear", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ClearSearchAndSavedData implements Clearable {
    public static final int $stable = 8;

    @NotNull
    private final IClearRecentSearchesTracking clearRecentSearchesTracking;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final PrivateDataUtil privateDataUtil;

    @NotNull
    private final ISuggestionV4Utils suggestionUtils;

    @NotNull
    private final IToaster toaster;

    @NotNull
    private final TravelGraphServices travelGraphServices;

    @NotNull
    private final UISPrimeUserTraceIdFetcher uisPrimeUserTraceIdFetcher;

    public ClearSearchAndSavedData(@NotNull TravelGraphServices travelGraphServices, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull ISuggestionV4Utils suggestionUtils, @NotNull UISPrimeUserTraceIdFetcher uisPrimeUserTraceIdFetcher, @NotNull IToaster toaster, @NotNull PrivateDataUtil privateDataUtil, @NotNull IClearRecentSearchesTracking clearRecentSearchesTracking) {
        Intrinsics.checkNotNullParameter(travelGraphServices, "travelGraphServices");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(suggestionUtils, "suggestionUtils");
        Intrinsics.checkNotNullParameter(uisPrimeUserTraceIdFetcher, "uisPrimeUserTraceIdFetcher");
        Intrinsics.checkNotNullParameter(toaster, "toaster");
        Intrinsics.checkNotNullParameter(privateDataUtil, "privateDataUtil");
        Intrinsics.checkNotNullParameter(clearRecentSearchesTracking, "clearRecentSearchesTracking");
        this.travelGraphServices = travelGraphServices;
        this.pointOfSaleSource = pointOfSaleSource;
        this.suggestionUtils = suggestionUtils;
        this.uisPrimeUserTraceIdFetcher = uisPrimeUserTraceIdFetcher;
        this.toaster = toaster;
        this.privateDataUtil = privateDataUtil;
        this.clearRecentSearchesTracking = clearRecentSearchesTracking;
    }

    @Override // com.expedia.bookings.androidcommon.Clearable
    public void clear() {
        this.travelGraphServices.hideUserHistory(this.pointOfSaleSource.getPointOfSale().getSiteId());
        this.suggestionUtils.deleteCachedSuggestions();
        this.uisPrimeUserTraceIdFetcher.getUserTraceId();
        this.privateDataUtil.clear();
        this.clearRecentSearchesTracking.trackClearRecentSearchesFired();
        this.toaster.toast(C9869R.string.clear_search_and_saved_data_toast);
    }
}
