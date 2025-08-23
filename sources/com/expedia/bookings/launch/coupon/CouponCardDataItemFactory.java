package com.expedia.bookings.launch.coupon;

import com.expedia.bookings.androidcommon.uilistitem.CouponCardItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponCardDataItemFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/launch/coupon/CouponCardDataItemFactory;", "", "create", "Lcom/expedia/bookings/launch/coupon/CouponCardDataItem;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "couponCardItem", "Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CouponCardDataItemFactory {
    @NotNull
    CouponCardDataItem create(@NotNull CouponCardItem couponCardItem);

    @NotNull
    CouponCardDataItem create(String linkName, String referrerId);
}
