package com.affirm.android;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.affirm.android.AffirmClient;
import com.affirm.android.AffirmHttpRequest;
import com.affirm.android.AffirmTracker;
import com.affirm.android.exception.APIException;
import com.affirm.android.exception.AffirmException;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
public final class AffirmClient {

    /* renamed from: com.affirm.android.AffirmClient$1 */
    public class C85451 implements Callback {
        final /* synthetic */ AffirmListener val$listener;

        public C85451(AffirmListener affirmListener) {
            this.val$listener = affirmListener;
        }

        @Override // okhttp3.Callback
        public void onFailure(@NotNull Call call, @NotNull IOException iOException) {
            AffirmClient.trackNetworkError(call.request());
            AffirmClient.handleErrorResponse(iOException, this.val$listener);
        }

        @Override // okhttp3.Callback
        public void onResponse(@NotNull Call call, @NotNull Response response) {
            ResponseBody responseBodyBody = response.body();
            C19427e c19427eGson = AffirmPlugins.get().gson();
            if (!response.isSuccessful()) {
                AffirmClient.trackNetworkError(call.request());
                AffirmClient.handleErrorResponse(AffirmHttpClient.createExceptionAndTrackFromResponse(response, responseBodyBody), this.val$listener);
                return;
            }
            if (responseBodyBody == null) {
                AffirmClient.handleErrorResponse(new APIException("Response was success, but body was null", null), this.val$listener);
                return;
            }
            try {
                final Object objM53907m = c19427eGson.m53907m(responseBodyBody.string(), ((ParameterizedType) this.val$listener.getClass().getGenericInterfaces()[0]).getActualTypeArguments()[0]);
                Handler handler = new Handler(Looper.getMainLooper());
                final AffirmListener affirmListener = this.val$listener;
                handler.post(new Runnable() { // from class: com.affirm.android.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        affirmListener.onSuccess(objM53907m);
                    }
                });
            } catch (JsonSyntaxException | IOException e14) {
                AffirmClient.handleErrorResponse(new APIException("Some error occurred while parsing response", e14), this.val$listener);
            }
        }
    }

    public interface AffirmApiRequest {
        C19435m body();

        Map<String, String> headers();

        @NonNull
        AffirmHttpRequest.Method method();

        @NonNull
        String url();
    }

    public interface AffirmListener<T> {
        void onFailure(AffirmException affirmException);

        void onSuccess(T t14);
    }

    private AffirmClient() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void handleErrorResponse(final Exception exc, final AffirmListener<T> affirmListener) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.affirm.android.d
            @Override // java.lang.Runnable
            public final void run() {
                AffirmClient.AffirmListener affirmListener2 = affirmListener;
                Exception exc2 = exc;
                affirmListener2.onFailure(new APIException(exc2.getMessage(), exc2));
            }
        });
    }

    public static <T> Call send(@NonNull AffirmApiRequest affirmApiRequest, @NonNull AffirmListener<T> affirmListener) {
        return send(null, affirmApiRequest, affirmListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void trackNetworkError(Request request) {
        if (request.url().getUrl().contains("/collect")) {
            return;
        }
        AffirmTracker.track(AffirmTracker.TrackingEvent.NETWORK_ERROR, AffirmTracker.TrackingLevel.ERROR, AffirmTracker.createTrackingNetworkJsonObj(request, null));
    }

    public static <T> Call send(OkHttpClient okHttpClient, @NonNull AffirmApiRequest affirmApiRequest, @NonNull AffirmListener<T> affirmListener) {
        AffirmHttpRequest.Builder method = new AffirmHttpRequest.Builder().setUrl(affirmApiRequest.url()).setMethod(affirmApiRequest.method());
        Map<String, String> mapHeaders = affirmApiRequest.headers();
        if (mapHeaders != null && !mapHeaders.isEmpty()) {
            method.setHeaders(mapHeaders);
        }
        C19435m c19435mBody = affirmApiRequest.body();
        if (c19435mBody != null) {
            method.setBody(new AffirmHttpBody("application/json; charset=utf-8", c19435mBody.toString()));
        }
        Call callForRequest = AffirmPlugins.get().restClient().getCallForRequest(okHttpClient, method.build());
        FirebasePerfOkHttpClient.enqueue(callForRequest, new C85451(affirmListener));
        return callForRequest;
    }
}
