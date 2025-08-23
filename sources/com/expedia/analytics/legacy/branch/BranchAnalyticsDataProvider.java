package com.expedia.analytics.legacy.branch;

import com.expedia.bookings.androidcommon.utils.AdNamePlacement;
import com.expedia.bookings.androidcommon.utils.BranchNameSource;
import com.expedia.bookings.platformfeatures.p085di.AppString;
import com.expedia.bookings.platformfeatures.p085di.AppStrings;
import com.expedia.bookings.utils.BranchConstants;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BranchAnalyticsDataProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/BranchAnalyticsDataProvider;", "Lcom/expedia/bookings/androidcommon/utils/BranchNameSource;", "brand", "", "<init>", "(Ljava/lang/String;)V", "hotelAdNamePlacement", "Lcom/expedia/bookings/androidcommon/utils/AdNamePlacement;", "lxAdNamePlacement", "fisAdNamePlacement", "fsrAdNamePlacement", "createAdName", "value", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BranchAnalyticsDataProvider implements BranchNameSource {

    @NotNull
    private final String brand;

    public BranchAnalyticsDataProvider(@AppString(AppStrings.BRAND) @NotNull String brand) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.brand = brand;
    }

    private final String createAdName(String value) {
        String str = this.brand;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = str.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return BranchConstants.BRAND_PREFIX + upperCase + value;
    }

    @Override // com.expedia.bookings.androidcommon.utils.BranchNameSource
    @NotNull
    public AdNamePlacement fisAdNamePlacement() {
        return new AdNamePlacement(createAdName(BranchConstants.CUSTOMER_FIS_AD_NAME), BranchConstants.FIS_SHARELINK);
    }

    @Override // com.expedia.bookings.androidcommon.utils.BranchNameSource
    @NotNull
    public AdNamePlacement fsrAdNamePlacement() {
        return new AdNamePlacement(createAdName(BranchConstants.CUSTOMER_FSR_AD_NAME), BranchConstants.FSR_SHARELINK);
    }

    @Override // com.expedia.bookings.androidcommon.utils.BranchNameSource
    @NotNull
    public AdNamePlacement hotelAdNamePlacement() {
        return new AdNamePlacement(createAdName(BranchConstants.CUSTOMER_HOTEL_AD_NAME), BranchConstants.APP_IS_SHARE_LINK);
    }

    @Override // com.expedia.bookings.androidcommon.utils.BranchNameSource
    @NotNull
    public AdNamePlacement lxAdNamePlacement() {
        return new AdNamePlacement(createAdName(BranchConstants.CUSTOMER_LX_AD_NAME), BranchConstants.APP_ACTIVITIES_SHARELINK);
    }
}
