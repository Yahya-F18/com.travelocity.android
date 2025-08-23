package dr3;

import cr3.C20568k;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;

/* compiled from: ConnectionSpecSelector.java */
/* renamed from: dr3.a */
/* loaded from: classes11.dex */
public final class C23042a {

    /* renamed from: a */
    public final List<C20568k> f79839a;

    /* renamed from: b */
    public int f79840b = 0;

    /* renamed from: c */
    public boolean f79841c;

    /* renamed from: d */
    public boolean f79842d;

    public C23042a(List<C20568k> list) {
        this.f79839a = list;
    }

    /* renamed from: a */
    public C20568k m67465a(SSLSocket sSLSocket) throws IOException {
        C20568k c20568k;
        int i14 = this.f79840b;
        int size = this.f79839a.size();
        while (true) {
            if (i14 >= size) {
                c20568k = null;
                break;
            }
            c20568k = this.f79839a.get(i14);
            if (c20568k.m60137g(sSLSocket)) {
                this.f79840b = i14 + 1;
                break;
            }
            i14++;
        }
        if (c20568k != null) {
            this.f79841c = m67467c(sSLSocket);
            AbstractC23045d.f79886b.mo60269b(c20568k, sSLSocket, this.f79842d);
            return c20568k;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f79842d + ", modes=" + this.f79839a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    /* renamed from: b */
    public boolean m67466b(IOException iOException) {
        this.f79842d = true;
        if (!this.f79841c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z14 = iOException instanceof SSLHandshakeException;
        if ((z14 && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return z14 || (iOException instanceof SSLProtocolException);
    }

    /* renamed from: c */
    public final boolean m67467c(SSLSocket sSLSocket) {
        for (int i14 = this.f79840b; i14 < this.f79839a.size(); i14++) {
            if (this.f79839a.get(i14).m60137g(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
