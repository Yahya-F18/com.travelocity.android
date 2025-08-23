package cr3;

/* compiled from: TlsVersion.java */
/* renamed from: cr3.z */
/* loaded from: classes11.dex */
public enum EnumC20583z {
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");


    /* renamed from: d */
    public final String f70915d;

    EnumC20583z(String str) {
        this.f70915d = str;
    }

    /* renamed from: a */
    public static EnumC20583z m60360a(String str) {
        str.getClass();
        switch (str) {
            case "TLSv1.1":
                return TLS_1_1;
            case "TLSv1.2":
                return TLS_1_2;
            case "SSLv3":
                return SSL_3_0;
            case "TLSv1":
                return TLS_1_0;
            default:
                throw new IllegalArgumentException("Unexpected TLS version: " + str);
        }
    }
}
