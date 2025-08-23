package com.expedia.bookings.itin.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.legacy.cesc.CESCTrackingUtil;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking;
import com.expedia.bookings.itin.confirmation.utils.CheckoutHotelUpsellData;
import com.expedia.bookings.itin.tripstore.data.Address;
import com.expedia.bookings.itin.tripstore.data.AirportInfo;
import com.expedia.bookings.itin.tripstore.data.AppliedCoupon;
import com.expedia.bookings.itin.tripstore.data.Destination;
import com.expedia.bookings.itin.tripstore.data.FlightType;
import com.expedia.bookings.itin.tripstore.data.HotelPropertyInfo;
import com.expedia.bookings.itin.tripstore.data.HotelRoom;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinDetailsResponse;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.itin.tripstore.data.ItinLx;
import com.expedia.bookings.itin.tripstore.data.OccupantInfo;
import com.expedia.bookings.itin.tripstore.data.PassengerCategory;
import com.expedia.bookings.itin.tripstore.data.Passengers;
import com.expedia.bookings.itin.tripstore.data.RegionId;
import com.expedia.bookings.itin.tripstore.data.RoomPreferences;
import com.expedia.bookings.itin.tripstore.data.TotalTripPrice;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderProduct;
import com.expedia.bookings.itin.tripstore.data.TripProducts;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.UISPrimeConfirmationPageSchemaBuilder;
import com.expedia.bookings.itin.utils.UISPrimeConfirmationPageSchemaBuilderImpl;
import com.expedia.bookings.packages.tracking.PackagesOmnitureTracking;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.ApiCallFailing;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.StringExtKt;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: ItinConfirmationTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Ba\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\r\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0015H\u0016J.\u0010.\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001022\b\u0010-\u001a\u0004\u0018\u00010\u00152\u0006\u00103\u001a\u000204H\u0016J\u001c\u00105\u001a\u00020,2\b\u00101\u001a\u0004\u0018\u0001022\b\u0010-\u001a\u0004\u0018\u00010\u0015H\u0016J&\u00106\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001022\b\u0010-\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u00107\u001a\u00020,2\u0006\u00101\u001a\u0002022\b\u0010-\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u00108\u001a\u00020,H\u0016J\b\u00109\u001a\u00020,H\u0016J\b\u0010:\u001a\u00020,H\u0016J\b\u0010;\u001a\u00020,H\u0016J\b\u0010<\u001a\u00020,H\u0016J\b\u0010=\u001a\u00020,H\u0016J\b\u0010>\u001a\u00020,H\u0016J\b\u0010?\u001a\u00020,H\u0016J\b\u0010@\u001a\u00020,H\u0016J\b\u0010A\u001a\u00020,H\u0016J\b\u0010B\u001a\u00020,H\u0016J\b\u0010C\u001a\u00020,H\u0016J\b\u0010D\u001a\u00020,H\u0016J\u0010\u0010E\u001a\u00020,2\u0006\u0010F\u001a\u00020\u0015H\u0002J\u0010\u0010G\u001a\u00020,2\u0006\u0010H\u001a\u00020IH\u0002J,\u0010J\u001a\u00020,2\u0006\u00101\u001a\u0002022\b\u0010K\u001a\u0004\u0018\u0001002\b\u0010-\u001a\u0004\u0018\u00010\u00152\u0006\u00103\u001a\u000204H\u0002J\u001a\u0010L\u001a\u00020,2\u0006\u00101\u001a\u0002022\b\u0010-\u001a\u0004\u0018\u00010\u0015H\u0002J$\u0010M\u001a\u00020,2\u0006\u00101\u001a\u0002022\b\u0010-\u001a\u0004\u0018\u00010\u00152\b\u0010K\u001a\u0004\u0018\u000100H\u0002J$\u0010N\u001a\u00020,2\u0006\u0010O\u001a\u00020I2\u0006\u00101\u001a\u0002022\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u0015H\u0002J$\u0010Q\u001a\u00020\u00152\b\u0010-\u001a\u0004\u0018\u00010\u00152\u0010\b\u0002\u0010R\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010SH\u0002J\u0018\u0010U\u001a\u00020\u00152\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010SH\u0002J\u001a\u0010]\u001a\u00020,2\u0006\u00101\u001a\u0002022\b\u0010-\u001a\u0004\u0018\u00010\u0015H\u0002J\u001a\u0010^\u001a\u00020,2\u0006\u00101\u001a\u0002022\b\u0010-\u001a\u0004\u0018\u00010\u0015H\u0002J(\u0010_\u001a\b\u0012\u0004\u0012\u00020`0S2\u0006\u00101\u001a\u0002022\b\u0010K\u001a\u0004\u0018\u0001002\u0006\u00103\u001a\u000204H\u0002J\u0016\u0010a\u001a\b\u0012\u0004\u0012\u00020`0S2\u0006\u00101\u001a\u000202H\u0002J \u0010b\u001a\b\u0012\u0004\u0012\u00020`0S2\u0006\u00101\u001a\u0002022\b\u0010K\u001a\u0004\u0018\u000100H\u0002J\u0016\u0010c\u001a\b\u0012\u0004\u0012\u00020`0S2\u0006\u00101\u001a\u000202H\u0002J\u0010\u0010d\u001a\u00020,2\u0006\u0010e\u001a\u00020fH\u0016J\u0010\u0010g\u001a\u00020,2\u0006\u0010e\u001a\u00020fH\u0016J\u0018\u0010h\u001a\u00020,2\u0006\u0010i\u001a\u00020\u00152\u0006\u0010j\u001a\u00020\u0015H\u0016J\u0018\u0010k\u001a\u00020,2\u0006\u0010H\u001a\u00020\u00152\u0006\u0010j\u001a\u00020\u0015H\u0016J\u0018\u0010l\u001a\u00020,2\u0006\u0010i\u001a\u00020\u00152\u0006\u0010j\u001a\u00020\u0015H\u0016J\b\u0010m\u001a\u00020,H\u0016J\b\u0010n\u001a\u00020,H\u0016J\b\u0010o\u001a\u00020,H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010V\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010Y\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010XR\u0016\u0010[\u001a\u0004\u0018\u00010\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010X¨\u0006p"}, m122960d2 = {"Lcom/expedia/bookings/itin/tracking/ItinConfirmationTrackingImpl;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "itinBranchTracking", "Lcom/expedia/bookings/itin/confirmation/tracking/PurchaseTracking;", "itinFacebookTracking", "itinCarnivalTracking", "itinAppsFlyerTracking", "itinConfirmationType", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "enableUISPrimeEventsForNativeConfirmation", "", "cescTrackingUtil", "Lcom/expedia/analytics/legacy/cesc/CESCTrackingUtil;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/tracking/PurchaseTracking;Lcom/expedia/bookings/itin/confirmation/tracking/PurchaseTracking;Lcom/expedia/bookings/itin/confirmation/tracking/PurchaseTracking;Lcom/expedia/bookings/itin/confirmation/tracking/PurchaseTracking;Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;ZLcom/expedia/analytics/legacy/cesc/CESCTrackingUtil;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "UIS_CONFIRMATION_PAGE_NAME", "", "CONFIRMATION_PAGE_NAME", "SLIM_CONFIRMATION", "SLIM_CONFIRMATION_LOB_PAGE_NAME", "VIEW_ITINERARY", "EXPLORE_YOUR_TRIP", "VIEW_PRICE_LINK", "CONFIRMATION_ACTION", "CONFIRMATION_CROSS_SELL_ACTION", "AIR_ATTACH_ELIGIBLE", "AIR_ATTACH_SHOWN", "AIR_ATTACH_CLICK", "AIR_ATTACH_USER_STATUS", "COLLISION_PROTECTION_CLICK", "CAR_CKO_ONLINE_CHECKIN_CLICK", "CAR_CKO_ONLINE_CHECKIN_IMPRESSION", "CROSS_SELL_BUTTON", "CARS_CROSS_SELL_SHOWN", "EARNED_MESSENGING_IMPRESSION", "WALLET_BUTTON_VIEWED", "WALLET_BUTTON_CLICKED", "SHARE_ITINERARY_BUTTON_CLICKED", "trackSlimConfirmationPageLoad", "", "loadTime", "trackHotelConfirmationPageLoad", "folder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "checkoutHotelUpsellData", "Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "trackLxConfirmationPageLoad", "trackFlightConfirmationPageLoad", "trackBundleConfirmationPageLoad", "trackViewItineraryClick", "trackViewPricingAndRewardsClick", "trackCarsCrossSellCardClick", "trackLxCrossSellClick", "trackExploreYourTripClick", "trackGoToCarItinerary", "trackCarOnlineCheckinConfirmationPageImpression", "trackEarnedMessagingConfirmationPageImpression", "trackAirAttachEligible", "trackAirAttachShown", "trackAirAttachClick", "trackCarsCrossSellShown", "trackCollisionProtectionClick", "trackLinkEvent", "link", "addAttachStatus", "event", "Lcom/expedia/analytics/legacy/AppAnalytics;", "trackHotelConfirmation", "tripFolder", "trackLxConfirmation", "trackFlightConfirmation", "setConfirmationAttributes", "s", CancelUrlParams.orderNumber, "getEventsString", "listOfTripProducts", "", "Lcom/expedia/bookings/itin/tripstore/data/TripProducts;", "confirmationLobEvent", "slimProductString", "getSlimProductString", "()Ljava/lang/String;", "lobTrackingString", "getLobTrackingString", "lobTrackingStringShareItinButton", "getLobTrackingStringShareItinButton", "trackBundleConfirmation", "trackCarConfirmation", "getHotelConfirmationMicroMessage", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", "getLXConfirmationMicroMessage", "getFlightConfirmationMicroMessage", "getBundleConfirmationMicroMessage", "trackFriendReferralCardViewLoading", "indexPosition", "", "trackFriendReferralCardViewClick", "trackTripAttachSavingsSheetDismiss", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "trackTripsLodgingAttachBannerImpression", "trackTripsLodgingAttachBannerLinkClick", "trackAddToWalletShown", "trackAddToWalletClick", "trackShareItineraryButtonClick", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinConfirmationTrackingImpl extends OmnitureTracking implements ItinConfirmationTracking {
    public static final int $stable = 8;

    @NotNull
    private final String AIR_ATTACH_CLICK;

    @NotNull
    private final String AIR_ATTACH_ELIGIBLE;

    @NotNull
    private final String AIR_ATTACH_SHOWN;

    @NotNull
    private final String AIR_ATTACH_USER_STATUS;

    @NotNull
    private final String CARS_CROSS_SELL_SHOWN;

    @NotNull
    private final String CAR_CKO_ONLINE_CHECKIN_CLICK;

    @NotNull
    private final String CAR_CKO_ONLINE_CHECKIN_IMPRESSION;

    @NotNull
    private final String COLLISION_PROTECTION_CLICK;

    @NotNull
    private final String CONFIRMATION_ACTION;

    @NotNull
    private final String CONFIRMATION_CROSS_SELL_ACTION;

    @NotNull
    private final String CONFIRMATION_PAGE_NAME;

    @NotNull
    private final String CROSS_SELL_BUTTON;

    @NotNull
    private final String EARNED_MESSENGING_IMPRESSION;

    @NotNull
    private final String EXPLORE_YOUR_TRIP;

    @NotNull
    private final String SHARE_ITINERARY_BUTTON_CLICKED;

    @NotNull
    private final String SLIM_CONFIRMATION;

    @NotNull
    private final String SLIM_CONFIRMATION_LOB_PAGE_NAME;

    @NotNull
    private final String UIS_CONFIRMATION_PAGE_NAME;

    @NotNull
    private final String VIEW_ITINERARY;

    @NotNull
    private final String VIEW_PRICE_LINK;

    @NotNull
    private final String WALLET_BUTTON_CLICKED;

    @NotNull
    private final String WALLET_BUTTON_VIEWED;

    @NotNull
    private final CESCTrackingUtil cescTrackingUtil;
    private final boolean enableUISPrimeEventsForNativeConfirmation;

    @NotNull
    private final PurchaseTracking itinAppsFlyerTracking;

    @NotNull
    private final PurchaseTracking itinBranchTracking;

    @NotNull
    private final PurchaseTracking itinCarnivalTracking;
    private final ItinConfirmationType itinConfirmationType;

    @NotNull
    private final PurchaseTracking itinFacebookTracking;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    /* compiled from: ItinConfirmationTrackingImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ItinConfirmationType.values().length];
            try {
                iArr[ItinConfirmationType.HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItinConfirmationType.FLIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ItinConfirmationType.CAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ItinConfirmationType.f48941LX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ItinConfirmationType.BUNDLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FlightType.values().length];
            try {
                iArr2[FlightType.ONE_WAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[FlightType.ROUND_TRIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[FlightType.MULTI_DESTINATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ItinConfirmationTrackingImpl(@NotNull PurchaseTracking itinBranchTracking, @NotNull PurchaseTracking itinFacebookTracking, @NotNull PurchaseTracking itinCarnivalTracking, @NotNull PurchaseTracking itinAppsFlyerTracking, ItinConfirmationType itinConfirmationType, boolean z14, @NotNull CESCTrackingUtil cescTrackingUtil, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(itinBranchTracking, "itinBranchTracking");
        Intrinsics.checkNotNullParameter(itinFacebookTracking, "itinFacebookTracking");
        Intrinsics.checkNotNullParameter(itinCarnivalTracking, "itinCarnivalTracking");
        Intrinsics.checkNotNullParameter(itinAppsFlyerTracking, "itinAppsFlyerTracking");
        Intrinsics.checkNotNullParameter(cescTrackingUtil, "cescTrackingUtil");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.itinBranchTracking = itinBranchTracking;
        this.itinFacebookTracking = itinFacebookTracking;
        this.itinCarnivalTracking = itinCarnivalTracking;
        this.itinAppsFlyerTracking = itinAppsFlyerTracking;
        this.itinConfirmationType = itinConfirmationType;
        this.enableUISPrimeEventsForNativeConfirmation = z14;
        this.cescTrackingUtil = cescTrackingUtil;
        this.uisPrimeTracking = uisPrimeTracking;
        this.tnLEvaluator = tnLEvaluator;
        this.UIS_CONFIRMATION_PAGE_NAME = Constants.ITIN_CONFIRMATION_SHARE_ITIN_BUTTON_PAGE_IDENTIFIER;
        this.CONFIRMATION_PAGE_NAME = "App." + getLobTrackingString() + ".Checkout.Confirmation";
        this.SLIM_CONFIRMATION = "App.Checkout.Confirmation.Slim";
        this.SLIM_CONFIRMATION_LOB_PAGE_NAME = "App." + getLobTrackingString() + ".Checkout.Confirmation.Slim";
        this.VIEW_ITINERARY = "App.CKO.Confirm.ViewItinerary";
        this.EXPLORE_YOUR_TRIP = "App.CKO.Confirm.ExploreYourTrip";
        this.VIEW_PRICE_LINK = "App.CKO.Confirm.ViewPriceLink";
        this.CONFIRMATION_ACTION = "Confirmation Trip Action";
        this.CONFIRMATION_CROSS_SELL_ACTION = "Confirmation Cross Sell";
        this.AIR_ATTACH_ELIGIBLE = "App.Flight.CKO.AttachEligible";
        this.AIR_ATTACH_SHOWN = "App.Flight.CKO.Add.AttachHotel.Display";
        this.AIR_ATTACH_CLICK = "App.Flight.CKO.Add.AttachHotel";
        this.AIR_ATTACH_USER_STATUS = "Attach|Hotel Eligible";
        this.COLLISION_PROTECTION_CLICK = "App.CKO.Confirm.CollisionProtection";
        this.CAR_CKO_ONLINE_CHECKIN_CLICK = "App.Cars.CKO.Confirm.OnlineCheckIn";
        this.CAR_CKO_ONLINE_CHECKIN_IMPRESSION = "App.Cars.CKO.Confirm.OnlineCheckInDisplay";
        this.CROSS_SELL_BUTTON = "App." + getLobTrackingString() + ".CKO.Confirm.Xsell";
        this.CARS_CROSS_SELL_SHOWN = "App." + getLobTrackingString() + ".CKO.Confirm.Xsell.Display";
        this.EARNED_MESSENGING_IMPRESSION = "App." + getLobTrackingString() + ".CKO.LoyaltyEarnMsg";
        this.WALLET_BUTTON_VIEWED = "App." + getLobTrackingString() + ".Checkout.Confirmation.Add_to_Wallet.Viewed";
        this.WALLET_BUTTON_CLICKED = "App." + getLobTrackingString() + ".Checkout.Confirmation.Add_to_Wallet.Clicked";
        this.SHARE_ITINERARY_BUTTON_CLICKED = "App." + getLobTrackingStringShareItinButton() + ".Checkout.Confirmation.Share.Clicked";
    }

    private final void addAttachStatus(AppAnalytics event) {
        event.setEvar(65, this.AIR_ATTACH_USER_STATUS);
    }

    private final String confirmationLobEvent(List<? extends TripProducts> listOfTripProducts) {
        ItinConfirmationType itinConfirmationType = this.itinConfirmationType;
        int i14 = itinConfirmationType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itinConfirmationType.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? "" : ItinConfirmationTrackingUtil.INSTANCE.getEventForBundle(listOfTripProducts) : "event189" : "event197" : "event191" : "event196";
    }

    private final List<AnalyticsMicroMessage> getBundleConfirmationMicroMessage(Itin itin) {
        String airportID;
        ItinFlight itinFlight;
        List<ItinLeg> legs;
        ItinLeg itinLeg;
        AirportInfo arrivalAirport;
        ItinHotel itinHotel;
        HotelPropertyInfo hotelPropertyInfo;
        String tripId = itin.getTripId();
        UISPrimeConfirmationPageSchemaBuilderImpl builder = UISPrimeConfirmationPageSchemaBuilderImpl.INSTANCE.getBuilder(this.UIS_CONFIRMATION_PAGE_NAME, UISConstants.UISPrimeProductType.PACKAGES, UISConstants.UISPrimeFunnelLocationType.CONFIRMATION);
        if (tripId != null && tripId.length() != 0) {
            List<ItinHotel> hotels = itin.getHotels();
            if (hotels == null || (itinHotel = (ItinHotel) CollectionsKt.firstOrNull(hotels)) == null || (hotelPropertyInfo = itinHotel.getHotelPropertyInfo()) == null || (airportID = hotelPropertyInfo.getRegionId()) == null) {
                List<ItinFlight> flights = itin.getFlights();
                airportID = (flights == null || (itinFlight = (ItinFlight) CollectionsKt.firstOrNull(flights)) == null || (legs = itinFlight.getLegs()) == null || (itinLeg = (ItinLeg) CollectionsKt.firstOrNull(legs)) == null || (arrivalAirport = itinLeg.getArrivalAirport()) == null) ? null : arrivalAirport.getAirportID();
                if (airportID == null) {
                    airportID = "";
                }
            }
            UISPrimeConfirmationPageSchemaBuilder.DefaultImpls.buildWithShoppingGlobalSchema$default(builder.buildWithCheckoutGlobal(tripId, itin.getTotalTripPrice()), airportID, TripExtensionsKt.tripStartDate(itin), TripExtensionsKt.tripEndDate(itin), null, null, null, null, null, null, null, null, null, 4088, null).buildWithAllMultiItemProduct(itin, TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.PACKAGES_CONFIRMATION_LOGGING_FOR_ALL_PACKAGE_TYPES, false, 2, null)).buildWithTransactionStatusGlobal(UISConstants.UISPrimeTransactionStatus.SUCCESS, itin).buildWithMarketing(this.cescTrackingUtil);
        }
        return builder.buildWithEventsInfo(UISConstants.UISPrimeEvents.PURCHASE).build();
    }

    private final String getEventsString(String loadTime, List<? extends TripProducts> listOfTripProducts) {
        StringBuilder sb4 = new StringBuilder("purchase");
        if (loadTime != null) {
            sb4.append(",event220,event221=" + loadTime);
        }
        sb4.append(",event169," + confirmationLobEvent(listOfTripProducts));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String getEventsString$default(ItinConfirmationTrackingImpl itinConfirmationTrackingImpl, String str, List list, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = C41063f.m123527n();
        }
        return itinConfirmationTrackingImpl.getEventsString(str, list);
    }

    private final List<AnalyticsMicroMessage> getFlightConfirmationMicroMessage(Itin itin, TripFolder tripFolder) {
        LinkedHashMap linkedHashMap;
        Destination destination;
        RegionId regionId;
        String gaiaId;
        Destination destination2;
        RegionId regionId2;
        String gaiaId2;
        Destination destination3;
        RegionId regionId3;
        String gaiaId3;
        Destination destination4;
        String destinationName;
        List<ItinLeg> legs;
        ItinLeg itinLeg;
        AirportInfo arrivalAirport;
        Destination destination5;
        RegionId regionId4;
        String gaiaId4;
        String strNullIfBlank;
        List<ItinLeg> legs2;
        ItinLeg itinLeg2;
        AirportInfo arrivalAirport2;
        List list;
        List list2;
        List list3;
        List list4;
        List<ItinDetailsResponse> tripDetails;
        ItinDetailsResponse itinDetailsResponse;
        Itin itin2;
        List<ItinFlight> flights;
        ItinFlight itinFlight;
        List<ItinLeg> legs3;
        ItinLeg itinLeg3;
        AirportInfo arrivalAirport3;
        List<ItinLeg> legs4;
        ItinLeg itinLeg4;
        AirportInfo departingAirport;
        List<ItinLeg> legs5;
        ItinLeg itinLeg5;
        AirportInfo departingAirport2;
        UISPrimeConfirmationPageSchemaBuilderImpl builder = UISPrimeConfirmationPageSchemaBuilderImpl.INSTANCE.getBuilder(this.UIS_CONFIRMATION_PAGE_NAME, UISConstants.UISPrimeProductType.FLIGHTS, UISConstants.UISPrimeFunnelLocationType.CONFIRMATION);
        String tripId = itin.getTripId();
        if (tripId != null && tripId.length() != 0) {
            List<ItinFlight> flights2 = itin.getFlights();
            String strNullIfBlank2 = null;
            ItinFlight itinFlight2 = flights2 != null ? (ItinFlight) CollectionsKt.firstOrNull(flights2) : null;
            FlightType flightType = itinFlight2 != null ? itinFlight2.getFlightType() : null;
            int i14 = flightType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[flightType.ordinal()];
            String str = i14 != 1 ? i14 != 2 ? i14 != 3 ? "" : "MULTI_DEST" : "ROUNDTRIP" : "ONEWAY";
            String code = (itinFlight2 == null || (legs5 = itinFlight2.getLegs()) == null || (itinLeg5 = (ItinLeg) CollectionsKt.firstOrNull(legs5)) == null || (departingAirport2 = itinLeg5.getDepartingAirport()) == null) ? null : departingAirport2.getCode();
            String airportID = (itinFlight2 == null || (legs4 = itinFlight2.getLegs()) == null || (itinLeg4 = (ItinLeg) CollectionsKt.firstOrNull(legs4)) == null || (departingAirport = itinLeg4.getDepartingAirport()) == null) ? null : departingAirport.getAirportID();
            String airportID2 = (itinFlight2 == null || (legs3 = itinFlight2.getLegs()) == null || (itinLeg3 = (ItinLeg) CollectionsKt.firstOrNull(legs3)) == null || (arrivalAirport3 = itinLeg3.getArrivalAirport()) == null) ? null : arrivalAirport3.getAirportID();
            List<Passengers> passengers = (tripFolder == null || (tripDetails = tripFolder.getTripDetails()) == null || (itinDetailsResponse = (ItinDetailsResponse) CollectionsKt.firstOrNull(tripDetails)) == null || (itin2 = itinDetailsResponse.getItin()) == null || (flights = itin2.getFlights()) == null || (itinFlight = (ItinFlight) CollectionsKt.firstOrNull(flights)) == null) ? null : itinFlight.getPassengers();
            if (passengers != null) {
                linkedHashMap = new LinkedHashMap();
                for (Object obj : passengers) {
                    PassengerCategory typeCode = ((Passengers) obj).getTypeCode();
                    Object arrayList = linkedHashMap.get(typeCode);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(typeCode, arrayList);
                    }
                    ((List) arrayList).add(obj);
                }
            } else {
                linkedHashMap = null;
            }
            int size = 0;
            int size2 = (linkedHashMap == null || (list4 = (List) linkedHashMap.get(PassengerCategory.ADULT)) == null) ? 0 : list4.size();
            int size3 = (linkedHashMap == null || (list3 = (List) linkedHashMap.get(PassengerCategory.CHILD)) == null) ? 0 : list3.size();
            int size4 = (linkedHashMap == null || (list2 = (List) linkedHashMap.get(PassengerCategory.INFANT_IN_LAP)) == null) ? 0 : list2.size();
            if (linkedHashMap != null && (list = (List) linkedHashMap.get(PassengerCategory.INFANT_IN_SEAT)) != null) {
                size = list.size();
            }
            int i15 = size3 + size4 + size;
            String code2 = (itinFlight2 == null || (legs2 = itinFlight2.getLegs()) == null || (itinLeg2 = (ItinLeg) CollectionsKt.firstOrNull(legs2)) == null || (arrivalAirport2 = itinLeg2.getArrivalAirport()) == null) ? null : arrivalAirport2.getCode();
            Integer intOrNull = (tripFolder == null || (destination5 = tripFolder.getDestination()) == null || (regionId4 = destination5.getRegionId()) == null || (gaiaId4 = regionId4.getGaiaId()) == null || (strNullIfBlank = StringExtKt.nullIfBlank(gaiaId4)) == null) ? null : StringsKt.toIntOrNull(strNullIfBlank);
            String countryCode = (itinFlight2 == null || (legs = itinFlight2.getLegs()) == null || (itinLeg = (ItinLeg) CollectionsKt.firstOrNull(legs)) == null || (arrivalAirport = itinLeg.getArrivalAirport()) == null) ? null : arrivalAirport.getCountryCode();
            UISPrimeConfirmationPageSchemaBuilder uISPrimeConfirmationPageSchemaBuilderBuildWithCheckoutGlobal = builder.buildWithAllFlightProducts(itin).buildWithCheckoutGlobal(tripId, itin.getTotalTripPrice());
            String strNullIfBlank3 = (tripFolder == null || (destination4 = tripFolder.getDestination()) == null || (destinationName = destination4.getDestinationName()) == null) ? null : StringExtKt.nullIfBlank(destinationName);
            String strNullIfBlank4 = (tripFolder == null || (destination3 = tripFolder.getDestination()) == null || (regionId3 = destination3.getRegionId()) == null || (gaiaId3 = regionId3.getGaiaId()) == null) ? null : StringExtKt.nullIfBlank(gaiaId3);
            String strNullIfBlank5 = (tripFolder == null || (destination2 = tripFolder.getDestination()) == null || (regionId2 = destination2.getRegionId()) == null || (gaiaId2 = regionId2.getGaiaId()) == null) ? null : StringExtKt.nullIfBlank(gaiaId2);
            if (tripFolder != null && (destination = tripFolder.getDestination()) != null && (regionId = destination.getRegionId()) != null && (gaiaId = regionId.getGaiaId()) != null) {
                strNullIfBlank2 = StringExtKt.nullIfBlank(gaiaId);
            }
            UISPrimeConfirmationPageSchemaBuilder.DefaultImpls.buildWithShoppingGlobalSchema$default(uISPrimeConfirmationPageSchemaBuilderBuildWithCheckoutGlobal, code2, TripExtensionsKt.tripStartDate(itin), TripExtensionsKt.tripEndDate(itin), airportID2, Integer.valueOf(size2), Integer.valueOf(i15), null, new UISPrimeData.Gaia(countryCode, strNullIfBlank3, strNullIfBlank4, intOrNull, strNullIfBlank5, strNullIfBlank2), null, str, code, airportID, 320, null).buildWithTransactionStatusGlobal(UISConstants.UISPrimeTransactionStatus.SUCCESS, itin).buildWithMarketing(this.cescTrackingUtil);
        }
        return builder.buildWithEventsInfo(UISConstants.UISPrimeEvents.PURCHASE).build();
    }

    private final List<AnalyticsMicroMessage> getHotelConfirmationMicroMessage(Itin itin, TripFolder tripFolder, CheckoutHotelUpsellData checkoutHotelUpsellData) {
        List<AppliedCoupon> appliedCoupons;
        List<TripFolderProduct> products;
        TripFolderProduct tripFolderProduct;
        RegionId originRegionId;
        HotelPropertyInfo hotelPropertyInfo;
        Address address;
        HotelPropertyInfo hotelPropertyInfo2;
        Address address2;
        HotelPropertyInfo hotelPropertyInfo3;
        Address address3;
        Destination destination;
        HotelPropertyInfo hotelPropertyInfo4;
        OccupantInfo otherOccupantInfo;
        Integer infantCount;
        OccupantInfo otherOccupantInfo2;
        Integer childCount;
        OccupantInfo otherOccupantInfo3;
        Integer adultCount;
        UISPrimeConfirmationPageSchemaBuilderImpl builder = UISPrimeConfirmationPageSchemaBuilderImpl.INSTANCE.getBuilder(this.UIS_CONFIRMATION_PAGE_NAME, UISConstants.UISPrimeProductType.HOTELS, UISConstants.UISPrimeFunnelLocationType.CONFIRMATION);
        String tripId = itin.getTripId();
        if (tripId != null && tripId.length() != 0) {
            List<ItinHotel> hotels = itin.getHotels();
            ItinHotel itinHotel = hotels != null ? (ItinHotel) CollectionsKt.firstOrNull(hotels) : null;
            List<HotelRoom> rooms = itinHotel != null ? itinHotel.getRooms() : null;
            if (rooms == null) {
                rooms = C41063f.m123527n();
            }
            List<HotelRoom> list = rooms;
            Iterator<T> it = list.iterator();
            int iIntValue = 0;
            while (it.hasNext()) {
                RoomPreferences roomPreferences = ((HotelRoom) it.next()).getRoomPreferences();
                iIntValue += (roomPreferences == null || (otherOccupantInfo3 = roomPreferences.getOtherOccupantInfo()) == null || (adultCount = otherOccupantInfo3.getAdultCount()) == null) ? 0 : adultCount.intValue();
            }
            Iterator<T> it4 = list.iterator();
            int iIntValue2 = 0;
            while (it4.hasNext()) {
                RoomPreferences roomPreferences2 = ((HotelRoom) it4.next()).getRoomPreferences();
                iIntValue2 += (roomPreferences2 == null || (otherOccupantInfo2 = roomPreferences2.getOtherOccupantInfo()) == null || (childCount = otherOccupantInfo2.getChildCount()) == null) ? 0 : childCount.intValue();
            }
            Iterator<T> it5 = list.iterator();
            int iIntValue3 = 0;
            while (it5.hasNext()) {
                RoomPreferences roomPreferences3 = ((HotelRoom) it5.next()).getRoomPreferences();
                iIntValue3 += (roomPreferences3 == null || (otherOccupantInfo = roomPreferences3.getOtherOccupantInfo()) == null || (infantCount = otherOccupantInfo.getInfantCount()) == null) ? 0 : infantCount.intValue();
            }
            String regionId = (itinHotel == null || (hotelPropertyInfo4 = itinHotel.getHotelPropertyInfo()) == null) ? null : hotelPropertyInfo4.getRegionId();
            UISPrimeConfirmationPageSchemaBuilder uISPrimeConfirmationPageSchemaBuilderBuildWithCheckoutGlobal = builder.buildWithAllHotelProducts(itin).buildWithCheckoutGlobal(tripId, itin.getTotalTripPrice());
            DateTime dateTimeTripStartDate = TripExtensionsKt.tripStartDate(itin);
            DateTime dateTimeTripEndDate = TripExtensionsKt.tripEndDate(itin);
            String destinationName = (tripFolder == null || (destination = tripFolder.getDestination()) == null) ? null : destination.getDestinationName();
            Integer numValueOf = Integer.valueOf(iIntValue);
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            String strNullIfBlank = StringExtKt.nullIfBlank((itinHotel == null || (hotelPropertyInfo3 = itinHotel.getHotelPropertyInfo()) == null || (address3 = hotelPropertyInfo3.getAddress()) == null) ? null : address3.getCountryCode());
            String strNullIfBlank2 = StringExtKt.nullIfBlank((itinHotel == null || (hotelPropertyInfo2 = itinHotel.getHotelPropertyInfo()) == null || (address2 = hotelPropertyInfo2.getAddress()) == null) ? null : address2.getCity());
            String strNullIfBlank3 = StringExtKt.nullIfBlank((itinHotel == null || (hotelPropertyInfo = itinHotel.getHotelPropertyInfo()) == null || (address = hotelPropertyInfo.getAddress()) == null) ? null : address.getCountrySubdivisionCode());
            String strNullIfBlank4 = StringExtKt.nullIfBlank((tripFolder == null || (products = tripFolder.getProducts()) == null || (tripFolderProduct = (TripFolderProduct) CollectionsKt.m123361v0(products)) == null || (originRegionId = tripFolderProduct.getOriginRegionId()) == null) ? null : originRegionId.getGaiaId());
            UISPrimeConfirmationPageSchemaBuilder.DefaultImpls.buildWithShoppingGlobalSchema$default(uISPrimeConfirmationPageSchemaBuilderBuildWithCheckoutGlobal, regionId, dateTimeTripStartDate, dateTimeTripEndDate, destinationName, numValueOf, numValueOf2, numValueOf3, new UISPrimeData.Gaia(strNullIfBlank, strNullIfBlank2, strNullIfBlank3, strNullIfBlank4 != null ? StringsKt.toIntOrNull(strNullIfBlank4) : null, null, null, 48, null), new UISPrimeData.UISPrimeShoppingHotel(Integer.valueOf(rooms.size())), null, null, null, 3584, null).buildWithTransactionStatusGlobal(UISConstants.UISPrimeTransactionStatus.SUCCESS, itin).buildWithMarketing(this.cescTrackingUtil);
            if (itinHotel != null && (appliedCoupons = itinHotel.getAppliedCoupons()) != null) {
                builder.buildWithCoupon(appliedCoupons);
            }
            List<ItinHotel> hotels2 = itin.getHotels();
            if (hotels2 != null) {
                builder.buildWithAllRooms(hotels2, checkoutHotelUpsellData);
            }
        }
        return builder.buildWithEventsInfo(UISConstants.UISPrimeEvents.PURCHASE).build();
    }

    private final List<AnalyticsMicroMessage> getLXConfirmationMicroMessage(Itin itin) {
        ItinLx itinLx;
        UISPrimeConfirmationPageSchemaBuilderImpl builder = UISPrimeConfirmationPageSchemaBuilderImpl.INSTANCE.getBuilder(this.UIS_CONFIRMATION_PAGE_NAME, UISConstants.UISPrimeProductType.ACTIVITY, UISConstants.UISPrimeFunnelLocationType.CONFIRMATION);
        String tripId = itin.getTripId();
        if (tripId != null && tripId.length() != 0) {
            List<ItinLx> activities = itin.getActivities();
            UISPrimeConfirmationPageSchemaBuilder.DefaultImpls.buildWithShoppingGlobalSchema$default(builder.buildWithAllActivityProducts(itin).buildWithCheckoutGlobal(tripId, itin.getTotalTripPrice()), (activities == null || (itinLx = (ItinLx) CollectionsKt.firstOrNull(activities)) == null) ? null : itinLx.getDestinationRegionId(), TripExtensionsKt.tripStartDate(itin), TripExtensionsKt.tripEndDate(itin), null, null, null, null, null, null, null, null, null, 4088, null).buildWithTransactionStatusGlobal(UISConstants.UISPrimeTransactionStatus.SUCCESS, itin).buildWithMarketing(this.cescTrackingUtil);
        }
        return builder.buildWithEventsInfo(UISConstants.UISPrimeEvents.PURCHASE).build();
    }

    private final String getLobTrackingString() {
        ItinConfirmationType itinConfirmationType = this.itinConfirmationType;
        int i14 = itinConfirmationType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itinConfirmationType.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? "" : "Package" : "LX" : "Cars" : "Flight" : "Hotels";
    }

    private final String getLobTrackingStringShareItinButton() {
        ItinConfirmationType itinConfirmationType = this.itinConfirmationType;
        int i14 = itinConfirmationType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itinConfirmationType.ordinal()];
        if (i14 == 1) {
            return Constants.ITIN_CONFIRMATION_HOTEL_LOB;
        }
        if (i14 == 2) {
            return Constants.ITIN_CONFIRMATION_FLIGHT_LOB;
        }
        if (i14 == 4) {
            return "LX";
        }
        if (i14 != 5) {
            return null;
        }
        return Constants.ITIN_CONFIRMATION_PACKAGES_LOB;
    }

    private final String getSlimProductString() {
        ItinConfirmationType itinConfirmationType = this.itinConfirmationType;
        int i14 = itinConfirmationType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itinConfirmationType.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? "" : ";Slim Package;;" : ";Slim LX;;" : ";Slim Car;;" : ";Slim Flight;;" : ";Slim Hotel;;";
    }

    private final void setConfirmationAttributes(AppAnalytics s14, Itin itin, String orderNumber) {
        if (orderNumber == null && (orderNumber = itin.getOrderNumber()) == null) {
            orderNumber = "";
        }
        String tripNumber = itin.getTripNumber();
        String str = tripNumber != null ? tripNumber : "";
        s14.setProp(72, orderNumber);
        s14.setProp(71, itin.getTripNumber());
        s14.setPurchaseID(str);
        TotalTripPrice totalTripPrice = itin.getTotalTripPrice();
        s14.setCurrencyCode(totalTripPrice != null ? totalTripPrice.getCurrency() : null);
        s14.setProp(8, str);
    }

    public static /* synthetic */ void setConfirmationAttributes$default(ItinConfirmationTrackingImpl itinConfirmationTrackingImpl, AppAnalytics appAnalytics, Itin itin, String str, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = null;
        }
        itinConfirmationTrackingImpl.setConfirmationAttributes(appAnalytics, itin, str);
    }

    private final void trackBundleConfirmation(Itin itin, String loadTime) {
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(this.CONFIRMATION_PAGE_NAME);
        List<TripProducts> listListOfTripProducts = itin.listOfTripProducts();
        ItinConfirmationTrackingUtil itinConfirmationTrackingUtil = ItinConfirmationTrackingUtil.INSTANCE;
        Money totalPaidMoney = itinConfirmationTrackingUtil.getTotalPaidMoney(itin.getTotalTripPrice());
        if (totalPaidMoney == null) {
            totalPaidMoney = new Money("0", "");
            PackagesOmnitureTracking.INSTANCE.trackPackagesShoppingError(new ApiCallFailing.ConfirmationPaymentSummaryMissing().getErrorStringForTracking());
        }
        Money money = totalPaidMoney;
        String bundleProductString = itinConfirmationTrackingUtil.getBundleProductString(listListOfTripProducts, itin, money.amount.doubleValue());
        String eventsString = getEventsString(loadTime, listListOfTripProducts);
        appAnalyticsCreateTrackPageLoadEventBase.setProducts(bundleProductString);
        Intrinsics.m123812g(appAnalyticsCreateTrackPageLoadEventBase);
        setConfirmationAttributes$default(this, appAnalyticsCreateTrackPageLoadEventBase, itin, null, 4, null);
        appAnalyticsCreateTrackPageLoadEventBase.setCurrencyCode(money.currencyCode);
        appAnalyticsCreateTrackPageLoadEventBase.appendEvents(eventsString);
        appAnalyticsCreateTrackPageLoadEventBase.track();
        if (this.enableUISPrimeEventsForNativeConfirmation) {
            appAnalyticsCreateTrackPageLoadEventBase.trackCustomMicroMessages(getBundleConfirmationMicroMessage(itin));
        }
    }

    private final void trackCarConfirmation(Itin itin, String loadTime) {
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(this.CONFIRMATION_PAGE_NAME);
        List<ItinCar> cars = itin.getCars();
        String carProductString$default = ItinConfirmationTrackingUtil.getCarProductString$default(ItinConfirmationTrackingUtil.INSTANCE, cars != null ? (ItinCar) CollectionsKt.firstOrNull(cars) : null, false, 2, null);
        String eventsString$default = getEventsString$default(this, loadTime, null, 2, null);
        appAnalyticsCreateTrackPageLoadEventBase.setProducts(carProductString$default);
        Intrinsics.m123812g(appAnalyticsCreateTrackPageLoadEventBase);
        setConfirmationAttributes$default(this, appAnalyticsCreateTrackPageLoadEventBase, itin, null, 4, null);
        appAnalyticsCreateTrackPageLoadEventBase.appendEvents(eventsString$default);
        appAnalyticsCreateTrackPageLoadEventBase.track();
    }

    private final void trackFlightConfirmation(Itin itin, String loadTime, TripFolder tripFolder) {
        ItinFlight itinFlight;
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(this.CONFIRMATION_PAGE_NAME);
        String flightProductString = ItinConfirmationTrackingUtil.INSTANCE.getFlightProductString(itin);
        String orderNumber = null;
        String eventsString$default = getEventsString$default(this, loadTime, null, 2, null);
        List<ItinFlight> flights = itin.getFlights();
        if (flights != null && (itinFlight = (ItinFlight) CollectionsKt.firstOrNull(flights)) != null) {
            orderNumber = itinFlight.getOrderNumber();
        }
        Intrinsics.m123812g(appAnalyticsCreateTrackPageLoadEventBase);
        setConfirmationAttributes(appAnalyticsCreateTrackPageLoadEventBase, itin, orderNumber);
        appAnalyticsCreateTrackPageLoadEventBase.setProducts(flightProductString);
        appAnalyticsCreateTrackPageLoadEventBase.appendEvents(eventsString$default);
        appAnalyticsCreateTrackPageLoadEventBase.track();
        if (this.enableUISPrimeEventsForNativeConfirmation) {
            appAnalyticsCreateTrackPageLoadEventBase.trackCustomMicroMessages(getFlightConfirmationMicroMessage(itin, tripFolder));
        }
    }

    private final void trackHotelConfirmation(Itin itin, TripFolder tripFolder, String loadTime, CheckoutHotelUpsellData checkoutHotelUpsellData) {
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(this.CONFIRMATION_PAGE_NAME);
        List<ItinHotel> hotels = itin.getHotels();
        ItinHotel itinHotel = hotels != null ? (ItinHotel) CollectionsKt.firstOrNull(hotels) : null;
        ItinConfirmationTrackingUtil itinConfirmationTrackingUtil = ItinConfirmationTrackingUtil.INSTANCE;
        String hotelProductString$default = ItinConfirmationTrackingUtil.getHotelProductString$default(itinConfirmationTrackingUtil, itinHotel, false, 2, null);
        String eventsString$default = getEventsString$default(this, loadTime, null, 2, null);
        Intrinsics.m123812g(appAnalyticsCreateTrackPageLoadEventBase);
        setConfirmationAttributes$default(this, appAnalyticsCreateTrackPageLoadEventBase, itin, null, 4, null);
        appAnalyticsCreateTrackPageLoadEventBase.setProducts(hotelProductString$default);
        appAnalyticsCreateTrackPageLoadEventBase.appendEvents(eventsString$default);
        String noCreditCardBookingEventString = itinConfirmationTrackingUtil.getNoCreditCardBookingEventString(itinHotel);
        if (noCreditCardBookingEventString != null) {
            appAnalyticsCreateTrackPageLoadEventBase.appendEvents(noCreditCardBookingEventString);
        }
        appAnalyticsCreateTrackPageLoadEventBase.track();
        if (this.enableUISPrimeEventsForNativeConfirmation) {
            appAnalyticsCreateTrackPageLoadEventBase.trackCustomMicroMessages(getHotelConfirmationMicroMessage(itin, tripFolder, checkoutHotelUpsellData));
        }
    }

    private final void trackLinkEvent(String link) {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(link), this.CONFIRMATION_ACTION, null, false, null, 14, null);
    }

    private final void trackLxConfirmation(Itin itin, String loadTime) {
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(this.CONFIRMATION_PAGE_NAME);
        List<ItinLx> activities = itin.getActivities();
        String lxProductString$default = ItinConfirmationTrackingUtil.getLxProductString$default(ItinConfirmationTrackingUtil.INSTANCE, activities != null ? (ItinLx) CollectionsKt.firstOrNull(activities) : null, false, 2, null);
        String eventsString$default = getEventsString$default(this, loadTime, null, 2, null);
        Intrinsics.m123812g(appAnalyticsCreateTrackPageLoadEventBase);
        setConfirmationAttributes$default(this, appAnalyticsCreateTrackPageLoadEventBase, itin, null, 4, null);
        appAnalyticsCreateTrackPageLoadEventBase.setProducts(lxProductString$default);
        appAnalyticsCreateTrackPageLoadEventBase.appendEvents(eventsString$default);
        appAnalyticsCreateTrackPageLoadEventBase.track();
        if (this.enableUISPrimeEventsForNativeConfirmation) {
            appAnalyticsCreateTrackPageLoadEventBase.trackCustomMicroMessages(getLXConfirmationMicroMessage(itin));
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackAddToWalletClick() {
        trackLinkEvent(this.WALLET_BUTTON_CLICKED);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackAddToWalletShown() {
        trackLinkEvent(this.WALLET_BUTTON_VIEWED);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackAirAttachClick() {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(this.AIR_ATTACH_CLICK);
        appAnalyticsCreateTrackLinkEvent.setEvar(12, "CrossSell.Confirm.Hotel");
        Intrinsics.m123812g(appAnalyticsCreateTrackLinkEvent);
        addAttachStatus(appAnalyticsCreateTrackLinkEvent);
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, this.CONFIRMATION_ACTION, null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackAirAttachEligible() {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(this.AIR_ATTACH_ELIGIBLE);
        Intrinsics.m123812g(appAnalyticsCreateTrackLinkEvent);
        addAttachStatus(appAnalyticsCreateTrackLinkEvent);
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, this.CONFIRMATION_ACTION, null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackAirAttachShown() {
        trackLinkEvent(this.AIR_ATTACH_SHOWN);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackBundleConfirmationPageLoad(@NotNull Itin itin, String loadTime) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        if (this.itinConfirmationType == ItinConfirmationType.CAR) {
            trackCarConfirmation(itin, loadTime);
            this.itinBranchTracking.trackCarConfirmation(itin);
            this.itinFacebookTracking.trackCarConfirmation(itin);
            this.itinAppsFlyerTracking.trackCarConfirmation(itin);
            return;
        }
        trackBundleConfirmation(itin, loadTime);
        this.itinBranchTracking.trackBundleConfirmation(itin);
        this.itinFacebookTracking.trackBundleConfirmation(itin);
        this.itinCarnivalTracking.trackBundleConfirmation(itin);
        this.itinAppsFlyerTracking.trackBundleConfirmation(itin);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackCarOnlineCheckinConfirmationPageImpression() {
        trackLinkEvent(this.CAR_CKO_ONLINE_CHECKIN_IMPRESSION);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackCarsCrossSellCardClick() {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(this.CROSS_SELL_BUTTON);
        appAnalyticsCreateTrackLinkEvent.setEvar(12, "CrossSell.Confirm.Cars");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, this.CONFIRMATION_CROSS_SELL_ACTION, null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackCarsCrossSellShown() {
        trackLinkEvent(this.CARS_CROSS_SELL_SHOWN);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackCollisionProtectionClick() {
        trackLinkEvent(this.COLLISION_PROTECTION_CLICK);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackEarnedMessagingConfirmationPageImpression() {
        trackLinkEvent(this.EARNED_MESSENGING_IMPRESSION);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackExploreYourTripClick() {
        trackLinkEvent(this.EXPLORE_YOUR_TRIP);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackFlightConfirmationPageLoad(TripFolder folder, Itin itin, String loadTime) {
        if (itin != null) {
            trackFlightConfirmation(itin, loadTime, folder);
            this.itinBranchTracking.trackFlightConfirmation(itin);
            this.itinFacebookTracking.trackFlightConfirmation(itin);
            this.itinCarnivalTracking.trackFlightConfirmation(itin);
            this.itinAppsFlyerTracking.trackFlightConfirmation(itin);
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackFriendReferralCardViewClick(int indexPosition) {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.CS.Advocate." + indexPosition + ".RAF.Tap"), "Confirmation Advocate Tile", null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackFriendReferralCardViewLoading(int indexPosition) {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.CS.Advocate." + indexPosition + ".RAF"), "Confirmation App Landing", null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackGoToCarItinerary() {
        trackLinkEvent(this.CAR_CKO_ONLINE_CHECKIN_CLICK);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackHotelConfirmationPageLoad(TripFolder folder, Itin itin, String loadTime, @NotNull CheckoutHotelUpsellData checkoutHotelUpsellData) {
        Intrinsics.checkNotNullParameter(checkoutHotelUpsellData, "checkoutHotelUpsellData");
        if (itin != null) {
            trackHotelConfirmation(itin, folder, loadTime, checkoutHotelUpsellData);
            this.itinBranchTracking.trackHotelConfirmation(itin);
            this.itinFacebookTracking.trackHotelConfirmation(itin);
            this.itinCarnivalTracking.trackHotelConfirmation(itin);
            this.itinAppsFlyerTracking.trackHotelConfirmation(itin);
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackLxConfirmationPageLoad(Itin itin, String loadTime) {
        if (itin != null) {
            trackLxConfirmation(itin, loadTime);
            this.itinFacebookTracking.trackLxConfirmation(itin);
            this.itinCarnivalTracking.trackLxConfirmation(itin);
            this.itinBranchTracking.trackLxConfirmation(itin);
            this.itinAppsFlyerTracking.trackLxConfirmation(itin);
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackLxCrossSellClick() {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(this.CROSS_SELL_BUTTON);
        appAnalyticsCreateTrackLinkEvent.setEvar(12, "CrossSell.Confirm.LX");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, this.CONFIRMATION_CROSS_SELL_ACTION, null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackShareItineraryButtonClick() {
        UISPrimeData.ParentView parentView = new UISPrimeData.ParentView(Constants.ITIN_CONFIRMATION_SHARE_ITIN_BUTTON_LINK_NAME, this.SHARE_ITINERARY_BUTTON_CLICKED);
        this.uisPrimeTracking.trackReferrer(C41062e.m123518e(new Pair(this.SHARE_ITINERARY_BUTTON_CLICKED, Constants.ITIN_CONFIRMATION_SHARE_ITIN_BUTTON_LINK_NAME)), new UISPrimeData.PageIdentity(UISConstants.UISPrimeFunnelLocationType.CONFIRMATION.getValue(), String.valueOf(getLobTrackingStringShareItinButton()), Constants.ITIN_CONFIRMATION_SHARE_ITIN_BUTTON_PAGE_IDENTIFIER), parentView, EventType.Click.INSTANCE);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackSlimConfirmationPageLoad(String loadTime) {
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(this.SLIM_CONFIRMATION);
        String eventsString$default = getEventsString$default(this, loadTime, null, 2, null);
        appAnalyticsCreateTrackPageLoadEventBase.setProducts(getSlimProductString());
        appAnalyticsCreateTrackPageLoadEventBase.appendEvents(eventsString$default);
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(18, this.SLIM_CONFIRMATION_LOB_PAGE_NAME);
        appAnalyticsCreateTrackPageLoadEventBase.track();
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackTripAttachSavingsSheetDismiss(@NotNull String linkName, @NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(referrerId), linkName, null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackTripsLodgingAttachBannerImpression(@NotNull String event, @NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(referrerId), event, EventType.Impression.INSTANCE, false, null, 12, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackTripsLodgingAttachBannerLinkClick(@NotNull String linkName, @NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(referrerId), linkName, null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackViewItineraryClick() {
        trackLinkEvent(this.VIEW_ITINERARY);
    }

    @Override // com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking
    public void trackViewPricingAndRewardsClick() {
        trackLinkEvent(this.VIEW_PRICE_LINK);
    }
}
