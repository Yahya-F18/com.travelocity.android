package p370k4;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3951f;
import p398l4.C42951a;

/* compiled from: TypefaceEmojiRasterizer.java */
/* renamed from: k4.i */
/* loaded from: classes.dex */
public class C38677i {

    /* renamed from: d */
    public static final ThreadLocal<C42951a> f149585d = new ThreadLocal<>();

    /* renamed from: a */
    public final int f149586a;

    /* renamed from: b */
    @NonNull
    public final C3951f f149587b;

    /* renamed from: c */
    public volatile int f149588c = 0;

    public C38677i(@NonNull C3951f c3951f, int i14) {
        this.f149587b = c3951f;
        this.f149586a = i14;
    }

    /* renamed from: a */
    public void m115624a(@NonNull Canvas canvas, float f14, float f15, @NonNull Paint paint) {
        Typeface typefaceM18025g = this.f149587b.m18025g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceM18025g);
        canvas.drawText(this.f149587b.m18021c(), this.f149586a * 2, 2, f14, f15, paint);
        paint.setTypeface(typeface);
    }

    /* renamed from: b */
    public int m115625b(int i14) {
        return m115630g().m135495h(i14);
    }

    /* renamed from: c */
    public int m115626c() {
        return m115630g().m135496i();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    /* renamed from: d */
    public int m115627d() {
        return this.f149588c & 3;
    }

    /* renamed from: e */
    public int m115628e() {
        return m115630g().m135498k();
    }

    /* renamed from: f */
    public int m115629f() {
        return m115630g().m135499l();
    }

    /* renamed from: g */
    public final C42951a m115630g() {
        ThreadLocal<C42951a> threadLocal = f149585d;
        C42951a c42951a = threadLocal.get();
        if (c42951a == null) {
            c42951a = new C42951a();
            threadLocal.set(c42951a);
        }
        this.f149587b.m18022d().m135506j(c42951a, this.f149586a);
        return c42951a;
    }

    /* renamed from: h */
    public short m115631h() {
        return m115630g().m135500m();
    }

    /* renamed from: i */
    public int m115632i() {
        return m115630g().m135501n();
    }

    /* renamed from: j */
    public boolean m115633j() {
        return m115630g().m135497j();
    }

    /* renamed from: k */
    public boolean m115634k() {
        return (this.f149588c & 4) > 0;
    }

    /* renamed from: l */
    public void m115635l(boolean z14) {
        int iM115627d = m115627d();
        if (z14) {
            this.f149588c = iM115627d | 4;
        } else {
            this.f149588c = iM115627d;
        }
    }

    @SuppressLint({"KotlinPropertyAccess"})
    /* renamed from: m */
    public void m115636m(boolean z14) {
        int i14 = this.f149588c & 4;
        this.f149588c = z14 ? i14 | 2 : i14 | 1;
    }

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(super.toString());
        sb4.append(", id:");
        sb4.append(Integer.toHexString(m115629f()));
        sb4.append(", codepoints:");
        int iM115626c = m115626c();
        for (int i14 = 0; i14 < iM115626c; i14++) {
            sb4.append(Integer.toHexString(m115625b(i14)));
            sb4.append(" ");
        }
        return sb4.toString();
    }
}
