package ai3;

import ai3.C1028g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.EnumC18603e0;
import com.facebook.GraphRequest;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.p063eg.clickstream.serde.Key;
import io.ably.lib.http.HttpConstants;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.p385io.CloseableKt;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import oi3.C57549a0;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AppEventsConversionsAPITransformerWebRequests.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0015\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00120\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\b2\u001a\u0010\u0017\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0012\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0087\u0001\u0010$\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u001e\u001a\u00020\u000f2<\u0010#\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u001fH\u0000¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0012\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010'R$\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u000f0(j\b\u0012\u0004\u0012\u00020\u000f`)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u000f0(j\b\u0012\u0004\u0012\u00020\u000f`)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010+R\"\u00104\u001a\u00020.8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\t\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R4\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0012058\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b0\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010\u0019R\"\u0010@\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006B"}, m122960d2 = {"Lai3/g;", "", "<init>", "()V", "", "datasetID", "url", "accessKey", "", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/facebook/GraphRequest;", ReqResponseLog.KEY_REQUEST, "l", "(Lcom/facebook/GraphRequest;)V", "", "responseCode", "", "", "processedEvents", "maxRetryCount", "g", "(Ljava/lang/Integer;Ljava/util/List;I)V", Key.EVENTS, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)V", "urlStr", "requestMethod", "jsonBodyStr", "requestProperties", "timeOutInterval", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "requestResult", "requestCallback", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)V", "k", "(Lcom/facebook/GraphRequest;)Ljava/util/List;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "b", "Ljava/util/HashSet;", "ACCEPTABLE_HTTP_RESPONSE", "RETRY_EVENTS_HTTP_RESPONSE", "Lai3/g$a;", "Lai3/g$a;", "e", "()Lai3/g$a;", "i", "(Lai3/g$a;)V", "credentials", "", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "j", "transformedEvents", "I", "getCurrentRetryCount$facebook_core_release", "()I", "setCurrentRetryCount$facebook_core_release", "(I)V", "currentRetryCount", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ai3.g */
/* loaded from: classes7.dex */
public final class C1028g {

    /* renamed from: a */
    @NotNull
    public static final C1028g f5453a = new C1028g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final HashSet<Integer> ACCEPTABLE_HTTP_RESPONSE = C41081x.m123630f(200, 202);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final HashSet<Integer> RETRY_EVENTS_HTTP_RESPONSE = C41081x.m123630f(503, 504, 429);

    /* renamed from: d, reason: from kotlin metadata */
    public static CloudBridgeCredentials credentials;

    /* renamed from: e, reason: from kotlin metadata */
    public static List<Map<String, Object>> transformedEvents;

    /* renamed from: f, reason: from kotlin metadata */
    public static int currentRetryCount;

    /* compiled from: AppEventsConversionsAPITransformerWebRequests.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lai3/g$a;", "", "", "datasetID", "cloudBridgeURL", "accessKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ai3.g$a, reason: from toString */
    public static final /* data */ class CloudBridgeCredentials {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String datasetID;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String cloudBridgeURL;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessKey;

        public CloudBridgeCredentials(@NotNull String datasetID, @NotNull String cloudBridgeURL, @NotNull String accessKey) {
            Intrinsics.checkNotNullParameter(datasetID, "datasetID");
            Intrinsics.checkNotNullParameter(cloudBridgeURL, "cloudBridgeURL");
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            this.datasetID = datasetID;
            this.cloudBridgeURL = cloudBridgeURL;
            this.accessKey = accessKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessKey() {
            return this.accessKey;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getCloudBridgeURL() {
            return this.cloudBridgeURL;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getDatasetID() {
            return this.datasetID;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CloudBridgeCredentials)) {
                return false;
            }
            CloudBridgeCredentials cloudBridgeCredentials = (CloudBridgeCredentials) other;
            return Intrinsics.m123810e(this.datasetID, cloudBridgeCredentials.datasetID) && Intrinsics.m123810e(this.cloudBridgeURL, cloudBridgeCredentials.cloudBridgeURL) && Intrinsics.m123810e(this.accessKey, cloudBridgeCredentials.accessKey);
        }

        public int hashCode() {
            return (((this.datasetID.hashCode() * 31) + this.cloudBridgeURL.hashCode()) * 31) + this.accessKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloudBridgeCredentials(datasetID=" + this.datasetID + ", cloudBridgeURL=" + this.cloudBridgeURL + ", accessKey=" + this.accessKey + ')';
        }
    }

    /* compiled from: AppEventsConversionsAPITransformerWebRequests.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, m122960d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "responseCode", ""}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ai3.g$b */
    public static final class b extends Lambda implements Function2<String, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Map<String, Object>> f5462d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends Map<String, ? extends Object>> list) {
            super(2);
            this.f5462d = list;
        }

        /* renamed from: h */
        public static final void m3382h(Integer num, List processedEvents) {
            Intrinsics.checkNotNullParameter(processedEvents, "$processedEvents");
            if (CollectionsKt.m123339k0(C1028g.ACCEPTABLE_HTTP_RESPONSE, num)) {
                return;
            }
            C1028g.f5453a.m3373g(num, processedEvents, 5);
        }

        /* renamed from: g */
        public final void m3383g(String str, final Integer num) {
            C57569k0 c57569k0 = C57569k0.f228819a;
            final List<Map<String, Object>> list = this.f5462d;
            C57569k0.m179955w0(new Runnable() { // from class: ai3.h
                @Override // java.lang.Runnable
                public final void run() {
                    C1028g.b.m3382h(num, list);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
            m3383g(str, num);
            return Unit.f159932a;
        }
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m3367d(@NotNull String datasetID, @NotNull String url, @NotNull String accessKey) {
        Intrinsics.checkNotNullParameter(datasetID, "datasetID");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", datasetID, url, accessKey);
        C1028g c1028g = f5453a;
        c1028g.m3375i(new CloudBridgeCredentials(datasetID, url, accessKey));
        c1028g.m3376j(new ArrayList());
    }

    @JvmStatic
    /* renamed from: l */
    public static final void m3368l(@NotNull final GraphRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C57569k0 c57569k0 = C57569k0.f228819a;
        C57569k0.m179955w0(new Runnable() { // from class: ai3.f
            @Override // java.lang.Runnable
            public final void run() throws JSONException, IOException {
                C1028g.m3369m(request);
            }
        });
    }

    /* renamed from: m */
    public static final void m3369m(GraphRequest request) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(request, "$request");
        String graphPath = request.getGraphPath();
        List listSplit$default = graphPath == null ? null : StringsKt.split$default(graphPath, new String[]{AgentHeaderCreator.AGENT_DIVIDER}, false, 0, 6, null);
        if (listSplit$default == null || listSplit$default.size() != 2) {
            C57549a0.INSTANCE.m179791c(EnumC18603e0.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", request);
            return;
        }
        try {
            C1028g c1028g = f5453a;
            String str = c1028g.m3371e().getCloudBridgeURL() + "/capi/" + c1028g.m3371e().getDatasetID() + "/events";
            List<Map<String, Object>> listM3377k = c1028g.m3377k(request);
            if (listM3377k == null) {
                return;
            }
            c1028g.m3370c(listM3377k);
            int iMin = Math.min(c1028g.m3372f().size(), 10);
            List listD1 = CollectionsKt.m123327d1(c1028g.m3372f(), new IntRange(0, iMin - 1));
            c1028g.m3372f().subList(0, iMin).clear();
            JSONArray jSONArray = new JSONArray((Collection) listD1);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("data", jSONArray);
            linkedHashMap.put("accessKey", c1028g.m3371e().getAccessKey());
            JSONObject jSONObject = new JSONObject(linkedHashMap);
            C57549a0.Companion companion = C57549a0.INSTANCE;
            EnumC18603e0 enumC18603e0 = EnumC18603e0.APP_EVENTS;
            String string = jSONObject.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "jsonBodyStr.toString(2)");
            companion.m179791c(enumC18603e0, "CAPITransformerWebRequests", "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str, request, string);
            c1028g.m3374h(str, "POST", jSONObject.toString(), C41076s.m123584f(TuplesKt.m122991a(HttpConstants.Headers.CONTENT_TYPE, HttpConstants.ContentTypes.JSON)), 60000, new b(listD1));
        } catch (UninitializedPropertyAccessException e14) {
            C57549a0.INSTANCE.m179791c(EnumC18603e0.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n Credentials not initialized Error when logging: \n%s", e14);
        }
    }

    /* renamed from: c */
    public final void m3370c(List<? extends Map<String, ? extends Object>> events) {
        if (events != null) {
            m3372f().addAll(events);
        }
        int iMax = Math.max(0, m3372f().size() - 1000);
        if (iMax > 0) {
            m3376j(TypeIntrinsics.m123874c(CollectionsKt.m123343m0(m3372f(), iMax)));
        }
    }

    @NotNull
    /* renamed from: e */
    public final CloudBridgeCredentials m3371e() {
        CloudBridgeCredentials cloudBridgeCredentials = credentials;
        if (cloudBridgeCredentials != null) {
            return cloudBridgeCredentials;
        }
        Intrinsics.m123828w("credentials");
        throw null;
    }

    @NotNull
    /* renamed from: f */
    public final List<Map<String, Object>> m3372f() {
        List<Map<String, Object>> list = transformedEvents;
        if (list != null) {
            return list;
        }
        Intrinsics.m123828w("transformedEvents");
        throw null;
    }

    /* renamed from: g */
    public final void m3373g(Integer responseCode, @NotNull List<? extends Map<String, ? extends Object>> processedEvents, int maxRetryCount) {
        Intrinsics.checkNotNullParameter(processedEvents, "processedEvents");
        if (CollectionsKt.m123339k0(RETRY_EVENTS_HTTP_RESPONSE, responseCode)) {
            if (currentRetryCount >= maxRetryCount) {
                m3372f().clear();
                currentRetryCount = 0;
            } else {
                m3372f().addAll(0, processedEvents);
                currentRetryCount++;
            }
        }
    }

    /* renamed from: h */
    public final void m3374h(@NotNull String urlStr, @NotNull String requestMethod, String jsonBodyStr, Map<String, String> requestProperties, int timeOutInterval, Function2<? super String, ? super Integer, Unit> requestCallback) throws IOException {
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(urlStr, "urlStr");
        Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
        try {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(urlStr).openConnection());
            if (uRLConnection == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setRequestMethod(requestMethod);
            if (requestProperties != null && (setKeySet = requestProperties.keySet()) != null) {
                for (String str : setKeySet) {
                    httpURLConnection.setRequestProperty(str, requestProperties.get(str));
                }
            }
            httpURLConnection.setDoOutput(httpURLConnection.getRequestMethod().equals("POST") || httpURLConnection.getRequestMethod().equals("PUT"));
            httpURLConnection.setConnectTimeout(timeOutInterval);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
            bufferedWriter.write(jsonBodyStr);
            bufferedWriter.flush();
            bufferedWriter.close();
            bufferedOutputStream.close();
            StringBuilder sb4 = new StringBuilder();
            if (ACCEPTABLE_HTTP_RESPONSE.contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb4.append(line);
                        }
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            CloseableKt.m123703a(bufferedReader, th);
                        }
                    }
                }
                Unit unit = Unit.f159932a;
                CloseableKt.m123703a(bufferedReader, null);
            }
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "connResponseSB.toString()");
            C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, "CAPITransformerWebRequests", "\nResponse Received: \n%s\n%s", string, Integer.valueOf(httpURLConnection.getResponseCode()));
            if (requestCallback != null) {
                requestCallback.invoke(string, Integer.valueOf(httpURLConnection.getResponseCode()));
            }
        } catch (UnknownHostException e14) {
            C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, "CAPITransformerWebRequests", "Connection failed, retrying: \n%s", e14.toString());
            if (requestCallback != null) {
                requestCallback.invoke(null, 503);
            }
        } catch (IOException e15) {
            C57549a0.INSTANCE.m179791c(EnumC18603e0.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "Send to server failed: \n%s", e15.toString());
        }
    }

    /* renamed from: i */
    public final void m3375i(@NotNull CloudBridgeCredentials cloudBridgeCredentials) {
        Intrinsics.checkNotNullParameter(cloudBridgeCredentials, "<set-?>");
        credentials = cloudBridgeCredentials;
    }

    /* renamed from: j */
    public final void m3376j(@NotNull List<Map<String, Object>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        transformedEvents = list;
    }

    /* renamed from: k */
    public final List<Map<String, Object>> m3377k(GraphRequest request) {
        JSONObject graphObject = request.getGraphObject();
        if (graphObject == null) {
            return null;
        }
        Map<String, ? extends Object> mapM123589B = C41077t.m123589B(C57569k0.m179943n(graphObject));
        Object tag = request.getTag();
        if (tag == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
        }
        mapM123589B.put("custom_events", tag);
        StringBuilder sb4 = new StringBuilder();
        for (String str : mapM123589B.keySet()) {
            sb4.append(str);
            sb4.append(" : ");
            sb4.append(mapM123589B.get(str));
            sb4.append(System.getProperty("line.separator"));
        }
        C57549a0.INSTANCE.m179791c(EnumC18603e0.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb4);
        return C1026e.f5430a.m3350e(mapM123589B);
    }
}
