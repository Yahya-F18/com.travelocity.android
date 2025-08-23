package xo3;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.util.List;
import java.util.Map;
import uo3.C76121a;
import vo3.C78152h;

/* compiled from: InstrURLConnectionBase.java */
/* renamed from: xo3.e */
/* loaded from: classes10.dex */
public class C83565e {

    /* renamed from: f */
    public static final C76121a f344544f = C76121a.m238306e();

    /* renamed from: a */
    public final HttpURLConnection f344545a;

    /* renamed from: b */
    public final C78152h f344546b;

    /* renamed from: c */
    public long f344547c = -1;

    /* renamed from: d */
    public long f344548d = -1;

    /* renamed from: e */
    public final Timer f344549e;

    public C83565e(HttpURLConnection httpURLConnection, Timer timer, C78152h c78152h) {
        this.f344545a = httpURLConnection;
        this.f344546b = c78152h;
        this.f344549e = timer;
        c78152h.m245507B(httpURLConnection.getURL().toString());
    }

    /* renamed from: A */
    public boolean m263365A() {
        return this.f344545a.getInstanceFollowRedirects();
    }

    /* renamed from: B */
    public long m263366B() {
        m263392a0();
        return this.f344545a.getLastModified();
    }

    /* renamed from: C */
    public OutputStream m263367C() throws IOException {
        try {
            OutputStream outputStream = this.f344545a.getOutputStream();
            return outputStream != null ? new C83562b(outputStream, this.f344546b, this.f344549e) : outputStream;
        } catch (IOException e14) {
            this.f344546b.m245524x(this.f344549e.m53718c());
            C83568h.m263423d(this.f344546b);
            throw e14;
        }
    }

    /* renamed from: D */
    public Permission m263368D() throws IOException {
        try {
            return this.f344545a.getPermission();
        } catch (IOException e14) {
            this.f344546b.m245524x(this.f344549e.m53718c());
            C83568h.m263423d(this.f344546b);
            throw e14;
        }
    }

    /* renamed from: E */
    public int m263369E() {
        return this.f344545a.getReadTimeout();
    }

    /* renamed from: F */
    public String m263370F() {
        return this.f344545a.getRequestMethod();
    }

    /* renamed from: G */
    public Map<String, List<String>> m263371G() {
        return this.f344545a.getRequestProperties();
    }

    /* renamed from: H */
    public String m263372H(String str) {
        return this.f344545a.getRequestProperty(str);
    }

    /* renamed from: I */
    public int m263373I() throws IOException {
        m263392a0();
        if (this.f344548d == -1) {
            long jM53718c = this.f344549e.m53718c();
            this.f344548d = jM53718c;
            this.f344546b.m245525z(jM53718c);
        }
        try {
            int responseCode = this.f344545a.getResponseCode();
            this.f344546b.m245516o(responseCode);
            return responseCode;
        } catch (IOException e14) {
            this.f344546b.m245524x(this.f344549e.m53718c());
            C83568h.m263423d(this.f344546b);
            throw e14;
        }
    }

    /* renamed from: J */
    public String m263374J() throws IOException {
        m263392a0();
        if (this.f344548d == -1) {
            long jM53718c = this.f344549e.m53718c();
            this.f344548d = jM53718c;
            this.f344546b.m245525z(jM53718c);
        }
        try {
            String responseMessage = this.f344545a.getResponseMessage();
            this.f344546b.m245516o(this.f344545a.getResponseCode());
            return responseMessage;
        } catch (IOException e14) {
            this.f344546b.m245524x(this.f344549e.m53718c());
            C83568h.m263423d(this.f344546b);
            throw e14;
        }
    }

    /* renamed from: K */
    public URL m263375K() {
        return this.f344545a.getURL();
    }

    /* renamed from: L */
    public boolean m263376L() {
        return this.f344545a.getUseCaches();
    }

    /* renamed from: M */
    public void m263377M(boolean z14) {
        this.f344545a.setAllowUserInteraction(z14);
    }

    /* renamed from: N */
    public void m263378N(int i14) {
        this.f344545a.setChunkedStreamingMode(i14);
    }

    /* renamed from: O */
    public void m263379O(int i14) {
        this.f344545a.setConnectTimeout(i14);
    }

    /* renamed from: P */
    public void m263380P(boolean z14) {
        this.f344545a.setDefaultUseCaches(z14);
    }

    /* renamed from: Q */
    public void m263381Q(boolean z14) {
        this.f344545a.setDoInput(z14);
    }

    /* renamed from: R */
    public void m263382R(boolean z14) {
        this.f344545a.setDoOutput(z14);
    }

    /* renamed from: S */
    public void m263383S(int i14) {
        this.f344545a.setFixedLengthStreamingMode(i14);
    }

    /* renamed from: T */
    public void m263384T(long j14) {
        this.f344545a.setFixedLengthStreamingMode(j14);
    }

    /* renamed from: U */
    public void m263385U(long j14) {
        this.f344545a.setIfModifiedSince(j14);
    }

    /* renamed from: V */
    public void m263386V(boolean z14) {
        this.f344545a.setInstanceFollowRedirects(z14);
    }

    /* renamed from: W */
    public void m263387W(int i14) {
        this.f344545a.setReadTimeout(i14);
    }

    /* renamed from: X */
    public void m263388X(String str) throws ProtocolException {
        this.f344545a.setRequestMethod(str);
    }

    /* renamed from: Y */
    public void m263389Y(String str, String str2) {
        if ("User-Agent".equalsIgnoreCase(str)) {
            this.f344546b.m245508C(str2);
        }
        this.f344545a.setRequestProperty(str, str2);
    }

    /* renamed from: Z */
    public void m263390Z(boolean z14) {
        this.f344545a.setUseCaches(z14);
    }

    /* renamed from: a */
    public void m263391a(String str, String str2) {
        this.f344545a.addRequestProperty(str, str2);
    }

    /* renamed from: a0 */
    public final void m263392a0() {
        if (this.f344547c == -1) {
            this.f344549e.m53721g();
            long jM53720e = this.f344549e.m53720e();
            this.f344547c = jM53720e;
            this.f344546b.m245520s(jM53720e);
        }
        String strM263370F = m263370F();
        if (strM263370F != null) {
            this.f344546b.m245515n(strM263370F);
        } else if (m263407o()) {
            this.f344546b.m245515n("POST");
        } else {
            this.f344546b.m245515n("GET");
        }
    }

    /* renamed from: b */
    public void m263393b() throws IOException {
        if (this.f344547c == -1) {
            this.f344549e.m53721g();
            long jM53720e = this.f344549e.m53720e();
            this.f344547c = jM53720e;
            this.f344546b.m245520s(jM53720e);
        }
        try {
            this.f344545a.connect();
        } catch (IOException e14) {
            this.f344546b.m245524x(this.f344549e.m53718c());
            C83568h.m263423d(this.f344546b);
            throw e14;
        }
    }

    /* renamed from: b0 */
    public boolean m263394b0() {
        return this.f344545a.usingProxy();
    }

    /* renamed from: c */
    public void m263395c() {
        this.f344546b.m245524x(this.f344549e.m53718c());
        this.f344546b.m245509b();
        this.f344545a.disconnect();
    }

    /* renamed from: d */
    public boolean m263396d() {
        return this.f344545a.getAllowUserInteraction();
    }

    /* renamed from: e */
    public int m263397e() {
        return this.f344545a.getConnectTimeout();
    }

    public boolean equals(Object obj) {
        return this.f344545a.equals(obj);
    }

    /* renamed from: f */
    public Object m263398f() throws IOException {
        m263392a0();
        this.f344546b.m245516o(this.f344545a.getResponseCode());
        try {
            Object content = this.f344545a.getContent();
            if (content instanceof InputStream) {
                this.f344546b.m245521t(this.f344545a.getContentType());
                return new C83561a((InputStream) content, this.f344546b, this.f344549e);
            }
            this.f344546b.m245521t(this.f344545a.getContentType());
            this.f344546b.m245522u(this.f344545a.getContentLength());
            this.f344546b.m245524x(this.f344549e.m53718c());
            this.f344546b.m245509b();
            return content;
        } catch (IOException e14) {
            this.f344546b.m245524x(this.f344549e.m53718c());
            C83568h.m263423d(this.f344546b);
            throw e14;
        }
    }

    /* renamed from: g */
    public Object m263399g(Class[] clsArr) throws IOException {
        m263392a0();
        this.f344546b.m245516o(this.f344545a.getResponseCode());
        try {
            Object content = this.f344545a.getContent(clsArr);
            if (content instanceof InputStream) {
                this.f344546b.m245521t(this.f344545a.getContentType());
                return new C83561a((InputStream) content, this.f344546b, this.f344549e);
            }
            this.f344546b.m245521t(this.f344545a.getContentType());
            this.f344546b.m245522u(this.f344545a.getContentLength());
            this.f344546b.m245524x(this.f344549e.m53718c());
            this.f344546b.m245509b();
            return content;
        } catch (IOException e14) {
            this.f344546b.m245524x(this.f344549e.m53718c());
            C83568h.m263423d(this.f344546b);
            throw e14;
        }
    }

    /* renamed from: h */
    public String m263400h() {
        m263392a0();
        return this.f344545a.getContentEncoding();
    }

    public int hashCode() {
        return this.f344545a.hashCode();
    }

    /* renamed from: i */
    public int m263401i() {
        m263392a0();
        return this.f344545a.getContentLength();
    }

    /* renamed from: j */
    public long m263402j() {
        m263392a0();
        return this.f344545a.getContentLengthLong();
    }

    /* renamed from: k */
    public String m263403k() {
        m263392a0();
        return this.f344545a.getContentType();
    }

    /* renamed from: l */
    public long m263404l() {
        m263392a0();
        return this.f344545a.getDate();
    }

    /* renamed from: m */
    public boolean m263405m() {
        return this.f344545a.getDefaultUseCaches();
    }

    /* renamed from: n */
    public boolean m263406n() {
        return this.f344545a.getDoInput();
    }

    /* renamed from: o */
    public boolean m263407o() {
        return this.f344545a.getDoOutput();
    }

    /* renamed from: p */
    public InputStream m263408p() {
        m263392a0();
        try {
            this.f344546b.m245516o(this.f344545a.getResponseCode());
        } catch (IOException unused) {
            f344544f.m238307a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = this.f344545a.getErrorStream();
        return errorStream != null ? new C83561a(errorStream, this.f344546b, this.f344549e) : errorStream;
    }

    /* renamed from: q */
    public long m263409q() {
        m263392a0();
        return this.f344545a.getExpiration();
    }

    /* renamed from: r */
    public String m263410r(int i14) {
        m263392a0();
        return this.f344545a.getHeaderField(i14);
    }

    /* renamed from: s */
    public String m263411s(String str) {
        m263392a0();
        return this.f344545a.getHeaderField(str);
    }

    /* renamed from: t */
    public long m263412t(String str, long j14) {
        m263392a0();
        return this.f344545a.getHeaderFieldDate(str, j14);
    }

    public String toString() {
        return this.f344545a.toString();
    }

    /* renamed from: u */
    public int m263413u(String str, int i14) {
        m263392a0();
        return this.f344545a.getHeaderFieldInt(str, i14);
    }

    /* renamed from: v */
    public String m263414v(int i14) {
        m263392a0();
        return this.f344545a.getHeaderFieldKey(i14);
    }

    /* renamed from: w */
    public long m263415w(String str, long j14) {
        m263392a0();
        return this.f344545a.getHeaderFieldLong(str, j14);
    }

    /* renamed from: x */
    public Map<String, List<String>> m263416x() {
        m263392a0();
        return this.f344545a.getHeaderFields();
    }

    /* renamed from: y */
    public long m263417y() {
        return this.f344545a.getIfModifiedSince();
    }

    /* renamed from: z */
    public InputStream m263418z() throws IOException {
        m263392a0();
        this.f344546b.m245516o(this.f344545a.getResponseCode());
        this.f344546b.m245521t(this.f344545a.getContentType());
        try {
            InputStream inputStream = this.f344545a.getInputStream();
            return inputStream != null ? new C83561a(inputStream, this.f344546b, this.f344549e) : inputStream;
        } catch (IOException e14) {
            this.f344546b.m245524x(this.f344549e.m53718c());
            C83568h.m263423d(this.f344546b);
            throw e14;
        }
    }
}
