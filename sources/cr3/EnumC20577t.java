package cr3;

import java.io.IOException;

/* compiled from: Protocol.java */
/* renamed from: cr3.t */
/* loaded from: classes11.dex */
public enum EnumC20577t {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");


    /* renamed from: d */
    public final String f70875d;

    EnumC20577t(String str) {
        this.f70875d = str;
    }

    /* renamed from: a */
    public static EnumC20577t m60275a(String str) throws IOException {
        EnumC20577t enumC20577t = HTTP_1_0;
        if (str.equals(enumC20577t.f70875d)) {
            return enumC20577t;
        }
        EnumC20577t enumC20577t2 = HTTP_1_1;
        if (str.equals(enumC20577t2.f70875d)) {
            return enumC20577t2;
        }
        EnumC20577t enumC20577t3 = HTTP_2;
        if (str.equals(enumC20577t3.f70875d)) {
            return enumC20577t3;
        }
        EnumC20577t enumC20577t4 = SPDY_3;
        if (str.equals(enumC20577t4.f70875d)) {
            return enumC20577t4;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f70875d;
    }
}
