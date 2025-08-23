package er3;

/* compiled from: HeadersMode.java */
/* renamed from: er3.g */
/* loaded from: classes11.dex */
public enum EnumC25561g {
    SPDY_SYN_STREAM,
    SPDY_REPLY,
    SPDY_HEADERS,
    HTTP_20_HEADERS;

    /* renamed from: a */
    public boolean m75943a() {
        return this == SPDY_HEADERS;
    }

    /* renamed from: b */
    public boolean m75944b() {
        return this == SPDY_REPLY;
    }

    /* renamed from: i */
    public boolean m75945i() {
        return this == SPDY_REPLY || this == SPDY_HEADERS;
    }

    /* renamed from: l */
    public boolean m75946l() {
        return this == SPDY_SYN_STREAM;
    }
}
