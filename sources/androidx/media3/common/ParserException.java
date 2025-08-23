package androidx.media3.common;

import java.io.IOException;

/* loaded from: classes.dex */
public class ParserException extends IOException {

    /* renamed from: d */
    public final boolean f22702d;

    /* renamed from: e */
    public final int f22703e;

    public ParserException(String str, Throwable th4, boolean z14, int i14) {
        super(str, th4);
        this.f22702d = z14;
        this.f22703e = i14;
    }

    /* renamed from: a */
    public static ParserException m18851a(String str, Throwable th4) {
        return new ParserException(str, th4, true, 1);
    }

    /* renamed from: b */
    public static ParserException m18852b(String str, Throwable th4) {
        return new ParserException(str, th4, true, 0);
    }

    /* renamed from: c */
    public static ParserException m18853c(String str, Throwable th4) {
        return new ParserException(str, th4, true, 4);
    }

    /* renamed from: d */
    public static ParserException m18854d(String str) {
        return new ParserException(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + "{contentIsMalformed=" + this.f22702d + ", dataType=" + this.f22703e + "}";
    }
}
