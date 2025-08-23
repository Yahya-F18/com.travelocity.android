package com.affirm.android;

import androidx.annotation.NonNull;
import com.affirm.android.AffirmHttpRequest;
import com.affirm.android.exception.APIException;
import com.affirm.android.exception.AffirmException;
import com.affirm.android.exception.InvalidRequestException;
import com.affirm.android.exception.PermissionException;
import com.affirm.android.model.AffirmError;
import com.expedia.bookings.utils.Constants;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;

/* loaded from: classes12.dex */
public final class AffirmHttpClient {
    private final OkHttpClient okHttpClient;

    /* renamed from: com.affirm.android.AffirmHttpClient$1 */
    public static /* synthetic */ class C85471 {
        static final /* synthetic */ int[] $SwitchMap$com$affirm$android$AffirmHttpRequest$Method;

        static {
            int[] iArr = new int[AffirmHttpRequest.Method.values().length];
            $SwitchMap$com$affirm$android$AffirmHttpRequest$Method = iArr;
            try {
                iArr[AffirmHttpRequest.Method.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$affirm$android$AffirmHttpRequest$Method[AffirmHttpRequest.Method.DELETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$affirm$android$AffirmHttpRequest$Method[AffirmHttpRequest.Method.POST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$affirm$android$AffirmHttpRequest$Method[AffirmHttpRequest.Method.PUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class AffirmOkHttpRequestBody extends RequestBody {
        private AffirmHttpBody body;
        private int byteCount;
        private byte[] content;
        private int offset;

        public AffirmOkHttpRequestBody(AffirmHttpBody affirmHttpBody) {
            this.body = affirmHttpBody;
            byte[] bytes = affirmHttpBody.getContent().getBytes(StandardCharsets.UTF_8);
            this.content = bytes;
            this.offset = 0;
            this.byteCount = bytes.length;
        }

        @Override // okhttp3.RequestBody
        /* renamed from: contentLength */
        public long getContentLength() {
            return this.byteCount;
        }

        @Override // okhttp3.RequestBody
        /* renamed from: contentType */
        public MediaType getContentType() {
            if (this.body.getContentType() == null) {
                return null;
            }
            return MediaType.parse(this.body.getContentType());
        }

        @Override // okhttp3.RequestBody
        public void writeTo(@NonNull BufferedSink bufferedSink) throws IOException {
            bufferedSink.write(this.content, this.offset, this.byteCount);
        }
    }

    public AffirmHttpClient(OkHttpClient.Builder builder) {
        this.okHttpClient = (builder == null ? new OkHttpClient.Builder() : builder).build();
    }

    public static AffirmHttpClient createClient(OkHttpClient.Builder builder) {
        return new AffirmHttpClient(builder);
    }

    @NonNull
    public static AffirmException createExceptionAndTrackFromResponse(Response response, ResponseBody responseBody) {
        if (responseBody == null || responseBody.getContentLength() <= 0) {
            return new APIException("Error getting exception from response", null);
        }
        try {
            return handleAPIError((AffirmError) AffirmPlugins.get().gson().m53906l(responseBody.string(), AffirmError.class), response.code(), response.headers().get("X-Affirm-Request-Id"));
        } catch (JsonIOException | JsonSyntaxException | IOException e14) {
            return new APIException("Some error occurred while parsing the error response", e14);
        }
    }

    public static String getProtocol() {
        return Constants.HTTPS_PREFIX;
    }

    private Request getRequest(AffirmHttpRequest affirmHttpRequest) {
        Request.Builder builder = new Request.Builder();
        AffirmHttpRequest.Method method = affirmHttpRequest.getMethod();
        int i14 = C85471.$SwitchMap$com$affirm$android$AffirmHttpRequest$Method[method.ordinal()];
        if (i14 == 1) {
            builder.get();
        } else if (i14 != 2 && i14 != 3 && i14 != 4) {
            throw new IllegalStateException("Unsupported http method: " + method.toString());
        }
        builder.url(affirmHttpRequest.getUrl());
        Map<String, String> allHeaders = affirmHttpRequest.getAllHeaders();
        if (allHeaders != null && !allHeaders.isEmpty()) {
            Headers.Builder builder2 = new Headers.Builder();
            for (Map.Entry<String, String> entry : allHeaders.entrySet()) {
                builder2.add(entry.getKey(), entry.getValue());
            }
            builder.headers(builder2.build());
        }
        AffirmHttpBody body = affirmHttpRequest.getBody();
        RequestBody affirmOkHttpRequestBody = body != null ? new AffirmOkHttpRequestBody(body) : RequestBody.create((MediaType) null, new byte[0]);
        builder.tag(affirmHttpRequest.getTag());
        int i15 = C85471.$SwitchMap$com$affirm$android$AffirmHttpRequest$Method[method.ordinal()];
        if (i15 == 2) {
            builder.delete(affirmOkHttpRequestBody);
        } else if (i15 == 3) {
            builder.post(affirmOkHttpRequestBody);
        } else if (i15 == 4) {
            builder.put(affirmOkHttpRequestBody);
        }
        return builder.build();
    }

    public static AffirmException handleAPIError(@NonNull AffirmError affirmError, int i14, String str) {
        if (i14 != 400) {
            if (i14 == 403) {
                return new PermissionException(affirmError.message(), str, Integer.valueOf(i14), affirmError);
            }
            if (i14 != 404) {
                return new APIException(affirmError.message(), str, Integer.valueOf(i14), affirmError, null);
            }
        }
        return new InvalidRequestException(affirmError.message(), affirmError.type(), affirmError.fields(), affirmError.field(), str, affirmError.status(), affirmError, null);
    }

    public Call getCallForRequest(OkHttpClient okHttpClient, @NonNull AffirmHttpRequest affirmHttpRequest) {
        return okHttpClient != null ? okHttpClient.newCall(getRequest(affirmHttpRequest)) : this.okHttpClient.newCall(getRequest(affirmHttpRequest));
    }
}
