package cr3;

import dr3.C23051j;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* compiled from: Handshake.java */
/* renamed from: cr3.o */
/* loaded from: classes11.dex */
public final class C20572o {

    /* renamed from: a */
    public final String f70814a;

    /* renamed from: b */
    public final List<Certificate> f70815b;

    /* renamed from: c */
    public final List<Certificate> f70816c;

    public C20572o(String str, List<Certificate> list, List<Certificate> list2) {
        this.f70814a = str;
        this.f70815b = list;
        this.f70816c = list2;
    }

    /* renamed from: b */
    public static C20572o m60154b(String str, List<Certificate> list, List<Certificate> list2) {
        if (str != null) {
            return new C20572o(str, C23051j.m67555j(list), C23051j.m67555j(list2));
        }
        throw new IllegalArgumentException("cipherSuite == null");
    }

    /* renamed from: c */
    public static C20572o m60155c(SSLSession sSLSession) throws SSLPeerUnverifiedException {
        Certificate[] peerCertificates;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        List listM67556k = peerCertificates != null ? C23051j.m67556k(peerCertificates) : Collections.EMPTY_LIST;
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new C20572o(cipherSuite, listM67556k, localCertificates != null ? C23051j.m67556k(localCertificates) : Collections.EMPTY_LIST);
    }

    /* renamed from: a */
    public String m60156a() {
        return this.f70814a;
    }

    /* renamed from: d */
    public List<Certificate> m60157d() {
        return this.f70816c;
    }

    /* renamed from: e */
    public List<Certificate> m60158e() {
        return this.f70815b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C20572o)) {
            return false;
        }
        C20572o c20572o = (C20572o) obj;
        return this.f70814a.equals(c20572o.f70814a) && this.f70815b.equals(c20572o.f70815b) && this.f70816c.equals(c20572o.f70816c);
    }

    public int hashCode() {
        return ((((527 + this.f70814a.hashCode()) * 31) + this.f70815b.hashCode()) * 31) + this.f70816c.hashCode();
    }
}
