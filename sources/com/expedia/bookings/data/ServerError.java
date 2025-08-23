package com.expedia.bookings.data;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.json.JSONUtils;
import com.expedia.bookings.platformfeatures.json.JSONable;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ServerError implements JSONable {
    private static final String LODGING_SERVICE_REQUEST_VALIDATION_EXCEPTION = "LODGING_SERVICE_REQUEST_VALIDATION_EXCEPTION";
    private ApiMethod mApiMethod;
    private String mCode;
    private String mDiagnosticFullText;
    private ErrorCode mErrorCode;
    private Map<String, String> mExtras;
    private String mMessage;
    public static final HashMap<String, Integer> ERRORS = new HashMap<String, Integer>() { // from class: com.expedia.bookings.data.ServerError.1
        {
            put("Result was null", Integer.valueOf(C9869R.string.ean_error_no_results));
            put("Results NULL", Integer.valueOf(C9869R.string.ean_error_no_results));
            put("No Results Available", Integer.valueOf(C9869R.string.ean_error_no_results));
            put("Direct connect property unavailable.", Integer.valueOf(C9869R.string.ean_error_connect_unavailable));
        }
    };
    private static final HashMap<ErrorCode, Integer> ERROR_MAP_CHECKOUT = new HashMap<ErrorCode, Integer>() { // from class: com.expedia.bookings.data.ServerError.2
        {
            put(ErrorCode.BOOKING_FAILED, Integer.valueOf(C9869R.string.e3_error_checkout_booking_failed));
            put(ErrorCode.BOOKING_SUCCEEDED_WITH_ERRORS, Integer.valueOf(C9869R.string.e3_error_checkout_booking_succeeded_with_errors_TEMPLATE));
            put(ErrorCode.HOTEL_ROOM_UNAVAILABLE, Integer.valueOf(C9869R.string.e3_error_checkout_hotel_room_unavailable));
            put(ErrorCode.INVALID_INPUT, Integer.valueOf(C9869R.string.e3_error_checkout_invalid_input));
            put(ErrorCode.PAYMENT_FAILED, Integer.valueOf(C9869R.string.e3_error_checkout_payment_failed));
        }
    };
    public static final HashMap<ErrorCode, Integer> ERROR_MAP_SEARCH_RESULTS = new HashMap<ErrorCode, Integer>() { // from class: com.expedia.bookings.data.ServerError.3
        {
            put(ErrorCode.HOTEL_SERVICE_FATAL_FAILURE, Integer.valueOf(C9869R.string.e3_error_search_results_hotel_service_failure));
            put(ErrorCode.INVALID_INPUT, Integer.valueOf(C9869R.string.e3_error_search_results_invalid_input));
            put(ErrorCode.INVALID_INPUT_UNKNOWN, Integer.valueOf(C9869R.string.e3_error_search_results_invalid_input_unknown));
            put(ErrorCode.UNKNOWN_ERROR, Integer.valueOf(C9869R.string.e3_error_search_results_unknown_error));
        }
    };
    private static final HashMap<ErrorCode, Integer> ERROR_MAP_HOTEL_OFFERS = new HashMap<ErrorCode, Integer>() { // from class: com.expedia.bookings.data.ServerError.4
        {
            put(ErrorCode.HOTEL_OFFER_UNAVAILABLE, Integer.valueOf(C9869R.string.e3_error_hotel_offers_hotel_offer_unavailable));
            put(ErrorCode.HOTEL_ROOM_UNAVAILABLE, Integer.valueOf(C9869R.string.e3_error_hotel_offers_hotel_room_unavailable));
            put(ErrorCode.HOTEL_SERVICE_FATAL_FAILURE, Integer.valueOf(C9869R.string.e3_error_hotel_offers_hotel_service_failure_TEMPLATE));
            put(ErrorCode.INVALID_INPUT, Integer.valueOf(C9869R.string.e3_error_hotel_offers_invalid_input));
            put(ErrorCode.UNKNOWN_ERROR, Integer.valueOf(C9869R.string.e3_error_hotel_offers_unknown_error));
        }
    };
    private static final HashMap<ErrorCode, Integer> ERROR_MAP_HOTEL_PRODUCT = new HashMap<ErrorCode, Integer>() { // from class: com.expedia.bookings.data.ServerError.5
        {
            put(ErrorCode.INVALID_INPUT, Integer.valueOf(C9869R.string.e3_error_hotel_product_invalid_input));
            put(ErrorCode.UNKNOWN_ERROR, Integer.valueOf(C9869R.string.e3_error_hotel_product_unknown_error));
        }
    };
    public static final HashMap<ErrorCode, Integer> ERROR_MAP_HOTEL_INFORMATION = new HashMap<ErrorCode, Integer>() { // from class: com.expedia.bookings.data.ServerError.6
        {
            put(ErrorCode.HOTEL_SERVICE_FATAL_FAILURE, Integer.valueOf(C9869R.string.e3_error_hotel_information_hotel_service_failure));
            put(ErrorCode.INVALID_INPUT, Integer.valueOf(C9869R.string.e3_error_hotel_information_invalid_input));
            put(ErrorCode.UNKNOWN_ERROR, Integer.valueOf(C9869R.string.e3_error_hotel_information_unknown_error));
        }
    };

    /* renamed from: com.expedia.bookings.data.ServerError$7 */
    public static /* synthetic */ class C110917 {
        static final /* synthetic */ int[] $SwitchMap$com$expedia$bookings$data$ServerError$ApiMethod;
        static final /* synthetic */ int[] $SwitchMap$com$expedia$bookings$data$ServerError$ErrorCode;

        static {
            int[] iArr = new int[ErrorCode.values().length];
            $SwitchMap$com$expedia$bookings$data$ServerError$ErrorCode = iArr;
            try {
                iArr[ErrorCode.INVALID_INPUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[ApiMethod.values().length];
            $SwitchMap$com$expedia$bookings$data$ServerError$ApiMethod = iArr2;
            try {
                iArr2[ApiMethod.CHECKOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$expedia$bookings$data$ServerError$ApiMethod[ApiMethod.SEARCH_RESULTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$expedia$bookings$data$ServerError$ApiMethod[ApiMethod.HOTEL_OFFERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$expedia$bookings$data$ServerError$ApiMethod[ApiMethod.HOTEL_PRODUCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$expedia$bookings$data$ServerError$ApiMethod[ApiMethod.HOTEL_INFORMATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum ApiMethod {
        CHECKOUT,
        SEARCH_RESULTS,
        HOTEL_OFFERS,
        HOTEL_PRODUCT,
        HOTEL_INFORMATION,
        USER_REVIEWS,
        SIGN_IN,
        CREATE_TRIP,
        FLIGHT_ROUTES,
        FLIGHT_SEARCH,
        CREATE_FLIGHT_ITINERARY,
        ASSOCIATE_USER_TO_TRIP,
        FLIGHT_CHECKOUT,
        PROFILE,
        COMMIT_TRAVELER,
        BACKGROUND_IMAGE,
        TRIPS,
        TRIP_DETAILS
    }

    public enum ErrorCode {
        BOOKING_FAILED,
        BOOKING_SUCCEEDED_WITH_ERRORS,
        HOTEL_OFFER_UNAVAILABLE,
        HOTEL_SERVICE_FATAL_FAILURE,
        HOTEL_ROOM_UNAVAILABLE,
        INVALID_INPUT,
        INVALID_INPUT_UNKNOWN,
        PAYMENT_FAILED,
        SIMULATED,
        UNKNOWN_ERROR,
        USER_SERVICE_FATAL_FAILURE,
        INVALID_INPUT_COUPON_CODE,
        APPLY_COUPON_ERROR,
        PRICE_CHANGE,
        TRIP_ALREADY_BOOKED,
        FLIGHT_SOLD_OUT,
        FLIGHT_PRODUCT_NOT_FOUND,
        SESSION_TIMEOUT,
        CANNOT_BOOK_WITH_MINOR,
        TRIP_SERVICE_ERROR,
        COUPON_UNRECOGNIZED,
        COUPON_EXPIRED,
        COUPON_NOT_REDEEMED,
        COUPON_DUPLICATE,
        COUPON_PRICE_CHANGE,
        COUPON_INVALID_REGION,
        COUPON_MIN_STAY_NOT_MET,
        COUPON_INVALID_TRAVEL_DATES,
        COUPON_MIN_PURCHASE_AMOUNT_NOT_MET,
        COUPON_INVALID_PRODUCT,
        COUPON_HOTEL_EXCLUDED,
        COUPON_SERVICE_DOWN,
        COUPON_FALLBACK,
        COUPON_INVALID_HOTEL,
        COUPON_INVALID_STAY_DATES,
        COUPON_EXCEEDED_EARN_LIMIT,
        COUPON_INVALID_AVERAGE_PRICE,
        COUPON_NOT_ACTIVE,
        COUPON_DOES_NOT_EXIST,
        COUPON_CAMPAIGN_NOT_CONFIGURED,
        COUPON_PACKAGE_MISSING,
        NOT_AUTHENTICATED
    }

    public ServerError() {
        this.mApiMethod = null;
    }

    public void addExtra(String str, String str2) {
        if (this.mExtras == null) {
            this.mExtras = new HashMap();
        }
        if (str2 != null) {
            this.mExtras.put(str, str2);
        }
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject jSONObject) {
        setCode(jSONObject.optString(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE));
        this.mMessage = jSONObject.optString(GrowthMobileProviderImpl.MESSAGE);
        this.mDiagnosticFullText = jSONObject.optString("diagnosticFullText");
        this.mExtras = JSONUtils.getStringMap(jSONObject, "extras");
        return true;
    }

    public String getCode() {
        return this.mCode;
    }

    public String getDiagnosticFullText() {
        return this.mDiagnosticFullText;
    }

    public ErrorCode getErrorCode() {
        return this.mErrorCode;
    }

    public String getMessage() {
        return this.mMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getPresentableMessage(android.content.Context r6) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.data.ServerError.getPresentableMessage(android.content.Context):java.lang.String");
    }

    public void setCode(String str) {
        this.mCode = str;
        try {
            this.mErrorCode = ErrorCode.valueOf(str);
        } catch (Exception unused) {
            this.mErrorCode = ErrorCode.UNKNOWN_ERROR;
        }
    }

    public void setDiagnosticFullText(String str) {
        this.mDiagnosticFullText = str;
    }

    public void setMessage(String str) {
        this.mMessage = str;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public JSONObject toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, this.mCode);
            jSONObject.putOpt(GrowthMobileProviderImpl.MESSAGE, this.mMessage);
            jSONObject.putOpt("diagnosticFullText", this.mDiagnosticFullText);
            JSONUtils.putStringMap(jSONObject, "extras", this.mExtras);
            return jSONObject;
        } catch (JSONException e14) {
            Log.m40558e("Could not convert ServerError to JSON", e14);
            return null;
        }
    }

    public ServerError(ApiMethod apiMethod) {
        this.mApiMethod = apiMethod;
    }
}
