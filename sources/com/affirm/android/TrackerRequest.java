package com.affirm.android;

import androidx.annotation.NonNull;
import com.affirm.android.AffirmClient;
import com.affirm.android.AffirmHttpRequest;
import com.affirm.android.exception.AffirmException;
import com.expedia.bookings.utils.Constants;
import com.google.gson.C19435m;
import java.util.Map;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
class TrackerRequest implements AffirmRequest {
    OkHttpClient okHttpClient;
    private Call trackingCall;

    @NonNull
    private final C19435m trackingData;

    public class AffirmTrackerRequest implements AffirmClient.AffirmApiRequest {
        public AffirmTrackerRequest() {
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        public C19435m body() {
            return TrackerRequest.this.trackingData;
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        public Map<String, String> headers() {
            return null;
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        @NotNull
        public AffirmHttpRequest.Method method() {
            return AffirmHttpRequest.Method.POST;
        }

        @Override // com.affirm.android.AffirmClient.AffirmApiRequest
        @NotNull
        public String url() {
            return TrackerRequest.this.getTrackerProtocol() + AffirmPlugins.get().trackerUrl() + "/collect";
        }
    }

    public TrackerRequest(@NonNull C19435m c19435m) {
        this(null, c19435m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTrackerProtocol() {
        return AffirmPlugins.get().trackerUrl().contains("http") ? "" : Constants.HTTPS_PREFIX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleException(AffirmException affirmException) {
        AffirmLog.m34698w(affirmException.toString());
    }

    @Override // com.affirm.android.AffirmRequest
    public void cancel() {
        Call call = this.trackingCall;
        if (call != null) {
            call.cancel();
            this.trackingCall = null;
        }
    }

    @Override // com.affirm.android.AffirmRequest
    public void create() {
        Call call = this.trackingCall;
        if (call != null) {
            call.cancel();
        }
        this.trackingCall = AffirmClient.send(this.okHttpClient, new AffirmTrackerRequest(), new AffirmClient.AffirmListener<Void>() { // from class: com.affirm.android.TrackerRequest.1
            @Override // com.affirm.android.AffirmClient.AffirmListener
            public void onFailure(AffirmException affirmException) {
                TrackerRequest.this.handleException(affirmException);
            }

            @Override // com.affirm.android.AffirmClient.AffirmListener
            public void onSuccess(Void r14) {
            }
        });
    }

    public TrackerRequest(OkHttpClient okHttpClient, @NonNull C19435m c19435m) {
        this.trackingData = c19435m;
        this.okHttpClient = okHttpClient;
    }
}
