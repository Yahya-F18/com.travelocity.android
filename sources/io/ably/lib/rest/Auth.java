package io.ably.lib.rest;

import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import com.google.gson.JsonParseException;
import io.ably.lib.http.HttpConstants;
import io.ably.lib.http.HttpCore;
import io.ably.lib.http.HttpHelpers;
import io.ably.lib.http.HttpUtils;
import io.ably.lib.realtime.Presence;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.BaseMessage;
import io.ably.lib.types.Capability;
import io.ably.lib.types.ClientOptions;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.NonRetriableTokenException;
import io.ably.lib.types.Param;
import io.ably.lib.util.Base64Coder;
import io.ably.lib.util.Log;
import io.ably.lib.util.Serialisation;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes11.dex */
public class Auth {
    private static final String TAG = "io.ably.lib.rest.Auth";
    public static final String WILDCARD_CLIENTID = "*";
    private final AblyBase ably;
    private String authHeader;
    private AuthOptions authOptions;
    private String basicCredentials;
    public String clientId;
    private String encodedToken;
    private final AuthMethod method;
    private TokenDetails tokenDetails;
    private TokenParams tokenParams;
    private long timeDelta = Long.MAX_VALUE;
    private long nanoTimeDelta = System.currentTimeMillis() - (System.nanoTime() / 1000000);

    /* renamed from: io.ably.lib.rest.Auth$3 */
    public static /* synthetic */ class C350993 {
        static final /* synthetic */ int[] $SwitchMap$io$ably$lib$rest$Auth$AuthMethod;

        static {
            int[] iArr = new int[AuthMethod.values().length];
            $SwitchMap$io$ably$lib$rest$Auth$AuthMethod = iArr;
            try {
                iArr[AuthMethod.basic.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$ably$lib$rest$Auth$AuthMethod[AuthMethod.token.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum AuthMethod {
        basic,
        token
    }

    public static class AuthOptions {
        public TokenCallback authCallback;
        public Param[] authHeaders;
        public String authMethod;
        public Param[] authParams;
        public String authUrl;
        public String key;
        public boolean queryTime;
        public String token;
        public TokenDetails tokenDetails;
        public boolean useTokenAuth;

        public AuthOptions() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public AuthOptions copy() {
            AuthOptions authOptions = new AuthOptions();
            authOptions.key = this.key;
            authOptions.authUrl = this.authUrl;
            authOptions.authMethod = this.authMethod;
            authOptions.authParams = this.authParams;
            authOptions.authHeaders = this.authHeaders;
            authOptions.token = this.token;
            authOptions.tokenDetails = this.tokenDetails;
            authOptions.authCallback = this.authCallback;
            authOptions.queryTime = this.queryTime;
            return authOptions;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public AuthOptions storedValues() {
            AuthOptions authOptions = new AuthOptions();
            authOptions.key = this.key;
            authOptions.authUrl = this.authUrl;
            authOptions.authMethod = this.authMethod;
            authOptions.authParams = this.authParams;
            authOptions.authHeaders = this.authHeaders;
            authOptions.token = this.token;
            authOptions.tokenDetails = this.tokenDetails;
            authOptions.authCallback = this.authCallback;
            return authOptions;
        }

        public AuthOptions(String str) throws AblyException {
            if (str == null) {
                throw AblyException.fromErrorInfo(new ErrorInfo("key string cannot be null", 40000, 400));
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("Key string cannot be empty");
            }
            if (str.indexOf(58) > -1) {
                this.key = str;
            } else {
                this.token = str;
            }
        }
    }

    public interface AuthUpdateResult {
        void onUpdate(boolean z14, ErrorInfo errorInfo);
    }

    public interface RenewAuthResult {
        void onCompletion(boolean z14, TokenDetails tokenDetails, ErrorInfo errorInfo);
    }

    public interface TokenCallback {
        Object getTokenRequest(TokenParams tokenParams) throws AblyException;
    }

    public static class TokenDetails {
        public String capability;
        public String clientId;
        public long expires;
        public long issued;
        public String token;

        public TokenDetails() {
        }

        @Deprecated
        public static TokenDetails fromJSON(C19435m c19435m) {
            return (TokenDetails) Serialisation.gson.m53901g(c19435m, TokenDetails.class);
        }

        public static TokenDetails fromJson(String str) {
            return (TokenDetails) Serialisation.gson.m53906l(str, TokenDetails.class);
        }

        public static TokenDetails fromJsonElement(C19435m c19435m) {
            return (TokenDetails) Serialisation.gson.m53901g(c19435m, TokenDetails.class);
        }

        public String asJson() {
            return asJsonElement().toString();
        }

        public C19435m asJsonElement() {
            return (C19435m) Serialisation.gson.m53897D(this);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof TokenDetails)) {
                return false;
            }
            TokenDetails tokenDetails = (TokenDetails) obj;
            return Auth.equalNullableStrings(this.token, tokenDetails.token) & Auth.equalNullableStrings(this.capability, tokenDetails.capability) & Auth.equalNullableStrings(this.clientId, tokenDetails.clientId) & (this.issued == tokenDetails.issued) & (this.expires == tokenDetails.expires);
        }

        public int hashCode() {
            return Objects.hash(this.token, this.capability, this.clientId, Long.valueOf(this.issued), Long.valueOf(this.expires));
        }

        public TokenDetails(String str) {
            this.token = str;
        }
    }

    public static class TokenParams {
        public String capability;
        public String clientId;
        public long timestamp;
        public long ttl;

        /* JADX INFO: Access modifiers changed from: private */
        public TokenParams copy() {
            TokenParams tokenParams = new TokenParams();
            tokenParams.ttl = this.ttl;
            tokenParams.capability = this.capability;
            tokenParams.clientId = this.clientId;
            tokenParams.timestamp = this.timestamp;
            return tokenParams;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public TokenParams storedValues() {
            TokenParams tokenParams = new TokenParams();
            tokenParams.ttl = this.ttl;
            tokenParams.capability = this.capability;
            tokenParams.clientId = this.clientId;
            return tokenParams;
        }

        public Map<String, Param> asMap() {
            HashMap map = new HashMap();
            long j14 = this.ttl;
            if (j14 > 0) {
                map.put("ttl", new Param("ttl", String.valueOf(j14)));
            }
            String str = this.capability;
            if (str != null) {
                map.put("capability", new Param("capability", str));
            }
            String str2 = this.clientId;
            if (str2 != null) {
                map.put(Presence.GET_CLIENTID, new Param(Presence.GET_CLIENTID, str2));
            }
            long j15 = this.timestamp;
            if (j15 > 0) {
                map.put("timestamp", new Param("timestamp", String.valueOf(j15)));
            }
            return map;
        }

        public boolean equals(Object obj) {
            TokenParams tokenParams = (TokenParams) obj;
            return (this.ttl == tokenParams.ttl) & Auth.equalNullableStrings(this.capability, tokenParams.capability) & Auth.equalNullableStrings(this.clientId, tokenParams.clientId) & (this.timestamp == tokenParams.timestamp);
        }
    }

    public static class TokenRequest extends TokenParams {
        public String keyName;
        public String mac;
        public String nonce;

        public TokenRequest() {
        }

        @Deprecated
        public static TokenRequest fromJSON(C19435m c19435m) {
            return (TokenRequest) Serialisation.gson.m53901g(c19435m, TokenRequest.class);
        }

        public static TokenRequest fromJson(String str) {
            return (TokenRequest) Serialisation.gson.m53906l(str, TokenRequest.class);
        }

        public static TokenRequest fromJsonElement(C19435m c19435m) {
            return (TokenRequest) Serialisation.gson.m53901g(c19435m, TokenRequest.class);
        }

        public String asJson() {
            return asJsonElement().toString();
        }

        public C19435m asJsonElement() {
            C19435m c19435m = (C19435m) Serialisation.gson.m53897D(this);
            if (this.ttl == 0) {
                c19435m.m53971K("ttl");
            }
            String str = this.capability;
            if (str != null && str.isEmpty()) {
                c19435m.m53971K("capability");
            }
            return c19435m;
        }

        @Override // io.ably.lib.rest.Auth.TokenParams
        public boolean equals(Object obj) {
            TokenRequest tokenRequest = (TokenRequest) obj;
            return Auth.equalNullableStrings(this.mac, tokenRequest.mac) & super.equals(obj) & Auth.equalNullableStrings(this.keyName, tokenRequest.keyName) & Auth.equalNullableStrings(this.nonce, tokenRequest.nonce);
        }

        public TokenRequest(TokenParams tokenParams) {
            this.ttl = tokenParams.ttl;
            this.capability = tokenParams.capability;
            this.clientId = tokenParams.clientId;
            this.timestamp = tokenParams.timestamp;
        }
    }

    public Auth(AblyBase ablyBase, ClientOptions clientOptions) throws AblyException {
        this.ably = ablyBase;
        this.authOptions = clientOptions;
        TokenParams tokenParams = clientOptions.defaultTokenParams;
        this.tokenParams = tokenParams == null ? new TokenParams() : tokenParams;
        String str = clientOptions.clientId;
        if (str != null) {
            if (str.equals("*")) {
                throw AblyException.fromErrorInfo(new ErrorInfo("Disallowed wildcard clientId in ClientOptions", 400, 40000));
            }
            setClientId(clientOptions.clientId);
            this.tokenParams.clientId = clientOptions.clientId;
        }
        AuthOptions authOptions = this.authOptions;
        if (authOptions.key != null && !clientOptions.useTokenAuth && clientOptions.token == null && clientOptions.tokenDetails == null && clientOptions.authCallback == null && clientOptions.authUrl == null) {
            Log.m104748i("Auth()", "anonymous, using basic auth");
            this.method = AuthMethod.basic;
            this.basicCredentials = this.authOptions.key;
            setClientId("*");
            return;
        }
        this.method = AuthMethod.token;
        String str2 = authOptions.token;
        if (str2 != null) {
            setTokenDetails(str2);
        } else {
            TokenDetails tokenDetails = authOptions.tokenDetails;
            if (tokenDetails != null) {
                setTokenDetails(tokenDetails);
            }
        }
        AuthOptions authOptions2 = this.authOptions;
        if (authOptions2.authCallback != null) {
            Log.m104748i("Auth()", "using token auth with authCallback");
            return;
        }
        String str3 = authOptions2.authUrl;
        if (str3 != null) {
            HttpUtils.parseUrl(str3);
            Log.m104748i("Auth()", "using token auth with authUrl");
        } else if (authOptions2.key != null) {
            Log.m104748i("Auth()", "using token auth with client-side signing");
        } else if (this.tokenDetails != null) {
            Log.m104748i("Auth()", "using token auth with supplied token only");
        } else {
            Log.m104746e("Auth()", "no authentication parameters supplied");
            throw AblyException.fromErrorInfo(new ErrorInfo("No authentication parameters supplied", 400, 40000));
        }
    }

    private void clearTokenDetails() {
        Log.m104748i("TokenAuth.clearTokenDetails()", "");
        this.tokenDetails = null;
        this.encodedToken = null;
        this.authHeader = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean equalNullableStrings(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    private static String hmac(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str2.getBytes(Charset.forName("UTF-8")), "HmacSHA256"));
            return new String(Base64Coder.encode(mac.doFinal(str.getBytes(Charset.forName("UTF-8")))));
        } catch (GeneralSecurityException e14) {
            Log.m104747e("Auth.hmac", "Unexpected exception", e14);
            return null;
        }
    }

    private static String random() {
        return String.format(Locale.ROOT, "%016d", Long.valueOf((long) (Math.random() * 1.0E16d)));
    }

    private void setTokenDetails(String str) throws AblyException {
        Log.m104748i("TokenAuth.setTokenDetails()", "");
        this.tokenDetails = new TokenDetails(str);
        this.encodedToken = Base64Coder.encodeString(str).replace("=", "");
    }

    private boolean shouldFailConnectionDueToAuthError(ErrorInfo errorInfo) {
        return errorInfo.statusCode == 403 && errorInfo.code == 80019;
    }

    public static long timestamp() {
        return System.currentTimeMillis();
    }

    private boolean tokenValid(TokenDetails tokenDetails) {
        return this.timeDelta == Long.MAX_VALUE || tokenDetails.expires > serverTimestamp();
    }

    public void assertAuthorizationHeader(boolean z14) throws AblyException {
        if (this.authHeader == null || z14) {
            if (getAuthMethod() == AuthMethod.basic) {
                this.authHeader = "Basic " + Base64Coder.encodeString(getBasicCredentials());
                return;
            }
            if (z14) {
                renew();
            } else {
                assertValidToken();
            }
            this.authHeader = "Bearer " + getEncodedToken();
        }
    }

    public TokenDetails assertValidToken() throws AblyException {
        return assertValidToken(this.tokenParams, this.authOptions, false);
    }

    @Deprecated
    public TokenDetails authorise(TokenParams tokenParams, AuthOptions authOptions) throws AblyException {
        Log.m104752w(TAG, "authorise() is deprecated and will be removed in 1.0. Please use authorize() instead");
        return authorize(tokenParams, authOptions);
    }

    public TokenDetails authorize(TokenParams tokenParams, AuthOptions authOptions) throws AblyException {
        if (authOptions != null) {
            this.authOptions = authOptions.storedValues();
        }
        if (tokenParams != null) {
            this.tokenParams = tokenParams.storedValues();
        }
        AuthOptions authOptionsCopy = authOptions == null ? this.authOptions : authOptions.copy();
        TokenParams tokenParamsCopy = tokenParams == null ? this.tokenParams : tokenParams.copy();
        AuthOptions authOptions2 = this.authOptions;
        String str = authOptions2.token;
        if (str != null) {
            authOptions2.tokenDetails = new TokenDetails(str);
        }
        TokenDetails tokenDetailsAssertValidToken = this.authOptions.tokenDetails;
        if (tokenDetailsAssertValidToken != null) {
            setTokenDetails(tokenDetailsAssertValidToken);
        } else {
            try {
                tokenDetailsAssertValidToken = assertValidToken(tokenParamsCopy, authOptionsCopy, true);
            } catch (AblyException e14) {
                this.ably.onAuthError(e14.errorInfo);
                throw e14;
            }
        }
        this.ably.onAuthUpdated(tokenDetailsAssertValidToken.token, true);
        return tokenDetailsAssertValidToken;
    }

    public String checkClientId(BaseMessage baseMessage, boolean z14, boolean z15) throws AblyException {
        String str = baseMessage.clientId;
        if ("*".equals(str)) {
            throw AblyException.fromErrorInfo(new ErrorInfo("Invalid wildcard clientId specified in message", 400, 40000));
        }
        String str2 = this.clientId;
        boolean z16 = str2 == null && !z15;
        if (str != null) {
            if (str.equals(str2) || "*".equals(this.clientId) || z16) {
                return str;
            }
            throw AblyException.fromErrorInfo(new ErrorInfo("Incompatible clientId specified in message", 400, 40012));
        }
        if (str2 != null && !str2.equals("*")) {
            return this.clientId;
        }
        if (z14 || z16) {
            return null;
        }
        throw AblyException.fromErrorInfo(new ErrorInfo("Invalid attempt to enter with no clientId", 400, 91000));
    }

    public void clearCachedServerTime() {
        this.timeDelta = Long.MAX_VALUE;
    }

    public TokenRequest createTokenRequest(TokenParams tokenParams, AuthOptions authOptions) throws AblyException {
        AuthOptions authOptionsCopy = authOptions == null ? this.authOptions : authOptions.copy();
        TokenParams tokenParamsCopy = tokenParams == null ? this.tokenParams : tokenParams.copy();
        tokenParamsCopy.capability = Capability.c14n(tokenParamsCopy.capability);
        TokenRequest tokenRequest = new TokenRequest(tokenParamsCopy);
        String str = authOptionsCopy.key;
        if (str == null) {
            throw AblyException.fromErrorInfo(new ErrorInfo("No key specified", Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE, 40101));
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length != 2) {
            throw AblyException.fromErrorInfo(new ErrorInfo("Invalid key specified", Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE, 40101));
        }
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        String str4 = tokenRequest.keyName;
        if (str4 == null) {
            tokenRequest.keyName = str2;
        } else if (!str4.equals(str2)) {
            throw AblyException.fromErrorInfo(new ErrorInfo("Incompatible keys specified", Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE, 40102));
        }
        long j14 = tokenRequest.ttl;
        String strValueOf = j14 == 0 ? "" : String.valueOf(j14);
        String str5 = tokenRequest.capability;
        if (str5 == null) {
            str5 = "";
        }
        if (tokenRequest.clientId == null) {
            tokenRequest.clientId = this.ably.options.clientId;
        }
        String str6 = tokenRequest.clientId;
        String str7 = str6 != null ? str6 : "";
        if (tokenRequest.timestamp == 0) {
            if (authOptionsCopy.queryTime) {
                long j15 = this.nanoTimeDelta;
                long jCurrentTimeMillis = System.currentTimeMillis() - (System.nanoTime() / 1000000);
                if (this.timeDelta != Long.MAX_VALUE && Math.abs(j15 - jCurrentTimeMillis) > 500) {
                    this.timeDelta = Long.MAX_VALUE;
                }
                if (this.timeDelta != Long.MAX_VALUE) {
                    tokenRequest.timestamp = timestamp() + this.timeDelta;
                    this.nanoTimeDelta = jCurrentTimeMillis;
                } else {
                    long jTime = this.ably.time();
                    tokenRequest.timestamp = jTime;
                    this.timeDelta = jTime - timestamp();
                }
            } else {
                tokenRequest.timestamp = timestamp();
            }
        }
        tokenRequest.nonce = random();
        tokenRequest.mac = hmac(tokenRequest.keyName + '\n' + strValueOf + '\n' + str5 + '\n' + str7 + '\n' + tokenRequest.timestamp + '\n' + tokenRequest.nonce + '\n', str3);
        Log.m104748i("Auth.getTokenRequest()", "generated signed request");
        return tokenRequest;
    }

    public AuthMethod getAuthMethod() {
        return this.method;
    }

    public AuthOptions getAuthOptions() {
        return this.authOptions.copy();
    }

    public Param[] getAuthParams() throws AblyException {
        int i14 = C350993.$SwitchMap$io$ably$lib$rest$Auth$AuthMethod[this.method.ordinal()];
        if (i14 == 1) {
            return new Param[]{new Param(Element.JSON_PROPERTY_KEY, this.authOptions.key)};
        }
        if (i14 != 2) {
            return null;
        }
        assertValidToken();
        return new Param[]{new Param("accessToken", getTokenDetails().token)};
    }

    public String getAuthorizationHeader() {
        return this.authHeader;
    }

    public String getBasicCredentials() {
        if (this.method == AuthMethod.basic) {
            return this.basicCredentials;
        }
        return null;
    }

    public String getEncodedToken() {
        Log.m104748i("TokenAuth.getEncodedToken()", "");
        return this.encodedToken;
    }

    public TokenDetails getTokenDetails() {
        Log.m104748i("TokenAuth.getTokenDetails()", "");
        return this.tokenDetails;
    }

    public void onAuthError(ErrorInfo errorInfo) {
        int i14 = errorInfo.code;
        if (i14 < 40140 || i14 >= 40150) {
            return;
        }
        clearTokenDetails();
    }

    @Deprecated
    public TokenDetails renew() throws AblyException {
        TokenDetails tokenDetailsAssertValidToken = assertValidToken(this.tokenParams, this.authOptions, true);
        this.ably.onAuthUpdated(tokenDetailsAssertValidToken.token, false);
        return tokenDetailsAssertValidToken;
    }

    public void renewAuth(final RenewAuthResult renewAuthResult) throws AblyException {
        final TokenDetails tokenDetailsAssertValidToken = assertValidToken(this.tokenParams, this.authOptions, true);
        this.ably.onAuthUpdatedAsync(tokenDetailsAssertValidToken.token, new AuthUpdateResult() { // from class: io.ably.lib.rest.a
            @Override // io.ably.lib.rest.Auth.AuthUpdateResult
            public final void onUpdate(boolean z14, ErrorInfo errorInfo) {
                renewAuthResult.onCompletion(z14, tokenDetailsAssertValidToken, errorInfo);
            }
        });
    }

    public TokenDetails requestToken(TokenParams tokenParams, AuthOptions authOptions) throws AblyException {
        TokenRequest tokenRequestCreateTokenRequest;
        Object uri;
        AuthOptions authOptionsCopy = authOptions == null ? this.authOptions : authOptions.copy();
        TokenParams tokenParamsCopy = tokenParams == null ? this.tokenParams : tokenParams.copy();
        if (tokenParamsCopy.clientId == null) {
            tokenParamsCopy.clientId = this.ably.options.clientId;
        }
        tokenParamsCopy.capability = Capability.c14n(tokenParamsCopy.capability);
        TokenCallback tokenCallback = authOptionsCopy.authCallback;
        int i14 = Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE;
        int i15 = 0;
        if (tokenCallback != null) {
            Log.m104748i("Auth.requestToken()", "using token auth with auth_callback");
            try {
                Object tokenRequest = authOptionsCopy.authCallback.getTokenRequest(tokenParamsCopy);
                if (tokenRequest instanceof String) {
                    return new TokenDetails((String) tokenRequest);
                }
                if (tokenRequest instanceof TokenDetails) {
                    return (TokenDetails) tokenRequest;
                }
                if (!(tokenRequest instanceof TokenRequest)) {
                    throw AblyException.fromErrorInfo(new ErrorInfo("Invalid authCallback response", 400, 40000));
                }
                tokenRequestCreateTokenRequest = (TokenRequest) tokenRequest;
            } catch (Exception e14) {
                boolean z14 = e14 instanceof NonRetriableTokenException;
                if ((e14 instanceof AblyException) && ((AblyException) e14).errorInfo.statusCode == 403) {
                    i15 = 1;
                }
                if (z14 || i15 != 0) {
                    i14 = 403;
                }
                throw AblyException.fromErrorInfo(e14, new ErrorInfo("authCallback failed with an exception", i14, 80019));
            }
        } else if (authOptionsCopy.authUrl != null) {
            Log.m104748i("Auth.requestToken()", "using token auth with auth_url");
            try {
                HttpCore.ResponseHandler<Object> responseHandler = new HttpCore.ResponseHandler<Object>() { // from class: io.ably.lib.rest.Auth.1
                    @Override // io.ably.lib.http.HttpCore.ResponseHandler
                    public Object handleResponse(HttpCore.Response response, ErrorInfo errorInfo) throws AblyException {
                        if (errorInfo != null) {
                            throw AblyException.fromErrorInfo(errorInfo);
                        }
                        try {
                            String str = response.contentType;
                            byte[] bArr = response.body;
                            if (bArr != null && bArr.length != 0) {
                                if (str != null) {
                                    if (!str.startsWith("text/plain") && !str.startsWith("application/jwt")) {
                                        if (!str.startsWith(HttpConstants.ContentTypes.JSON)) {
                                            throw AblyException.fromErrorInfo(new ErrorInfo("Unacceptable content type from auth callback", 406, 40170));
                                        }
                                    }
                                    return new TokenDetails(new String(bArr));
                                }
                                AbstractC19433k abstractC19433kM53979a = Serialisation.gsonParser.m53979a(new String(bArr));
                                if (!(abstractC19433kM53979a instanceof C19435m)) {
                                    throw AblyException.fromErrorInfo(new ErrorInfo("Unexpected response type from auth callback", 406, 40170));
                                }
                                C19435m c19435m = (C19435m) abstractC19433kM53979a;
                                return c19435m.m53969H("issued") ? TokenDetails.fromJsonElement(c19435m) : TokenRequest.fromJsonElement(c19435m);
                            }
                            return null;
                        } catch (JsonParseException unused) {
                            throw AblyException.fromErrorInfo(new ErrorInfo("Unable to parse response from auth callback", 406, 40170));
                        }
                    }
                };
                URL url = HttpUtils.parseUrl(this.authOptions.authUrl);
                String strUrlWithQueryStringRemoved = HttpUtils.urlWithQueryStringRemoved(this.authOptions.authUrl);
                String query = url.getQuery();
                Map<String, Param> mapDecodeParams = (query == null || query.isEmpty()) ? null : HttpUtils.decodeParams(query);
                Map<String, Param> mapAsMap = tokenParamsCopy.asMap();
                Param[] paramArr = authOptionsCopy.authParams;
                if (paramArr != null) {
                    int length = paramArr.length;
                    while (i15 < length) {
                        Param param = paramArr[i15];
                        if (!mapAsMap.containsKey(param.key)) {
                            mapAsMap.put(param.key, param);
                        }
                        i15++;
                    }
                }
                if ("POST".equals(authOptionsCopy.authMethod)) {
                    uri = HttpHelpers.postUri(this.ably.httpCore, strUrlWithQueryStringRemoved, authOptionsCopy.authHeaders, HttpUtils.flattenParams(mapDecodeParams), HttpUtils.flattenParams(mapAsMap), responseHandler);
                } else {
                    if (mapDecodeParams != null) {
                        mapAsMap = HttpUtils.mergeParams(mapDecodeParams, mapAsMap);
                    }
                    uri = HttpHelpers.getUri(this.ably.httpCore, strUrlWithQueryStringRemoved, authOptionsCopy.authHeaders, HttpUtils.flattenParams(mapAsMap), responseHandler);
                }
                if (uri == null) {
                    throw AblyException.fromErrorInfo(null, new ErrorInfo("Empty response received from authUrl", Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE, 80019));
                }
                if (uri instanceof TokenDetails) {
                    return (TokenDetails) uri;
                }
                tokenRequestCreateTokenRequest = (TokenRequest) uri;
            } catch (AblyException e15) {
                throw AblyException.fromErrorInfo(e15, new ErrorInfo("authUrl failed with an exception", e15.errorInfo.statusCode, 80019));
            }
        } else {
            if (authOptionsCopy.key == null) {
                throw AblyException.fromErrorInfo(new ErrorInfo("Auth.requestToken(): options must include valid authentication parameters", 400, 40106));
            }
            Log.m104748i("Auth.requestToken()", "using token auth with client-side signing");
            tokenRequestCreateTokenRequest = createTokenRequest(tokenParamsCopy, authOptionsCopy);
        }
        return (TokenDetails) HttpHelpers.postSync(this.ably.http, "/keys/" + tokenRequestCreateTokenRequest.keyName + "/requestToken", null, null, new HttpUtils.JsonRequestBody(tokenRequestCreateTokenRequest.asJsonElement().toString()), new HttpCore.ResponseHandler<TokenDetails>() { // from class: io.ably.lib.rest.Auth.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.ably.lib.http.HttpCore.ResponseHandler
            public TokenDetails handleResponse(HttpCore.Response response, ErrorInfo errorInfo) throws AblyException {
                if (errorInfo != null) {
                    throw AblyException.fromErrorInfo(errorInfo);
                }
                try {
                    return TokenDetails.fromJsonElement((C19435m) Serialisation.gsonParser.m53979a(new String(response.body)));
                } catch (JsonParseException e16) {
                    throw AblyException.fromThrowable(e16);
                }
            }
        }, false);
    }

    public long serverTimestamp() {
        long jTimestamp = timestamp();
        long j14 = this.timeDelta;
        return j14 != Long.MAX_VALUE ? jTimestamp + j14 : jTimestamp;
    }

    public void setClientId(String str) throws AblyException {
        if (str == null) {
            return;
        }
        String str2 = this.clientId;
        if (str2 == null) {
            this.clientId = str;
            this.ably.onClientIdSet(str);
        } else if (!str2.equals(str) && !"*".equals(str)) {
            throw AblyException.fromErrorInfo(new ErrorInfo("Unable to set different clientId from that given in options", Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE, 40101));
        }
    }

    private TokenDetails assertValidToken(TokenParams tokenParams, AuthOptions authOptions, boolean z14) throws AblyException {
        Log.m104748i("Auth.assertValidToken()", "");
        TokenDetails tokenDetails = this.tokenDetails;
        if (tokenDetails != null) {
            if (!z14 && (tokenDetails.expires == 0 || tokenValid(tokenDetails))) {
                Log.m104748i("Auth.assertValidToken()", "using cached token; expires = " + this.tokenDetails.expires);
                return this.tokenDetails;
            }
            Log.m104748i("Auth.assertValidToken()", "deleting expired token");
            clearTokenDetails();
        }
        Log.m104748i("Auth.assertValidToken()", "requesting new token");
        try {
            setTokenDetails(requestToken(tokenParams, authOptions));
            return this.tokenDetails;
        } catch (AblyException e14) {
            if (shouldFailConnectionDueToAuthError(e14.errorInfo)) {
                this.ably.onAuthError(e14.errorInfo);
            }
            throw e14;
        }
    }

    private void setTokenDetails(TokenDetails tokenDetails) throws AblyException {
        Log.m104748i("TokenAuth.setTokenDetails()", "");
        setClientId(tokenDetails.clientId);
        this.tokenDetails = tokenDetails;
        this.encodedToken = Base64Coder.encodeString(tokenDetails.token).replace("=", "");
    }
}
