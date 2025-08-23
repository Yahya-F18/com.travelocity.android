package com.expedia.util;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.platformfeatures.user.UserLoyaltyMembershipInfo;
import com.expedia.hotels.utils.IHotelSWPAvailabilityProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelSWPAvailabilityProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/util/HotelSWPAvailabilityProvider;", "Lcom/expedia/hotels/utils/IHotelSWPAvailabilityProvider;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "isShopWithPointsAvailable", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class HotelSWPAvailabilityProvider implements IHotelSWPAvailabilityProvider {
    public static final int $stable = 8;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final IUserStateManager userStateManager;

    public HotelSWPAvailabilityProvider(@NotNull IUserStateManager userStateManager, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.userStateManager = userStateManager;
        this.pointOfSaleSource = pointOfSaleSource;
    }

    @Override // com.expedia.hotels.utils.IHotelSWPAvailabilityProvider
    public boolean isShopWithPointsAvailable() {
        UserLoyaltyMembershipInfo loyaltyMembershipInformation;
        if (this.userStateManager.isUserAuthenticated() && this.pointOfSaleSource.getPointOfSale().isSWPEnabledForHotels()) {
            IUser user = this.userStateManager.getUserSource().getUser();
            if ((user == null || (loyaltyMembershipInformation = user.getLoyaltyMembershipInformation()) == null) ? false : loyaltyMembershipInformation.getIsAllowedToShopWithPoints()) {
                return true;
            }
        }
        return false;
    }
}
