package bj3;

/* compiled from: JsonEncoding.java */
/* renamed from: bj3.d */
/* loaded from: classes9.dex */
public enum EnumC6653d {
    UTF8("UTF-8", false, 8),
    UTF16_BE("UTF-16BE", true, 16),
    UTF16_LE("UTF-16LE", false, 16),
    UTF32_BE("UTF-32BE", true, 32),
    UTF32_LE("UTF-32LE", false, 32);


    /* renamed from: d */
    public final String f34901d;

    /* renamed from: e */
    public final boolean f34902e;

    /* renamed from: f */
    public final int f34903f;

    EnumC6653d(String str, boolean z14, int i14) {
        this.f34901d = str;
        this.f34902e = z14;
        this.f34903f = i14;
    }

    /* renamed from: a */
    public int m28850a() {
        return this.f34903f;
    }

    /* renamed from: b */
    public String m28851b() {
        return this.f34901d;
    }

    /* renamed from: i */
    public boolean m28852i() {
        return this.f34902e;
    }
}
