package com.expedia.analytics.tracking;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.legacy.cesc.CESCTrackingUtil;
import com.expedia.analytics.legacy.cras.CRASTrackingUtil;
import com.expedia.analytics.legacy.data.AbstractSearchTrackingData;
import com.expedia.analytics.legacy.omniture.PageNameSetter;
import com.expedia.analytics.legacy.omnitureData.AdobeDataToAnalyticsMapper;
import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import com.expedia.bookings.analytics.PageData;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.tab.HomeScreenBottomNavItem;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.SettingUtils;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.DateFormatSource;
import com.expedia.bookings.utils.time.BaseJodaUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Objects;
import kotlin.NotImplementedError;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;

/* loaded from: classes3.dex */
public class OmnitureTracking {
    private static final String ACCOUNT_COMMUNICATE_RATE = "App.Account.Communicate.Rate";
    private static final String ACCOUNT_COUNTRY_SETTING = "App.Account.Settings.Country";
    private static final String ACCOUNT_COUPON_WEBVIEW = "App.Account.CouponWebview";
    private static final String ACCOUNT_DELETE_ACTION = "App.Account.Delete";
    private static final String ACCOUNT_EDIT_WEBVIEW = "App.Account.EditWebview";
    private static final String ACCOUNT_FORCED_SIGN_OUT = "App.Account.Logout.Unintentional";
    private static final String ACCOUNT_LEGAL_ATOL = "App.Account.Legal.ATOL";
    private static final String ACCOUNT_LEGAL_CLEAR_DATA = "App.Account.Legal.ClearData";
    private static final String ACCOUNT_LEGAL_DO_NOT_SELL = "App.Account.Legal.DoNotSellMyPersonalInformation";
    private static final String ACCOUNT_LEGAL_LICENSES = "App.Account.Legal.OpenSourceLicenses";
    private static final String ACCOUNT_LEGAL_PRIVACY = "App.Account.Legal.Privacy";
    private static final String ACCOUNT_LEGAL_TERMS = "App.Account.Legal.Terms";
    private static final String ACCOUNT_PAYMENT_WEBVIEW = "App.Account.PaymentsWebview";
    private static final String ACCOUNT_REVIEW_WEBVIEW = "App.Account.ReviewsWebview";
    private static final String ACCOUNT_SCREEN = "App.Account.MyAccount";
    private static final String ACCOUNT_SIGN_IN = "App.Account.SignInButton";
    private static final String ACCOUNT_SIGN_OUT = "App.Account.Logout";
    private static final String ACCOUNT_SUPPORT_BOOKING = "App.Account.Support.Booking";
    private static final String ACCOUNT_SUPPORT_WEBSITE = "App.Account.Support.Website";
    private static final String CAR_LOB_NAVIGATION = "Car";
    private static final String CAR_STOREFRONT_PAGE_NAME = "App.Car.Dest-Search";
    private static final String CAR_WEBVIEW_LOGOUT = "App.Cars.WebView.Logout";
    private static final String CAR_WEBVIEW_RETRY = "App.Cars.WebView.Retry";
    private static final String CAR_WEBVIEW_SIGNIN = "App.Cars.WebView.SignIn";
    private static final String CREATE_ACCOUNT = "App.Account.CreateAccount";
    private static final String CREATE_ACCOUNT_SCREEN = "App.Account.Create";
    private static final String CRUISE_LOB_NAVIGATION = "Cruise";
    private static final String CUSTOMER_FIRST_ACCOUNT_LINK_TAP = "App.Account.Support.CFG";
    private static final String CUSTOMER_FIRST_SUPPORT_PAGE_LOAD = "App.Support.CFG";
    private static final String DEVICE_DONT_KEEP_ACTIVITIES_ENABLED = "App.Device.Dont.Keep.Activities.Enabled";
    private static final String FLIGHT_LOB_NAVIGATION = "Flight";
    private static final String HOTEL_LOB_NAVIGATION = "Hotel";
    private static final String LAUNCH_CRUISE_GOBACK = "App.LS.CruiseInter.GoBack";
    private static final String LAUNCH_CRUISE_LINKOFF = "App.LS.CruiseInter.LinkOff";
    private static final String LAUNCH_SCREEN = "App.LaunchScreen";
    private static final String LAUNCH_SCREEN_GLOBAL_NAVIGATION = "App.Global";
    private static final String LAUNCH_SCREEN_LOB_NAVIGATION = "App.LS.Srch";
    private static final String LAUNCH_SCREEN_LOCATION_NATIVE_PROMPT_ACCEPT = "App.DeviceLocation.Ok";
    private static final String LAUNCH_SCREEN_LOCATION_NATIVE_PROMPT_CANCEL = "App.DeviceLocation.Opt-Out";
    private static final String LAUNCH_SCREEN_STATE = "App.LS.State";
    private static final String LAUNCH_SEARCH = "Launch.Search";
    private static final String LOGIN_ACCOUNT_FACEBOOK_SIGN_IN = "App.Account.FacebookSignIn";
    private static final String LOGIN_ACCOUNT_GOOGLE_ONE_TAP_SIGN_IN = "App.Account.GoogleOneTapSignIn";
    private static final String LOGIN_ACCOUNT_GOOGLE_SIGN_IN = "App.Account.GoogleSignIn";
    private static final String LOGIN_CREATE_PASSWORD = "App.Account.Create.Password";
    private static final String LOGIN_CREATE_USERNAME = "App.Account.Create.UserName";
    private static final String LOGIN_EMAIL_PROMPT = "App.Account.Email.Prompt";
    private static final String LOGIN_EMAIL_PROMPT_EXISTING = "App.Account.Email.SignIn";
    private static final String LOGIN_EMAIL_PROMPT_NEW = "App.Account.Email.CreateNew";
    private static final String LOGIN_EMAIL_SIGNIN = "App.Account.EmailSignIn";
    private static final String LOGIN_MARKETING_OPT_IN = "App.Account.Terms.Email.Opt-In";
    private static final String LOGIN_MARKETING_OPT_OUT = "App.Account.Terms.Email.Opt-Out";
    private static final String LOGIN_SCREEN = "App.Account.SignIn";
    private static final String LOGIN_SUCCESS = "App.Account.Login.Success";
    private static final String LOGIN_TOS = "App.Account.Create.Terms";
    protected static final String LX_LOB = "local expert";
    private static final String LX_LOB_NAVIGATION = "LX";
    private static final String PACKAGE_LOB_NAVIGATION = "Package";
    private static final String PENDING_POINTS_TAP = "App.PointsToolTip.Tap";
    protected static final String PROP_DATE_FORMAT = "yyyy-MM-dd";
    private static final String STRING_FOR_EVAR18 = "D=pageName";
    protected static final String TAG = "OmnitureTracking";
    private static final String TRACK_VERSION = "tracking_version";
    protected static ABTestEvaluator abTestEvaluator;
    protected static AdobeDataToAnalyticsMapper adobeDataToAnalyticsMapper;
    private static AppAnalyticsFactory appAnalyticsFactory;
    private static CESCTrackingUtil cescTrackingUtil;
    private static CRASTrackingUtil crasTrackingUtil;
    protected static DateFormatSource dateFormatSource;
    private static PageNameSetter pageNameSetter;
    protected static PointOfSaleSource pointOfSaleSource;
    protected static UserState userState;

    /* renamed from: com.expedia.analytics.tracking.OmnitureTracking$1 */
    public static /* synthetic */ class C96671 {

        /* renamed from: $SwitchMap$com$expedia$bookings$androidcommon$tab$HomeScreenBottomNavItem */
        static final /* synthetic */ int[] f46675xce11c910;
        static final /* synthetic */ int[] $SwitchMap$com$expedia$bookings$platformfeatures$LineOfBusiness;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            $SwitchMap$com$expedia$bookings$platformfeatures$LineOfBusiness = iArr;
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$expedia$bookings$platformfeatures$LineOfBusiness[LineOfBusiness.FLIGHTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$expedia$bookings$platformfeatures$LineOfBusiness[LineOfBusiness.PACKAGES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$expedia$bookings$platformfeatures$LineOfBusiness[LineOfBusiness.CARS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$expedia$bookings$platformfeatures$LineOfBusiness[LineOfBusiness.f48938LX.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$expedia$bookings$platformfeatures$LineOfBusiness[LineOfBusiness.CRUISE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[HomeScreenBottomNavItem.values().length];
            f46675xce11c910 = iArr2;
            try {
                iArr2[HomeScreenBottomNavItem.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f46675xce11c910[HomeScreenBottomNavItem.LOYALTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f46675xce11c910[HomeScreenBottomNavItem.NOTIFICATIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f46675xce11c910[HomeScreenBottomNavItem.PROFILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f46675xce11c910[HomeScreenBottomNavItem.SEARCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f46675xce11c910[HomeScreenBottomNavItem.TRIPS.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f46675xce11c910[HomeScreenBottomNavItem.DISCOVER.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public static void addPageLoadTimeTrackingEvents(AppAnalytics appAnalytics, PageUsableData pageUsableData) {
        if (pageUsableData == null) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        if (appAnalytics.getEvents() != null) {
            sb4.append(appAnalytics.getEvents());
        }
        pageLoadTimeEvents(appAnalytics, pageUsableData, sb4);
    }

    public static void appendPageLoadTimeEvents(StringBuilder sb4, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (sb4.length() > 0) {
            sb4.append(",");
        }
        sb4.append("event220,event221=");
        sb4.append(str);
    }

    public static void createAndTrackLinkEvent(String str, String str2) {
        Log.m40552d(TAG, "Tracking \"" + str + "\" click...");
        createTrackLinkEvent(str).trackLink(str2);
    }

    public static void createAndTrackLinkEventWithError(String str, String str2, String str3) {
        Log.m40552d(TAG, "Tracking \"" + str + "\" click...");
        AppAnalytics appAnalyticsCreateTrackLinkEvent = createTrackLinkEvent(str);
        appAnalyticsCreateTrackLinkEvent.setProp(36, str3);
        appAnalyticsCreateTrackLinkEvent.trackLink(str2);
    }

    private static AppAnalytics createSimpleEvent(String str, String str2, String str3) {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(str);
        if (str2 != null) {
            freshTrackingObject.setEvents(str2);
        }
        if (str3 != null) {
            freshTrackingObject.setProp(16, str3);
        }
        return freshTrackingObject;
    }

    public static AppAnalytics createTrackCheckoutErrorPageLoadEventBase(String str, String str2) {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(str);
        freshTrackingObject.setEvar(18, str2);
        freshTrackingObject.setEvents("event38");
        return freshTrackingObject;
    }

    public static AppAnalytics createTrackLinkEvent(String str) {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setEvar(28, str);
        freshTrackingObject.setProp(16, str);
        return freshTrackingObject;
    }

    public static AppAnalytics createTrackPageLoadEventBase(String str) {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(str);
        freshTrackingObject.setEvar(18, str);
        pageNameSetter.setCurrentPageName(str);
        return freshTrackingObject;
    }

    public static AppAnalytics getFreshTrackingObject() {
        return appAnalyticsFactory.build();
    }

    @NonNull
    public static String getLaunchScreenGlobalNavigationLink(HomeScreenBottomNavItem homeScreenBottomNavItem) {
        switch (C96671.f46675xce11c910[homeScreenBottomNavItem.ordinal()]) {
            case 1:
                return LAUNCH_SCREEN_GLOBAL_NAVIGATION + ".Shop";
            case 2:
                return LAUNCH_SCREEN_GLOBAL_NAVIGATION + ".Rewards";
            case 3:
                return LAUNCH_SCREEN_GLOBAL_NAVIGATION + ".Inbox";
            case 4:
                return LAUNCH_SCREEN_GLOBAL_NAVIGATION + ".Info";
            case 5:
                return LAUNCH_SCREEN_GLOBAL_NAVIGATION + ".Search";
            case 6:
                return LAUNCH_SCREEN_GLOBAL_NAVIGATION + ".Trips";
            case 7:
                return LAUNCH_SCREEN_GLOBAL_NAVIGATION + ".Discover";
            default:
                return LAUNCH_SCREEN_GLOBAL_NAVIGATION;
        }
    }

    private static String getMarketingAttributeValue(HashMap<String, String> map) {
        return map.containsKey(Constants.AFFILIATE_MDPCID_PARAM) ? map.get(Constants.AFFILIATE_MDPCID_PARAM) : map.containsKey("affcid") ? map.get("affcid") : "";
    }

    public static void init(OmnitureTrackingDependencySource omnitureTrackingDependencySource) {
        pointOfSaleSource = omnitureTrackingDependencySource.getPointOfSale();
        userState = omnitureTrackingDependencySource.getUserState();
        cescTrackingUtil = omnitureTrackingDependencySource.getCescTrackingUtil();
        crasTrackingUtil = omnitureTrackingDependencySource.getCrasTrackingUtil();
        appAnalyticsFactory = omnitureTrackingDependencySource.getAppAnalyticsFactory();
        abTestEvaluator = omnitureTrackingDependencySource.getAbTestEvaluator();
        dateFormatSource = omnitureTrackingDependencySource.getDateFormatSource();
        pageNameSetter = omnitureTrackingDependencySource.getPageNameSetter();
        adobeDataToAnalyticsMapper = omnitureTrackingDependencySource.getAdobeDataToAnalyticsMapper();
    }

    public static AppAnalytics internalTrackAppLX(String str) {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(str);
        freshTrackingObject.setEvar(18, str);
        freshTrackingObject.setEvar(2, "D=c2");
        freshTrackingObject.setProp(2, LX_LOB);
        return freshTrackingObject;
    }

    public static void internalTrackLink(String str) {
        internalTrackLink(createTrackLinkEvent(str));
    }

    private static void pageLoadTimeEvents(AppAnalytics appAnalytics, PageUsableData pageUsableData, StringBuilder sb4) {
        appendPageLoadTimeEvents(sb4, pageUsableData.getLoadTimeInSeconds());
        if (sb4.length() > 0) {
            appAnalytics.setEvents(sb4.toString());
        }
    }

    public static void reviewLoadingError(String str, String str2, String str3) {
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = createTrackPageLoadEventBase(str);
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(2, "D=c2");
        appAnalyticsCreateTrackPageLoadEventBase.setProp(2, str2);
        appAnalyticsCreateTrackPageLoadEventBase.setProp(36, str3);
        appAnalyticsCreateTrackPageLoadEventBase.track();
    }

    public static void setDateValues(AppAnalytics appAnalytics, LocalDate localDate, LocalDate localDate2) {
        appAnalytics.setProp(5, localDate != null ? localDate.toString("yyyy-MM-dd") : "nil");
        appAnalytics.setProp(6, localDate2 != null ? localDate2.toString("yyyy-MM-dd") : "nil");
        String string = "0";
        appAnalytics.setEvar(5, localDate != null ? Integer.toString(BaseJodaUtils.daysBetween(LocalDate.now(), localDate)) : "0");
        if (localDate != null && localDate2 != null) {
            string = Integer.toString(BaseJodaUtils.daysBetween(localDate, localDate2));
        }
        appAnalytics.setEvar(6, string);
    }

    public static void setEventsForSearchTracking(AppAnalytics appAnalytics, AbstractSearchTrackingData.PerformanceData performanceData, String str) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        appendPageLoadTimeEvents(sb4, performanceData.getPageLoadTime());
        if (sb4.length() > 0) {
            appAnalytics.setEvents(sb4.toString());
        }
    }

    @SuppressLint({"SuspiciousIndentation"})
    public static void storeDeepLinkParams(HashMap<String, String> map) {
        String marketingAttributeValue = getMarketingAttributeValue(map);
        Objects.requireNonNull(marketingAttributeValue);
        crasTrackingUtil.storeMarketingCode(marketingAttributeValue.replace("REACH-", ""), DateTime.now());
        cescTrackingUtil.storeMarketingCode(map, DateTime.now());
    }

    public static void trackAccountCreateSuccess(boolean z14) {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(CREATE_ACCOUNT_SCREEN);
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        if (z14) {
            freshTrackingObject.setEvents("event25,event26,event61");
        } else {
            freshTrackingObject.setEvents("event25,event26");
        }
        freshTrackingObject.track();
    }

    public static void trackAccountCreationError(String str) {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(CREATE_ACCOUNT_SCREEN);
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        freshTrackingObject.setProp(36, str);
        freshTrackingObject.track();
    }

    public static void trackAccountDeleteAction() {
        createTrackLinkEvent(ACCOUNT_DELETE_ACTION).trackLink(ACCOUNT_DELETE_ACTION);
    }

    public static void trackAccountPageLoad() {
        createTrackPageLoadEventBase(ACCOUNT_SCREEN).track();
    }

    public static void trackAccountScreenSignInButtonClicked() {
        createTrackLinkEvent(ACCOUNT_SIGN_IN).trackLink("Accounts");
    }

    public static void trackAccountScreenSignOutButtonClicked() {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = createTrackLinkEvent(ACCOUNT_SIGN_OUT);
        appAnalyticsCreateTrackLinkEvent.setEvents("event29");
        appAnalyticsCreateTrackLinkEvent.trackLink("Accounts");
    }

    public static void trackAppCarWebViewLogOut() {
        createAndTrackLinkEvent(CAR_WEBVIEW_LOGOUT, "Car Webview");
    }

    public static void trackAppCarWebViewRetry() {
        createAndTrackLinkEvent(CAR_WEBVIEW_RETRY, "Car Webview");
    }

    public static void trackAppCarWebViewSignIn() {
        createAndTrackLinkEvent(CAR_WEBVIEW_SIGNIN, "Car Webview");
    }

    public static void trackAppCarWebViewTests() {
        getFreshTrackingObject().trackLink("Car AA test");
    }

    public static void trackAppLoading(Context context, String str) {
        Log.m40552d(TAG, "Tracking \"App.Loading\" pageLoad...");
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState("App.Loading");
        if (SettingUtils.get(context, TRACK_VERSION, (String) null) == null) {
            freshTrackingObject.setEvents("event28");
            SettingUtils.save(context, TRACK_VERSION, str);
        }
        freshTrackingObject.track();
    }

    public static void trackCarsNativePageName() {
        createTrackPageLoadEventBase("App.Car.Dest-Search").trackLinkWithPageName("Cars Native storefront page", "App.Car.Dest-Search");
    }

    public static void trackClickAccountCouponWebView() {
        createTrackLinkEvent(ACCOUNT_COUPON_WEBVIEW).trackLink("Accounts");
    }

    public static void trackClickAtolInformation() {
        createTrackLinkEvent(ACCOUNT_LEGAL_ATOL).trackLink("Accounts");
    }

    public static void trackClickClearPrivateData() {
        createTrackLinkEvent(ACCOUNT_LEGAL_CLEAR_DATA).trackLink("Accounts");
    }

    public static void trackClickCountrySetting() {
        createTrackLinkEvent(ACCOUNT_COUNTRY_SETTING).trackLink("Accounts");
    }

    public static void trackClickCouponsAndCreditsWebView() {
        trackClickAccountCouponWebView();
    }

    public static void trackClickDoNotSellMyPersonalInformation() {
        createTrackLinkEvent(ACCOUNT_LEGAL_DO_NOT_SELL).trackLink("Accounts");
    }

    public static void trackClickEditAccountWebView() {
        createTrackLinkEvent(ACCOUNT_EDIT_WEBVIEW).trackLink("Accounts");
    }

    public static void trackClickOpenSourceLicenses() {
        createTrackLinkEvent(ACCOUNT_LEGAL_LICENSES).trackLink("Accounts");
    }

    public static void trackClickPaymentsPageWebView() {
        createTrackLinkEvent(ACCOUNT_PAYMENT_WEBVIEW).trackLink("Accounts");
    }

    public static void trackClickPrivacyPolicy() {
        createTrackLinkEvent(ACCOUNT_LEGAL_PRIVACY).trackLink("Accounts");
    }

    public static void trackClickRateApp() {
        createTrackLinkEvent(ACCOUNT_COMMUNICATE_RATE).trackLink("Accounts");
    }

    public static void trackClickReviewsPageWebView() {
        createTrackLinkEvent(ACCOUNT_REVIEW_WEBVIEW).trackLink("Accounts");
    }

    public static void trackClickSupportBooking() {
        createTrackLinkEvent(ACCOUNT_SUPPORT_BOOKING).trackLink("Accounts");
    }

    public static void trackClickSupportWebsite() {
        createTrackLinkEvent(ACCOUNT_SUPPORT_WEBSITE).trackLink("Accounts");
    }

    public static void trackClickTermsAndConditions() {
        createTrackLinkEvent(ACCOUNT_LEGAL_TERMS).trackLink("Accounts");
    }

    public static void trackCrash(Throwable th4) {
        Log.m40552d(TAG, "Tracking \"crash\" onClick");
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setEvents("event39");
        freshTrackingObject.setEvar(28, "App.Crash");
        freshTrackingObject.setProp(16, "App.Crash");
        StringWriter stringWriter = new StringWriter();
        th4.printStackTrace(new PrintWriter(stringWriter));
        freshTrackingObject.setProp(36, th4.getMessage() + "|" + stringWriter);
        StringBuilder sb4 = new StringBuilder();
        sb4.append("prop36: ");
        sb4.append(freshTrackingObject.getProp(36));
        Log.m40559i(sb4.toString());
        trackOnClick(freshTrackingObject);
    }

    public static void trackCreateAccountButtonClicked() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(CREATE_ACCOUNT_SCREEN);
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        freshTrackingObject.setEvar(28, CREATE_ACCOUNT);
        freshTrackingObject.setProp(16, CREATE_ACCOUNT);
        freshTrackingObject.trackLink("Accounts");
    }

    public static void trackCreateAccountTabClicked() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_SCREEN);
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        freshTrackingObject.setEvar(28, CREATE_ACCOUNT_SCREEN);
        freshTrackingObject.setProp(16, CREATE_ACCOUNT_SCREEN);
        freshTrackingObject.trackLink("Accounts");
    }

    public static void trackCruiseInterstitialGoBack() {
        createTrackLinkEvent(LAUNCH_CRUISE_GOBACK).trackLink("App Landing");
    }

    public static void trackCruiseInterstitialLinkOff() {
        createTrackLinkEvent(LAUNCH_CRUISE_LINKOFF).trackLink("App Landing");
    }

    public static void trackCustomerFirstAccountLinkClick() {
        createTrackLinkEvent(CUSTOMER_FIRST_ACCOUNT_LINK_TAP).trackLink("Accounts");
    }

    public static void trackCustomerFirstSupportPageLoad() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(CUSTOMER_FIRST_SUPPORT_PAGE_LOAD);
        freshTrackingObject.setEvar(18, "D=App.Support.CFG");
        freshTrackingObject.track();
    }

    public static void trackDontKeepActivitiesEnabled() {
        internalTrackLink(DEVICE_DONT_KEEP_ACTIVITIES_ENABLED);
    }

    public static void trackEmailPrompt() {
        createTrackLinkEvent(LOGIN_EMAIL_PROMPT).trackLink("Accounts");
    }

    public static void trackEmailPromptChoice(boolean z14) {
        createTrackLinkEvent(z14 ? LOGIN_EMAIL_PROMPT_EXISTING : LOGIN_EMAIL_PROMPT_NEW).trackLink("Accounts");
    }

    public static void trackEmailSignInButtonClicked() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_SCREEN);
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        freshTrackingObject.setEvar(28, LOGIN_EMAIL_SIGNIN);
        freshTrackingObject.setProp(16, LOGIN_EMAIL_SIGNIN);
        freshTrackingObject.trackLink("Accounts");
    }

    public static void trackFacebookSignInClicked() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_SCREEN);
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        freshTrackingObject.setEvar(28, LOGIN_ACCOUNT_FACEBOOK_SIGN_IN);
        freshTrackingObject.setProp(16, LOGIN_ACCOUNT_FACEBOOK_SIGN_IN);
        freshTrackingObject.trackLink("Accounts");
    }

    public static void trackForcedLogout(String str) {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = createTrackLinkEvent(ACCOUNT_FORCED_SIGN_OUT);
        appAnalyticsCreateTrackLinkEvent.setEvents("event29");
        appAnalyticsCreateTrackLinkEvent.setProp(36, str);
        appAnalyticsCreateTrackLinkEvent.trackLink("Accounts");
    }

    public static void trackGlobalNavigation(HomeScreenBottomNavItem homeScreenBottomNavItem) {
        createTrackLinkEvent(getLaunchScreenGlobalNavigationLink(homeScreenBottomNavItem)).trackLink("App Landing");
    }

    public static void trackGoogleOneTapClick() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_SCREEN);
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        freshTrackingObject.setEvar(28, LOGIN_ACCOUNT_GOOGLE_ONE_TAP_SIGN_IN);
        freshTrackingObject.setProp(16, LOGIN_ACCOUNT_GOOGLE_ONE_TAP_SIGN_IN);
        freshTrackingObject.trackLink("Accounts");
    }

    public static void trackGoogleSignInClicked() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_SCREEN);
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        freshTrackingObject.setEvar(28, LOGIN_ACCOUNT_GOOGLE_SIGN_IN);
        freshTrackingObject.setProp(16, LOGIN_ACCOUNT_GOOGLE_SIGN_IN);
        freshTrackingObject.trackLink("Accounts");
    }

    public static void trackGoogleSignInSuccess() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_SCREEN);
        freshTrackingObject.appendEvents("event26");
        freshTrackingObject.appendEvents("event216");
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        freshTrackingObject.setEvar(28, LOGIN_SUCCESS);
        freshTrackingObject.setProp(16, LOGIN_SUCCESS);
        freshTrackingObject.setPageData(new PageData(90, "U", LOGIN_SCREEN, ""));
        freshTrackingObject.trackLink("Accounts");
    }

    public static void trackLaunchScreenState(String str) {
        if (str != null) {
            AppAnalytics freshTrackingObject = getFreshTrackingObject();
            freshTrackingObject.setAppState("App.LaunchScreen");
            freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
            freshTrackingObject.setProp(2, "storefront");
            freshTrackingObject.setEvar(2, "D=c2");
            String str2 = "App.LS.State." + str;
            freshTrackingObject.setEvar(28, str2);
            freshTrackingObject.setProp(16, str2);
            freshTrackingObject.track();
        }
    }

    public static void trackLinkLX(String str, String str2) {
        Log.m40552d(TAG, "Tracking \"" + str + "\" Link...RFFR : " + str);
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setEvar(28, str);
        freshTrackingObject.setProp(16, str);
        freshTrackingObject.trackLink(str2);
    }

    public static void trackLocationNativePrompt(boolean z14) {
        AppAnalytics appAnalyticsCreateTrackLinkEvent;
        if (z14) {
            appAnalyticsCreateTrackLinkEvent = createTrackLinkEvent(LAUNCH_SCREEN_LOCATION_NATIVE_PROMPT_ACCEPT);
            appAnalyticsCreateTrackLinkEvent.setEvents("event41");
        } else {
            appAnalyticsCreateTrackLinkEvent = createTrackLinkEvent(LAUNCH_SCREEN_LOCATION_NATIVE_PROMPT_CANCEL);
            appAnalyticsCreateTrackLinkEvent.setEvents("event40");
        }
        appAnalyticsCreateTrackLinkEvent.trackLink("App Message");
    }

    public static void trackLoginCreatePassword() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_CREATE_PASSWORD);
        freshTrackingObject.setEvar(18, LOGIN_CREATE_PASSWORD);
        freshTrackingObject.track();
    }

    public static void trackLoginCreateUsername() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_CREATE_USERNAME);
        freshTrackingObject.setEvar(18, LOGIN_CREATE_USERNAME);
        freshTrackingObject.track();
    }

    public static void trackLoginScreen() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_SCREEN);
        freshTrackingObject.setEvar(18, LOGIN_SCREEN);
        freshTrackingObject.track();
    }

    public static void trackLoginTOS() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_TOS);
        freshTrackingObject.setEvar(18, LOGIN_TOS);
        freshTrackingObject.track();
    }

    public static void trackMarketingOptIn(boolean z14) {
        createTrackLinkEvent(z14 ? LOGIN_MARKETING_OPT_IN : LOGIN_MARKETING_OPT_OUT).trackLink("Accounts");
    }

    public static void trackNewLaunchScreenLobNavigation(LineOfBusiness lineOfBusiness) {
        String str;
        switch (C96671.$SwitchMap$com$expedia$bookings$platformfeatures$LineOfBusiness[lineOfBusiness.ordinal()]) {
            case 1:
                str = HOTEL_LOB_NAVIGATION;
                break;
            case 2:
                str = FLIGHT_LOB_NAVIGATION;
                break;
            case 3:
                str = PACKAGE_LOB_NAVIGATION;
                break;
            case 4:
                str = CAR_LOB_NAVIGATION;
                break;
            case 5:
                str = "LX";
                break;
            case 6:
                str = CRUISE_LOB_NAVIGATION;
                break;
            default:
                throw new NotImplementedError("This LOB Navigation is not tracked in Omniture");
        }
        String str2 = "App.LS.Srch." + str;
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setEvar(12, "Launch.Search." + str);
        freshTrackingObject.setEvar(28, str2);
        freshTrackingObject.setProp(16, str2);
        freshTrackingObject.trackLink("App Landing");
    }

    private static void trackOnClick(AppAnalytics appAnalytics) {
        internalTrackLink(appAnalytics);
    }

    public static void trackPageLoadEvent(String str, PageUsableData pageUsableData, String str2, ABTest... aBTestArr) {
        Log.m40552d(TAG, "Tracking \"" + str + "\" pageLoad");
        createTrackPageLoadEventBase(str, pageUsableData, str2).track();
    }

    public static void trackPendingPointsTooltipTapped() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(PENDING_POINTS_TAP);
        freshTrackingObject.setEvar(28, PENDING_POINTS_TAP);
        freshTrackingObject.track();
    }

    public static void trackPriceChange(AppAnalytics appAnalytics, int i14, String str, String str2, String str3) {
        Log.m40552d(TAG, "Tracking \"" + str + "\" click...");
        appAnalytics.setEvents("event62");
        appAnalytics.setProp(9, str2 + i14);
        appAnalytics.setEvar(28, str);
        appAnalytics.setProp(16, str);
        appAnalytics.trackLink(str3);
    }

    public static void trackSignInError(String str) {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_SCREEN);
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        freshTrackingObject.setProp(36, str);
        freshTrackingObject.track();
    }

    public static void trackSignInSuccess() {
        AppAnalytics appAnalyticsCreateTrackLinkEvent = createTrackLinkEvent(LOGIN_SUCCESS);
        appAnalyticsCreateTrackLinkEvent.setEvents("event26");
        appAnalyticsCreateTrackLinkEvent.setPageData(new PageData(90, "U", LOGIN_SCREEN, ""));
        appAnalyticsCreateTrackLinkEvent.trackLink("Accounts");
    }

    public static void trackSignInTabClicked() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(LOGIN_SCREEN);
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        freshTrackingObject.setEvar(28, LOGIN_SCREEN);
        freshTrackingObject.setProp(16, LOGIN_SCREEN);
        freshTrackingObject.trackLink("Accounts");
    }

    public static void trackSimpleEvent(String str, String str2, String str3, PageData pageData) {
        AppAnalytics appAnalyticsCreateSimpleEvent = createSimpleEvent(str, str2, str3);
        appAnalyticsCreateSimpleEvent.setPageData(pageData);
        if (str != null) {
            appAnalyticsCreateSimpleEvent.track();
        } else {
            trackOnClick(appAnalyticsCreateSimpleEvent);
        }
    }

    public static void trackSinglePage() {
        AppAnalytics freshTrackingObject = getFreshTrackingObject();
        freshTrackingObject.setAppState(CREATE_ACCOUNT_SCREEN);
        freshTrackingObject.setEvar(18, STRING_FOR_EVAR18);
        freshTrackingObject.track();
    }

    public static void internalTrackLink(AppAnalytics appAnalytics) {
        Log.m40552d(TAG, "Tracking \"" + appAnalytics.getProp(16) + "\" linkClick");
        appAnalytics.trackLink(appAnalytics.getEvar(28));
    }

    public static AppAnalytics createTrackPageLoadEventBase(String str, PageUsableData pageUsableData, String str2) {
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = createTrackPageLoadEventBase(str);
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(2, "D=c2");
        appAnalyticsCreateTrackPageLoadEventBase.setProp(2, str2);
        addPageLoadTimeTrackingEvents(appAnalyticsCreateTrackPageLoadEventBase, pageUsableData);
        return appAnalyticsCreateTrackPageLoadEventBase;
    }
}
