package cr3;

import dr3.C23051j;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import okio.ByteString;

/* compiled from: CertificatePinner.java */
/* renamed from: cr3.f */
/* loaded from: classes11.dex */
public final class C20563f {

    /* renamed from: b */
    public static final C20563f f70685b = new b().m60119b();

    /* renamed from: a */
    public final Map<String, Set<ByteString>> f70686a;

    /* compiled from: CertificatePinner.java */
    /* renamed from: cr3.f$b */
    public static final class b {

        /* renamed from: a */
        public final Map<String, Set<ByteString>> f70687a = new LinkedHashMap();

        /* renamed from: b */
        public C20563f m60119b() {
            return new C20563f(this);
        }
    }

    /* renamed from: c */
    public static String m60114c(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha1/" + m60115d((X509Certificate) certificate).base64();
    }

    /* renamed from: d */
    public static ByteString m60115d(X509Certificate x509Certificate) {
        return C23051j.m67562q(ByteString.m181080of(x509Certificate.getPublicKey().getEncoded()));
    }

    /* renamed from: a */
    public void m60116a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        Set<ByteString> setM60117b = m60117b(str);
        if (setM60117b == null) {
            return;
        }
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (setM60117b.contains(m60115d((X509Certificate) list.get(i14)))) {
                return;
            }
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Certificate pinning failure!");
        sb4.append("\n  Peer certificate chain:");
        int size2 = list.size();
        for (int i15 = 0; i15 < size2; i15++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i15);
            sb4.append("\n    ");
            sb4.append(m60114c(x509Certificate));
            sb4.append(": ");
            sb4.append(x509Certificate.getSubjectDN().getName());
        }
        sb4.append("\n  Pinned certificates for ");
        sb4.append(str);
        sb4.append(":");
        for (ByteString byteString : setM60117b) {
            sb4.append("\n    sha1/");
            sb4.append(byteString.base64());
        }
        throw new SSLPeerUnverifiedException(sb4.toString());
    }

    /* renamed from: b */
    public Set<ByteString> m60117b(String str) {
        Set<ByteString> set;
        Set<ByteString> set2 = this.f70686a.get(str);
        int iIndexOf = str.indexOf(46);
        if (iIndexOf != str.lastIndexOf(46)) {
            set = this.f70686a.get("*." + str.substring(iIndexOf + 1));
        } else {
            set = null;
        }
        if (set2 == null && set == null) {
            return null;
        }
        if (set2 == null || set == null) {
            return set2 != null ? set2 : set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(set2);
        linkedHashSet.addAll(set);
        return linkedHashSet;
    }

    public C20563f(b bVar) {
        this.f70686a = C23051j.m67557l(bVar.f70687a);
    }
}
