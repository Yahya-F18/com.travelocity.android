package com.expedia.bookings.launch.coupon;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.action.AppAction;
import com.expedia.bookings.androidcommon.action.LaunchWebViewActivityAction;
import com.expedia.bookings.androidcommon.uilistitem.CouponCardItem;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.launch.widget.LaunchListLogic;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponCardDataItemFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/launch/coupon/CouponCardDataItemFactoryImpl;", "Lcom/expedia/bookings/launch/coupon/CouponCardDataItemFactory;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "couponCardOmnitureTracking", "Lcom/expedia/bookings/launch/coupon/CouponCardOmnitureTracking;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "launchListLogic", "Lcom/expedia/bookings/launch/widget/LaunchListLogic;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/launch/coupon/CouponCardOmnitureTracking;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/launch/widget/LaunchListLogic;)V", "create", "Lcom/expedia/bookings/launch/coupon/CouponCardDataItem;", "couponCardItem", "Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "getBodyStringRes", "", "getLinkStringRes", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CouponCardDataItemFactoryImpl implements CouponCardDataItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final CouponCardOmnitureTracking couponCardOmnitureTracking;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final LaunchListLogic launchListLogic;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final EGWebViewLauncher webViewLauncher;

    public CouponCardDataItemFactoryImpl(@NotNull StringSource stringSource, @NotNull EndpointProviderInterface endpointProvider, @NotNull CouponCardOmnitureTracking couponCardOmnitureTracking, @NotNull EGWebViewLauncher webViewLauncher, @NotNull LaunchListLogic launchListLogic) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(couponCardOmnitureTracking, "couponCardOmnitureTracking");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(launchListLogic, "launchListLogic");
        this.stringSource = stringSource;
        this.endpointProvider = endpointProvider;
        this.couponCardOmnitureTracking = couponCardOmnitureTracking;
        this.webViewLauncher = webViewLauncher;
        this.launchListLogic = launchListLogic;
    }

    private final int getBodyStringRes() {
        return this.launchListLogic.expediaRefreshEnabled() ? C9869R.string.coupon_storefront_card_message_body_refresh : C9869R.string.coupon_storefront_card_message_body;
    }

    private final int getLinkStringRes() {
        return this.launchListLogic.expediaRefreshEnabled() ? C9869R.string.coupon_storefront_card_link_refresh : C9869R.string.coupon_storefront_card_link;
    }

    @Override // com.expedia.bookings.launch.coupon.CouponCardDataItemFactory
    @NotNull
    public CouponCardDataItem create(@NotNull CouponCardItem couponCardItem) {
        Intrinsics.checkNotNullParameter(couponCardItem, "couponCardItem");
        AppAction action = couponCardItem.getAction();
        LaunchWebViewActivityAction launchWebViewActivityAction = action instanceof LaunchWebViewActivityAction ? (LaunchWebViewActivityAction) action : null;
        SDUIAnalytics analytics = launchWebViewActivityAction != null ? launchWebViewActivityAction.getAnalytics() : null;
        return create(analytics != null ? analytics.getLink() : null, analytics != null ? analytics.getRefId() : null);
    }

    @Override // com.expedia.bookings.launch.coupon.CouponCardDataItemFactory
    @NotNull
    public CouponCardDataItem create(String linkName, String referrerId) {
        return new CouponCardDataItem(new CouponCardViewModel(linkName, referrerId, this.couponCardOmnitureTracking, this.webViewLauncher, this.stringSource.fetch(getBodyStringRes()), this.stringSource.fetch(getLinkStringRes()), this.stringSource.fetch(C9869R.string.account_view_coupons_and_credits_label), this.endpointProvider.getCouponsAndCreditsUrl()));
    }
}
