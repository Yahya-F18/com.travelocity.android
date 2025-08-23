package com.facebook;

import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.AccessToken;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import oi3.C57549a0;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: GraphResponse.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\u0018\u0000 /2\u00020\u0001:\u0001\u0018BC\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fB-\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u0010B+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b!\u0010\u0017R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(R\u0019\u0010*\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b\"\u0010\u0015R\u0019\u0010.\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010-¨\u00060"}, m122960d2 = {"Lcom/facebook/b0;", "", "Lcom/facebook/GraphRequest;", ReqResponseLog.KEY_REQUEST, "Ljava/net/HttpURLConnection;", "connection", "", "rawResponse", "Lorg/json/JSONObject;", "graphObject", "Lorg/json/JSONArray;", "graphObjectArray", "Lcom/facebook/FacebookRequestError;", "error", "<init>", "(Lcom/facebook/GraphRequest;Ljava/net/HttpURLConnection;Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONArray;Lcom/facebook/FacebookRequestError;)V", "(Lcom/facebook/GraphRequest;Ljava/net/HttpURLConnection;Ljava/lang/String;Lorg/json/JSONObject;)V", "graphObjects", "(Lcom/facebook/GraphRequest;Ljava/net/HttpURLConnection;Ljava/lang/String;Lorg/json/JSONArray;)V", "(Lcom/facebook/GraphRequest;Ljava/net/HttpURLConnection;Lcom/facebook/FacebookRequestError;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lorg/json/JSONObject;", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/facebook/GraphRequest;", "getRequest", "()Lcom/facebook/GraphRequest;", "b", "Ljava/net/HttpURLConnection;", "getConnection", "()Ljava/net/HttpURLConnection;", "Ljava/lang/String;", "getRawResponse", "d", "Lorg/json/JSONObject;", "e", "Lorg/json/JSONArray;", PhoneLaunchActivity.TAG, "Lcom/facebook/FacebookRequestError;", "()Lcom/facebook/FacebookRequestError;", "g", "jsonObject", "h", "getJsonArray", "()Lorg/json/JSONArray;", "jsonArray", "i", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.b0 */
/* loaded from: classes7.dex */
public final class C18593b0 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    public static final String f60510j = C18593b0.class.getCanonicalName();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final GraphRequest request;

    /* renamed from: b, reason: from kotlin metadata */
    public final HttpURLConnection connection;

    /* renamed from: c, reason: from kotlin metadata */
    public final String rawResponse;

    /* renamed from: d, reason: from kotlin metadata */
    public final JSONObject graphObject;

    /* renamed from: e, reason: from kotlin metadata */
    public final JSONArray graphObjectArray;

    /* renamed from: f, reason: from kotlin metadata */
    public final FacebookRequestError error;

    /* renamed from: g, reason: from kotlin metadata */
    public final JSONObject jsonObject;

    /* renamed from: h, reason: from kotlin metadata */
    public final JSONArray jsonArray;

    /* compiled from: GraphResponse.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010\u0019\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010#\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010$\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010!R\u0014\u0010%\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010!R\u0016\u0010&\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010!¨\u0006'"}, m122960d2 = {"Lcom/facebook/b0$a;", "", "<init>", "()V", "Ljava/net/HttpURLConnection;", "connection", "Lcom/facebook/a0;", "requests", "", "Lcom/facebook/b0;", PhoneLaunchActivity.TAG, "(Ljava/net/HttpURLConnection;Lcom/facebook/a0;)Ljava/util/List;", "Ljava/io/InputStream;", "stream", "d", "(Ljava/io/InputStream;Ljava/net/HttpURLConnection;Lcom/facebook/a0;)Ljava/util/List;", "", "responseString", "e", "(Ljava/lang/String;Ljava/net/HttpURLConnection;Lcom/facebook/a0;)Ljava/util/List;", "Lcom/facebook/GraphRequest;", "Lcom/facebook/FacebookException;", "error", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/net/HttpURLConnection;Lcom/facebook/FacebookException;)Ljava/util/List;", "sourceObject", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/net/HttpURLConnection;Ljava/util/List;Ljava/lang/Object;)Ljava/util/List;", ReqResponseLog.KEY_REQUEST, "originalResult", "b", "(Lcom/facebook/GraphRequest;Ljava/net/HttpURLConnection;Ljava/lang/Object;Ljava/lang/Object;)Lcom/facebook/b0;", "BODY_KEY", "Ljava/lang/String;", "CODE_KEY", "NON_JSON_RESPONSE_PROPERTY", "RESPONSE_LOG_TAG", "SUCCESS_KEY", "TAG", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.b0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final List<C18593b0> m48848a(@NotNull List<GraphRequest> requests, HttpURLConnection connection, FacebookException error) {
            Intrinsics.checkNotNullParameter(requests, "requests");
            List<GraphRequest> list = requests;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C18593b0((GraphRequest) it.next(), connection, new FacebookRequestError(connection, error)));
            }
            return arrayList;
        }

        /* renamed from: b */
        public final C18593b0 m48849b(GraphRequest request, HttpURLConnection connection, Object sourceObject, Object originalResult) throws JSONException {
            if (sourceObject instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) sourceObject;
                FacebookRequestError facebookRequestErrorM48700a = FacebookRequestError.INSTANCE.m48700a(jSONObject, originalResult, connection);
                if (facebookRequestErrorM48700a != null) {
                    Log.e(C18593b0.f60510j, facebookRequestErrorM48700a.toString());
                    if (facebookRequestErrorM48700a.getErrorCode() == 190) {
                        C57569k0 c57569k0 = C57569k0.f228819a;
                        if (C57569k0.m179915T(request.getAccessToken())) {
                            if (facebookRequestErrorM48700a.getSubErrorCode() != 493) {
                                AccessToken.INSTANCE.m48654i(null);
                            } else {
                                AccessToken.Companion companion = AccessToken.INSTANCE;
                                AccessToken accessTokenM48650e = companion.m48650e();
                                if (Intrinsics.m123810e(accessTokenM48650e != null ? Boolean.valueOf(accessTokenM48650e.m48641q()) : null, Boolean.FALSE)) {
                                    companion.m48649d();
                                }
                            }
                        }
                    }
                    return new C18593b0(request, connection, facebookRequestErrorM48700a);
                }
                Object objM179909K = C57569k0.m179909K(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                if (objM179909K instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) objM179909K;
                    return new C18593b0(request, connection, jSONObject2.toString(), jSONObject2);
                }
                if (objM179909K instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objM179909K;
                    return new C18593b0(request, connection, jSONArray.toString(), jSONArray);
                }
                sourceObject = JSONObject.NULL;
                Intrinsics.checkNotNullExpressionValue(sourceObject, "NULL");
            }
            if (sourceObject == JSONObject.NULL) {
                return new C18593b0(request, connection, sourceObject.toString(), (JSONObject) null);
            }
            throw new FacebookException(Intrinsics.m123821p("Got unexpected object type in response, class: ", sourceObject.getClass().getSimpleName()));
        }

        /* renamed from: c */
        public final List<C18593b0> m48850c(HttpURLConnection connection, List<GraphRequest> requests, Object sourceObject) throws JSONException, FacebookException {
            Object obj;
            int size = requests.size();
            ArrayList arrayList = new ArrayList(size);
            int i14 = 0;
            if (size == 1) {
                GraphRequest graphRequest = requests.get(0);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("body", sourceObject);
                    jSONObject.put(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, connection == null ? 200 : connection.getResponseCode());
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    obj = jSONArray;
                } catch (IOException e14) {
                    arrayList.add(new C18593b0(graphRequest, connection, new FacebookRequestError(connection, e14)));
                } catch (JSONException e15) {
                    arrayList.add(new C18593b0(graphRequest, connection, new FacebookRequestError(connection, e15)));
                }
            } else {
                obj = sourceObject;
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray2 = (JSONArray) obj;
                if (jSONArray2.length() == size) {
                    int length = jSONArray2.length();
                    if (length > 0) {
                        while (true) {
                            int i15 = i14 + 1;
                            GraphRequest graphRequest2 = requests.get(i14);
                            try {
                                Object obj2 = ((JSONArray) obj).get(i14);
                                Intrinsics.checkNotNullExpressionValue(obj2, "obj");
                                arrayList.add(m48849b(graphRequest2, connection, obj2, sourceObject));
                            } catch (FacebookException e16) {
                                arrayList.add(new C18593b0(graphRequest2, connection, new FacebookRequestError(connection, e16)));
                            } catch (JSONException e17) {
                                arrayList.add(new C18593b0(graphRequest2, connection, new FacebookRequestError(connection, e17)));
                            }
                            if (i15 >= length) {
                                break;
                            }
                            i14 = i15;
                        }
                    }
                    return arrayList;
                }
            }
            throw new FacebookException("Unexpected number of results");
        }

        @JvmStatic
        @NotNull
        /* renamed from: d */
        public final List<C18593b0> m48851d(InputStream stream, HttpURLConnection connection, @NotNull C18590a0 requests) throws Throwable {
            Intrinsics.checkNotNullParameter(requests, "requests");
            String strM179944n0 = C57569k0.m179944n0(stream);
            C57549a0.INSTANCE.m179791c(EnumC18603e0.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(strM179944n0.length()), strM179944n0);
            return m48852e(strM179944n0, connection, requests);
        }

        @JvmStatic
        @NotNull
        /* renamed from: e */
        public final List<C18593b0> m48852e(@NotNull String responseString, HttpURLConnection connection, @NotNull C18590a0 requests) throws JSONException, FacebookException, IOException {
            Intrinsics.checkNotNullParameter(responseString, "responseString");
            Intrinsics.checkNotNullParameter(requests, "requests");
            Object resultObject = new JSONTokener(responseString).nextValue();
            Intrinsics.checkNotNullExpressionValue(resultObject, "resultObject");
            List<C18593b0> listM48850c = m48850c(connection, requests, resultObject);
            C57549a0.INSTANCE.m179791c(EnumC18603e0.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", requests.getId(), Integer.valueOf(responseString.length()), listM48850c);
            return listM48850c;
        }

        @JvmStatic
        @NotNull
        /* renamed from: f */
        public final List<C18593b0> m48853f(@NotNull HttpURLConnection connection, @NotNull C18590a0 requests) {
            List<C18593b0> listM48848a;
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(requests, "requests");
            try {
                try {
                    try {
                        if (!C18749v.m49413E()) {
                            Log.e(C18593b0.f60510j, "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                            throw new FacebookException("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                        }
                        InputStream errorStream = connection.getResponseCode() >= 400 ? connection.getErrorStream() : connection.getInputStream();
                        List<C18593b0> listM48851d = m48851d(errorStream, connection, requests);
                        C57569k0.m179936j(errorStream);
                        return listM48851d;
                    } catch (FacebookException e14) {
                        C57549a0.INSTANCE.m179791c(EnumC18603e0.REQUESTS, "Response", "Response <Error>: %s", e14);
                        listM48848a = m48848a(requests, connection, e14);
                        C57569k0.m179936j(null);
                        return listM48848a;
                    }
                } catch (Exception e15) {
                    C57549a0.INSTANCE.m179791c(EnumC18603e0.REQUESTS, "Response", "Response <Error>: %s", e15);
                    listM48848a = m48848a(requests, connection, new FacebookException(e15));
                    C57569k0.m179936j(null);
                    return listM48848a;
                }
            } catch (Throwable th4) {
                C57569k0.m179936j(null);
                throw th4;
            }
        }

        public Companion() {
        }
    }

    public C18593b0(@NotNull GraphRequest request, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject, JSONArray jSONArray, FacebookRequestError facebookRequestError) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
        this.connection = httpURLConnection;
        this.rawResponse = str;
        this.graphObject = jSONObject;
        this.graphObjectArray = jSONArray;
        this.error = facebookRequestError;
        this.jsonObject = jSONObject;
        this.jsonArray = jSONArray;
    }

    /* renamed from: b, reason: from getter */
    public final FacebookRequestError getError() {
        return this.error;
    }

    /* renamed from: c, reason: from getter */
    public final JSONObject getGraphObject() {
        return this.graphObject;
    }

    /* renamed from: d, reason: from getter */
    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    @NotNull
    public String toString() {
        String str;
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.connection;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection == null ? 200 : httpURLConnection.getResponseCode())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
        } catch (IOException unused) {
            str = "unknown";
        }
        String str2 = "{Response:  responseCode: " + str + ", graphObject: " + this.graphObject + ", error: " + this.error + "}";
        Intrinsics.checkNotNullExpressionValue(str2, "StringBuilder()\n        .append(\"{Response: \")\n        .append(\" responseCode: \")\n        .append(responseCode)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", error: \")\n        .append(error)\n        .append(\"}\")\n        .toString()");
        return str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C18593b0(@NotNull GraphRequest request, HttpURLConnection httpURLConnection, @NotNull String rawResponse, JSONObject jSONObject) {
        this(request, httpURLConnection, rawResponse, jSONObject, null, null);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C18593b0(@NotNull GraphRequest request, HttpURLConnection httpURLConnection, @NotNull String rawResponse, @NotNull JSONArray graphObjects) {
        this(request, httpURLConnection, rawResponse, null, graphObjects, null);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
        Intrinsics.checkNotNullParameter(graphObjects, "graphObjects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C18593b0(@NotNull GraphRequest request, HttpURLConnection httpURLConnection, @NotNull FacebookRequestError error) {
        this(request, httpURLConnection, null, null, null, error);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
    }
}
