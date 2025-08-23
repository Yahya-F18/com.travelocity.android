package com.expedia.bookings.storefront.coupon;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.action.LaunchWebViewActivityAction;
import com.expedia.bookings.androidcommon.uilistitem.CouponCardItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.data.couponcredits.SDUICouponAndCredits;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rr1.IllustrationVO;

/* compiled from: CouponCardItemFactory.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/storefront/coupon/CouponCardItemFactoryImpl;", "Lcom/expedia/bookings/storefront/coupon/CouponCardItemFactory;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "logger", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/analytics/AnalyticsLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "couponCardItem", "Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;", "data", "Lcom/expedia/bookings/data/couponcredits/SDUICouponAndCredits;", "body", "", "isExpediaRefresh", "", "linkText", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CouponCardItemFactoryImpl implements CouponCardItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final AnalyticsLogger logger;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public CouponCardItemFactoryImpl(@NotNull StringSource stringSource, @NotNull EndpointProviderInterface endpointProvider, @NotNull AnalyticsLogger logger, @NotNull TnLEvaluator tnLEvaluator, @NotNull ABTestEvaluator abTestEvaluator) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        this.stringSource = stringSource;
        this.endpointProvider = endpointProvider;
        this.logger = logger;
        this.tnLEvaluator = tnLEvaluator;
        this.abTestEvaluator = abTestEvaluator;
    }

    private final String body(boolean isExpediaRefresh) {
        return this.stringSource.fetch(isExpediaRefresh ? C9869R.string.coupon_storefront_card_message_body_refresh : C9869R.string.coupon_storefront_card_message_body);
    }

    private final String linkText(boolean isExpediaRefresh) {
        return this.stringSource.fetch(isExpediaRefresh ? C9869R.string.coupon_storefront_card_link_refresh : C9869R.string.coupon_storefront_card_link);
    }

    @Override // com.expedia.bookings.storefront.coupon.CouponCardItemFactory
    public CouponCardItem couponCardItem(@NotNull SDUICouponAndCredits data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.isActive()) {
            return null;
        }
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        ABTest ExpediaRefresh = AbacusUtils.ExpediaRefresh;
        Intrinsics.checkNotNullExpressionValue(ExpediaRefresh, "ExpediaRefresh");
        boolean zIsVariant1 = aBTestEvaluator.isVariant1(ExpediaRefresh);
        if (!this.tnLEvaluator.isVariant(TnLMVTValue.COUPONS_AND_CREDITS_BANNER_UPDATE, true)) {
            return new CouponCardItem(body(zIsVariant1), linkText(zIsVariant1), null, null, new IllustrationVO(C9869R.drawable.ic_coupon_cut, null, null, 6, null), new LaunchWebViewActivityAction(this.stringSource.fetch(C9869R.string.account_view_coupons_and_credits_label), this.endpointProvider.getCouponsAndCreditsUrl(), null, data.getAnalytics()), null, null, null, 460, null);
        }
        AnalyticsLogger.DefaultImpls.logEvent$default(this.logger, new SDUIAnalytics("Coupons n Credits served", "App.LS.Creditredemptionbanner.Load/Served", SDUIEventType.UNKNOWN, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null), null, 2, null);
        return new CouponCardItem(this.stringSource.fetch(C9869R.string.coupons_credits_card_message_body), this.stringSource.fetch(C9869R.string.coupons_credits_card_link), this.stringSource.fetch(C9869R.string.coupons_credits_card_link), this.stringSource.fetch(C9869R.string.coupons_credits_card_secondary_link), new IllustrationVO(C9869R.drawable.ic_coupon_credit, null, null, 6, null), null, new LaunchWebViewActivityAction(this.stringSource.fetch(C9869R.string.coupons_webview_title), this.endpointProvider.getCouponsUrl(), null, null), new LaunchWebViewActivityAction(this.stringSource.fetch(C9869R.string.credits_webview_title), this.endpointProvider.getCreditsUrl(), null, null), null, 288, null);
    }
}
