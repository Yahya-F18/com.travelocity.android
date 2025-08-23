package com.expedia.flights.shared;

import com.expedia.bookings.data.Codes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsConstants.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\bD\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002TUB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006V"}, m122960d2 = {"Lcom/expedia/flights/shared/FlightsConstants;", "", "<init>", "()V", "SEARCH_FORM_DEEPLINK", "", "POST_ANCILLARY_DEEPLINK", "SEAT_MAP_FRAGMENT", "BAG_SELECTION_FRAGMENT", Codes.CHECKOUT_DEEPLINK, "FIS_DEEPLINK_URL", "FLIGHTS_INFO_SITE_DEEPLINK_URL", "FLIGHTS_SHOPPING_TEMPLATES_URL", FlightsConstants.SELECTED_FARE_CHOICE_INDEX, FlightsConstants.SELECTED_LEG_FARE_IDENTIFIERS, FlightsConstants.FARE_LEG_INDEX, FlightsConstants.ALLOW_UPSELL_NUDGE, "MAX_RETRY_COUNT", "", "FLIGHTS_SORT_FILTER_COLLAPSED_STATE_ITEMS_COUNT", "FLIGHTS_COLUMNS_IN_FILTER_MULTIPLE_BUTTON_WIDGET", "PAGE_SITE_HEADER_NAME", "FLIGHTS_SEARCH_CALL_PAGE_SITE_HEADER_VALUE_SUFFIX", "FLIGHTS_RATE_DETAILS_CALL_PAGE_SITE_HEADER_VALUE_SUFFIX", "POST_PURCHASE_FUNNEL_LOCATION", "POST_PURCHASE_PAGE_IDENTIFIER", "POST_PURCHASE_LINE_OF_BUSINESS", "LEG_NUMBER", "IS_ST_CHANGE_SEARCH_CLICK", "FREE_CANCELLATION_IMAGE_NAME", "NO_CHANGE_FEE_IMAGE_NAME", "EBF_DEFAULT_LEG", "BEX_API_FLIGHTS", "BEX_API_CUSTOMER", "BEX_API_MULTI_ITEM", "BEX_API_CARS_SHOPPING", "EXPERIENCE_API_LODGING_SEARCH", "FLIGHTS_SEARCH_BEX_ONEWAY", "FLIGHT_SEARCH_ROUNDTRIP_OUT", "FLIGHT_SEARCH_ROUNDTRIP_IN", "FLIGHT_SEARCH_MULTIDEST", "FLIGHTS_RATE_DETAILS", "FLIGHTS_SR_PAGINATION_ERROR_RFFR", "FLIGHTS_SR_PAGINATION_ERROR_LINK_NAME", "FLIGHTS_ST_ERROR_BUTTON_RFFR", "FLIGHTS_ST_ERROR_BUTTON_LINKNAME", "FLIGHTS_ST_CHANGE_SEARCH_LINK_NAME", "FLIGHTS_ST_CHANGE_SEARCH_RFRR_ID", "FLIGHTS_PRICE_ALERT", "FLIGHTS_SEARCH", "FLIGHTS_SEARCH_RESULTS", "PACKAGES_SEARCH_ROUNDTRIP_OUT", "PACKAGES_SEARCH_ROUNDTRIP_IN", FlightsConstants.PACKAGES_NEARBY_AIRPORTS_SHEET, "UNSUPPORTED_FIELD", "UNSUPPORTED_VALUE", "PRICE_ALERT_WIDGET_POSITION", "PLUS_OPERATOR", "MINUS_OPERATOR", "PRICE_INSIGHTS_LEG_NUMBER", "PMP_DIALOG_ID", "PMP_DIALOG_BUNDLE_KEY", "PMP_URI_PATH_KEY", "PDRP_URI_PATH_KEY", FlightsConstants.FLIGHTS_RATE_DETAILS_KEY, FlightsConstants.FLIGHTS_RATE_DETAILS_RESULT_KEY, FlightsConstants.FLIGHTS_RATE_DETAILS_UPDATED_FARE_KEY, "FLIGHTS_SCHEMA_NAME", FlightsConstants.FLIGHTS_ANCILLARY_BOOKING_RESULT, FlightsConstants.FLIGHTS_ANCILLARY_ID, FlightsConstants.FLIGHTS_ANCILLARY_ERROR, FlightsConstants.FLIGHTS_ANCILLARY_TYPE, "FLIGHTS_PD_ONEKEYCASH_MSG_TKN", "FLIGHTS_PD_ONEKEYCASH_ICON_ID", "FLIGHTS_PD_ONEKEYCASH_ICON_DESC", "SIGN_IN_DEEPLINK_PATH", "DEFAULT_CARD_COUNT", "FLIGHT_SUSTAINABILITY_LINK_PATH", "SPONSORED_CONTENT_UCI", "SHOW_CLOSE_BUTTON", "SKIP_SEARCHFORM_BACK", "JOURNEY_CONTINUATION_ID", "SHOPPING_CONTEXT", "UPSELL_OFFER_TOKEN", "FlightsRateDetailsResult", "FlightsAncillaryType", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ALLOW_UPSELL_NUDGE = "ALLOW_UPSELL_NUDGE";

    @NotNull
    public static final String BAG_SELECTION_FRAGMENT = "expda://bagSelection";

    @NotNull
    public static final String BEX_API_CARS_SHOPPING = "bex-api-cars-shopping";

    @NotNull
    public static final String BEX_API_CUSTOMER = "bex-api-customer";

    @NotNull
    public static final String BEX_API_FLIGHTS = "bex-api-flights";

    @NotNull
    public static final String BEX_API_MULTI_ITEM = "bex-api-multi-item";

    @NotNull
    public static final String CHECKOUT_DEEPLINK = "expda://flightsWebCheckout?url=";
    public static final int DEFAULT_CARD_COUNT = 2;
    public static final int EBF_DEFAULT_LEG = 0;

    @NotNull
    public static final String EXPERIENCE_API_LODGING_SEARCH = "experience-api-lodging-search";

    @NotNull
    public static final String FARE_LEG_INDEX = "FARE_LEG_INDEX";

    @NotNull
    public static final String FIS_DEEPLINK_URL = "expda://flightsFIS/default?url=";

    @NotNull
    public static final String FLIGHTS_ANCILLARY_BOOKING_RESULT = "FLIGHTS_ANCILLARY_BOOKING_RESULT";

    @NotNull
    public static final String FLIGHTS_ANCILLARY_ERROR = "FLIGHTS_ANCILLARY_ERROR";

    @NotNull
    public static final String FLIGHTS_ANCILLARY_ID = "FLIGHTS_ANCILLARY_ID";

    @NotNull
    public static final String FLIGHTS_ANCILLARY_TYPE = "FLIGHTS_ANCILLARY_TYPE";
    public static final int FLIGHTS_COLUMNS_IN_FILTER_MULTIPLE_BUTTON_WIDGET = 2;

    @NotNull
    public static final String FLIGHTS_INFO_SITE_DEEPLINK_URL = "expda://flightsFIS/stepper?url=";

    @NotNull
    public static final String FLIGHTS_PD_ONEKEYCASH_ICON_DESC = "OneKey Cash Icon";

    @NotNull
    public static final String FLIGHTS_PD_ONEKEYCASH_ICON_ID = "onekeycash";

    @NotNull
    public static final String FLIGHTS_PD_ONEKEYCASH_MSG_TKN = "OneKeyCash";

    @NotNull
    public static final String FLIGHTS_PRICE_ALERT = "App.Flights.PriceAlert.PushPermission";

    @NotNull
    public static final String FLIGHTS_RATE_DETAILS = "App.Flight.RateDetails";

    @NotNull
    public static final String FLIGHTS_RATE_DETAILS_CALL_PAGE_SITE_HEADER_VALUE_SUFFIX = ",F,30";

    @NotNull
    public static final String FLIGHTS_RATE_DETAILS_KEY = "FLIGHTS_RATE_DETAILS_KEY";

    @NotNull
    public static final String FLIGHTS_RATE_DETAILS_RESULT_KEY = "FLIGHTS_RATE_DETAILS_RESULT_KEY";

    @NotNull
    public static final String FLIGHTS_RATE_DETAILS_UPDATED_FARE_KEY = "FLIGHTS_RATE_DETAILS_UPDATED_FARE_KEY";

    @NotNull
    public static final String FLIGHTS_SCHEMA_NAME = "allFlightProducts";

    @NotNull
    public static final String FLIGHTS_SEARCH = "Flights.Search";

    @NotNull
    public static final String FLIGHTS_SEARCH_BEX_ONEWAY = "App.Flight.Search.OneWay";

    @NotNull
    public static final String FLIGHTS_SEARCH_CALL_PAGE_SITE_HEADER_VALUE_SUFFIX = ",F,20";

    @NotNull
    public static final String FLIGHTS_SEARCH_RESULTS = "App.Flights.Search-Results";

    @NotNull
    public static final String FLIGHTS_SHOPPING_TEMPLATES_URL = "expda://flightsSTR?legNumber=";
    public static final int FLIGHTS_SORT_FILTER_COLLAPSED_STATE_ITEMS_COUNT = 4;

    @NotNull
    public static final String FLIGHTS_SR_PAGINATION_ERROR_LINK_NAME = "Loaded slice has failed";

    @NotNull
    public static final String FLIGHTS_SR_PAGINATION_ERROR_RFFR = "FLT.SR.Pagination.LoadingError";

    @NotNull
    public static final String FLIGHTS_ST_CHANGE_SEARCH_LINK_NAME = "Edit Search Form";

    @NotNull
    public static final String FLIGHTS_ST_CHANGE_SEARCH_RFRR_ID = "App.Flights.Search.ChangeSearch";

    @NotNull
    public static final String FLIGHTS_ST_ERROR_BUTTON_LINKNAME = "Failed Server Error Retry";

    @NotNull
    public static final String FLIGHTS_ST_ERROR_BUTTON_RFFR = "FSR.SR.ServerError.Retry";

    @NotNull
    public static final String FLIGHT_SEARCH_MULTIDEST = "App.Flight.Search.MD.Leg";

    @NotNull
    public static final String FLIGHT_SEARCH_ROUNDTRIP_IN = "App.Flight.Search.Roundtrip.In";

    @NotNull
    public static final String FLIGHT_SEARCH_ROUNDTRIP_OUT = "App.Flight.Search.Roundtrip.Out";

    @NotNull
    public static final String FLIGHT_SUSTAINABILITY_LINK_PATH = "more-sustainable-travel";

    @NotNull
    public static final String FREE_CANCELLATION_IMAGE_NAME = "fee_cancellation.svg";

    @NotNull
    public static final FlightsConstants INSTANCE = new FlightsConstants();

    @NotNull
    public static final String IS_ST_CHANGE_SEARCH_CLICK = "isSTChangeSearchClick";

    @NotNull
    public static final String JOURNEY_CONTINUATION_ID = "journeyContinuationId";

    @NotNull
    public static final String LEG_NUMBER = "legNumber";
    public static final int MAX_RETRY_COUNT = 3;

    @NotNull
    public static final String MINUS_OPERATOR = "-";

    @NotNull
    public static final String NO_CHANGE_FEE_IMAGE_NAME = "no_change_fee.svg";

    @NotNull
    public static final String PACKAGES_NEARBY_AIRPORTS_SHEET = "PACKAGES_NEARBY_AIRPORTS_SHEET";

    @NotNull
    public static final String PACKAGES_SEARCH_ROUNDTRIP_IN = "App.Packages.FH.Flight.Search.Roundtrip.In";

    @NotNull
    public static final String PACKAGES_SEARCH_ROUNDTRIP_OUT = "App.Packages.FH.Flight.Search.Roundtrip.Out";

    @NotNull
    public static final String PAGE_SITE_HEADER_NAME = "x-page-id";

    @NotNull
    public static final String PDRP_URI_PATH_KEY = "price-drop-protection";

    @NotNull
    public static final String PLUS_OPERATOR = "+";

    @NotNull
    public static final String PMP_DIALOG_BUNDLE_KEY = "PMP_DIALOG";

    @NotNull
    public static final String PMP_DIALOG_ID = "PMP_INFO_DIALOG";

    @NotNull
    public static final String PMP_URI_PATH_KEY = "price-match-promise";

    @NotNull
    public static final String POST_ANCILLARY_DEEPLINK = "expda://postAncillary?tripId=";
    public static final int POST_PURCHASE_FUNNEL_LOCATION = 30;

    @NotNull
    public static final String POST_PURCHASE_LINE_OF_BUSINESS = "F";

    @NotNull
    public static final String POST_PURCHASE_PAGE_IDENTIFIER = "Flight Add-Ons";
    public static final int PRICE_ALERT_WIDGET_POSITION = 3;
    public static final int PRICE_INSIGHTS_LEG_NUMBER = 0;

    @NotNull
    public static final String SEARCH_FORM_DEEPLINK = "expda://flightsSearch?isSTChangeSearchClick=";

    @NotNull
    public static final String SEAT_MAP_FRAGMENT = "expda://seatMap";

    @NotNull
    public static final String SELECTED_FARE_CHOICE_INDEX = "SELECTED_FARE_CHOICE_INDEX";

    @NotNull
    public static final String SELECTED_LEG_FARE_IDENTIFIERS = "SELECTED_LEG_FARE_IDENTIFIERS";

    @NotNull
    public static final String SHOPPING_CONTEXT = "shoppingContext";

    @NotNull
    public static final String SHOW_CLOSE_BUTTON = "showCloseButton";

    @NotNull
    public static final String SIGN_IN_DEEPLINK_PATH = "signin";

    @NotNull
    public static final String SKIP_SEARCHFORM_BACK = "skipSearchFormBack";

    @NotNull
    public static final String SPONSORED_CONTENT_UCI = "INT";

    @NotNull
    public static final String UNSUPPORTED_FIELD = "unsupportedField";

    @NotNull
    public static final String UNSUPPORTED_VALUE = "unsupportedValue";

    @NotNull
    public static final String UPSELL_OFFER_TOKEN = "upsellOfferToken";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FlightsConstants.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "", "<init>", "(Ljava/lang/String;I)V", "SEAT", "BAG", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FlightsAncillaryType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FlightsAncillaryType[] $VALUES;
        public static final FlightsAncillaryType SEAT = new FlightsAncillaryType("SEAT", 0);
        public static final FlightsAncillaryType BAG = new FlightsAncillaryType("BAG", 1);

        private static final /* synthetic */ FlightsAncillaryType[] $values() {
            return new FlightsAncillaryType[]{SEAT, BAG};
        }

        static {
            FlightsAncillaryType[] flightsAncillaryTypeArr$values = $values();
            $VALUES = flightsAncillaryTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(flightsAncillaryTypeArr$values);
        }

        private FlightsAncillaryType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<FlightsAncillaryType> getEntries() {
            return $ENTRIES;
        }

        public static FlightsAncillaryType valueOf(String str) {
            return (FlightsAncillaryType) Enum.valueOf(FlightsAncillaryType.class, str);
        }

        public static FlightsAncillaryType[] values() {
            return (FlightsAncillaryType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FlightsConstants.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/flights/shared/FlightsConstants$FlightsRateDetailsResult;", "", "<init>", "(Ljava/lang/String;I)V", "NETWORK_REFRESH", "LOCAL_REFRESH", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class FlightsRateDetailsResult {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FlightsRateDetailsResult[] $VALUES;
        public static final FlightsRateDetailsResult NETWORK_REFRESH = new FlightsRateDetailsResult("NETWORK_REFRESH", 0);
        public static final FlightsRateDetailsResult LOCAL_REFRESH = new FlightsRateDetailsResult("LOCAL_REFRESH", 1);

        private static final /* synthetic */ FlightsRateDetailsResult[] $values() {
            return new FlightsRateDetailsResult[]{NETWORK_REFRESH, LOCAL_REFRESH};
        }

        static {
            FlightsRateDetailsResult[] flightsRateDetailsResultArr$values = $values();
            $VALUES = flightsRateDetailsResultArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(flightsRateDetailsResultArr$values);
        }

        private FlightsRateDetailsResult(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<FlightsRateDetailsResult> getEntries() {
            return $ENTRIES;
        }

        public static FlightsRateDetailsResult valueOf(String str) {
            return (FlightsRateDetailsResult) Enum.valueOf(FlightsRateDetailsResult.class, str);
        }

        public static FlightsRateDetailsResult[] values() {
            return (FlightsRateDetailsResult[]) $VALUES.clone();
        }
    }

    private FlightsConstants() {
    }
}
