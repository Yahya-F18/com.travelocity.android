package com.expedia.android.foundation.remotelogger.internal.dispatch;

import com.expedia.android.foundation.remotelogger.internal.dispatch.LogDispatcher;
import com.expedia.android.foundation.remotelogger.internal.dispatch.exception.LogValidationException;
import com.expedia.android.foundation.remotelogger.internal.dispatch.exception.ServerException;
import com.expedia.android.foundation.remotelogger.internal.model.LogBatch;
import com.expedia.android.foundation.remotelogger.internal.p069di.InternalLogger;
import com.expedia.android.foundation.remotelogger.model.Configuration;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import io.ably.lib.http.HttpConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p385io.CloseableKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: HttpLogDispatcher.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/dispatch/HttpLogDispatcher;", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher;", "config", "Lcom/expedia/android/foundation/remotelogger/model/Configuration;", "internalLogger", "Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;", "(Lcom/expedia/android/foundation/remotelogger/model/Configuration;Lcom/expedia/android/foundation/remotelogger/internal/di/InternalLogger;)V", "jsonMediaType", "Lokhttp3/MediaType;", "okHttpClient", "Lokhttp3/OkHttpClient;", "buildHttpRequest", "Lokhttp3/Request;", "payloadJson", "", "buildRequestJson", "batch", "Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;", "dispatchLogBatch", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher$Result;", "(Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class HttpLogDispatcher implements LogDispatcher {

    @NotNull
    private final Configuration config;

    @NotNull
    private final InternalLogger internalLogger;

    @NotNull
    private final MediaType jsonMediaType;

    @NotNull
    private final OkHttpClient okHttpClient;

    /* compiled from: HttpLogDispatcher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Configuration.Environment.values().length];
            iArr[Configuration.Environment.PRODUCTION.ordinal()] = 1;
            iArr[Configuration.Environment.STAGE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HttpLogDispatcher(@NotNull Configuration config, @NotNull InternalLogger internalLogger) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.config = config;
        this.internalLogger = internalLogger;
        this.jsonMediaType = MediaType.INSTANCE.get(HttpConstants.ContentTypes.JSON);
        this.okHttpClient = new OkHttpClient();
    }

    private final Request buildHttpRequest(Configuration config, String payloadJson) {
        Request.Builder builder = new Request.Builder();
        builder.addHeader("Client-Id", config.getClientId());
        builder.url(buildHttpRequest$getUrl(config));
        builder.post(RequestBody.INSTANCE.create(payloadJson, this.jsonMediaType));
        return builder.build();
    }

    private static final String buildHttpRequest$getUrl(Configuration configuration) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[configuration.getEnvironment().ordinal()];
        if (i14 == 1) {
            return "https://www.expedia.com/m/api/v1/logs";
        }
        if (i14 == 2) {
            return "https://external-telemetry.us-west-2.test.expedia.com/m/api/v1/logs";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String buildRequestJson(LogBatch batch) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = batch.getJsonLogs().iterator();
        while (it.hasNext()) {
            jSONArray.put((JSONObject) it.next());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("logs", jSONArray);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "requestJson.toString()");
        return string;
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.dispatch.LogDispatcher
    public Object dispatchLogBatch(@NotNull LogBatch logBatch, @NotNull Continuation<? super LogDispatcher.Result> continuation) {
        Request requestBuildHttpRequest = buildHttpRequest(this.config, buildRequestJson(logBatch));
        try {
            if (this.internalLogger.getLogToConsole()) {
                System.out.println((Object) Intrinsics.m123821p("RemoteLogger: ", "Dispatching " + logBatch.size() + " log(s) to server..."));
            }
            Response responseExecute = FirebasePerfOkHttpClient.execute(this.okHttpClient.newCall(requestBuildHttpRequest));
            try {
                if (responseExecute.code() != 204 && responseExecute.code() != 206) {
                    if (responseExecute.code() == 400) {
                        LogDispatcher.Result.Failure failure = new LogDispatcher.Result.Failure(new LogValidationException(logBatch));
                        CloseableKt.m123703a(responseExecute, null);
                        return failure;
                    }
                    if (responseExecute.code() >= 500) {
                        LogDispatcher.Result.Failure failure2 = new LogDispatcher.Result.Failure(new ServerException(responseExecute.code()));
                        CloseableKt.m123703a(responseExecute, null);
                        return failure2;
                    }
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Dispatch failed with ");
                    sb4.append(responseExecute);
                    sb4.append(' ');
                    ResponseBody responseBodyBody = responseExecute.body();
                    sb4.append((Object) (responseBodyBody == null ? null : responseBodyBody.string()));
                    LogDispatcher.Result.Failure failure3 = new LogDispatcher.Result.Failure(new Exception(sb4.toString()));
                    CloseableKt.m123703a(responseExecute, null);
                    return failure3;
                }
                LogDispatcher.Result.Success success = new LogDispatcher.Result.Success(logBatch);
                CloseableKt.m123703a(responseExecute, null);
                return success;
            } finally {
            }
        } catch (Exception e14) {
            return new LogDispatcher.Result.Failure(e14);
        }
    }

    public /* synthetic */ HttpLogDispatcher(Configuration configuration, InternalLogger internalLogger, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(configuration, (i14 & 2) != 0 ? new InternalLogger(configuration.getWriteDebugInfoToConsole()) : internalLogger);
    }
}
