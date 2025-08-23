package er3;

import okhttp3.internal.http2.Header;
import okio.ByteString;

/* compiled from: Header.java */
/* renamed from: er3.f */
/* loaded from: classes11.dex */
public final class C25560f {

    /* renamed from: d */
    public static final ByteString f92318d = ByteString.encodeUtf8(Header.RESPONSE_STATUS_UTF8);

    /* renamed from: e */
    public static final ByteString f92319e = ByteString.encodeUtf8(Header.TARGET_METHOD_UTF8);

    /* renamed from: f */
    public static final ByteString f92320f = ByteString.encodeUtf8(Header.TARGET_PATH_UTF8);

    /* renamed from: g */
    public static final ByteString f92321g = ByteString.encodeUtf8(Header.TARGET_SCHEME_UTF8);

    /* renamed from: h */
    public static final ByteString f92322h = ByteString.encodeUtf8(Header.TARGET_AUTHORITY_UTF8);

    /* renamed from: i */
    public static final ByteString f92323i = ByteString.encodeUtf8(":host");

    /* renamed from: j */
    public static final ByteString f92324j = ByteString.encodeUtf8(":version");

    /* renamed from: a */
    public final ByteString f92325a;

    /* renamed from: b */
    public final ByteString f92326b;

    /* renamed from: c */
    public final int f92327c;

    public C25560f(String str, String str2) {
        this(ByteString.encodeUtf8(str), ByteString.encodeUtf8(str2));
    }

    public boolean equals(Object obj) {
        if (obj instanceof C25560f) {
            C25560f c25560f = (C25560f) obj;
            if (this.f92325a.equals(c25560f.f92325a) && this.f92326b.equals(c25560f.f92326b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f92325a.hashCode()) * 31) + this.f92326b.hashCode();
    }

    public String toString() {
        return String.format("%s: %s", this.f92325a.utf8(), this.f92326b.utf8());
    }

    public C25560f(ByteString byteString, String str) {
        this(byteString, ByteString.encodeUtf8(str));
    }

    public C25560f(ByteString byteString, ByteString byteString2) {
        this.f92325a = byteString;
        this.f92326b = byteString2;
        this.f92327c = byteString.size() + 32 + byteString2.size();
    }
}
