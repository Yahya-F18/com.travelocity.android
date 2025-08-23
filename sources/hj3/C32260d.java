package hj3;

import bj3.AbstractC6655f;
import hj3.C32261e;
import java.io.IOException;

/* compiled from: DefaultIndenter.java */
/* renamed from: hj3.d */
/* loaded from: classes9.dex */
public class C32260d extends C32261e.c {

    /* renamed from: h */
    public static final String f121264h;

    /* renamed from: i */
    public static final C32260d f121265i;
    private static final long serialVersionUID = 1;

    /* renamed from: e */
    public final char[] f121266e;

    /* renamed from: f */
    public final int f121267f;

    /* renamed from: g */
    public final String f121268g;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
        } catch (Throwable unused) {
            property = "\n";
        }
        f121264h = property;
        f121265i = new C32260d("  ", property);
    }

    public C32260d(String str, String str2) {
        this.f121267f = str.length();
        this.f121266e = new char[str.length() * 16];
        int length = 0;
        for (int i14 = 0; i14 < 16; i14++) {
            str.getChars(0, str.length(), this.f121266e, length);
            length += str.length();
        }
        this.f121268g = str2;
    }

    @Override // hj3.C32261e.c, hj3.C32261e.b
    /* renamed from: a */
    public void mo95551a(AbstractC6655f abstractC6655f, int i14) throws IOException {
        abstractC6655f.mo4076g1(this.f121268g);
        if (i14 <= 0) {
            return;
        }
        int length = i14 * this.f121267f;
        while (true) {
            char[] cArr = this.f121266e;
            if (length <= cArr.length) {
                abstractC6655f.mo4078h1(cArr, 0, length);
                return;
            } else {
                abstractC6655f.mo4078h1(cArr, 0, cArr.length);
                length -= this.f121266e.length;
            }
        }
    }

    @Override // hj3.C32261e.c, hj3.C32261e.b
    public boolean isInline() {
        return false;
    }
}
