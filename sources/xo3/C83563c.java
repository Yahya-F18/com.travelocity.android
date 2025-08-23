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
import vo3.C78152h;

/* compiled from: InstrHttpURLConnection.java */
/* renamed from: xo3.c */
/* loaded from: classes10.dex */
public final class C83563c extends HttpURLConnection {

    /* renamed from: a */
    public final C83565e f344541a;

    public C83563c(HttpURLConnection httpURLConnection, Timer timer, C78152h c78152h) {
        super(httpURLConnection.getURL());
        this.f344541a = new C83565e(httpURLConnection, timer, c78152h);
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f344541a.m263391a(str, str2);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        this.f344541a.m263393b();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        this.f344541a.m263395c();
    }

    public boolean equals(Object obj) {
        return this.f344541a.equals(obj);
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f344541a.m263396d();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f344541a.m263397e();
    }

    @Override // java.net.URLConnection
    public Object getContent() throws IOException {
        return this.f344541a.m263398f();
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        return this.f344541a.m263400h();
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.f344541a.m263401i();
    }

    @Override // java.net.URLConnection
    public long getContentLengthLong() {
        return this.f344541a.m263402j();
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return this.f344541a.m263403k();
    }

    @Override // java.net.URLConnection
    public long getDate() {
        return this.f344541a.m263404l();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f344541a.m263405m();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f344541a.m263406n();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f344541a.m263407o();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return this.f344541a.m263408p();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        return this.f344541a.m263409q();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i14) {
        return this.f344541a.m263410r(i14);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j14) {
        return this.f344541a.m263412t(str, j14);
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i14) {
        return this.f344541a.m263413u(str, i14);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i14) {
        return this.f344541a.m263414v(i14);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldLong(String str, long j14) {
        return this.f344541a.m263415w(str, j14);
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        return this.f344541a.m263416x();
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        return this.f344541a.m263417y();
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        return this.f344541a.m263418z();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f344541a.m263365A();
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        return this.f344541a.m263366B();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        return this.f344541a.m263367C();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() throws IOException {
        return this.f344541a.m263368D();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f344541a.m263369E();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f344541a.m263370F();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return this.f344541a.m263371G();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f344541a.m263372H(str);
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        return this.f344541a.m263373I();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        return this.f344541a.m263374J();
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f344541a.m263375K();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f344541a.m263376L();
    }

    public int hashCode() {
        return this.f344541a.hashCode();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z14) {
        this.f344541a.m263377M(z14);
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i14) {
        this.f344541a.m263378N(i14);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i14) {
        this.f344541a.m263379O(i14);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z14) {
        this.f344541a.m263380P(z14);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z14) {
        this.f344541a.m263381Q(z14);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z14) {
        this.f344541a.m263382R(z14);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i14) {
        this.f344541a.m263383S(i14);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j14) {
        this.f344541a.m263385U(j14);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z14) {
        this.f344541a.m263386V(z14);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i14) {
        this.f344541a.m263387W(i14);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        this.f344541a.m263388X(str);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f344541a.m263389Y(str, str2);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z14) {
        this.f344541a.m263390Z(z14);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f344541a.toString();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f344541a.m263394b0();
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) throws IOException {
        return this.f344541a.m263399g(clsArr);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return this.f344541a.m263411s(str);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j14) {
        this.f344541a.m263384T(j14);
    }
}
