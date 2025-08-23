package com.salesforce.marketingcloud.sfmcsdk.components.http;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.cars.utils.ReqResponseLog;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.salesforce.marketingcloud.sfmcsdk.components.http.Response;
import com.salesforce.marketingcloud.sfmcsdk.components.logging.SFMCSdkLogger;
import com.salesforce.marketingcloud.sfmcsdk.components.utils.SdkExecutors;
import com.salesforce.marketingcloud.sfmcsdk.components.utils.SdkExecutorsKt;
import com.salesforce.marketingcloud.sfmcsdk.util.FileUtilsKt;
import com.salesforce.marketingcloud.sfmcsdk.util.NetworkUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkManager.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 02\u00020\u0001:\u00010B+\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u001f\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0016\"\u00020\r¢\u0006\u0002\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0001¢\u0006\u0002\b\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0015\u0010$\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\rH\u0000¢\u0006\u0002\b%J\u0015\u0010&\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b'J\u001f\u0010(\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010)\u001a\u00020\u0019H\u0001¢\u0006\u0002\b*J\u001d\u0010+\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020#H\u0001¢\u0006\u0002\b-J\u0015\u0010.\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0001¢\u0006\u0002\b/R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u00061"}, m122960d2 = {"Lcom/salesforce/marketingcloud/sfmcsdk/components/http/NetworkManager;", "", "context", "Landroid/content/Context;", "executors", "Lcom/salesforce/marketingcloud/sfmcsdk/components/utils/SdkExecutors;", "networkPreferences", "Landroid/content/SharedPreferences;", "authenticator", "Lcom/salesforce/marketingcloud/sfmcsdk/components/http/Authenticator;", "(Landroid/content/Context;Lcom/salesforce/marketingcloud/sfmcsdk/components/utils/SdkExecutors;Landroid/content/SharedPreferences;Lcom/salesforce/marketingcloud/sfmcsdk/components/http/Authenticator;)V", "requestsInFlight", "", "", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getRequestsInFlight$sfmcsdk_release$annotations", "()V", "getRequestsInFlight$sfmcsdk_release", "()Ljava/util/Map;", "canMakeRequest", "", "requestNames", "", "([Ljava/lang/String;)Z", "deviceRetryAfterTime", "", "requestName", "deviceRetryAfterTime$sfmcsdk_release", "executeAsync", "", ReqResponseLog.KEY_REQUEST, "Lcom/salesforce/marketingcloud/sfmcsdk/components/http/Request;", "callback", "Lcom/salesforce/marketingcloud/sfmcsdk/components/http/Callback;", "executeSync", "Lcom/salesforce/marketingcloud/sfmcsdk/components/http/Response;", "isBlockedByRetryAfter", "isBlockedByRetryAfter$sfmcsdk_release", "makeRequest", "makeRequest$sfmcsdk_release", "recordDeviceRetryAfter", "timestamp", "recordDeviceRetryAfter$sfmcsdk_release", "recordRetryAfter", ReqResponseLog.KEY_RESPONSE, "recordRetryAfter$sfmcsdk_release", "serverRetryAfterTime", "serverRetryAfterTime$sfmcsdk_release", "Companion", "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class NetworkManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final long MAX_SERVER_RETRY = 86400000;

    @NotNull
    public static final String TAG = "~$NetworkManager";
    private final Authenticator authenticator;

    @NotNull
    private final Context context;

    @NotNull
    private final SdkExecutors executors;

    @NotNull
    private final SharedPreferences networkPreferences;

    @NotNull
    private final Map<String, AtomicBoolean> requestsInFlight;

    /* compiled from: NetworkManager.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\tJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/salesforce/marketingcloud/sfmcsdk/components/http/NetworkManager$Companion;", "", "()V", "MAX_SERVER_RETRY", "", "TAG", "", "getDeviceRetryKey", "requestName", "getDeviceRetryKey$sfmcsdk_release", "getServerRetryKey", "getServerRetryKey$sfmcsdk_release", "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getDeviceRetryKey$sfmcsdk_release(@NotNull String requestName) {
            Intrinsics.checkNotNullParameter(requestName, "requestName");
            return "retry_device_" + requestName;
        }

        @NotNull
        public final String getServerRetryKey$sfmcsdk_release(@NotNull String requestName) {
            Intrinsics.checkNotNullParameter(requestName, "requestName");
            return "retry_server_" + requestName;
        }

        private Companion() {
        }
    }

    public NetworkManager(@NotNull Context context, @NotNull SdkExecutors executors, @NotNull SharedPreferences networkPreferences, Authenticator authenticator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executors, "executors");
        Intrinsics.checkNotNullParameter(networkPreferences, "networkPreferences");
        this.context = context;
        this.executors = executors;
        this.networkPreferences = networkPreferences;
        this.authenticator = authenticator;
        this.requestsInFlight = new LinkedHashMap();
    }

    public static /* synthetic */ void recordDeviceRetryAfter$sfmcsdk_release$default(NetworkManager networkManager, Request request, long j14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            j14 = System.currentTimeMillis();
        }
        networkManager.recordDeviceRetryAfter$sfmcsdk_release(request, j14);
    }

    public final boolean canMakeRequest(@NotNull String... requestNames) {
        Intrinsics.checkNotNullParameter(requestNames, "requestNames");
        if (!NetworkUtils.hasConnectivity(this.context)) {
            return false;
        }
        for (String str : requestNames) {
            if (isBlockedByRetryAfter$sfmcsdk_release(str)) {
                return false;
            }
        }
        return true;
    }

    public final long deviceRetryAfterTime$sfmcsdk_release(@NotNull String requestName) {
        Intrinsics.checkNotNullParameter(requestName, "requestName");
        return this.networkPreferences.getLong(INSTANCE.getDeviceRetryKey$sfmcsdk_release(requestName), 0L);
    }

    public final void executeAsync(@NotNull final Request request, @NotNull final Callback callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SdkExecutorsKt.namedRunnable(this.executors.getNetworkIO(), "network_manager_execute", new Function0<Unit>() { // from class: com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager.executeAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Callback callback2 = callback;
                Request request2 = request;
                callback2.onResponse(request2, this.executeSync(request2));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076 A[Catch: Exception -> 0x004d, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x004d, blocks: (B:6:0x0020, B:9:0x0027, B:11:0x002d, B:18:0x0076, B:21:0x0081, B:23:0x0093, B:24:0x0096, B:28:0x00af, B:30:0x00c1, B:31:0x00c4), top: B:69:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0081 A[Catch: Exception -> 0x004d, TRY_ENTER, TryCatch #0 {Exception -> 0x004d, blocks: (B:6:0x0020, B:9:0x0027, B:11:0x002d, B:18:0x0076, B:21:0x0081, B:23:0x0093, B:24:0x0096, B:28:0x00af, B:30:0x00c1, B:31:0x00c4), top: B:69:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1 A[Catch: Exception -> 0x01d7, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x01d7, blocks: (B:3:0x000f, B:16:0x0064, B:19:0x0079, B:26:0x00a1, B:33:0x00e9, B:15:0x0052), top: B:70:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f4  */
    /* JADX WARN: Type inference failed for: r11v16, types: [T, com.salesforce.marketingcloud.sfmcsdk.components.http.Request] */
    /* JADX WARN: Type inference failed for: r12v31, types: [T, com.salesforce.marketingcloud.sfmcsdk.components.http.Response] */
    /* JADX WARN: Type inference failed for: r12v44, types: [T, com.salesforce.marketingcloud.sfmcsdk.components.http.Request] */
    /* JADX WARN: Type inference failed for: r12v45, types: [T, com.salesforce.marketingcloud.sfmcsdk.components.http.Response] */
    /* JADX WARN: Type inference failed for: r5v2 */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.salesforce.marketingcloud.sfmcsdk.components.http.Response executeSync(@org.jetbrains.annotations.NotNull com.salesforce.marketingcloud.sfmcsdk.components.http.Request r12) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager.executeSync(com.salesforce.marketingcloud.sfmcsdk.components.http.Request):com.salesforce.marketingcloud.sfmcsdk.components.http.Response");
    }

    @NotNull
    public final Map<String, AtomicBoolean> getRequestsInFlight$sfmcsdk_release() {
        return this.requestsInFlight;
    }

    public final boolean isBlockedByRetryAfter$sfmcsdk_release(@NotNull final String requestName) {
        Intrinsics.checkNotNullParameter(requestName, "requestName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jServerRetryAfterTime$sfmcsdk_release = serverRetryAfterTime$sfmcsdk_release(requestName);
        long jDeviceRetryAfterTime$sfmcsdk_release = deviceRetryAfterTime$sfmcsdk_release(requestName);
        if (jCurrentTimeMillis > jServerRetryAfterTime$sfmcsdk_release && jCurrentTimeMillis > jDeviceRetryAfterTime$sfmcsdk_release) {
            return false;
        }
        SFMCSdkLogger.INSTANCE.mo58712w(TAG, new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager$isBlockedByRetryAfter$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Route " + requestName + " _blocked_ by Retry-After.";
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [T, java.net.HttpURLConnection] */
    @NotNull
    public final Response makeRequest$sfmcsdk_release(@NotNull final Request request) {
        final Response responseError$sfmcsdk_release;
        HttpURLConnection httpURLConnection;
        Intrinsics.checkNotNullParameter(request, "request");
        long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            try {
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(request.getUrl()).openConnection());
                Intrinsics.m123813h(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                ?? r54 = (HttpURLConnection) uRLConnection;
                objectRef.f160328d = r54;
                r54.setRequestMethod(request.getMethod());
                ((HttpURLConnection) objectRef.f160328d).setDoInput(true);
                ((HttpURLConnection) objectRef.f160328d).setUseCaches(false);
                ((HttpURLConnection) objectRef.f160328d).setAllowUserInteraction(false);
                ((HttpURLConnection) objectRef.f160328d).setConnectTimeout(request.getConnectionTimeout());
                int iM123689c = ProgressionUtilKt.m123689c(0, request.getHeaders().size() - 1, 2);
                if (iM123689c >= 0) {
                    int i14 = 0;
                    while (true) {
                        ((HttpURLConnection) objectRef.f160328d).setRequestProperty(request.getHeaders().get(i14), request.getHeaders().get(i14 + 1));
                        if (i14 == iM123689c) {
                            break;
                        }
                        i14 += 2;
                    }
                }
                String requestBody = request.getRequestBody();
                if (requestBody != null) {
                    ((HttpURLConnection) objectRef.f160328d).setDoOutput(true);
                    SFMCSdkLogger.INSTANCE.mo58708d(TAG, new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager$makeRequest$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return request.getName() + " " + objectRef.f160328d.getRequestMethod() + " initiated\nwith request properties " + objectRef.f160328d.getRequestProperties() + "\nand body " + request.getRequestBody();
                        }
                    });
                    OutputStream outputStream = ((HttpURLConnection) objectRef.f160328d).getOutputStream();
                    try {
                        byte[] bytes = requestBody.getBytes(RequestKt.getUTF_8());
                        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                        outputStream.write(bytes);
                        Unit unit = Unit.f159932a;
                        CloseableKt.m123703a(outputStream, null);
                    } finally {
                    }
                }
                Response.Builder builder = new Response.Builder();
                builder.code(((HttpURLConnection) objectRef.f160328d).getResponseCode());
                String responseMessage = ((HttpURLConnection) objectRef.f160328d).getResponseMessage();
                Intrinsics.checkNotNullExpressionValue(responseMessage, "getResponseMessage(...)");
                builder.message(responseMessage);
                Map<String, List<String>> headerFields = ((HttpURLConnection) objectRef.f160328d).getHeaderFields();
                Intrinsics.checkNotNullExpressionValue(headerFields, "getHeaderFields(...)");
                builder.headers(headerFields);
                try {
                    String all = FileUtilsKt.readAll(((HttpURLConnection) objectRef.f160328d).getInputStream());
                    if (all != null) {
                        builder.body(all);
                    }
                } catch (IOException unused) {
                    String all2 = FileUtilsKt.readAll(((HttpURLConnection) objectRef.f160328d).getErrorStream());
                    if (all2 != null) {
                        builder.body(all2);
                    }
                }
                builder.startTimeMillis(jCurrentTimeMillis);
                builder.endTimeMillis(System.currentTimeMillis());
                responseError$sfmcsdk_release = builder.build();
                SFMCSdkLogger.INSTANCE.mo58708d(TAG, new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager$makeRequest$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "HTTP response " + responseError$sfmcsdk_release.getCode() + " for " + request.getName() + " request. Request took " + responseError$sfmcsdk_release.timeToExecute() + "ms.";
                    }
                });
                AtomicBoolean atomicBoolean = this.requestsInFlight.get(request.getName());
                if (atomicBoolean != null) {
                    atomicBoolean.set(false);
                }
                httpURLConnection = (HttpURLConnection) objectRef.f160328d;
            } catch (Exception e14) {
                SFMCSdkLogger.INSTANCE.mo58709e(TAG, e14, new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager$makeRequest$4
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Unable to complete request";
                    }
                });
                responseError$sfmcsdk_release = Response.INSTANCE.error$sfmcsdk_release("ERROR", -100);
                AtomicBoolean atomicBoolean2 = this.requestsInFlight.get(request.getName());
                if (atomicBoolean2 != null) {
                    atomicBoolean2.set(false);
                }
                httpURLConnection = (HttpURLConnection) objectRef.f160328d;
                if (httpURLConnection != null) {
                }
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            return responseError$sfmcsdk_release;
        } catch (Throwable th4) {
            AtomicBoolean atomicBoolean3 = this.requestsInFlight.get(request.getName());
            if (atomicBoolean3 != null) {
                atomicBoolean3.set(false);
            }
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) objectRef.f160328d;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th4;
        }
    }

    public final void recordDeviceRetryAfter$sfmcsdk_release(@NotNull Request request, long timestamp) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.getRateLimit() > 0) {
            SharedPreferences.Editor editorEdit = this.networkPreferences.edit();
            editorEdit.putLong(INSTANCE.getDeviceRetryKey$sfmcsdk_release(request.getName()), request.getRateLimit() + timestamp);
            editorEdit.apply();
        }
    }

    public final void recordRetryAfter$sfmcsdk_release(@NotNull Request request, @NotNull Response response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        SharedPreferences.Editor editorEdit = this.networkPreferences.edit();
        recordDeviceRetryAfter$sfmcsdk_release(request, response.getEndTimeMillis());
        List<String> list = response.getHeaders().get("Retry-After");
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            long j14 = Long.parseLong(list.get(0)) * 1000;
            String serverRetryKey$sfmcsdk_release = INSTANCE.getServerRetryKey$sfmcsdk_release(request.getName());
            long endTimeMillis = response.getEndTimeMillis();
            if (j14 > MAX_SERVER_RETRY) {
                j14 = 86400000;
            }
            editorEdit.putLong(serverRetryKey$sfmcsdk_release, endTimeMillis + j14);
            editorEdit.apply();
        } catch (Exception e14) {
            SFMCSdkLogger.INSTANCE.mo58707d(TAG, e14, new Function0<String>() { // from class: com.salesforce.marketingcloud.sfmcsdk.components.http.NetworkManager$recordRetryAfter$1
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Unable to parse Retry-After value.";
                }
            });
        }
    }

    public final long serverRetryAfterTime$sfmcsdk_release(@NotNull String requestName) {
        Intrinsics.checkNotNullParameter(requestName, "requestName");
        return this.networkPreferences.getLong(INSTANCE.getServerRetryKey$sfmcsdk_release(requestName), 0L);
    }

    public /* synthetic */ NetworkManager(Context context, SdkExecutors sdkExecutors, SharedPreferences sharedPreferences, Authenticator authenticator, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, sdkExecutors, sharedPreferences, (i14 & 8) != 0 ? null : authenticator);
    }

    public static /* synthetic */ void getRequestsInFlight$sfmcsdk_release$annotations() {
    }
}
