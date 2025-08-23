package com.squareup.picasso;

import android.content.Context;
import android.net.Uri;
import android.net.http.HttpResponseCache;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.squareup.picasso.Downloader;
import io.ably.lib.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* compiled from: UrlConnectionDownloader.java */
/* renamed from: com.squareup.picasso.d0 */
/* loaded from: classes11.dex */
public class C20367d0 implements Downloader {

    /* renamed from: b */
    public static volatile Object f69783b;

    /* renamed from: c */
    public static final Object f69784c = new Object();

    /* renamed from: d */
    public static final ThreadLocal<StringBuilder> f69785d = new a();

    /* renamed from: a */
    public final Context f69786a;

    /* compiled from: UrlConnectionDownloader.java */
    /* renamed from: com.squareup.picasso.d0$a */
    public static class a extends ThreadLocal<StringBuilder> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    }

    /* compiled from: UrlConnectionDownloader.java */
    /* renamed from: com.squareup.picasso.d0$b */
    public static class b {
        /* renamed from: a */
        public static Object m59173a(Context context) throws IOException {
            File fileM59180g = C20369e0.m59180g(context);
            HttpResponseCache installed = HttpResponseCache.getInstalled();
            return installed == null ? HttpResponseCache.install(fileM59180g, C20369e0.m59174a(fileM59180g)) : installed;
        }
    }

    public C20367d0(Context context) {
        this.f69786a = context.getApplicationContext();
    }

    /* renamed from: b */
    public static void m59170b(Context context) {
        if (f69783b == null) {
            try {
                synchronized (f69784c) {
                    try {
                        if (f69783b == null) {
                            f69783b = b.m59173a(context);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.squareup.picasso.Downloader
    /* renamed from: a */
    public Downloader.C20359a mo59118a(Uri uri, int i14) throws IOException {
        String string;
        m59170b(this.f69786a);
        HttpURLConnection httpURLConnectionM59171c = m59171c(uri);
        httpURLConnectionM59171c.setUseCaches(true);
        if (i14 != 0) {
            if (EnumC20380p.m59218a(i14)) {
                string = "only-if-cached,max-age=2147483647";
            } else {
                StringBuilder sb4 = f69785d.get();
                sb4.setLength(0);
                if (!EnumC20380p.m59219b(i14)) {
                    sb4.append("no-cache");
                }
                if (!EnumC20380p.m59220i(i14)) {
                    if (sb4.length() > 0) {
                        sb4.append(',');
                    }
                    sb4.append("no-store");
                }
                string = sb4.toString();
            }
            httpURLConnectionM59171c.setRequestProperty("Cache-Control", string);
        }
        int responseCode = httpURLConnectionM59171c.getResponseCode();
        if (responseCode < 300) {
            return new Downloader.C20359a(httpURLConnectionM59171c.getInputStream(), C20369e0.m59197x(httpURLConnectionM59171c.getHeaderField("X-Android-Response-Source")), httpURLConnectionM59171c.getHeaderFieldInt(HttpConstants.Headers.CONTENT_LENGTH, -1));
        }
        httpURLConnectionM59171c.disconnect();
        throw new Downloader.ResponseException(responseCode + " " + httpURLConnectionM59171c.getResponseMessage(), i14, responseCode);
    }

    /* renamed from: c */
    public HttpURLConnection m59171c(Uri uri) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(uri.toString()).openConnection()));
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(20000);
        return httpURLConnection;
    }
}
