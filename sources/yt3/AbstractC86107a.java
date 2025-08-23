package yt3;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import okhttp3.internal.http.StatusLine;
import zt3.AbstractC88553b;

/* compiled from: Response.java */
/* renamed from: yt3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC86107a {

    /* compiled from: Response.java */
    /* renamed from: yt3.a$a */
    public static abstract class a {
        /* renamed from: a */
        public static a m270367a() {
            AbstractC88553b.m278443d().m278444a();
            return null;
        }
    }

    /* compiled from: Response.java */
    /* renamed from: yt3.a$b */
    public enum b implements c {
        OK(200, "OK"),
        CREATED(201, "Created"),
        ACCEPTED(202, "Accepted"),
        NO_CONTENT(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, "No Content"),
        RESET_CONTENT(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED, "Reset Content"),
        PARTIAL_CONTENT(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, "Partial Content"),
        MOVED_PERMANENTLY(Constants.LX_SHOW_DEFAULT_SEARCH_RESULT_CODE, "Moved Permanently"),
        FOUND(Constants.LX_EXIT_LOB_RESULT_CODE, "Found"),
        SEE_OTHER(Constants.LX_BACK_RESULT_CODE, "See Other"),
        NOT_MODIFIED(304, "Not Modified"),
        USE_PROXY(305, "Use Proxy"),
        TEMPORARY_REDIRECT(StatusLine.HTTP_TEMP_REDIRECT, "Temporary Redirect"),
        BAD_REQUEST(400, "Bad Request"),
        UNAUTHORIZED(Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE, "Unauthorized"),
        PAYMENT_REQUIRED(Constants.LX_SET_SEARCH_PARAMS_RESULT_CODE, "Payment Required"),
        FORBIDDEN(403, "Forbidden"),
        NOT_FOUND(404, "Not Found"),
        METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
        NOT_ACCEPTABLE(406, "Not Acceptable"),
        PROXY_AUTHENTICATION_REQUIRED(407, "Proxy Authentication Required"),
        REQUEST_TIMEOUT(408, "Request Timeout"),
        CONFLICT(409, "Conflict"),
        GONE(410, "Gone"),
        LENGTH_REQUIRED(411, "Length Required"),
        PRECONDITION_FAILED(412, "Precondition Failed"),
        REQUEST_ENTITY_TOO_LARGE(413, "Request Entity Too Large"),
        REQUEST_URI_TOO_LONG(414, "Request-URI Too Long"),
        UNSUPPORTED_MEDIA_TYPE(415, "Unsupported Media Type"),
        REQUESTED_RANGE_NOT_SATISFIABLE(416, "Requested Range Not Satisfiable"),
        EXPECTATION_FAILED(417, "Expectation Failed"),
        INTERNAL_SERVER_ERROR(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, "Internal Server Error"),
        NOT_IMPLEMENTED(501, "Not Implemented"),
        BAD_GATEWAY(502, "Bad Gateway"),
        SERVICE_UNAVAILABLE(503, "Service Unavailable"),
        GATEWAY_TIMEOUT(504, "Gateway Timeout"),
        HTTP_VERSION_NOT_SUPPORTED(505, "HTTP Version Not Supported");


        /* renamed from: d */
        public final int f355210d;

        /* renamed from: e */
        public final String f355211e;

        /* renamed from: f */
        public final a f355212f;

        /* compiled from: Response.java */
        /* renamed from: yt3.a$b$a */
        public enum a {
            INFORMATIONAL,
            SUCCESSFUL,
            REDIRECTION,
            CLIENT_ERROR,
            SERVER_ERROR,
            OTHER;

            /* renamed from: a */
            public static a m270368a(int i14) {
                int i15 = i14 / 100;
                return i15 != 1 ? i15 != 2 ? i15 != 3 ? i15 != 4 ? i15 != 5 ? OTHER : SERVER_ERROR : CLIENT_ERROR : REDIRECTION : SUCCESSFUL : INFORMATIONAL;
            }
        }

        b(int i14, String str) {
            this.f355210d = i14;
            this.f355211e = str;
            this.f355212f = a.m270368a(i14);
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f355211e;
        }
    }

    /* compiled from: Response.java */
    /* renamed from: yt3.a$c */
    public interface c {
    }

    /* renamed from: a */
    public static a m270365a(b bVar) {
        m270366b(bVar);
        return null;
    }

    /* renamed from: b */
    public static a m270366b(c cVar) {
        a.m270367a();
        throw null;
    }
}
