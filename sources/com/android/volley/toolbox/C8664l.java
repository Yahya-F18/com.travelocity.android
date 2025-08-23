package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.AuthFailureError;
import com.android.volley.ClientError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.List;
import p376ka.AbstractC38988i;
import p376ka.C38984e;
import p376ka.C38987h;
import p376ka.C38993n;
import p376ka.InterfaceC38980a;
import p376ka.InterfaceC38992m;

/* compiled from: NetworkUtility.java */
/* renamed from: com.android.volley.toolbox.l */
/* loaded from: classes12.dex */
public final class C8664l {

    /* compiled from: NetworkUtility.java */
    /* renamed from: com.android.volley.toolbox.l$b */
    public static class b {

        /* renamed from: a */
        public final String f43795a;

        /* renamed from: b */
        public final VolleyError f43796b;

        public b(String str, VolleyError volleyError) {
            this.f43795a = str;
            this.f43796b = volleyError;
        }
    }

    /* renamed from: a */
    public static void m34988a(AbstractC38988i<?> abstractC38988i, b bVar) throws VolleyError {
        InterfaceC38992m retryPolicy = abstractC38988i.getRetryPolicy();
        int timeoutMs = abstractC38988i.getTimeoutMs();
        try {
            retryPolicy.mo116460b(bVar.f43796b);
            abstractC38988i.addMarker(String.format("%s-retry [timeout=%s]", bVar.f43795a, Integer.valueOf(timeoutMs)));
        } catch (VolleyError e14) {
            abstractC38988i.addMarker(String.format("%s-timeout-giveup [timeout=%s]", bVar.f43795a, Integer.valueOf(timeoutMs)));
            throw e14;
        }
    }

    /* renamed from: b */
    public static C38987h m34989b(AbstractC38988i<?> abstractC38988i, long j14, List<C38984e> list) {
        InterfaceC38980a.a cacheEntry = abstractC38988i.getCacheEntry();
        if (cacheEntry == null) {
            return new C38987h(304, (byte[]) null, true, j14, list);
        }
        return new C38987h(304, cacheEntry.f151049a, true, j14, C8657e.m34964a(list, cacheEntry));
    }

    /* renamed from: c */
    public static byte[] m34990c(InputStream inputStream, int i14, C8655c c8655c) throws Throwable {
        byte[] bArrM34934a;
        C8665m c8665m = new C8665m(c8655c, i14);
        try {
            bArrM34934a = c8655c.m34934a(1024);
            while (true) {
                try {
                    int i15 = inputStream.read(bArrM34934a);
                    if (i15 == -1) {
                        break;
                    }
                    c8665m.write(bArrM34934a, 0, i15);
                } catch (Throwable th4) {
                    th = th4;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                            C38993n.m116494e("Error occurred when closing InputStream", new Object[0]);
                        }
                    }
                    c8655c.m34935b(bArrM34934a);
                    c8665m.close();
                    throw th;
                }
            }
            byte[] byteArray = c8665m.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused2) {
                C38993n.m116494e("Error occurred when closing InputStream", new Object[0]);
            }
            c8655c.m34935b(bArrM34934a);
            c8665m.close();
            return byteArray;
        } catch (Throwable th5) {
            th = th5;
            bArrM34934a = null;
        }
    }

    /* renamed from: d */
    public static void m34991d(long j14, AbstractC38988i<?> abstractC38988i, byte[] bArr, int i14) {
        if (C38993n.f151113b || j14 > ScreenshotDetectorImpl.WAIT_TIME_TO_DETECT_SCREENSHOT_AGAIN) {
            C38993n.m116491b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", abstractC38988i, Long.valueOf(j14), bArr != null ? Integer.valueOf(bArr.length) : "null", Integer.valueOf(i14), Integer.valueOf(abstractC38988i.getRetryPolicy().mo116459a()));
        }
    }

    /* renamed from: e */
    public static b m34992e(AbstractC38988i<?> abstractC38988i, IOException iOException, long j14, C8658f c8658f, byte[] bArr) throws VolleyError {
        if (iOException instanceof SocketTimeoutException) {
            return new b("socket", new TimeoutError());
        }
        if (iOException instanceof MalformedURLException) {
            throw new RuntimeException("Bad URL " + abstractC38988i.getUrl(), iOException);
        }
        if (c8658f == null) {
            if (!abstractC38988i.shouldRetryConnectionErrors()) {
                throw new NoConnectionError(iOException);
            }
            return new b("connection", new NoConnectionError());
        }
        int iM34976d = c8658f.m34976d();
        C38993n.m116492c("Unexpected response code %d for %s", Integer.valueOf(iM34976d), abstractC38988i.getUrl());
        if (bArr == null) {
            return new b("network", new NetworkError());
        }
        C38987h c38987h = new C38987h(iM34976d, bArr, false, SystemClock.elapsedRealtime() - j14, c8658f.m34975c());
        if (iM34976d == 401 || iM34976d == 403) {
            return new b("auth", new AuthFailureError(c38987h));
        }
        if (iM34976d >= 400 && iM34976d <= 499) {
            throw new ClientError(c38987h);
        }
        if (iM34976d < 500 || iM34976d > 599 || !abstractC38988i.shouldRetryServerErrors()) {
            throw new ServerError(c38987h);
        }
        return new b("server", new ServerError(c38987h));
    }
}
