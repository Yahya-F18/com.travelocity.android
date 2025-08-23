package com.expedia.analytics.legacy.omnitureData;

import com.expedia.bookings.analytics.PageData;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.clickstream.serde.Key;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: OmnitureDataImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b$\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010\u0015J)\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\rH\u0016J\u0018\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\rH\u0016J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\"\u001a\u00020\rH\u0016J\u0018\u0010#\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0007H\u0016J\n\u0010%\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0007H\u0016J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0007H\u0016J\u0010\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0007H\u0016J\u0010\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u0007H\u0016J\u0010\u0010.\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u0007H\u0016J\u0010\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u0007H\u0016J\u0010\u00102\u001a\u00020\u00172\u0006\u00103\u001a\u00020\u0007H\u0016J\n\u00104\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u00105\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\u0012\u00106\u001a\u0004\u0018\u00010\u00072\u0006\u00107\u001a\u00020\u0007H\u0016J\n\u00108\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u00109\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R0\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nRH\u0010\u000b\u001a6\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\f0\u0006j\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\f`\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, m122960d2 = {"Lcom/expedia/analytics/legacy/omnitureData/OmnitureDataImpl;", "Lcom/expedia/analytics/legacy/omnitureData/AnalyticsMapProvider;", "Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;", "<init>", "()V", "map", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getMap", "()Ljava/util/HashMap;", "mapWithInt", "Lkotlin/Pair;", "", "getMapWithInt", "internalMap", "pageData", "Lcom/expedia/bookings/analytics/PageData;", "getOmnitureValue", Element.JSON_PROPERTY_KEY, "int", "(Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "setOmnitureValue", "", "value", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getProp", "setProp", "getEvar", "setEvar", "getEvents", "setEvents", Key.EVENTS, "getEventNumberValue", "eventNumber", "setPev", "pev", "getProducts", "setProducts", "products", "setCurrencyCode", "currencyCode", "setPurchaseId", "purchaseId", "setLinkName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "setLinkType", "linkType", "setPageName", "pageName", "setReferrer", "referrer", "getReferrer", "setOtherKeys", "getEventName", "eventKey", "getPageData", "setPageData", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class OmnitureDataImpl implements AnalyticsMapProvider, OmnitureData {

    @NotNull
    private static final String CURRENCY_CODE = "&&cc";

    @NotNull
    private static final String EVAR = "&&v";

    @NotNull
    private static final String EVENTS = "&&events";

    @NotNull
    private static final String LINK_NAME = "&&linkName";

    @NotNull
    private static final String LINK_TYPE = "&&linkType";

    @NotNull
    private static final String PAGE_NAME = "&&pageName";

    @NotNull
    private static final String PEV = "&&pev";

    @NotNull
    private static final String PRODUCTS = "&&products";

    @NotNull
    private static final String PROP = "&&c";

    @NotNull
    private static final String PURCHASE_ID = "&&purchaseID";

    @NotNull
    private static final String REFERRER = "&&r";
    private PageData pageData;

    @NotNull
    private static final Map<String, String> eventNameMap = C41077t.m123594n(TuplesKt.m122991a("event2", "AppFederatedSearch"), TuplesKt.m122991a("event3", "ProductView"), TuplesKt.m122991a("event4", "ProductViewUDP"), TuplesKt.m122991a("event5", "AppETPEligible"), TuplesKt.m122991a("event6", "Leads"), TuplesKt.m122991a("event7", "LeadUnits"), TuplesKt.m122991a("event8", "LeadValue"), TuplesKt.m122991a("event9", "InfositeHotelPostBook"), TuplesKt.m122991a("event10", "DatedSearch"), TuplesKt.m122991a("event11", "NonDatedSearch"), TuplesKt.m122991a("event12", "SearchResultsProduct"), TuplesKt.m122991a("event13", "SearchResultsDisambig"), TuplesKt.m122991a("event14", "InventoryNoAvailable"), TuplesKt.m122991a("event15", "SearchResultsAirportDropoff"), TuplesKt.m122991a("event16", "SearchResultsAirport"), TuplesKt.m122991a("event17", "AppInAppPushNotification"), TuplesKt.m122991a("event18", "InventoryPartialAvailable"), TuplesKt.m122991a("event21", "CouponAddSuccess"), TuplesKt.m122991a("event22", "CouponAddFailure"), TuplesKt.m122991a("event25", "UserAccountCreated"), TuplesKt.m122991a("event26", "UserAccountLogin"), TuplesKt.m122991a("event27", "UserAccountUpdates"), TuplesKt.m122991a("event28", "UserAccountAutoCreated"), TuplesKt.m122991a("event29", "UserAccountLogout"), TuplesKt.m122991a("event31", "PageDiscover"), TuplesKt.m122991a("event33", "PageViewfinder"), TuplesKt.m122991a("event34", "AppBookByPhone"), TuplesKt.m122991a("event35", "CallSupport"), TuplesKt.m122991a("event36", "CheckoutStart"), TuplesKt.m122991a("event37", "AppUserFeedback"), TuplesKt.m122991a("event38", "CheckoutError"), TuplesKt.m122991a("event39", "AppDeviceCrash"), TuplesKt.m122991a("event40", "AppOpt-OutforPush"), TuplesKt.m122991a("event41", "AppOpt-InforPush"), TuplesKt.m122991a("event42", "AppOpt-InforMarketing"), TuplesKt.m122991a("event43", "AppOpt-OutforMarketing"), TuplesKt.m122991a("event44", "TypeaheadSelectionDepth"), TuplesKt.m122991a("event45", "TypeaheadSearch"), TuplesKt.m122991a("event46", "TypeaheadCharactersTyped"), TuplesKt.m122991a("event47", "SearchResultsLXGT"), TuplesKt.m122991a("event48", "SocialShare"), TuplesKt.m122991a("event49", "UserGeneratedContent"), TuplesKt.m122991a("event50", "SearchResultsFlightDetailsExpand"), TuplesKt.m122991a("event51", "SearchResultsHotel"), TuplesKt.m122991a("event52", "SearchResultsCar"), TuplesKt.m122991a("event53", "SearchResultsPackage"), TuplesKt.m122991a("event54", "SearchResultsFlight"), TuplesKt.m122991a("event55", "SearchResultsCruise"), TuplesKt.m122991a("event56", "SearchResultsLocalExpert"), TuplesKt.m122991a("event57", "AirAttachImpressions"), TuplesKt.m122991a("event58", "AirAttachClicks"), TuplesKt.m122991a("event59", "SearchResultsCarDrop-off"), TuplesKt.m122991a("event60", "RewardsPointRedemption"), TuplesKt.m122991a("event61", "RewardsRegistration"), TuplesKt.m122991a("event62", "PriceChange"), TuplesKt.m122991a("event63", "ItinView"), TuplesKt.m122991a("event64", "ItinCancellation"), TuplesKt.m122991a("event65", "ItinChange"), TuplesKt.m122991a("event66", "ClicktoChat"), TuplesKt.m122991a("event67", "RewardsAutoRegistration"), TuplesKt.m122991a("event68", "CheckoutStart-Rail"), TuplesKt.m122991a("event69", "CheckoutStart-MICKO"), TuplesKt.m122991a("event70", "CheckoutStart-Hotel"), TuplesKt.m122991a("event71", "CheckoutStart-Flight"), TuplesKt.m122991a("event72", "CheckoutStart-Package"), TuplesKt.m122991a("event73", "CheckoutStart-Car"), TuplesKt.m122991a("event74", "CheckoutStart-Cruise"), TuplesKt.m122991a("event75", "CheckoutStart-LocalExpert"), TuplesKt.m122991a("event76", "CruiseDepositPayment"), TuplesKt.m122991a("event77", "CruiseDepositFinalPayment"), TuplesKt.m122991a("event78", "CheckoutStartBaggageEligible"), TuplesKt.m122991a("event79", "FlightBaggageEligiblePurchase"), TuplesKt.m122991a("event80", "ScratchPadNotificationOpt-In"), TuplesKt.m122991a("event81", "ScratchPadNotificationOpt-Out"), TuplesKt.m122991a("event82", "EmailOpen"), TuplesKt.m122991a("event84", "AlertSignup"), TuplesKt.m122991a("event85", "AlertEmailValidation"), TuplesKt.m122991a("event87", "TripExpertImpression"), TuplesKt.m122991a("event88", "TripExpertClick"), TuplesKt.m122991a("event89", "CarsMulti-Sort"), TuplesKt.m122991a("event90", "CheckoutStart-Insurance"), TuplesKt.m122991a("event92", "RecommenderLXClick"), TuplesKt.m122991a("event93", "TravelArrangerAdded"), TuplesKt.m122991a("event94", "TravelArrangerConfirmed"), TuplesKt.m122991a("event95", "ItinClicktoFlightCheckIn"), TuplesKt.m122991a("event96", "ItinFlightCheckInSuccess"), TuplesKt.m122991a("event97", "ItinFlightCheckInFailure"), TuplesKt.m122991a("event98", "ItinItineraryErrors"), TuplesKt.m122991a("event99", "TransactionStatusSuccess"), TuplesKt.m122991a("event101", "BotvilleTraffic"), TuplesKt.m122991a("event102", "InfositeHotelReviewTranslatorCharacters"), TuplesKt.m122991a("event103", "AdobeVisitorAPIEnabled"), TuplesKt.m122991a("event104", "AdobeVisitorAPITimedOut"), TuplesKt.m122991a("event105", "MRPHotelSearchResults"), TuplesKt.m122991a("event106", "MRPHotelInfositeView"), TuplesKt.m122991a("event107", "MRPHotelRateisCheapest"), TuplesKt.m122991a("event108", "MRPHotelCheckoutStart"), TuplesKt.m122991a("event109", "MRPHotelPurchaseConfirmation"), TuplesKt.m122991a("event110", "CheckoutSubmitCar"), TuplesKt.m122991a("event111", "CheckoutSubmitLX"), TuplesKt.m122991a("event112", "CheckoutSubmitGT"), TuplesKt.m122991a("event113", "CheckoutSubmitCruise"), TuplesKt.m122991a("event114", "PwPExpedia+Eligible"), TuplesKt.m122991a("event115", "PwPCiti/PartnerEligible"), TuplesKt.m122991a("event116", "PwPMultiplePrograms"), TuplesKt.m122991a("event117", "PwPExpedia+PointsBurned"), TuplesKt.m122991a("event118", "PwPShopwithPointsEnabled"), TuplesKt.m122991a("event119", "PwPPaywithOrbucksEligible"), TuplesKt.m122991a("event120", "ChromePluginInstall"), TuplesKt.m122991a("event121", "ChromePluginSearch"), TuplesKt.m122991a("event122", "ProductViewInsurance"), TuplesKt.m122991a("event123", "PwPOrbucksUsed"), TuplesKt.m122991a("event124", "SearchResultsRail"), TuplesKt.m122991a("event125", "PwPAMEXEligible"), TuplesKt.m122991a("event126", "PwP<3500ExpediaThreshold"), TuplesKt.m122991a("event127", "FlightsBookedTicketPending"), TuplesKt.m122991a("event128", "SearchResultsHotelAFRPropertyDisplayed"), TuplesKt.m122991a("event129", "InfositeHotelAFRPropertyDisplayed"), TuplesKt.m122991a("event130", "SearchResultsHotelCompressionScore"), TuplesKt.m122991a("event131", "PackageSearchResultsCount"), TuplesKt.m122991a("event132", "MIPOffersPresent"), TuplesKt.m122991a("event133", "CreditCardEntered"), TuplesKt.m122991a("event134", "CheckoutSubmitHotel"), TuplesKt.m122991a("event135", "CheckoutAFRPropertyStart"), TuplesKt.m122991a("event136", "CheckoutAFRPropertyPurchased"), TuplesKt.m122991a("event137", "SearchWizardType"), TuplesKt.m122991a("event138", "CheckoutSubmitFlight"), TuplesKt.m122991a("event139", "SoftAccountModal"), TuplesKt.m122991a("event140", "EmailSubscriptionUpdate"), TuplesKt.m122991a("event141", "EmailUnsubscribe"), TuplesKt.m122991a("event142", "AdBlockerEnabled"), TuplesKt.m122991a("event143", "VoiceRecognition"), TuplesKt.m122991a("event144", "OpenSearchSelectionDepth"), TuplesKt.m122991a("event145", "OpenSearch"), TuplesKt.m122991a("event146", "OpenSearchCharactersTyped"), TuplesKt.m122991a("event147", "OpenSearchClickDepth"), TuplesKt.m122991a(TripPlanningFoldersTracking.ADD_FAVORITE, "ShortlistSaved"), TuplesKt.m122991a(TripPlanningFoldersTracking.REMOVE_FAVORITE, "ShortlistUnsaved"), TuplesKt.m122991a("event150", "QualtricsSurveySubmissions"), TuplesKt.m122991a("event151", "FlexSLPPage"), TuplesKt.m122991a("event152", "MIPEligibleHotel"), TuplesKt.m122991a("event153", "MIPEligibleCar"), TuplesKt.m122991a("event154", "MIPEligibleLX"), TuplesKt.m122991a("event155", "EstimatedGP"), TuplesKt.m122991a("event156", "BaseBiddingGP"), TuplesKt.m122991a("event157", "BiddingGP"), TuplesKt.m122991a("event158", "MIPBannerClickthrough"), TuplesKt.m122991a("event159", "MIPEligibleGT"), TuplesKt.m122991a("event160", "HotelVacationRentals"), TuplesKt.m122991a("event161", "Hotel3PIInventory"), TuplesKt.m122991a("event162", "Hotel3PIisCheapest"), TuplesKt.m122991a("event163", "Hotel3PIisIncremental"), TuplesKt.m122991a("event164", "HotelVRTnLEvent"), TuplesKt.m122991a("event165", "SearchResultsFlightPinnedOfferImpression"), TuplesKt.m122991a("event166", "HotelVRroom#equalsSearchroom#"), TuplesKt.m122991a("event167", "HotelVRsimilarroomsmessage"), TuplesKt.m122991a("event168", "HotelVRDamageDeposit"), TuplesKt.m122991a("event169", "CheckoutConfirmationMICKO"), TuplesKt.m122991a("event170", "PercentReviewImpression"), TuplesKt.m122991a("event171", "PercentReviewsRT-Out"), TuplesKt.m122991a("event172", "PercentReviewsRT-In"), TuplesKt.m122991a("event173", "RouteHappyScoreTracked"), TuplesKt.m122991a("event174", "RouteHappy/RealTimeReviewRatio"), TuplesKt.m122991a("event175", "RealTimeReviewsScoreTracked"), TuplesKt.m122991a("event176", "RealTimeReviews"), TuplesKt.m122991a("event177", "UGCPagination"), TuplesKt.m122991a("event178", "UGCAutomaticReviewPresent"), TuplesKt.m122991a("event179", "CheckoutStartItinHotelUpgrade"), TuplesKt.m122991a("event180", "CheckoutStartFlight+Car"), TuplesKt.m122991a("event181", "CheckoutStartFlight+Hotel+Car"), TuplesKt.m122991a("event182", "CheckoutStartHotel+Car"), TuplesKt.m122991a("event183", "CheckoutStartLX-GT"), TuplesKt.m122991a("event185", "ItinUpgradeOfferImpression"), TuplesKt.m122991a("event186", "ItinXsellUber"), TuplesKt.m122991a("event187", "CheckoutConfirmationLXGT"), TuplesKt.m122991a("event188", "CheckoutConfirmationRail"), TuplesKt.m122991a("event189", "CheckoutConfirmationLX"), TuplesKt.m122991a("event190", "ItinInsuranceSAProduct"), TuplesKt.m122991a("event191", "CheckoutConfirmationFlight"), TuplesKt.m122991a("event192", "CheckoutConfirmationFH"), TuplesKt.m122991a("event193", "CheckoutConfirmationFC"), TuplesKt.m122991a("event194", "CheckoutConfirmationFHC"), TuplesKt.m122991a("event195", "CheckoutConfirmationHC"), TuplesKt.m122991a("event196", "CheckoutConfirmationHotel"), TuplesKt.m122991a("event197", "CheckoutConfirmationCar"), TuplesKt.m122991a("event198", "AdobeVisitorID1stPartyCookie"), TuplesKt.m122991a("event199", "UISOrders"), TuplesKt.m122991a("event200", "AWSExpweb"), TuplesKt.m122991a("event201", "AWSCloudPages"), TuplesKt.m122991a("event202", "AWSProcessedBookings"), TuplesKt.m122991a("event203", "FlightSubPubDiscountShownFSR"), TuplesKt.m122991a("event204", "FlightSubPubDiscountShownUDP"), TuplesKt.m122991a("event205", "StorefrontmWeb"), TuplesKt.m122991a("event206", "StorefrontExpweb"), TuplesKt.m122991a("event207", "StorefrontProjectMercury"), TuplesKt.m122991a("event208", "AppNotificationReceipt"), TuplesKt.m122991a("event209", "AppAlexaIntents"), TuplesKt.m122991a("event211", "AppiOS3DTouch"), TuplesKt.m122991a("event212", "AppNotificationEntry"), TuplesKt.m122991a("event214", "AppUserFavorite"), TuplesKt.m122991a("event215", "AppUserUnfavorite"), TuplesKt.m122991a("event216", "AppGoogleAutoLogIn"), TuplesKt.m122991a("event217", "AppiOSWebCredentialsLogin"), TuplesKt.m122991a("event218", "AppGoogleSmartLockSignIn"), TuplesKt.m122991a("event219", "AppFacebookLogin"), TuplesKt.m122991a("event220", "PageUsableTimeLogged"), TuplesKt.m122991a("event221", "PageUsableTime"), TuplesKt.m122991a("event222", "ScrollDepthSinglePageCKO"), TuplesKt.m122991a("event223", "TimeBeforeAnalyticsLogged"), TuplesKt.m122991a("event224", "TimeBeforeAnalytics"), TuplesKt.m122991a("event225", "CheckoutSinglePage"), TuplesKt.m122991a("event226", "MODOfferPresent"), TuplesKt.m122991a("event227", "MarketingClick"), TuplesKt.m122991a("event228", "FlexHomepage"), TuplesKt.m122991a("event230", "UDPFlightPaidSeatToggle"), TuplesKt.m122991a("event231", "AppNon-ImageBytesDownloaded"), TuplesKt.m122991a("event232", "AppNon-ImageBytesUploaded"), TuplesKt.m122991a("event233", "AppImageBytesDownloaded"), TuplesKt.m122991a("event234", "AppImageBytesUploaded"), TuplesKt.m122991a("event235", "AppTimetoClickLogged"), TuplesKt.m122991a("event236", "AppTimetoClick"), TuplesKt.m122991a("event237", "AppAPICallTimeLogged"), TuplesKt.m122991a("event238", "AppAPICallTime"), TuplesKt.m122991a("event239", "MERSignUp"), TuplesKt.m122991a("event240", "HotelRefundable"), TuplesKt.m122991a("event241", "HotelNonRefundable"), TuplesKt.m122991a("event242", "HotelDomestic"), TuplesKt.m122991a("event243", "HotelInternational"), TuplesKt.m122991a("event244", "AppStorefrontSearchFieldsChanged"), TuplesKt.m122991a("event245", "AppSearchResultsFlightScrollDepth"), TuplesKt.m122991a("event246", "FlexAMPPages"), TuplesKt.m122991a("event247", "StorefrontAjaxStart"), TuplesKt.m122991a("event248", "StorefrontAjaxComplete"), TuplesKt.m122991a("event249", "StorefrontAjaxTiming"), TuplesKt.m122991a("event250", "ItinActiveHotel"), TuplesKt.m122991a("event251", "ItinActiveFlight"), TuplesKt.m122991a("event252", "ItinActiveCar"), TuplesKt.m122991a("event253", "ItinActiveLX"), TuplesKt.m122991a("event254", "ItinActiveRail"), TuplesKt.m122991a("event255", "ItinActivePackageFH"), TuplesKt.m122991a("event256", "ItinActiveCruise"), TuplesKt.m122991a("event257", "ItinActiveGT"), TuplesKt.m122991a("event259", "AttachEligibleUser"), TuplesKt.m122991a("event260", "CGDReviewsImpression"), TuplesKt.m122991a("event261", "ChangeFlightSummaryProductView"), TuplesKt.m122991a("event262", "ChangeFlightReviewChangebutton"), TuplesKt.m122991a("event263", "ChangeFlightReviewCallbackbutton"), TuplesKt.m122991a("event264", "SearchResultsHotelCacheHit"), TuplesKt.m122991a("event265", "SearchResultsHotelCacheMiss"), TuplesKt.m122991a("event266", "InsuranceGP"), TuplesKt.m122991a("event267", "AppBannerImpression"), TuplesKt.m122991a("event268", "AppBannerClick"), TuplesKt.m122991a("event269", "HandleCount"), TuplesKt.m122991a("event270", "CallCount"), TuplesKt.m122991a("event271", "HandleDuration"), TuplesKt.m122991a("event272", "AppFSRClickedListposition"), TuplesKt.m122991a("event273", "AppFSFZeroresults"), TuplesKt.m122991a("event274", "APPUDPFFUpgrade"), TuplesKt.m122991a("event275", "APPUDPFFChange"), TuplesKt.m122991a("event276", "APPMobCache"), TuplesKt.m122991a("event277", "APPOWCachedNon-Bookable"), TuplesKt.m122991a("event278", "AppBannerImpression-Footer"), TuplesKt.m122991a("event279", "UDPMARScount"), TuplesKt.m122991a("event280", "UDPAverageHotelXSellPrice"), TuplesKt.m122991a("event281", "UDPAverageHotelXSellStarRating"), TuplesKt.m122991a("event282", "AppHSRPinnedResultPresent"), TuplesKt.m122991a("event283", "AppHSRPinnedResultSoldOut"), TuplesKt.m122991a("event284", "UDPRecommenderServicecount"), TuplesKt.m122991a("event285", "UDPMDIAPIcount"), TuplesKt.m122991a("event286", "AppTripsCallMade"), TuplesKt.m122991a("event287", "AppTripsCallSuccess"), TuplesKt.m122991a("event288", "AppTripsCallFailure"), TuplesKt.m122991a("event289", "SavingsGuaranteeBannerImpression"), TuplesKt.m122991a("event290", "SavingsGuaranteeBannerClick"), TuplesKt.m122991a("event291", "SavingsGuaranteeCKOPayment"), TuplesKt.m122991a("event292", "SavingsGuaranteePointsBurned"), TuplesKt.m122991a("event293", "AppSuccessfulVoiceSearch"), TuplesKt.m122991a("event294", "AppPartialVoiceSearch"), TuplesKt.m122991a("event295", "AppVoiceSearchClickDepth"), TuplesKt.m122991a("event296", "InfositeHotelRoomsandRates-Impression"), TuplesKt.m122991a("event297", "InfositeHotelRoomsandRates-Click"), TuplesKt.m122991a("event298", "AppSearchResultsHotelScrollDepth"), TuplesKt.m122991a("event299", "SearchResultsLX-GTNone"), TuplesKt.m122991a("event300", "RFRRID10%Sample"), TuplesKt.m122991a("event301", "ShoppingCartAddHotel"), TuplesKt.m122991a("event302", "ShoppingCartAddCar"), TuplesKt.m122991a("event303", "ShoppingCartAddFlight"), TuplesKt.m122991a("event304", "ShoppingCartAddLX"), TuplesKt.m122991a("event305", "ShoppingCartAddLX-GT"), TuplesKt.m122991a("event306", "ShoppingCartAddInsurance"), TuplesKt.m122991a("event307", "ShoppingCartAddCruise"), TuplesKt.m122991a("event308", "ShoppingCartAddRail"), TuplesKt.m122991a("event309", "ShoppingCartAdd3PP"), TuplesKt.m122991a("event310", "AppLSModuleUpcomingTrip"), TuplesKt.m122991a("event311", "AppLSModulePossibleTrip"), TuplesKt.m122991a("event312", "AppLSModuleGDPR"), TuplesKt.m122991a("event313", "ShoppingCartRemoveFlight"), TuplesKt.m122991a("event314", "ShoppingCartRemoveLX"), TuplesKt.m122991a("event315", "ShoppingCartRemoveLX-GT"), TuplesKt.m122991a("event316", "ShoppingCartRemoveInsurance"), TuplesKt.m122991a("event317", "ShoppingCartRemoveCruise"), TuplesKt.m122991a("event318", "ShoppingCartRemoveRail"), TuplesKt.m122991a("event319", "ShoppingCartRemove3PP"), TuplesKt.m122991a("event320", "AppMarketingDeepLinkOpen"), TuplesKt.m122991a("event321", "AppLSModuleWizard"), TuplesKt.m122991a("event322", "AppLSModuleActiveItinerary"), TuplesKt.m122991a("event323", "AppLSModuleAirAttach"), TuplesKt.m122991a("event324", "AppLSModuleMemberPricing"), TuplesKt.m122991a("event325", "AppLSModuleMyLists"), TuplesKt.m122991a("event326", "AppLSModuleHotelsNearby-Android"), TuplesKt.m122991a("event327", "AppLSModuleAccountSignin/Creation"), TuplesKt.m122991a("event328", "AppLSModuleGlobalNavBar"), TuplesKt.m122991a("event329", "AppLSModuleLastMinuteDeals"), TuplesKt.m122991a("event330", "AppHolidayPromotion-Impression"), TuplesKt.m122991a("event331", "AppHolidayPromotion-Click"), TuplesKt.m122991a("event332", "AppKochavaInstall"), TuplesKt.m122991a("event333", "AppGreedycallsmade"), TuplesKt.m122991a("event334", "AppGreedycallsterminated"), TuplesKt.m122991a("event335", "AppStorefrontFHAppUpdate"), TuplesKt.m122991a("event341", "AppLSModulePossibleTripList"), TuplesKt.m122991a("event346", "ListsEmptySavedList"), TuplesKt.m122991a("event347", "ListsNumberofSavedItems"), TuplesKt.m122991a("event348", "ListsEmptyRecentSearches"), TuplesKt.m122991a("event349", "ListsNumberofRecentSearches"), TuplesKt.m122991a("event352", "AppSearchResultsLXScroll"), TuplesKt.m122991a("event353", "AppInfositeLXDateChange"), TuplesKt.m122991a("event354", "TimedifferenceUserteam"), TuplesKt.m122991a("event355", "InfositeHotelLXOffers"), TuplesKt.m122991a("event356", "ShortlistSaveAttempt"), TuplesKt.m122991a("purchase", "Purchase"), TuplesKt.m122991a("event370", "HotelFeeL26Breakout"), TuplesKt.m122991a("event371", "HotelFeeProperty"), TuplesKt.m122991a("event372", "HotelFeeResort"), TuplesKt.m122991a("event373", "HotelFeePerPersonPerNight"), TuplesKt.m122991a("event374", "HotelFeeGroupedMandatory"), TuplesKt.m122991a("event375", "HotelFeeOther"), TuplesKt.m122991a("event383", "SearchPinnedHotelViewer"), TuplesKt.m122991a("event390", "SearchResultLXHasReviews"), TuplesKt.m122991a("event391", "SearchResultsLXNoReviews"), TuplesKt.m122991a("event365", "PriceChangeTotalDollarDifference"), TuplesKt.m122991a("event377", "PriceChangeFltBaseFareDifference"), TuplesKt.m122991a("event378", "PriceChangeFltBaseFareChangePercent"), TuplesKt.m122991a("event379", "PriceChangeFltTaxDifference"), TuplesKt.m122991a("event380", "PriceChangeFltTaxChangePercent"), TuplesKt.m122991a("event381", "PriceChangeFltFeeDifference"), TuplesKt.m122991a("event382", "PriceChangeFltFeeChangePercent"), TuplesKt.m122991a("event385", "PriceChangeFltDollarDifference"), TuplesKt.m122991a("event386", "PriceChangeHotDollarDifference"), TuplesKt.m122991a("event392", "PriceChangeHotBaseFareDifference"), TuplesKt.m122991a("event393", "PriceChangeHotBaseFareChangePercent"), TuplesKt.m122991a("event394", "PriceChangeHotTaxDifference"), TuplesKt.m122991a("event395", "PriceChangeHotTaxChangePercent"), TuplesKt.m122991a("event396", "PriceChangeHotFeeDifference"), TuplesKt.m122991a("event397", "PriceChangeHotFeeChangePercent"), TuplesKt.m122991a("event387", "PriceChangeCarDollarDifference"), TuplesKt.m122991a("event408", "PriceChangeLXDollarDifference"), TuplesKt.m122991a("event406", "SLPaffHeroImageFallback"), TuplesKt.m122991a("event407", "HotelNumberOfSoldOut"), TuplesKt.m122991a("event409", "CheaperAlternativeDates"), TuplesKt.m122991a("event418", "HotelNumberPerPage"), TuplesKt.m122991a("event417", "HotelNumberofUnpriced"), TuplesKt.m122991a("event437", "HotelLargePartySearch"), TuplesKt.m122991a("event440", "NoCCEnabledHotelSearch"), TuplesKt.m122991a("event441", "NoCCEnabledHotelInfositeView"), TuplesKt.m122991a("event442", "NoCCEnabledHotelCheckoutStart"), TuplesKt.m122991a("event443", "NoCCEnabledHotelPurchaseConfirmation"), TuplesKt.m122991a("event426", "SLPaffFallBackImageUsed"), TuplesKt.m122991a("event428", "SLPaffNumFallBackImages"), TuplesKt.m122991a("event429", "SLPaffNumTotalImages"), TuplesKt.m122991a("event445", "GPSSearchDestinationInteract"), TuplesKt.m122991a("event446", "GPSSearchDestinationScrolled"), TuplesKt.m122991a("event430", "LX3PIInventory"), TuplesKt.m122991a("event447", "HotelMultiSAProperty"), TuplesKt.m122991a("event439", "HotelLargePartySearchSymmetric"), TuplesKt.m122991a("event455", "SearchResultsThirdPartyPackage"), TuplesKt.m122991a("event465", "CheckoutConfirmationFlightSingleSplitTicket"), TuplesKt.m122991a("event463", "NewVisit"), TuplesKt.m122991a("event464", "EntryPageView"), TuplesKt.m122991a("event470", "CheckoutAdditionalInfoLX3PI"), TuplesKt.m122991a("event258", "CommonOfferPresent"), TuplesKt.m122991a("event422", "LXVolumeBasedPricing"), TuplesKt.m122991a("event466", "CheckoutConfirmationCruise"), TuplesKt.m122991a("event456", "CheckoutStart-PWA"), TuplesKt.m122991a("event477", "ListsNumberOfCustomItems"), TuplesKt.m122991a("event448", "CheckoutStartMultipleSAProperty"), TuplesKt.m122991a("event458", "CheckoutConfirmationMultipleSAProperty"), TuplesKt.m122991a("event495", "SearchResults3PPackageCount"), TuplesKt.m122991a("event496", "SearchResults3PPackageHotelsCount"), TuplesKt.m122991a("event497", "SearchResults3PPackageSoldOutHotelsCount"), TuplesKt.m122991a("event498", "SearchResults3PPackageHotelsMatchingTotalCount"), TuplesKt.m122991a("event499", "SearchResults3PPackageHotelsMatchingFirstPageCount"), TuplesKt.m122991a("event500", "SearchResults3PPackageSoldOutHotelsMatchingFirstPageCount"), TuplesKt.m122991a("event501", "SearchResults3PPackageMissingExpediaHotelIdCount"), TuplesKt.m122991a("event502", "InfositeHotel3PPackageMatchedProductId"), TuplesKt.m122991a("event503", "InfositeHotel3PPackageMatchedOffers"), TuplesKt.m122991a("event504", "InfositeHotel3PPackageMatchedExtendedDates"), TuplesKt.m122991a("event505", "InfositeHotel3PPackageAirportTransfer"), TuplesKt.m122991a("event506", "InfositeHotel3PPackageAllInclusive"), TuplesKt.m122991a("event507", "InfositeHotel3PPackageDirectFlight"), TuplesKt.m122991a("event508", "InfositeHotel3PPackageTotalPriceDelta"), TuplesKt.m122991a("event534", "HotelABSCallSuccess"), TuplesKt.m122991a("event535", "HotelABSCallFailure"), TuplesKt.m122991a("event536", "HotelABSNoCallMade"), TuplesKt.m122991a("event550", "TripsOverviewViewed"), TuplesKt.m122991a(TripPlanningFoldersTracking.HOTEL_INTENDED_CAROUSEL, "TripsModuleRecentlyViewedHotel"), TuplesKt.m122991a(TripPlanningFoldersTracking.LX_UNINTENDED_CAROUSEL, "TripsModuleRecommendedActivities"), TuplesKt.m122991a(TripPlanningFoldersTracking.HOTEL_SEP, "TripsModuleSeeAllHotel"), TuplesKt.m122991a(TripPlanningFoldersTracking.FLIGHT_SEP, "TripsModuleSeeAllFlight"), TuplesKt.m122991a(TripPlanningFoldersTracking.LX_SEP, "TripsModuleSeeAllActivities"), TuplesKt.m122991a(TripPlanningFoldersTracking.CAR_SEP, "TripsModuleSeeAllCars"), TuplesKt.m122991a(TripPlanningFoldersTracking.FLIGHT_INTENDED, "TripsModuleRecentlyViewedFlight"), TuplesKt.m122991a(TripPlanningFoldersTracking.LX_INTENDED_CAROUSEL, "TripsModuleRecentlyViewedActivity"), TuplesKt.m122991a(TripPlanningFoldersTracking.CAR_INTENDED_CAROUSEL, "TripsModuleRecentlyViewedCar"), TuplesKt.m122991a(TripPlanningFoldersTracking.HOTEL_UNINTENDED_CAROUSEL, "TripsModuleRecommendedHotel"), TuplesKt.m122991a(TripPlanningFoldersTracking.TRAVEL_GUIDE, "TripsModuleDestinationGuide"), TuplesKt.m122991a("event572", "TripsHeroModuleUpcomingTrip"), TuplesKt.m122991a("event573", "TripsHeroModuleCurrentTrip"), TuplesKt.m122991a("event594", "FlightAncillaryBaggageFeeAmount"), TuplesKt.m122991a("event595", "FlightAncillarySeatAmount"), TuplesKt.m122991a("event601", "SearchResultsFlightPWA"), TuplesKt.m122991a("event602", "FlightUDPPWA"), TuplesKt.m122991a("event603", "SearchResultsFlightOpinionLabPosition"), TuplesKt.m122991a("event604", "SearchResultsFlightFHMessage"), TuplesKt.m122991a("event605", "SearchResultsFlightFCMessage"), TuplesKt.m122991a("event606", "SearchResultsFlightMixedCabinBanner"), TuplesKt.m122991a("event607", "SearchResultsFlightBrandedDeal"), TuplesKt.m122991a("event608", "SearchResultsFlightNoChangeFeeFilter"), TuplesKt.m122991a("event609", "SearchResultsFlightFlexibleFares"), TuplesKt.m122991a("event610", "SearchResultsFlightDepartureFilter"), TuplesKt.m122991a("event611", "SearchResultsFlightArrivalFilter"), TuplesKt.m122991a("event612", "SearchResultsFlightBargainFare"), TuplesKt.m122991a("event613", "SearchResultsFlightBargainFareSelectToPrice"), TuplesKt.m122991a("event614", "SearchResultsFlightOverFiltered"), TuplesKt.m122991a("event615", "FlightUDPBargainFare"), TuplesKt.m122991a("event616", "FlightUDPFreeCancellationBanner"), TuplesKt.m122991a("event617", "FlightUDPPassportBanner"), TuplesKt.m122991a("event618", "FlightUDPNoChangeFeeBanner"), TuplesKt.m122991a("event619", "FlightUDPNoChangeFeeBannerError"), TuplesKt.m122991a("event620", "FlightUDPTaxFeeShown"), TuplesKt.m122991a("event621", "FlightUDPPolicyShown"), TuplesKt.m122991a("event622", "SearchResultsFlightCacheHit"), TuplesKt.m122991a("event623", "SearchResultsFlightCacheMiss"), TuplesKt.m122991a("event624", "FlightUDPSplitTicketBanner"), TuplesKt.m122991a("event625", "FlightUDPCovidReassuranceBanner"), TuplesKt.m122991a("event626", "SearchResultsFlightSecondarySearchCabinClass"), TuplesKt.m122991a("event630", "SearchResultsFlightSecondarySearchThird"), TuplesKt.m122991a("event631", "SearchResultsFlightCheapestFareDifference"), TuplesKt.m122991a("event632", "FlightUDPHotelCrossSell"), TuplesKt.m122991a("event633", "FlightUDPCarCrossSell"), TuplesKt.m122991a("event634", "SearchResultsFlightInitialPageLoad"), TuplesKt.m122991a("event635", "FlightPriceContextNoSufficientData"), TuplesKt.m122991a("event636", "FlightPriceContextCallFailure"), TuplesKt.m122991a("event637", "SearchResultsFlightSeatChoiceFilter"), TuplesKt.m122991a("event638", "SearchResultsFlightCarryOnBagFilter"), TuplesKt.m122991a("event639", "SearchResultsFlightCheckedBagFilter"), TuplesKt.m122991a("event640", "SearchResultsFlightNoCancelFeeFilter"), TuplesKt.m122991a("event641", "FlightPriceAlertsSubscriptionFailure"), TuplesKt.m122991a("event642", "FlightPriceAlertsStatusFailure"), TuplesKt.m122991a("event643", "FlightSelfServiceStart"), TuplesKt.m122991a("event644", "FlightSelfServiceConfirmation"));

    @NotNull
    private final HashMap<String, Pair<Integer, String>> mapWithInt = new HashMap<>();

    @NotNull
    private final HashMap<String, String> internalMap = new HashMap<>();

    private final String getOmnitureValue(String key, Integer num) {
        if (num != null) {
            key = key + num;
        }
        return this.internalMap.get(key);
    }

    public static /* synthetic */ String getOmnitureValue$default(OmnitureDataImpl omnitureDataImpl, String str, Integer num, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            num = null;
        }
        return omnitureDataImpl.getOmnitureValue(str, num);
    }

    private final void setOmnitureValue(String key, Integer num, String value) {
        if (num != null) {
            key = key + num;
        }
        this.internalMap.put(key, value);
        getMapWithInt().put(key, new Pair<>(Integer.valueOf(num != null ? num.intValue() : -1), value));
    }

    public static /* synthetic */ void setOmnitureValue$default(OmnitureDataImpl omnitureDataImpl, String str, Integer num, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            num = null;
        }
        omnitureDataImpl.setOmnitureValue(str, num, str2);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public String getEvar(int i14) {
        return getOmnitureValue(EVAR, Integer.valueOf(i14));
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public String getEventName(@NotNull String eventKey) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        return eventNameMap.get(eventKey);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public String getEventNumberValue(int eventNumber) {
        String events = getEvents();
        if (events != null) {
            String str = "event" + eventNumber;
            if (StringsKt.m130301U(events, str, false, 2, null)) {
                return StringsKt.m130338m1(StringsKt.m130322e1(events, str + "=", null, 2, null), ",", null, 2, null);
            }
        }
        return null;
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public String getEvents() {
        return getOmnitureValue$default(this, "&&events", null, 2, null);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.AnalyticsMapProvider
    @NotNull
    public HashMap<String, String> getMap() {
        return this.internalMap;
    }

    @Override // com.expedia.analytics.legacy.omnitureData.AnalyticsMapProvider
    @NotNull
    public HashMap<String, Pair<Integer, String>> getMapWithInt() {
        return this.mapWithInt;
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public PageData getPageData() {
        return this.pageData;
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public String getProducts() {
        return getOmnitureValue$default(this, PRODUCTS, null, 2, null);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public String getProp(int i14) {
        return getOmnitureValue(PROP, Integer.valueOf(i14));
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public String getReferrer() {
        return getOmnitureValue$default(this, REFERRER, null, 2, null);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setCurrencyCode(@NotNull String currencyCode) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        setOmnitureValue$default(this, CURRENCY_CODE, null, currencyCode, 2, null);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setEvar(int i14, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setOmnitureValue(EVAR, Integer.valueOf(i14), value);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setEvents(@NotNull String events) {
        Intrinsics.checkNotNullParameter(events, "events");
        setOmnitureValue$default(this, "&&events", null, events, 2, null);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setLinkName(@NotNull String linkName) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        setOmnitureValue$default(this, LINK_NAME, null, linkName, 2, null);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setLinkType(@NotNull String linkType) {
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        setOmnitureValue$default(this, LINK_TYPE, null, linkType, 2, null);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setOtherKeys(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        setOmnitureValue$default(this, key, null, value, 2, null);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setPageData(PageData pageData) {
        this.pageData = pageData;
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setPageName(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        setOmnitureValue$default(this, PAGE_NAME, null, pageName, 2, null);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setPev(int i14, @NotNull String pev) {
        Intrinsics.checkNotNullParameter(pev, "pev");
        setOmnitureValue(PEV, Integer.valueOf(i14), pev);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setProducts(@NotNull String products) {
        Intrinsics.checkNotNullParameter(products, "products");
        setOmnitureValue$default(this, PRODUCTS, null, products, 2, null);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setProp(int i14, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setOmnitureValue(PROP, Integer.valueOf(i14), value);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setPurchaseId(@NotNull String purchaseId) {
        Intrinsics.checkNotNullParameter(purchaseId, "purchaseId");
        setOmnitureValue$default(this, PURCHASE_ID, null, purchaseId, 2, null);
    }

    @Override // com.expedia.analytics.legacy.omnitureData.OmnitureData
    public void setReferrer(@NotNull String referrer) {
        Intrinsics.checkNotNullParameter(referrer, "referrer");
        setOmnitureValue$default(this, REFERRER, null, referrer, 2, null);
    }
}
