package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.InterfaceC8797d;
import com.bumptech.glide.load.model.GlideUrl;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import xe0.C82579c;
import xe0.C82583g;

/* compiled from: HttpUrlFetcher.java */
/* renamed from: com.bumptech.glide.load.data.j */
/* loaded from: classes17.dex */
public class C8803j implements InterfaceC8797d<InputStream> {

    /* renamed from: j */
    public static final b f44090j = new a();

    /* renamed from: d */
    public final GlideUrl f44091d;

    /* renamed from: e */
    public final int f44092e;

    /* renamed from: f */
    public final b f44093f;

    /* renamed from: g */
    public HttpURLConnection f44094g;

    /* renamed from: h */
    public InputStream f44095h;

    /* renamed from: i */
    public volatile boolean f44096i;

    /* compiled from: HttpUrlFetcher.java */
    /* renamed from: com.bumptech.glide.load.data.j$a */
    public static class a implements b {
        @Override // com.bumptech.glide.load.data.C8803j.b
        /* renamed from: a */
        public HttpURLConnection mo35284a(URL url) throws IOException {
            return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        }
    }

    /* compiled from: HttpUrlFetcher.java */
    /* renamed from: com.bumptech.glide.load.data.j$b */
    public interface b {
        /* renamed from: a */
        HttpURLConnection mo35284a(URL url) throws IOException;
    }

    public C8803j(GlideUrl glideUrl, int i14) {
        this(glideUrl, i14, f44090j);
    }

    /* renamed from: e */
    public static int m35278e(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e14) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e14);
            return -1;
        }
    }

    /* renamed from: g */
    public static boolean m35279g(int i14) {
        return i14 / 100 == 2;
    }

    /* renamed from: h */
    public static boolean m35280h(int i14) {
        return i14 / 100 == 3;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo35259a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    @NonNull
    /* renamed from: b */
    public EnumC8009a mo35264b() {
        return EnumC8009a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    /* renamed from: c */
    public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super InputStream> aVar) {
        long jM260862b = C82583g.m260862b();
        try {
            try {
                aVar.mo35270d(m35283i(this.f44091d.m35311h(), 0, null, this.f44091d.m35308e()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + C82583g.m260861a(jM260862b));
                }
            } catch (IOException e14) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e14);
                }
                aVar.mo35271e(e14);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + C82583g.m260861a(jM260862b));
                }
            }
        } catch (Throwable th4) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + C82583g.m260861a(jM260862b));
            }
            throw th4;
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    public void cancel() {
        this.f44096i = true;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d
    public void cleanup() throws IOException {
        InputStream inputStream = this.f44095h;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f44094g;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f44094g = null;
    }

    /* renamed from: d */
    public final HttpURLConnection m35281d(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionMo35284a = this.f44093f.mo35284a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionMo35284a.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionMo35284a.setConnectTimeout(this.f44092e);
            httpURLConnectionMo35284a.setReadTimeout(this.f44092e);
            httpURLConnectionMo35284a.setUseCaches(false);
            httpURLConnectionMo35284a.setDoInput(true);
            httpURLConnectionMo35284a.setInstanceFollowRedirects(false);
            return httpURLConnectionMo35284a;
        } catch (IOException e14) {
            throw new HttpException("URL.openConnection threw", 0, e14);
        }
    }

    /* renamed from: f */
    public final InputStream m35282f(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f44095h = C82579c.m260853b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f44095h = httpURLConnection.getInputStream();
            }
            return this.f44095h;
        } catch (IOException e14) {
            throw new HttpException("Failed to obtain InputStream", m35278e(httpURLConnection), e14);
        }
    }

    /* renamed from: i */
    public final InputStream m35283i(URL url, int i14, URL url2, Map<String, String> map) throws IOException {
        if (i14 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionM35281d = m35281d(url, map);
        this.f44094g = httpURLConnectionM35281d;
        try {
            httpURLConnectionM35281d.connect();
            this.f44095h = this.f44094g.getInputStream();
            if (this.f44096i) {
                return null;
            }
            int iM35278e = m35278e(this.f44094g);
            if (m35279g(iM35278e)) {
                return m35282f(this.f44094g);
            }
            if (!m35280h(iM35278e)) {
                if (iM35278e == -1) {
                    throw new HttpException(iM35278e);
                }
                try {
                    throw new HttpException(this.f44094g.getResponseMessage(), iM35278e);
                } catch (IOException e14) {
                    throw new HttpException("Failed to get a response message", iM35278e, e14);
                }
            }
            String headerField = this.f44094g.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iM35278e);
            }
            try {
                URL url3 = new URL(url, headerField);
                cleanup();
                return m35283i(url3, i14 + 1, url, map);
            } catch (MalformedURLException e15) {
                throw new HttpException("Bad redirect url: " + headerField, iM35278e, e15);
            }
        } catch (IOException e16) {
            throw new HttpException("Failed to connect or obtain data", m35278e(this.f44094g), e16);
        }
    }

    public C8803j(GlideUrl glideUrl, int i14, b bVar) {
        this.f44091d = glideUrl;
        this.f44092e = i14;
        this.f44093f = bVar;
    }
}
