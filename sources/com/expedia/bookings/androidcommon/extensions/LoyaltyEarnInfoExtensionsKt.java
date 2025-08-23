package com.expedia.bookings.androidcommon.extensions;

import android.content.Context;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.payment.LoyaltyEarnInfo;
import com.expedia.bookings.data.payment.LoyaltyEarnInfoType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyEarnInfoExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\t"}, m122960d2 = {"getEarnMessage", "", "Lcom/expedia/bookings/data/payment/LoyaltyEarnInfo;", "context", "Landroid/content/Context;", "showCurrency", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LoyaltyEarnInfoExtensionsKt {
    @NotNull
    public static final String getEarnMessage(@NotNull LoyaltyEarnInfo loyaltyEarnInfo, @NotNull Context context, boolean z14) {
        Intrinsics.checkNotNullParameter(loyaltyEarnInfo, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return getEarnMessage(loyaltyEarnInfo, new StringProvider(context), z14);
    }

    @NotNull
    public static final String getEarnMessage(@NotNull LoyaltyEarnInfo loyaltyEarnInfo, @NotNull StringSource stringSource, boolean z14) {
        Intrinsics.checkNotNullParameter(loyaltyEarnInfo, "<this>");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        if (loyaltyEarnInfo.getEarnMessagePointsOrPriceWithNonZeroValue().length() > 0) {
            if (loyaltyEarnInfo.loyaltyEarnInfoType() == LoyaltyEarnInfoType.MONEY) {
                return !z14 ? stringSource.template(C10001R.string.earn_amount_TEMPLATE).put(AppsFlyerConstants.PRICE, loyaltyEarnInfo.getEarnMessagePointsOrPriceWithNonZeroValue()).format().toString() : stringSource.template(C10001R.string.earn_amount_flight_TEMPLATE).put(AppsFlyerConstants.PRICE, loyaltyEarnInfo.getEarnMessagePointsOrPriceWithNonZeroValue()).put("currency", stringSource.fetch(C10001R.string.brand_reward_currency)).format().toString();
            }
            if (loyaltyEarnInfo.loyaltyEarnInfoType() == LoyaltyEarnInfoType.POINTS) {
                return stringSource.template(C10001R.plurals.earn_points_TEMPLATE, loyaltyEarnInfo.getEarnMessagePointsAsInt()).put("points", loyaltyEarnInfo.getEarnMessagePointsOrPriceWithNonZeroValue()).format().toString();
            }
        }
        return "";
    }

    @NotNull
    public static final String getEarnMessage(@NotNull LoyaltyEarnInfo loyaltyEarnInfo, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(loyaltyEarnInfo, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return getEarnMessage(loyaltyEarnInfo, context, false);
    }
}
