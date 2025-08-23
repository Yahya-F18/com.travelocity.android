package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import ap3.C5067k;
import bp3.C6850m;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import vo3.C78152h;
import xo3.C83563c;
import xo3.C83564d;
import xo3.C83568h;

/* loaded from: classes10.dex */
public class FirebasePerfUrlConnection {
    /* renamed from: a */
    public static Object m53694a(C6850m c6850m, C5067k c5067k, Timer timer) throws IOException {
        timer.m53721g();
        long jM53720e = timer.m53720e();
        C78152h c78152hM245503c = C78152h.m245503c(c5067k);
        try {
            URLConnection uRLConnectionM29493a = c6850m.m29493a();
            return uRLConnectionM29493a instanceof HttpsURLConnection ? new C83564d((HttpsURLConnection) uRLConnectionM29493a, timer, c78152hM245503c).getContent() : uRLConnectionM29493a instanceof HttpURLConnection ? new C83563c((HttpURLConnection) uRLConnectionM29493a, timer, c78152hM245503c).getContent() : uRLConnectionM29493a.getContent();
        } catch (IOException e14) {
            c78152hM245503c.m245520s(jM53720e);
            c78152hM245503c.m245524x(timer.m53718c());
            c78152hM245503c.m245507B(c6850m.toString());
            C83568h.m263423d(c78152hM245503c);
            throw e14;
        }
    }

    /* renamed from: b */
    public static Object m53695b(C6850m c6850m, Class[] clsArr, C5067k c5067k, Timer timer) throws IOException {
        timer.m53721g();
        long jM53720e = timer.m53720e();
        C78152h c78152hM245503c = C78152h.m245503c(c5067k);
        try {
            URLConnection uRLConnectionM29493a = c6850m.m29493a();
            return uRLConnectionM29493a instanceof HttpsURLConnection ? new C83564d((HttpsURLConnection) uRLConnectionM29493a, timer, c78152hM245503c).getContent(clsArr) : uRLConnectionM29493a instanceof HttpURLConnection ? new C83563c((HttpURLConnection) uRLConnectionM29493a, timer, c78152hM245503c).getContent(clsArr) : uRLConnectionM29493a.getContent(clsArr);
        } catch (IOException e14) {
            c78152hM245503c.m245520s(jM53720e);
            c78152hM245503c.m245524x(timer.m53718c());
            c78152hM245503c.m245507B(c6850m.toString());
            C83568h.m263423d(c78152hM245503c);
            throw e14;
        }
    }

    /* renamed from: c */
    public static InputStream m53696c(C6850m c6850m, C5067k c5067k, Timer timer) throws IOException {
        if (!C5067k.m23968k().m23985u()) {
            return c6850m.m29493a().getInputStream();
        }
        timer.m53721g();
        long jM53720e = timer.m53720e();
        C78152h c78152hM245503c = C78152h.m245503c(c5067k);
        try {
            URLConnection uRLConnectionM29493a = c6850m.m29493a();
            return uRLConnectionM29493a instanceof HttpsURLConnection ? new C83564d((HttpsURLConnection) uRLConnectionM29493a, timer, c78152hM245503c).getInputStream() : uRLConnectionM29493a instanceof HttpURLConnection ? new C83563c((HttpURLConnection) uRLConnectionM29493a, timer, c78152hM245503c).getInputStream() : uRLConnectionM29493a.getInputStream();
        } catch (IOException e14) {
            c78152hM245503c.m245520s(jM53720e);
            c78152hM245503c.m245524x(timer.m53718c());
            c78152hM245503c.m245507B(c6850m.toString());
            C83568h.m263423d(c78152hM245503c);
            throw e14;
        }
    }

    @Keep
    public static Object getContent(URL url) throws IOException {
        return m53694a(new C6850m(url), C5067k.m23968k(), new Timer());
    }

    @Keep
    public static Object instrument(Object obj) throws IOException {
        return obj instanceof HttpsURLConnection ? new C83564d((HttpsURLConnection) obj, new Timer(), C78152h.m245503c(C5067k.m23968k())) : obj instanceof HttpURLConnection ? new C83563c((HttpURLConnection) obj, new Timer(), C78152h.m245503c(C5067k.m23968k())) : obj;
    }

    @Keep
    public static InputStream openStream(URL url) throws IOException {
        return m53696c(new C6850m(url), C5067k.m23968k(), new Timer());
    }

    @Keep
    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        return m53695b(new C6850m(url), clsArr, C5067k.m23968k(), new Timer());
    }
}
