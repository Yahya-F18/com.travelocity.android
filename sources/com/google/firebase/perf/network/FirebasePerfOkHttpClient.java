package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import ap3.C5067k;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import vo3.C78152h;
import xo3.C83567g;
import xo3.C83568h;

/* loaded from: classes10.dex */
public class FirebasePerfOkHttpClient {
    /* renamed from: a */
    public static void m53693a(Response response, C78152h c78152h, long j14, long j15) throws IOException {
        Request request = response.request();
        if (request == null) {
            return;
        }
        c78152h.m245507B(request.url().url().toString());
        c78152h.m245515n(request.method());
        if (request.body() != null) {
            long jContentLength = request.body().getContentLength();
            if (jContentLength != -1) {
                c78152h.m245519r(jContentLength);
            }
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            long j16 = responseBodyBody.getContentLength();
            if (j16 != -1) {
                c78152h.m245522u(j16);
            }
            MediaType mediaType = responseBodyBody.get$contentType();
            if (mediaType != null) {
                c78152h.m245521t(mediaType.getMediaType());
            }
        }
        c78152h.m245516o(response.code());
        c78152h.m245520s(j14);
        c78152h.m245524x(j15);
        c78152h.m245509b();
    }

    @Keep
    public static void enqueue(Call call, Callback callback) {
        Timer timer = new Timer();
        call.enqueue(new C83567g(callback, C5067k.m23968k(), timer, timer.m53720e()));
    }

    @Keep
    public static Response execute(Call call) throws IOException {
        C78152h c78152hM245503c = C78152h.m245503c(C5067k.m23968k());
        Timer timer = new Timer();
        long jM53720e = timer.m53720e();
        try {
            Response responseExecute = call.execute();
            m53693a(responseExecute, c78152hM245503c, jM53720e, timer.m53718c());
            return responseExecute;
        } catch (IOException e14) {
            Request request = call.request();
            if (request != null) {
                HttpUrl httpUrlUrl = request.url();
                if (httpUrlUrl != null) {
                    c78152hM245503c.m245507B(httpUrlUrl.url().toString());
                }
                if (request.method() != null) {
                    c78152hM245503c.m245515n(request.method());
                }
            }
            c78152hM245503c.m245520s(jM53720e);
            c78152hM245503c.m245524x(timer.m53718c());
            C83568h.m263423d(c78152hM245503c);
            throw e14;
        }
    }
}
