package com.expedia.bookings.deeplink;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateShopDeeplinkHandlerImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkHandlerImpl;", "Lcom/expedia/bookings/deeplink/AffiliateShopDeeplinkHandler;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "navUtils", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;)V", "handleAffiliateViewMoreShopsDeepLink", "", "context", "Landroid/content/Context;", "isAffiliateViewMoreShopsEGTnlEnabled", "", "affiliateViewMoreShopsDeepLink", "Lcom/expedia/bookings/deeplink/AffiliateViewMoreShopsDeepLink;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AffiliateShopDeeplinkHandlerImpl implements AffiliateShopDeeplinkHandler {
    public static final int $stable = 8;

    @NotNull
    private final NavUtilsWrapper navUtils;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public AffiliateShopDeeplinkHandlerImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull NavUtilsWrapper navUtils) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        this.tnLEvaluator = tnLEvaluator;
        this.navUtils = navUtils;
    }

    @Override // com.expedia.bookings.deeplink.AffiliateShopDeeplinkHandler
    public void handleAffiliateViewMoreShopsDeepLink(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isAffiliateViewMoreShopsEGTnlEnabled()) {
            Intent intent = new Intent(context, (Class<?>) AffiliateShopActivity.class);
            intent.putExtra(Constants.ARG_AFFILIATE_VIEW_MORE_SHOPS_DEEPLINK, true);
            context.startActivity(intent);
        }
    }

    @Override // com.expedia.bookings.deeplink.AffiliateShopDeeplinkHandler
    public boolean isAffiliateViewMoreShopsEGTnlEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.AFFILIATE_VIEW_MORE_SHOPS_ANDROID, false, 2, null);
    }

    @Override // com.expedia.bookings.deeplink.AffiliateShopDeeplinkHandler
    public void handleAffiliateViewMoreShopsDeepLink(@NotNull Context context, @NotNull AffiliateViewMoreShopsDeepLink affiliateViewMoreShopsDeepLink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(affiliateViewMoreShopsDeepLink, "affiliateViewMoreShopsDeepLink");
        this.navUtils.goToAffiliateViewMoreShopsScreen(context, affiliateViewMoreShopsDeepLink);
    }
}
