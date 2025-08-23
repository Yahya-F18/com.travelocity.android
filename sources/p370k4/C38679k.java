package p370k4;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import java.util.stream.IntStream;
import p369k3.C38635d;

/* compiled from: UnprecomputeTextOnModificationSpannable.java */
/* renamed from: k4.k */
/* loaded from: classes.dex */
public class C38679k implements Spannable {

    /* renamed from: d */
    public boolean f149591d = false;

    /* renamed from: e */
    @NonNull
    public Spannable f149592e;

    /* compiled from: UnprecomputeTextOnModificationSpannable.java */
    /* renamed from: k4.k$a */
    public static class a {
        /* renamed from: a */
        public static IntStream m115643a(CharSequence charSequence) {
            return charSequence.chars();
        }

        /* renamed from: b */
        public static IntStream m115644b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    /* compiled from: UnprecomputeTextOnModificationSpannable.java */
    /* renamed from: k4.k$b */
    public static class b {
        /* renamed from: a */
        public boolean mo115645a(CharSequence charSequence) {
            throw null;
        }
    }

    /* compiled from: UnprecomputeTextOnModificationSpannable.java */
    /* renamed from: k4.k$c */
    public static class c extends b {
        @Override // p370k4.C38679k.b
        /* renamed from: a */
        public boolean mo115645a(CharSequence charSequence) {
            return (charSequence instanceof PrecomputedText) || (charSequence instanceof C38635d);
        }
    }

    public C38679k(@NonNull Spannable spannable) {
        this.f149592e = spannable;
    }

    /* renamed from: c */
    public static b m115640c() {
        return new c();
    }

    /* renamed from: a */
    public final void m115641a() {
        Spannable spannable = this.f149592e;
        if (!this.f149591d && m115640c().mo115645a(spannable)) {
            this.f149592e = new SpannableString(spannable);
        }
        this.f149591d = true;
    }

    /* renamed from: b */
    public Spannable m115642b() {
        return this.f149592e;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i14) {
        return this.f149592e.charAt(i14);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public IntStream chars() {
        return a.m115643a(this.f149592e);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public IntStream codePoints() {
        return a.m115644b(this.f149592e);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f149592e.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f149592e.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f149592e.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i14, int i15, Class<T> cls) {
        return (T[]) this.f149592e.getSpans(i14, i15, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f149592e.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i14, int i15, Class cls) {
        return this.f149592e.nextSpanTransition(i14, i15, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        m115641a();
        this.f149592e.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i14, int i15, int i16) {
        m115641a();
        this.f149592e.setSpan(obj, i14, i15, i16);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public CharSequence subSequence(int i14, int i15) {
        return this.f149592e.subSequence(i14, i15);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.f149592e.toString();
    }

    public C38679k(@NonNull CharSequence charSequence) {
        this.f149592e = new SpannableString(charSequence);
    }
}
