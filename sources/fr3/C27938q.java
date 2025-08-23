package fr3;

import com.squareup.okhttp.internal.http.RouteException;
import cr3.C20558a;
import cr3.C20567j;
import dr3.AbstractC23045d;
import dr3.C23050i;
import gr3.C30615b;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import okio.Sink;
import okio.Timeout;

/* compiled from: StreamAllocation.java */
/* renamed from: fr3.q */
/* loaded from: classes11.dex */
public final class C27938q {

    /* renamed from: a */
    public final C20558a f103471a;

    /* renamed from: b */
    public final C20567j f103472b;

    /* renamed from: c */
    public C27936o f103473c;

    /* renamed from: d */
    public C30615b f103474d;

    /* renamed from: e */
    public boolean f103475e;

    /* renamed from: f */
    public boolean f103476f;

    /* renamed from: g */
    public InterfaceC27931j f103477g;

    public C27938q(C20567j c20567j, C20558a c20558a) {
        this.f103472b = c20567j;
        this.f103471a = c20558a;
    }

    /* renamed from: a */
    public void m83236a(C30615b c30615b) {
        c30615b.f114414j.add(new WeakReference(this));
    }

    /* renamed from: b */
    public synchronized C30615b m83237b() {
        return this.f103474d;
    }

    /* renamed from: c */
    public void m83238c() {
        m83240e(true, false, true);
    }

    /* renamed from: d */
    public final void m83239d(IOException iOException) {
        synchronized (this.f103472b) {
            try {
                if (this.f103473c != null) {
                    C30615b c30615b = this.f103474d;
                    if (c30615b.f114411g == 0) {
                        this.f103473c.m83224a(c30615b.mo60123a(), iOException);
                    } else {
                        this.f103473c = null;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        m83238c();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m83240e(boolean r3, boolean r4, boolean r5) throws java.io.IOException {
        /*
            r2 = this;
            cr3.j r0 = r2.f103472b
            monitor-enter(r0)
            r1 = 0
            if (r5 == 0) goto Lb
            r2.f103477g = r1     // Catch: java.lang.Throwable -> L9
            goto Lb
        L9:
            r2 = move-exception
            goto L5d
        Lb:
            r5 = 1
            if (r4 == 0) goto L10
            r2.f103475e = r5     // Catch: java.lang.Throwable -> L9
        L10:
            gr3.b r4 = r2.f103474d     // Catch: java.lang.Throwable -> L9
            if (r4 == 0) goto L52
            if (r3 == 0) goto L18
            r4.f114415k = r5     // Catch: java.lang.Throwable -> L9
        L18:
            fr3.j r3 = r2.f103477g     // Catch: java.lang.Throwable -> L9
            if (r3 != 0) goto L52
            boolean r3 = r2.f103475e     // Catch: java.lang.Throwable -> L9
            if (r3 != 0) goto L24
            boolean r3 = r4.f114415k     // Catch: java.lang.Throwable -> L9
            if (r3 == 0) goto L52
        L24:
            r2.m83250o(r4)     // Catch: java.lang.Throwable -> L9
            gr3.b r3 = r2.f103474d     // Catch: java.lang.Throwable -> L9
            int r4 = r3.f114411g     // Catch: java.lang.Throwable -> L9
            if (r4 <= 0) goto L2f
            r2.f103473c = r1     // Catch: java.lang.Throwable -> L9
        L2f:
            java.util.List<java.lang.ref.Reference<fr3.q>> r3 = r3.f114414j     // Catch: java.lang.Throwable -> L9
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L9
            if (r3 == 0) goto L4e
            gr3.b r3 = r2.f103474d     // Catch: java.lang.Throwable -> L9
            long r4 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L9
            r3.f114416l = r4     // Catch: java.lang.Throwable -> L9
            dr3.d r3 = dr3.AbstractC23045d.f79886b     // Catch: java.lang.Throwable -> L9
            cr3.j r4 = r2.f103472b     // Catch: java.lang.Throwable -> L9
            gr3.b r5 = r2.f103474d     // Catch: java.lang.Throwable -> L9
            boolean r3 = r3.mo60270c(r4, r5)     // Catch: java.lang.Throwable -> L9
            if (r3 == 0) goto L4e
            gr3.b r3 = r2.f103474d     // Catch: java.lang.Throwable -> L9
            goto L4f
        L4e:
            r3 = r1
        L4f:
            r2.f103474d = r1     // Catch: java.lang.Throwable -> L9
            r1 = r3
        L52:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            if (r1 == 0) goto L5c
            java.net.Socket r2 = r1.m91429i()
            dr3.C23051j.m67549d(r2)
        L5c:
            return
        L5d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: fr3.C27938q.m83240e(boolean, boolean, boolean):void");
    }

    /* renamed from: f */
    public final C30615b m83241f(int i14, int i15, int i16, boolean z14) throws RouteException, IOException {
        synchronized (this.f103472b) {
            try {
                if (this.f103475e) {
                    throw new IllegalStateException("released");
                }
                if (this.f103477g != null) {
                    throw new IllegalStateException("stream != null");
                }
                if (this.f103476f) {
                    throw new IOException("Canceled");
                }
                C30615b c30615b = this.f103474d;
                if (c30615b != null && !c30615b.f114415k) {
                    return c30615b;
                }
                C30615b c30615bMo60271d = AbstractC23045d.f79886b.mo60271d(this.f103472b, this.f103471a, this);
                if (c30615bMo60271d != null) {
                    this.f103474d = c30615bMo60271d;
                    return c30615bMo60271d;
                }
                if (this.f103473c == null) {
                    this.f103473c = new C27936o(this.f103471a, m83251p());
                }
                C30615b c30615b2 = new C30615b(this.f103473c.m83229g());
                m83236a(c30615b2);
                synchronized (this.f103472b) {
                    AbstractC23045d.f79886b.mo60273f(this.f103472b, c30615b2);
                    this.f103474d = c30615b2;
                    if (this.f103476f) {
                        throw new IOException("Canceled");
                    }
                }
                c30615b2.m91423c(i14, i15, i16, this.f103471a.m60046c(), z14);
                m83251p().m67543a(c30615b2.mo60123a());
                return c30615b2;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: g */
    public final C30615b m83242g(int i14, int i15, int i16, boolean z14, boolean z15) throws RouteException, IOException {
        while (true) {
            C30615b c30615bM83241f = m83241f(i14, i15, i16, z14);
            synchronized (this.f103472b) {
                try {
                    if (c30615bM83241f.f114411g == 0) {
                        return c30615bM83241f;
                    }
                    if (c30615bM83241f.m91430j(z15)) {
                        return c30615bM83241f;
                    }
                    m83238c();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* renamed from: h */
    public final boolean m83243h(RouteException routeException) {
        IOException iOExceptionM59092c = routeException.m59092c();
        if (iOExceptionM59092c instanceof ProtocolException) {
            return false;
        }
        return iOExceptionM59092c instanceof InterruptedIOException ? iOExceptionM59092c instanceof SocketTimeoutException : (((iOExceptionM59092c instanceof SSLHandshakeException) && (iOExceptionM59092c.getCause() instanceof CertificateException)) || (iOExceptionM59092c instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    /* renamed from: i */
    public final boolean m83244i(IOException iOException) {
        return ((iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) ? false : true;
    }

    /* renamed from: j */
    public InterfaceC27931j m83245j(int i14, int i15, int i16, boolean z14, boolean z15) throws RouteException, IOException {
        InterfaceC27931j c27926e;
        try {
            C30615b c30615bM83242g = m83242g(i14, i15, i16, z14, z15);
            if (c30615bM83242g.f114410f != null) {
                c27926e = new C27927f(this, c30615bM83242g.f114410f);
            } else {
                c30615bM83242g.m91429i().setSoTimeout(i15);
                Timeout timeout = c30615bM83242g.f114412h.getTimeout();
                long j14 = i15;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                timeout.timeout(j14, timeUnit);
                c30615bM83242g.f114413i.getTimeout().timeout(i16, timeUnit);
                c27926e = new C27926e(this, c30615bM83242g.f114412h, c30615bM83242g.f114413i);
            }
            synchronized (this.f103472b) {
                c30615bM83242g.f114411g++;
                this.f103477g = c27926e;
            }
            return c27926e;
        } catch (IOException e14) {
            throw new RouteException(e14);
        }
    }

    /* renamed from: k */
    public void m83246k() {
        m83240e(true, false, false);
    }

    /* renamed from: l */
    public boolean m83247l(RouteException routeException) {
        if (this.f103474d != null) {
            m83239d(routeException.m59092c());
        }
        C27936o c27936o = this.f103473c;
        return (c27936o == null || c27936o.m83225c()) && m83243h(routeException);
    }

    /* renamed from: m */
    public boolean m83248m(IOException iOException, Sink sink) {
        C30615b c30615b = this.f103474d;
        if (c30615b != null) {
            int i14 = c30615b.f114411g;
            m83239d(iOException);
            if (i14 == 1) {
                return false;
            }
        }
        boolean z14 = sink == null || (sink instanceof C27935n);
        C27936o c27936o = this.f103473c;
        return (c27936o == null || c27936o.m83225c()) && m83244i(iOException) && z14;
    }

    /* renamed from: n */
    public void m83249n() {
        m83240e(false, true, false);
    }

    /* renamed from: o */
    public final void m83250o(C30615b c30615b) {
        int size = c30615b.f114414j.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (c30615b.f114414j.get(i14).get() == this) {
                c30615b.f114414j.remove(i14);
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: p */
    public final C23050i m83251p() {
        return AbstractC23045d.f79886b.mo60274g(this.f103472b);
    }

    /* renamed from: q */
    public void m83252q(InterfaceC27931j interfaceC27931j) throws IOException {
        synchronized (this.f103472b) {
            if (interfaceC27931j != null) {
                if (interfaceC27931j == this.f103477g) {
                }
            }
            throw new IllegalStateException("expected " + this.f103477g + " but was " + interfaceC27931j);
        }
        m83240e(false, false, true);
    }

    public String toString() {
        return this.f103471a.toString();
    }
}
