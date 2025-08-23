package com.expedia.bookings.androidcommon.config;

import android.content.Context;
import com.expedia.bookings.androidcommon.data.lodging.PdpNTTIComponentListTypes;
import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.androidcommon.utils.HotelSettingsProvider;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.tnl.TnLProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: ProductFlavourFeatureConfig.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H&J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015H&J\b\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0017H&J\b\u0010\u0019\u001a\u00020\u0017H&J\b\u0010\u001a\u001a\u00020\u0017H&J>\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020$H&J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010&\u001a\u00020\u0017H&J\b\u0010'\u001a\u00020\u0017H&J\b\u0010/\u001a\u00020\u0017H&J\b\u00100\u001a\u00020\u0017H&J\b\u00101\u001a\u00020\u0017H&J\u0018\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H&J\b\u00108\u001a\u00020\u0017H&J\u0012\u00109\u001a\u0004\u0018\u00010\u00032\u0006\u0010:\u001a\u00020\u0003H&J\b\u0010;\u001a\u00020\u0017H&J\b\u0010<\u001a\u00020\u0003H&J\b\u0010=\u001a\u00020\u0003H&R\u0012\u0010(\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0012\u0010*\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010)R\u0012\u0010+\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0012\u0010,\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010)R\u0012\u0010-\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010)R\u0012\u0010.\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010)¨\u0006>"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "formatDateTimeForHotelUserReviews", "", "context", "Landroid/content/Context;", "dateTime", "Lorg/joda/time/DateTime;", "getPOSSpecificBrandLogo", "", "pointOfSale", "Lcom/expedia/bookings/platformfeatures/pos/PointOfSaleId;", "getDefaultPOS", "getPointOfSaleId", "getPOSSpecificBrandName", "string", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getLaunchJoinRewardsDataItem", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", TextNodeElement.JSON_PROPERTY_TEXT, "getSupportedBranchHostList", "", "isBrandMigrationRequired", "", "shouldRefreshHomeAwaySession", "shouldInitHavAndHaDeviceID", "shouldInitGuidCookie", "getPdpKeyComponents", "", "Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "isPDPContainer", "isTemplatingEnabled", "isGuestChoiceV2Enabled", "isTopPdpRedesignEnabled", "isTablet", "nttiComponentListType", "Lcom/expedia/bookings/androidcommon/data/lodging/PdpNTTIComponentListTypes;", "getSrpKeyComponents", "isSRPContainer", "includeSortAndFilterSignals", "isVrBrand", "()Z", "isExpediaBrand", "isHcomBrand", "isEbookersBrand", "isMrJetBrand", "isHomeAwayBrand", "shouldShowWarmStartName", "shouldShowWarmStartGeoLocation", "shouldShowTravelGuidesFilters", "hotelSettingsProvider", "Lcom/expedia/bookings/androidcommon/utils/HotelSettingsProvider;", "provider", "Lcom/expedia/bookings/tnl/TnLProvider;", "deviceTypeProvider", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "shouldShowShortcuts", "getHotelInterceptId", "type", "isLoyaltyInfoEnabled", "getSurveyInterceptIdForPropertyDetail", "getSurveyIdForPropertyDetail", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ProductFlavourFeatureConfig extends BaseFeatureConfigurationInterface {
    @NotNull
    String formatDateTimeForHotelUserReviews(@NotNull Context context, @NotNull DateTime dateTime);

    PointOfSaleId getDefaultPOS();

    String getHotelInterceptId(@NotNull String type);

    @NotNull
    LaunchDataItem getLaunchJoinRewardsDataItem(String text);

    int getPOSSpecificBrandLogo(PointOfSaleId pointOfSale);

    @NotNull
    String getPOSSpecificBrandName(@NotNull StringSource string, PointOfSaleId pointOfSale);

    @NotNull
    Set<ScreenKeyComponent> getPdpKeyComponents(boolean isPDPContainer, boolean isTemplatingEnabled, boolean isGuestChoiceV2Enabled, boolean isTopPdpRedesignEnabled, boolean isTablet, @NotNull PdpNTTIComponentListTypes nttiComponentListType);

    String getPointOfSaleId(@NotNull Context context);

    @NotNull
    Set<ScreenKeyComponent> getSrpKeyComponents(boolean isSRPContainer);

    @NotNull
    List<String> getSupportedBranchHostList();

    @NotNull
    String getSurveyIdForPropertyDetail();

    @NotNull
    String getSurveyInterceptIdForPropertyDetail();

    @NotNull
    HotelSettingsProvider hotelSettingsProvider(@NotNull TnLProvider provider, @NotNull DeviceTypeProvider deviceTypeProvider);

    boolean includeSortAndFilterSignals();

    boolean isBrandMigrationRequired();

    boolean isEbookersBrand();

    boolean isExpediaBrand();

    boolean isHcomBrand();

    boolean isHomeAwayBrand();

    boolean isLoyaltyInfoEnabled();

    boolean isMrJetBrand();

    boolean isVrBrand();

    boolean shouldInitGuidCookie();

    boolean shouldInitHavAndHaDeviceID();

    boolean shouldRefreshHomeAwaySession();

    boolean shouldShowShortcuts();

    boolean shouldShowTravelGuidesFilters();

    boolean shouldShowWarmStartGeoLocation();

    boolean shouldShowWarmStartName();
}
