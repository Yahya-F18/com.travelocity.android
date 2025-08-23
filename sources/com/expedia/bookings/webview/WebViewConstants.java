package com.expedia.bookings.webview;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewConstants.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/webview/WebViewConstants;", "", "<init>", "()V", "CONFIRMATION_URL", "", "SKINNY_CONFIRMATION_URL", "ITIN_URL", "RULE_AND_RESTRICTION_URL", "CHECKOUT_URL", "ERROR_TRIP_URL", "PDP_URL", "PHS_URL", "PFS_URL", "MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT", "", "CAR_CREATE_TRIP", WebViewConstants.FLIGHT_CAR, WebViewConstants.HOTEL_CAR, WebViewConstants.FLIGHT_HOTEL_CAR, WebViewConstants.PACKAGE_SEARCH_RESULTS, "HIDE_GLOBAL_NAV_SITE_HEADER_CONTAINER", "HIDE_HEADER_CONTAINER", "HIDE_SITE_HEADER_CONTAINER", "HIDE_PAGE_HEADER", "HIDE_SITE_HEADER_WRAPPER", "HIDE_PAGE_HEADER_ONE_KEY", "HIDE_HEADER_GLOBAL_CONTROLS", "HEADER_PRIMARY_SECONDARY_NAV_YOUR_PRIVACY_CHOICES_HCOM", "URL_LIST", "", "getURL_LIST", "()Ljava/util/List;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class WebViewConstants {

    @NotNull
    public static final String CAR_CREATE_TRIP = "/carsearch/book?";

    @NotNull
    public static final String CHECKOUT_URL = "/MultiItemCheckout?tripid=";

    @NotNull
    public static final String CONFIRMATION_URL = "MultiItemBookingConfirmation?tripid=";

    @NotNull
    public static final String ERROR_TRIP_URL = "/MultiItemCheckoutError?searchUrl";

    @NotNull
    public static final String FLIGHT_CAR = "FLIGHT_CAR";

    @NotNull
    public static final String FLIGHT_HOTEL_CAR = "FLIGHT_HOTEL_CAR";

    @NotNull
    public static final String HEADER_PRIMARY_SECONDARY_NAV_YOUR_PRIVACY_CHOICES_HCOM = "javascript:(function() { document.getElementsByClassName('header-primary-nav')[0].style.display='none'; document.getElementsByClassName('header-secondary-nav')[0].style.display='none'; document.querySelector('#item-member p').style.display='none'; })()";

    @NotNull
    public static final String HIDE_GLOBAL_NAV_SITE_HEADER_CONTAINER = "javascript:(function() { document.getElementsByClassName('global-navigation-site-header-container')[0].style.display='none'; })()";

    @NotNull
    public static final String HIDE_HEADER_CONTAINER = "javascript:(function() { document.getElementById('header-container').style.display='none'; })()";

    @NotNull
    public static final String HIDE_HEADER_GLOBAL_CONTROLS = "javascript:(function() { document.getElementById('header-globalControls').style.display='none'; })()";

    @NotNull
    public static final String HIDE_PAGE_HEADER = "javascript:(function() { document.getElementsByClassName('page-header')[0].style.display='none'; })()";

    @NotNull
    public static final String HIDE_PAGE_HEADER_ONE_KEY = "javascript:(function() { document.getElementsByClassName('page-header ')[0].style.display='none'; })()";

    @NotNull
    public static final String HIDE_SITE_HEADER_CONTAINER = "javascript:(function() { document.getElementsByClassName('site-header-container')[0].style.display='none'; })()";

    @NotNull
    public static final String HIDE_SITE_HEADER_WRAPPER = "javascript:(function() { document.getElementsByClassName('site-header--wrapper')[0].style.display='none'; })()";

    @NotNull
    public static final String HOTEL_CAR = "HOTEL_CAR";

    @NotNull
    public static final String ITIN_URL = "/trips/";
    public static final int MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT = 33;

    @NotNull
    public static final String PACKAGE_SEARCH_RESULTS = "PACKAGE_SEARCH_RESULTS";

    @NotNull
    public static final String PDP_URL = "/Package-Details";

    @NotNull
    public static final String PFS_URL = "/Flights-Search";

    @NotNull
    public static final String PHS_URL = "/Hotel-Search";

    @NotNull
    public static final String RULE_AND_RESTRICTION_URL = "RulesAndRestrictions";

    @NotNull
    public static final String SKINNY_CONFIRMATION_URL = "ConfirmationSuccess?tripid=";

    @NotNull
    public static final WebViewConstants INSTANCE = new WebViewConstants();

    @NotNull
    private static final List<String> URL_LIST = C41063f.m123530q("cookie", "privacy", "one-key-terms", "terms-of-service", "/dnsmpi", "helpcenter", "legal_information", "help", "trust", "legal-information", "welcome-one-key", "exp-rewards-terms", "service", "hcom-rewards-terms", "profile/payments", "profile/reviews", "legal/information");
    public static final int $stable = 8;

    private WebViewConstants() {
    }

    @NotNull
    public final List<String> getURL_LIST() {
        return URL_LIST;
    }
}
