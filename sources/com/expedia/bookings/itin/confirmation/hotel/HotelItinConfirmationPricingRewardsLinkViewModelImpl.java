package com.expedia.bookings.itin.confirmation.hotel;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierImpl;
import com.expedia.bookings.itin.utils.navigation.ItinPricingRewardsRouter;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelItinConfirmationPricingRewardsLinkViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0019H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/hotel/HotelItinConfirmationPricingRewardsLinkViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", Constants.PRODUCT_HOTEL, "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "itinPricingRewardsRouter", "Lcom/expedia/bookings/itin/utils/navigation/ItinPricingRewardsRouter;", "userStateSource", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "itinConfirmationTracking", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "rewardsLinkAvailabilityEvent", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;Lcom/expedia/bookings/itin/utils/navigation/ItinPricingRewardsRouter;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "uniqueId", "", "hasUniqueId", "", "webDetailsUrl", "hasWebDetailsUrl", "loyaltyTier", "isAuthenticated", "linkText", "getLinkText", "()Ljava/lang/String;", "goToPricingAndRewards", "", "shouldDisplayPricingRewardsLink", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelItinConfirmationPricingRewardsLinkViewModelImpl implements ItinConfirmationPricingRewardsLinkViewModel {
    public static final int $stable = 8;
    private final boolean hasUniqueId;
    private final boolean hasWebDetailsUrl;
    private final ItinHotel hotel;
    private final boolean isAuthenticated;
    private final Itin itin;

    @NotNull
    private final ItinConfirmationTracking itinConfirmationTracking;

    @NotNull
    private final ItinPricingRewardsRouter itinPricingRewardsRouter;

    @NotNull
    private final String linkText;
    private final String loyaltyTier;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final String uniqueId;

    @NotNull
    private final IBaseUserStateManager userStateSource;

    @NotNull
    private final String webDetailsUrl;

    public HotelItinConfirmationPricingRewardsLinkViewModelImpl(Itin itin, ItinHotel itinHotel, @NotNull ItinPricingRewardsRouter itinPricingRewardsRouter, @NotNull IBaseUserStateManager userStateSource, @NotNull ItinConfirmationTracking itinConfirmationTracking, @NotNull StringSource stringSource, @NotNull SystemEvent rewardsLinkAvailabilityEvent, @NotNull SystemEventLogger systemEventLogger, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(itinPricingRewardsRouter, "itinPricingRewardsRouter");
        Intrinsics.checkNotNullParameter(userStateSource, "userStateSource");
        Intrinsics.checkNotNullParameter(itinConfirmationTracking, "itinConfirmationTracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(rewardsLinkAvailabilityEvent, "rewardsLinkAvailabilityEvent");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.itin = itin;
        this.hotel = itinHotel;
        this.itinPricingRewardsRouter = itinPricingRewardsRouter;
        this.userStateSource = userStateSource;
        this.itinConfirmationTracking = itinConfirmationTracking;
        this.tnLEvaluator = tnLEvaluator;
        String uniqueID = itinHotel != null ? itinHotel.getUniqueID() : null;
        String strFetch = "";
        uniqueID = uniqueID == null ? "" : uniqueID;
        this.uniqueId = uniqueID;
        boolean z14 = uniqueID.length() > 0;
        this.hasUniqueId = z14;
        String webDetailsURL = itin != null ? itin.getWebDetailsURL() : null;
        webDetailsURL = webDetailsURL == null ? "" : webDetailsURL;
        this.webDetailsUrl = webDetailsURL;
        boolean zN0 = StringsKt.m130339n0(webDetailsURL);
        this.hasWebDetailsUrl = !zN0;
        String loyaltyTierApiValue = userStateSource.getLoyaltyTierApiValue();
        this.loyaltyTier = loyaltyTierApiValue;
        boolean zIsUserAuthenticated = userStateSource.isUserAuthenticated();
        this.isAuthenticated = zIsUserAuthenticated;
        if (z14 && zIsUserAuthenticated && loyaltyTierApiValue == null) {
            strFetch = stringSource.fetch(C9867R.string.itin_confirmation_view_price_details_text);
        } else if (z14 && zIsUserAuthenticated && loyaltyTierApiValue != null) {
            strFetch = stringSource.fetch(C9867R.string.itin_confirmation_view_pricing_and_rewards_text);
        } else if (!z14 || zIsUserAuthenticated || zN0) {
            SystemEventLogger.DefaultImpls.log$default(systemEventLogger, rewardsLinkAvailabilityEvent, C41077t.m123594n(TuplesKt.m122991a("hasUniqueId", String.valueOf(z14)), TuplesKt.m122991a("isAuthenticated", String.valueOf(zIsUserAuthenticated))), null, 4, null);
        } else {
            strFetch = stringSource.fetch(C9867R.string.itin_confirmation_view_price_details_text);
        }
        this.linkText = strFetch;
    }

    @Override // com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel
    @NotNull
    public String getLinkText() {
        return this.linkText;
    }

    @Override // com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel
    public void goToPricingAndRewards() {
        Itin itin = this.itin;
        if (itin != null) {
            this.itinConfirmationTracking.trackViewPricingAndRewardsClick();
            String tripId = itin.getTripId();
            if (tripId == null) {
                tripId = "";
            }
            ItinHotel itinHotel = this.hotel;
            this.itinPricingRewardsRouter.launchItinPricingAndRewardsActivity(itin, new ItinIdentifierImpl(tripId, itinHotel != null ? itinHotel.getUniqueID() : null, null));
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel
    public boolean shouldDisplayPricingRewardsLink() {
        IUser user;
        return (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null) && (user = this.userStateSource.getUserSource().getUser()) != null && user.getOneKeyUserInfo()) ? false : true;
    }
}
