package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3948c;
import p052c3.C7443d;

/* compiled from: DefaultGlyphChecker.java */
/* renamed from: androidx.emoji2.text.b */
/* loaded from: classes.dex */
public class C3947b implements C3948c.e {

    /* renamed from: b */
    public static final ThreadLocal<StringBuilder> f21888b = new ThreadLocal<>();

    /* renamed from: a */
    public final TextPaint f21889a;

    public C3947b() {
        TextPaint textPaint = new TextPaint();
        this.f21889a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    /* renamed from: b */
    public static StringBuilder m17950b() {
        ThreadLocal<StringBuilder> threadLocal = f21888b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return threadLocal.get();
    }

    @Override // androidx.emoji2.text.C3948c.e
    /* renamed from: a */
    public boolean mo17951a(@NonNull CharSequence charSequence, int i14, int i15, int i16) {
        StringBuilder sbM17950b = m17950b();
        sbM17950b.setLength(0);
        while (i14 < i15) {
            sbM17950b.append(charSequence.charAt(i14));
            i14++;
        }
        return C7443d.m31286a(this.f21889a, sbM17950b.toString());
    }
}
