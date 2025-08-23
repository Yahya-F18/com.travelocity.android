package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.AppliedCoupon;
import com.expedia.bookings.itin.tripstore.data.AttachCard;
import com.expedia.bookings.itin.tripstore.data.AttachCardTemplateType;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.CarMessageCode;
import com.expedia.bookings.itin.tripstore.data.CarVendor;
import com.expedia.bookings.itin.tripstore.data.Insurance;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.Reward;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripProducts;
import com.expedia.bookings.itin.tripstore.data.UserCoupon;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.tripstore.extensions.EnumExtensionsKt;
import com.expedia.bookings.itin.tripstore.extensions.TripFolderExtensionsKt;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.DateTimeSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeZone;

/* compiled from: TripsFeatureEligibilityCheckerImpl.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0002J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0013H\u0002J\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0013H\u0016J\u0018\u0010#\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001a\u0010'\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0012\u0010(\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010)\u001a\u00020\u000fH\u0016J\b\u0010*\u001a\u00020\u000fH\u0016J\u0012\u0010+\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010,\u001a\u00020\u000fH\u0002J\u0010\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripsFeatureEligibilityCheckerImpl;", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "shouldShowCarsXSell", "", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "shouldShowCarOnlineCheckin", "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "shouldShowCouponInfoFeature", "isCouponAvailable", "isBucketedToCarOnlineCheckinTest", "isOnlineCheckinUrlAvailable", "car", "doesItinContainStandaloneHotel", "isEligibleForHotelAttachCard", "folder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "shouldShowWeatherWidget", "isEligibleForHotelCancelViaChatBot", "uniqueId", "", "shouldShowCancellationRefundWidget", "itinCar", "isCouponIssuedForCancelledHotel", "itinHotel", "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "isCouponIssuedForHotelProduct", "isEligibleForInsurancePlayback", "shouldShowEarnedMessaging", "shouldShowAddToWalletFeatureVariant1", "shouldShowAddToWalletFeatureVariant2", "rewardsAvailable", "isLoyaltyMember", "insuranceObjectsPresent", "insurance", "Lcom/expedia/bookings/itin/tripstore/data/Insurance;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripsFeatureEligibilityCheckerImpl implements TripsFeatureEligibilityChecker {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final UserState userState;

    public TripsFeatureEligibilityCheckerImpl(@NotNull DateTimeSource dateTimeSource, @NotNull ABTestEvaluator abTestEvaluator, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull UserState userState, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.dateTimeSource = dateTimeSource;
        this.abTestEvaluator = abTestEvaluator;
        this.pointOfSaleSource = pointOfSaleSource;
        this.userState = userState;
        this.tnLEvaluator = tnLEvaluator;
    }

    private final boolean doesItinContainStandaloneHotel(Itin itin) {
        List<ItinHotel> hotels;
        return (TripExtensionsKt.isMultiItemCheckout(itin) || (hotels = itin.getHotels()) == null || hotels.isEmpty()) ? false : true;
    }

    private final boolean insuranceObjectsPresent(Insurance insurance) {
        String termsURL;
        String displayName;
        String claimsURL = insurance.getClaimsURL();
        return (claimsURL == null || claimsURL.length() == 0 || (termsURL = insurance.getTermsURL()) == null || termsURL.length() == 0 || (displayName = insurance.getDisplayName()) == null || StringsKt.m130339n0(displayName)) ? false : true;
    }

    private final boolean isBucketedToCarOnlineCheckinTest() {
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        ABTest CarOnlineCheckin = AbacusUtils.CarOnlineCheckin;
        Intrinsics.checkNotNullExpressionValue(CarOnlineCheckin, "CarOnlineCheckin");
        return aBTestEvaluator.isVariant1(CarOnlineCheckin);
    }

    private final boolean isCouponAvailable(Itin itin) {
        List<ItinHotel> hotels;
        Boolean boolValueOf;
        boolean z14;
        Boolean boolValueOf2 = null;
        if (itin != null && (hotels = itin.getHotels()) != null) {
            List<ItinHotel> list = hotels;
            boolean z15 = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    List<AppliedCoupon> appliedCoupons = ((ItinHotel) it.next()).getAppliedCoupons();
                    if (appliedCoupons != null) {
                        List<AppliedCoupon> list2 = appliedCoupons;
                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                            z14 = false;
                            boolValueOf = Boolean.valueOf(z14);
                        } else {
                            Iterator<T> it4 = list2.iterator();
                            while (it4.hasNext()) {
                                if (BoolExtensionsKt.orFalse(((AppliedCoupon) it4.next()).isCouponWithBalance())) {
                                    z14 = true;
                                    break;
                                }
                            }
                            z14 = false;
                            boolValueOf = Boolean.valueOf(z14);
                        }
                    } else {
                        boolValueOf = null;
                    }
                    if (BoolExtensionsKt.orFalse(boolValueOf)) {
                        z15 = true;
                        break;
                    }
                }
            }
            boolValueOf2 = Boolean.valueOf(z15);
        }
        return BoolExtensionsKt.orFalse(boolValueOf2);
    }

    private final boolean isCouponIssuedForHotelProduct(Itin itin) {
        ArrayList arrayList;
        List<UserCoupon> userCoupon = itin.getUserCoupon();
        if (userCoupon != null) {
            arrayList = new ArrayList();
            for (Object obj : userCoupon) {
                List<String> lob = ((UserCoupon) obj).getLob();
                if (BoolExtensionsKt.orFalse(lob != null ? Boolean.valueOf(lob.contains(EnumExtensionsKt.getCapitalizedName(TripProducts.HOTEL))) : null)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        return BoolExtensionsKt.orFalse(arrayList != null ? Boolean.valueOf(!arrayList.isEmpty()) : null);
    }

    private final boolean isLoyaltyMember() {
        return this.userState.isUserAuthenticated() && this.userState.getLoyaltyTierApiValue() != null;
    }

    private final boolean isOnlineCheckinUrlAvailable(ItinCar car) {
        CarVendor carVendor = car.getCarVendor();
        String checkInUrl = carVendor != null ? carVendor.getCheckInUrl() : null;
        return !(checkInUrl == null || StringsKt.m130339n0(checkInUrl));
    }

    private final boolean rewardsAvailable(Itin itin) {
        List<Reward> rewardList;
        Reward reward;
        List<Reward> rewardList2;
        Reward reward2;
        String scalableLogoUrl = null;
        String totalPointsText = (itin == null || (rewardList2 = itin.getRewardList()) == null || (reward2 = (Reward) CollectionsKt.firstOrNull(rewardList2)) == null) ? null : reward2.getTotalPointsText();
        if (totalPointsText == null || totalPointsText.length() == 0) {
            return false;
        }
        if (itin != null && (rewardList = itin.getRewardList()) != null && (reward = (Reward) CollectionsKt.firstOrNull(rewardList)) != null) {
            scalableLogoUrl = reward.getScalableLogoUrl();
        }
        return (scalableLogoUrl == null || scalableLogoUrl.length() == 0) ? false : true;
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean isCouponIssuedForCancelledHotel(@NotNull Itin itin, @NotNull ItinHotel itinHotel) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        Intrinsics.checkNotNullParameter(itinHotel, "itinHotel");
        return itinHotel.getBookingStatus() == BookingStatus.CANCELLED && doesItinContainStandaloneHotel(itin) && itin.getUserCoupon() != null && isCouponIssuedForHotelProduct(itin);
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean isEligibleForHotelAttachCard(@NotNull TripFolder folder, @NotNull DateTimeSource dateTimeSource) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        List<AttachCard> attachCards = folder.getAttachCards();
        if (attachCards != null) {
            arrayList = new ArrayList();
            for (Object obj : attachCards) {
                AttachCard attachCard = (AttachCard) obj;
                if (attachCard.getContent().getType() == AttachCardTemplateType.HOTMIP) {
                    long expiry = attachCard.getContent().getExpiry();
                    DateTimeZone UTC = DateTimeZone.UTC;
                    Intrinsics.checkNotNullExpressionValue(UTC, "UTC");
                    if (expiry >= dateTimeSource.now(UTC).getMillis() / 1000) {
                        arrayList.add(obj);
                    }
                }
            }
        } else {
            arrayList = null;
        }
        return true ^ (arrayList == null || arrayList.isEmpty());
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean isEligibleForHotelCancelViaChatBot(@NotNull Itin itin, @NotNull String uniqueId) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        return TripExtensionsKt.getProductBookingStatus(itin, "HOTEL", uniqueId) != BookingStatus.CANCELLED;
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean isEligibleForInsurancePlayback(@NotNull Itin itin, String uniqueId) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        List<Insurance> insurance = itin.getInsurance();
        if (insurance == null) {
            return false;
        }
        for (Insurance insurance2 : insurance) {
            if (Intrinsics.m123810e(TripExtensionsKt.normalizeUniqueId(insurance2.getInsuredItemUniqueID()), TripExtensionsKt.normalizeUniqueId(uniqueId)) && insuranceObjectsPresent(insurance2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean shouldShowAddToWalletFeatureVariant1() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.ADD_TO_GOOGLE_WALLET_VARIANT1;
        tnLEvaluator.report(tnLMVTValue);
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, tnLMVTValue, false, 2, null);
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean shouldShowAddToWalletFeatureVariant2() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.ADD_TO_GOOGLE_WALLET_VARIANT2;
        tnLEvaluator.report(tnLMVTValue);
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, tnLMVTValue, false, 2, null);
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean shouldShowCancellationRefundWidget(@NotNull ItinCar itinCar) {
        Intrinsics.checkNotNullParameter(itinCar, "itinCar");
        if (itinCar.getBookingStatus() != BookingStatus.CANCELLED) {
            return false;
        }
        CarMessageCode carMessageCode = itinCar.getCarMessageCode();
        CarMessageCode carMessageCode2 = CarMessageCode.SUPPLIER_LOCATION_SHUT_DOWN;
        if (carMessageCode != carMessageCode2) {
            return itinCar.getCarMessageCode() != carMessageCode2 && BoolExtensionsKt.orFalse(itinCar.isPrepaid());
        }
        return true;
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean shouldShowCarOnlineCheckin(@NotNull ItinCar itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        return isBucketedToCarOnlineCheckinTest() && isOnlineCheckinUrlAvailable(itin) && itin.getBookingStatus() != BookingStatus.CANCELLED;
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean shouldShowCarsXSell(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        return this.pointOfSaleSource.getPointOfSale().supports(LineOfBusiness.CARS) && TripExtensionsKt.isMultiItemCheckout(itin) && !itin.listOfTripProducts().contains(TripProducts.CAR);
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean shouldShowCouponInfoFeature(Itin itin) {
        return isCouponAvailable(itin);
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean shouldShowEarnedMessaging(Itin itin) {
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        ABTest TripsBrandEarnedMessaging = AbacusUtils.TripsBrandEarnedMessaging;
        Intrinsics.checkNotNullExpressionValue(TripsBrandEarnedMessaging, "TripsBrandEarnedMessaging");
        return aBTestEvaluator.isVariant1(TripsBrandEarnedMessaging) && isLoyaltyMember() && rewardsAvailable(itin);
    }

    @Override // com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker
    public boolean shouldShowWeatherWidget(@NotNull TripFolder folder) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        return (TripFolderExtensionsKt.isUpcomingAndNotCancelled(folder, this.dateTimeSource) && TripFolderExtensionsKt.startsWithin15days(folder, this.dateTimeSource)) || TripFolderExtensionsKt.isCurrentAndNotCancelled(folder, this.dateTimeSource);
    }
}
