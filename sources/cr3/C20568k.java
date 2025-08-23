package cr3;

import dr3.C23051j;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: ConnectionSpec.java */
/* renamed from: cr3.k */
/* loaded from: classes11.dex */
public final class C20568k {

    /* renamed from: e */
    public static final EnumC20565h[] f70796e;

    /* renamed from: f */
    public static final C20568k f70797f;

    /* renamed from: g */
    public static final C20568k f70798g;

    /* renamed from: h */
    public static final C20568k f70799h;

    /* renamed from: a */
    public final boolean f70800a;

    /* renamed from: b */
    public final boolean f70801b;

    /* renamed from: c */
    public final String[] f70802c;

    /* renamed from: d */
    public final String[] f70803d;

    static {
        EnumC20565h[] enumC20565hArr = {EnumC20565h.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, EnumC20565h.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, EnumC20565h.TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, EnumC20565h.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, EnumC20565h.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, EnumC20565h.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, EnumC20565h.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, EnumC20565h.TLS_DHE_RSA_WITH_AES_128_CBC_SHA, EnumC20565h.TLS_DHE_RSA_WITH_AES_256_CBC_SHA, EnumC20565h.TLS_RSA_WITH_AES_128_GCM_SHA256, EnumC20565h.TLS_RSA_WITH_AES_128_CBC_SHA, EnumC20565h.TLS_RSA_WITH_AES_256_CBC_SHA, EnumC20565h.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        f70796e = enumC20565hArr;
        b bVarM60146f = new b(true).m60146f(enumC20565hArr);
        EnumC20583z enumC20583z = EnumC20583z.TLS_1_2;
        EnumC20583z enumC20583z2 = EnumC20583z.TLS_1_1;
        EnumC20583z enumC20583z3 = EnumC20583z.TLS_1_0;
        C20568k c20568kM60145e = bVarM60146f.m60149i(enumC20583z, enumC20583z2, enumC20583z3).m60148h(true).m60145e();
        f70797f = c20568kM60145e;
        f70798g = new b(c20568kM60145e).m60149i(enumC20583z3).m60148h(true).m60145e();
        f70799h = new b(false).m60145e();
    }

    /* renamed from: h */
    public static boolean m60134h(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                if (C23051j.m67551f(strArr2, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: e */
    public void m60135e(SSLSocket sSLSocket, boolean z14) {
        C20568k c20568kM60138i = m60138i(sSLSocket, z14);
        String[] strArr = c20568kM60138i.f70803d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = c20568kM60138i.f70802c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C20568k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C20568k c20568k = (C20568k) obj;
        boolean z14 = this.f70800a;
        if (z14 != c20568k.f70800a) {
            return false;
        }
        return !z14 || (Arrays.equals(this.f70802c, c20568k.f70802c) && Arrays.equals(this.f70803d, c20568k.f70803d) && this.f70801b == c20568k.f70801b);
    }

    /* renamed from: f */
    public List<EnumC20565h> m60136f() {
        String[] strArr = this.f70802c;
        if (strArr == null) {
            return null;
        }
        EnumC20565h[] enumC20565hArr = new EnumC20565h[strArr.length];
        int i14 = 0;
        while (true) {
            String[] strArr2 = this.f70802c;
            if (i14 >= strArr2.length) {
                return C23051j.m67556k(enumC20565hArr);
            }
            enumC20565hArr[i14] = EnumC20565h.m60122a(strArr2[i14]);
            i14++;
        }
    }

    /* renamed from: g */
    public boolean m60137g(SSLSocket sSLSocket) {
        if (!this.f70800a) {
            return false;
        }
        String[] strArr = this.f70803d;
        if (strArr != null && !m60134h(strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f70802c;
        return strArr2 == null || m60134h(strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public int hashCode() {
        if (this.f70800a) {
            return ((((527 + Arrays.hashCode(this.f70802c)) * 31) + Arrays.hashCode(this.f70803d)) * 31) + (!this.f70801b ? 1 : 0);
        }
        return 17;
    }

    /* renamed from: i */
    public final C20568k m60138i(SSLSocket sSLSocket, boolean z14) {
        String[] strArr = this.f70802c;
        String[] enabledCipherSuites = strArr != null ? (String[]) C23051j.m67559n(String.class, strArr, sSLSocket.getEnabledCipherSuites()) : sSLSocket.getEnabledCipherSuites();
        String[] strArr2 = this.f70803d;
        String[] enabledProtocols = strArr2 != null ? (String[]) C23051j.m67559n(String.class, strArr2, sSLSocket.getEnabledProtocols()) : sSLSocket.getEnabledProtocols();
        if (z14 && C23051j.m67551f(sSLSocket.getSupportedCipherSuites(), "TLS_FALLBACK_SCSV")) {
            enabledCipherSuites = C23051j.m67550e(enabledCipherSuites, "TLS_FALLBACK_SCSV");
        }
        return new b(this).m60147g(enabledCipherSuites).m60150j(enabledProtocols).m60145e();
    }

    /* renamed from: j */
    public boolean m60139j() {
        return this.f70801b;
    }

    /* renamed from: k */
    public List<EnumC20583z> m60140k() {
        String[] strArr = this.f70803d;
        if (strArr == null) {
            return null;
        }
        EnumC20583z[] enumC20583zArr = new EnumC20583z[strArr.length];
        int i14 = 0;
        while (true) {
            String[] strArr2 = this.f70803d;
            if (i14 >= strArr2.length) {
                return C23051j.m67556k(enumC20583zArr);
            }
            enumC20583zArr[i14] = EnumC20583z.m60360a(strArr2[i14]);
            i14++;
        }
    }

    public String toString() {
        if (!this.f70800a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + (this.f70802c != null ? m60136f().toString() : "[all enabled]") + ", tlsVersions=" + (this.f70803d != null ? m60140k().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.f70801b + ")";
    }

    /* compiled from: ConnectionSpec.java */
    /* renamed from: cr3.k$b */
    public static final class b {

        /* renamed from: a */
        public boolean f70804a;

        /* renamed from: b */
        public String[] f70805b;

        /* renamed from: c */
        public String[] f70806c;

        /* renamed from: d */
        public boolean f70807d;

        public b(boolean z14) {
            this.f70804a = z14;
        }

        /* renamed from: e */
        public C20568k m60145e() {
            return new C20568k(this);
        }

        /* renamed from: f */
        public b m60146f(EnumC20565h... enumC20565hArr) {
            if (!this.f70804a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[enumC20565hArr.length];
            for (int i14 = 0; i14 < enumC20565hArr.length; i14++) {
                strArr[i14] = enumC20565hArr[i14].f70787d;
            }
            return m60147g(strArr);
        }

        /* renamed from: g */
        public b m60147g(String... strArr) {
            if (!this.f70804a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f70805b = (String[]) strArr.clone();
            return this;
        }

        /* renamed from: h */
        public b m60148h(boolean z14) {
            if (!this.f70804a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.f70807d = z14;
            return this;
        }

        /* renamed from: i */
        public b m60149i(EnumC20583z... enumC20583zArr) {
            if (!this.f70804a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[enumC20583zArr.length];
            for (int i14 = 0; i14 < enumC20583zArr.length; i14++) {
                strArr[i14] = enumC20583zArr[i14].f70915d;
            }
            return m60150j(strArr);
        }

        /* renamed from: j */
        public b m60150j(String... strArr) {
            if (!this.f70804a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f70806c = (String[]) strArr.clone();
            return this;
        }

        public b(C20568k c20568k) {
            this.f70804a = c20568k.f70800a;
            this.f70805b = c20568k.f70802c;
            this.f70806c = c20568k.f70803d;
            this.f70807d = c20568k.f70801b;
        }
    }

    public C20568k(b bVar) {
        this.f70800a = bVar.f70804a;
        this.f70802c = bVar.f70805b;
        this.f70803d = bVar.f70806c;
        this.f70801b = bVar.f70807d;
    }
}
