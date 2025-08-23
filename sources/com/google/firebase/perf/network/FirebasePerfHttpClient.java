package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import ap3.C5067k;
import com.google.firebase.perf.util.Timer;
import cx3.InterfaceC20945a;
import java.io.IOException;
import org.apache.http.HttpRequest;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;
import vo3.C78152h;
import xo3.C83566f;
import xo3.C83568h;
import zw3.C88833c;
import zw3.InterfaceC88834d;

/* loaded from: classes10.dex */
public class FirebasePerfHttpClient {
    /* renamed from: a */
    public static <T> T m53685a(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, Timer timer, C5067k c5067k) throws IOException {
        C78152h c78152hM245503c = C78152h.m245503c(c5067k);
        try {
            c78152hM245503c.m245507B(httpUriRequest.getURI().toString()).m245515n(httpUriRequest.getMethod());
            Long lM263420a = C83568h.m263420a(httpUriRequest);
            if (lM263420a != null) {
                c78152hM245503c.m245519r(lM263420a.longValue());
            }
            timer.m53721g();
            c78152hM245503c.m245520s(timer.m53720e());
            return (T) httpClient.execute(httpUriRequest, new C83566f(responseHandler, timer, c78152hM245503c));
        } catch (IOException e14) {
            c78152hM245503c.m245524x(timer.m53718c());
            C83568h.m263423d(c78152hM245503c);
            throw e14;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static <T> T m53686b(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, InterfaceC20945a interfaceC20945a, Timer timer, C5067k c5067k) throws IOException {
        C78152h c78152hM245503c = C78152h.m245503c(c5067k);
        try {
            c78152hM245503c.m245507B(httpUriRequest.getURI().toString()).m245515n(httpUriRequest.getMethod());
            Long lM263420a = C83568h.m263420a(httpUriRequest);
            if (lM263420a != null) {
                c78152hM245503c.m245519r(lM263420a.longValue());
            }
            timer.m53721g();
            c78152hM245503c.m245520s(timer.m53720e());
            return (T) httpClient.execute(httpUriRequest, (ResponseHandler) new C83566f(responseHandler, timer, c78152hM245503c), (HttpContext) interfaceC20945a);
        } catch (IOException e14) {
            c78152hM245503c.m245524x(timer.m53718c());
            C83568h.m263423d(c78152hM245503c);
            throw e14;
        }
    }

    /* renamed from: c */
    public static <T> T m53687c(HttpClient httpClient, C88833c c88833c, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, Timer timer, C5067k c5067k) throws IOException {
        C78152h.m245503c(c5067k);
        throw null;
    }

    /* renamed from: d */
    public static <T> T m53688d(HttpClient httpClient, C88833c c88833c, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, InterfaceC20945a interfaceC20945a, Timer timer, C5067k c5067k) throws IOException {
        C78152h.m245503c(c5067k);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [org.apache.http.HttpMessage, org.apache.http.HttpResponse, zw3.d] */
    /* renamed from: e */
    public static InterfaceC88834d m53689e(HttpClient httpClient, HttpUriRequest httpUriRequest, Timer timer, C5067k c5067k) throws IOException {
        C78152h c78152hM245503c = C78152h.m245503c(c5067k);
        try {
            c78152hM245503c.m245507B(httpUriRequest.getURI().toString()).m245515n(httpUriRequest.getMethod());
            Long lM263420a = C83568h.m263420a(httpUriRequest);
            if (lM263420a != null) {
                c78152hM245503c.m245519r(lM263420a.longValue());
            }
            timer.m53721g();
            c78152hM245503c.m245520s(timer.m53720e());
            ?? Execute = httpClient.execute(httpUriRequest);
            c78152hM245503c.m245524x(timer.m53718c());
            c78152hM245503c.m245516o(Execute.m279192a().getStatusCode());
            Long lM263420a2 = C83568h.m263420a(Execute);
            if (lM263420a2 != null) {
                c78152hM245503c.m245522u(lM263420a2.longValue());
            }
            String strM263421b = C83568h.m263421b(Execute);
            if (strM263421b != null) {
                c78152hM245503c.m245521t(strM263421b);
            }
            c78152hM245503c.m245509b();
            return Execute;
        } catch (IOException e14) {
            c78152hM245503c.m245524x(timer.m53718c());
            C83568h.m263423d(c78152hM245503c);
            throw e14;
        }
    }

    @Keep
    public static InterfaceC88834d execute(HttpClient httpClient, HttpUriRequest httpUriRequest) throws IOException {
        return m53689e(httpClient, httpUriRequest, new Timer(), C5067k.m23968k());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [org.apache.http.HttpMessage, org.apache.http.HttpResponse, zw3.d] */
    /* renamed from: f */
    public static InterfaceC88834d m53690f(HttpClient httpClient, HttpUriRequest httpUriRequest, InterfaceC20945a interfaceC20945a, Timer timer, C5067k c5067k) throws IOException {
        C78152h c78152hM245503c = C78152h.m245503c(c5067k);
        try {
            c78152hM245503c.m245507B(httpUriRequest.getURI().toString()).m245515n(httpUriRequest.getMethod());
            Long lM263420a = C83568h.m263420a(httpUriRequest);
            if (lM263420a != null) {
                c78152hM245503c.m245519r(lM263420a.longValue());
            }
            timer.m53721g();
            c78152hM245503c.m245520s(timer.m53720e());
            ?? Execute = httpClient.execute(httpUriRequest, (HttpContext) interfaceC20945a);
            c78152hM245503c.m245524x(timer.m53718c());
            c78152hM245503c.m245516o(Execute.m279192a().getStatusCode());
            Long lM263420a2 = C83568h.m263420a(Execute);
            if (lM263420a2 != null) {
                c78152hM245503c.m245522u(lM263420a2.longValue());
            }
            String strM263421b = C83568h.m263421b(Execute);
            if (strM263421b != null) {
                c78152hM245503c.m245521t(strM263421b);
            }
            c78152hM245503c.m245509b();
            return Execute;
        } catch (IOException e14) {
            c78152hM245503c.m245524x(timer.m53718c());
            C83568h.m263423d(c78152hM245503c);
            throw e14;
        }
    }

    /* renamed from: g */
    public static InterfaceC88834d m53691g(HttpClient httpClient, C88833c c88833c, HttpRequest httpRequest, Timer timer, C5067k c5067k) throws IOException {
        C78152h.m245503c(c5067k);
        throw null;
    }

    /* renamed from: h */
    public static InterfaceC88834d m53692h(HttpClient httpClient, C88833c c88833c, HttpRequest httpRequest, InterfaceC20945a interfaceC20945a, Timer timer, C5067k c5067k) throws IOException {
        C78152h.m245503c(c5067k);
        throw null;
    }

    @Keep
    public static InterfaceC88834d execute(HttpClient httpClient, HttpUriRequest httpUriRequest, InterfaceC20945a interfaceC20945a) throws IOException {
        return m53690f(httpClient, httpUriRequest, interfaceC20945a, new Timer(), C5067k.m23968k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) throws IOException {
        return (T) m53685a(httpClient, httpUriRequest, responseHandler, new Timer(), C5067k.m23968k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, InterfaceC20945a interfaceC20945a) throws IOException {
        return (T) m53686b(httpClient, httpUriRequest, responseHandler, interfaceC20945a, new Timer(), C5067k.m23968k());
    }

    @Keep
    public static InterfaceC88834d execute(HttpClient httpClient, C88833c c88833c, HttpRequest httpRequest) throws IOException {
        return m53691g(httpClient, c88833c, httpRequest, new Timer(), C5067k.m23968k());
    }

    @Keep
    public static InterfaceC88834d execute(HttpClient httpClient, C88833c c88833c, HttpRequest httpRequest, InterfaceC20945a interfaceC20945a) throws IOException {
        return m53692h(httpClient, c88833c, httpRequest, interfaceC20945a, new Timer(), C5067k.m23968k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, C88833c c88833c, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        return (T) m53687c(httpClient, c88833c, httpRequest, responseHandler, new Timer(), C5067k.m23968k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, C88833c c88833c, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, InterfaceC20945a interfaceC20945a) throws IOException {
        return (T) m53688d(httpClient, c88833c, httpRequest, responseHandler, interfaceC20945a, new Timer(), C5067k.m23968k());
    }
}
