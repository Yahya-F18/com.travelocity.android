package com.expedia.bookings.utils.networklogging;

import com.expedia.cars.utils.ReqResponseLog;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NetworkCallLoggingEventListener.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0018\u0010(\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0018\u0010,\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010-\u001a\u00020\u000bH\u0016J\u0010\u0010.\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0018\u0010/\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0018\u00103\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010-\u001a\u00020\u000bH\u0016J\u0018\u00104\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u00105\u001a\u000206H\u0016J\u0016\u00107\u001a\u00020#2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bJ\b\u00108\u001a\u00020\u000bH\u0002J\u0019\u00109\u001a\u0004\u0018\u00010\u000b2\b\u0010:\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010;J\b\u0010<\u001a\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingEventListener;", "Lokhttp3/EventListener;", "networkCallLoggingUtils", "Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingUtils;", "<init>", "(Lcom/expedia/bookings/utils/networklogging/NetworkCallLoggingUtils;)V", "requestUrl", "", "extras", "Lorg/json/JSONObject;", "requestSizeInBytes", "", "Ljava/lang/Long;", "responseSizeInBytes", "backendOverheadInMillis", "totalCallDurationInMillis", "requestHeaderDurationInMillis", "requestBodyDurationInMillis", "responseHeaderDurationInMillis", "responseBodyDurationInMillis", "responseCode", "", "Ljava/lang/Integer;", "responseMessage", "responseServedByHttpCache", "", "networkCallFailure", "Lcom/expedia/bookings/utils/networklogging/NetworkCallFailure;", "getNetworkCallFailure$annotations", "()V", "getNetworkCallFailure", "()Lcom/expedia/bookings/utils/networklogging/NetworkCallFailure;", "setNetworkCallFailure", "(Lcom/expedia/bookings/utils/networklogging/NetworkCallFailure;)V", "callStart", "", "call", "Lokhttp3/Call;", "callEnd", "requestHeadersStart", "requestHeadersEnd", ReqResponseLog.KEY_REQUEST, "Lokhttp3/Request;", "requestBodyStart", "requestBodyEnd", "byteCount", "responseHeadersStart", "responseHeadersEnd", ReqResponseLog.KEY_RESPONSE, "Lokhttp3/Response;", "responseBodyStart", "responseBodyEnd", "callFailed", "ioe", "Ljava/io/IOException;", "setLogMetaData", "markStart", "markEnd", "marker", "(Ljava/lang/Long;)Ljava/lang/Long;", "logEvent", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class NetworkCallLoggingEventListener extends EventListener {
    public static final int $stable = 8;
    private Long backendOverheadInMillis;
    private JSONObject extras;
    private NetworkCallFailure networkCallFailure;

    @NotNull
    private final NetworkCallLoggingUtils networkCallLoggingUtils;
    private Long requestBodyDurationInMillis;
    private Long requestHeaderDurationInMillis;
    private Long requestSizeInBytes;
    private String requestUrl;
    private Long responseBodyDurationInMillis;
    private Integer responseCode;
    private Long responseHeaderDurationInMillis;
    private String responseMessage;
    private boolean responseServedByHttpCache;
    private Long responseSizeInBytes;
    private Long totalCallDurationInMillis;

    public NetworkCallLoggingEventListener(@NotNull NetworkCallLoggingUtils networkCallLoggingUtils) {
        Intrinsics.checkNotNullParameter(networkCallLoggingUtils, "networkCallLoggingUtils");
        this.networkCallLoggingUtils = networkCallLoggingUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logEvent() throws org.json.JSONException {
        /*
            r14 = this;
            com.expedia.bookings.utils.networklogging.NetworkCallLoggingUtils r0 = r14.networkCallLoggingUtils
            java.lang.String r1 = r14.requestUrl
            r2 = 0
            if (r1 != 0) goto Lf
            java.lang.String r1 = "requestUrl"
            kotlin.jvm.internal.Intrinsics.m123828w(r1)
            r1 = r2
            r3 = r1
            goto L10
        Lf:
            r3 = r2
        L10:
            java.lang.Long r2 = r14.requestSizeInBytes
            r4 = r3
            java.lang.Long r3 = r14.responseSizeInBytes
            java.lang.Long r5 = r14.requestBodyDurationInMillis
            if (r5 == 0) goto L2b
            long r5 = r5.longValue()
            java.lang.Long r7 = r14.requestHeaderDurationInMillis
            if (r7 == 0) goto L2b
            long r7 = r7.longValue()
            long r7 = r7 + r5
            java.lang.Long r5 = java.lang.Long.valueOf(r7)
            goto L2c
        L2b:
            r5 = r4
        L2c:
            java.lang.Long r6 = r14.backendOverheadInMillis
            java.lang.Long r7 = r14.responseBodyDurationInMillis
            if (r7 == 0) goto L43
            long r7 = r7.longValue()
            java.lang.Long r9 = r14.responseHeaderDurationInMillis
            if (r9 == 0) goto L43
            long r9 = r9.longValue()
            long r9 = r9 + r7
            java.lang.Long r4 = java.lang.Long.valueOf(r9)
        L43:
            java.lang.Long r7 = r14.totalCallDurationInMillis
            java.lang.Integer r9 = r14.responseCode
            java.lang.String r10 = r14.responseMessage
            boolean r12 = r14.responseServedByHttpCache
            com.expedia.bookings.utils.networklogging.NetworkCallFailure r11 = r14.networkCallFailure
            org.json.JSONObject r8 = r14.extras
            r13 = r6
            r6 = r4
            r4 = r5
            r5 = r13
            r0.log(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.networklogging.NetworkCallLoggingEventListener.logEvent():void");
    }

    private final Long markEnd(Long marker) {
        if (marker == null) {
            return null;
        }
        return Long.valueOf(System.currentTimeMillis() - marker.longValue());
    }

    private final long markStart() {
        return System.currentTimeMillis();
    }

    @Override // okhttp3.EventListener
    public void callEnd(@NotNull Call call) throws JSONException {
        Intrinsics.checkNotNullParameter(call, "call");
        super.callEnd(call);
        this.totalCallDurationInMillis = markEnd(this.totalCallDurationInMillis);
        logEvent();
    }

    @Override // okhttp3.EventListener
    public void callFailed(@NotNull Call call, @NotNull IOException ioe) throws JSONException {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
        super.callFailed(call, ioe);
        if (call.getCanceled()) {
            return;
        }
        this.requestHeaderDurationInMillis = markEnd(this.requestHeaderDurationInMillis);
        this.responseHeaderDurationInMillis = markEnd(this.responseHeaderDurationInMillis);
        this.requestBodyDurationInMillis = markEnd(this.requestBodyDurationInMillis);
        this.responseBodyDurationInMillis = markEnd(this.responseBodyDurationInMillis);
        this.totalCallDurationInMillis = markEnd(this.totalCallDurationInMillis);
        this.networkCallFailure = new NetworkCallFailure(ioe.getMessage(), ioe.getClass().getCanonicalName());
        logEvent();
    }

    @Override // okhttp3.EventListener
    public void callStart(@NotNull Call call) throws IOException {
        Intrinsics.checkNotNullParameter(call, "call");
        super.callStart(call);
        this.requestUrl = call.request().url().getUrl();
        RequestBody requestBodyBody = call.request().body();
        Buffer buffer = new Buffer();
        if (requestBodyBody != null) {
            requestBodyBody.writeTo(buffer);
        }
        this.requestSizeInBytes = Long.valueOf(buffer.size());
        this.totalCallDurationInMillis = Long.valueOf(markStart());
    }

    public final NetworkCallFailure getNetworkCallFailure() {
        return this.networkCallFailure;
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(@NotNull Call call, long byteCount) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.requestBodyEnd(call, byteCount);
        this.requestBodyDurationInMillis = markEnd(this.requestBodyDurationInMillis);
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.requestBodyStart(call);
        this.requestBodyDurationInMillis = Long.valueOf(markStart());
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(@NotNull Call call, @NotNull Request request) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(request, "request");
        super.requestHeadersEnd(call, request);
        this.requestHeaderDurationInMillis = markEnd(this.requestHeaderDurationInMillis);
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.requestHeadersStart(call);
        this.requestHeaderDurationInMillis = Long.valueOf(markStart());
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(@NotNull Call call, long byteCount) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.responseBodyEnd(call, byteCount);
        this.responseBodyDurationInMillis = markEnd(this.responseBodyDurationInMillis);
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.responseBodyStart(call);
        this.responseBodyDurationInMillis = Long.valueOf(markStart());
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(@NotNull Call call, @NotNull Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        super.responseHeadersEnd(call, response);
        this.responseHeaderDurationInMillis = markEnd(this.responseHeaderDurationInMillis);
        this.backendOverheadInMillis = Long.valueOf(response.receivedResponseAtMillis() - response.sentRequestAtMillis());
        this.responseCode = Integer.valueOf(response.code());
        this.responseMessage = response.message();
        this.responseServedByHttpCache = response.cacheResponse() != null;
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.responseHeadersStart(call);
        this.responseHeaderDurationInMillis = Long.valueOf(markStart());
    }

    public final void setLogMetaData(@NotNull JSONObject extras, long responseSizeInBytes) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.extras = extras;
        this.responseSizeInBytes = Long.valueOf(responseSizeInBytes);
    }

    public final void setNetworkCallFailure(NetworkCallFailure networkCallFailure) {
        this.networkCallFailure = networkCallFailure;
    }

    public static /* synthetic */ void getNetworkCallFailure$annotations() {
    }
}
