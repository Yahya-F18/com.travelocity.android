package p369k3;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import p397l3.C42821d;

/* compiled from: PrecomputedTextCompat.java */
/* renamed from: k3.d */
/* loaded from: classes.dex */
public class C38635d implements Spannable {

    /* renamed from: f */
    public static final Object f149432f = new Object();

    /* renamed from: d */
    @NonNull
    public final Spannable f149433d;

    /* renamed from: e */
    public final PrecomputedText f149434e;

    /* compiled from: PrecomputedTextCompat.java */
    /* renamed from: k3.d$a */
    public static final class a {

        /* renamed from: a */
        @NonNull
        public final TextPaint f149435a;

        /* renamed from: b */
        public final TextDirectionHeuristic f149436b;

        /* renamed from: c */
        public final int f149437c;

        /* renamed from: d */
        public final int f149438d;

        /* renamed from: e */
        public final PrecomputedText.Params f149439e;

        public a(@NonNull PrecomputedText.Params params) {
            this.f149435a = params.getTextPaint();
            this.f149436b = params.getTextDirection();
            this.f149437c = params.getBreakStrategy();
            this.f149438d = params.getHyphenationFrequency();
            this.f149439e = params;
        }

        /* renamed from: a */
        public boolean m115546a(@NonNull a aVar) {
            if (this.f149437c == aVar.m115547b() && this.f149438d == aVar.m115548c() && this.f149435a.getTextSize() == aVar.m115550e().getTextSize() && this.f149435a.getTextScaleX() == aVar.m115550e().getTextScaleX() && this.f149435a.getTextSkewX() == aVar.m115550e().getTextSkewX() && this.f149435a.getLetterSpacing() == aVar.m115550e().getLetterSpacing() && TextUtils.equals(this.f149435a.getFontFeatureSettings(), aVar.m115550e().getFontFeatureSettings()) && this.f149435a.getFlags() == aVar.m115550e().getFlags() && this.f149435a.getTextLocales().equals(aVar.m115550e().getTextLocales())) {
                return this.f149435a.getTypeface() == null ? aVar.m115550e().getTypeface() == null : this.f149435a.getTypeface().equals(aVar.m115550e().getTypeface());
            }
            return false;
        }

        /* renamed from: b */
        public int m115547b() {
            return this.f149437c;
        }

        /* renamed from: c */
        public int m115548c() {
            return this.f149438d;
        }

        /* renamed from: d */
        public TextDirectionHeuristic m115549d() {
            return this.f149436b;
        }

        @NonNull
        /* renamed from: e */
        public TextPaint m115550e() {
            return this.f149435a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m115546a(aVar) && this.f149436b == aVar.m115549d();
        }

        public int hashCode() {
            return C42821d.m135046b(Float.valueOf(this.f149435a.getTextSize()), Float.valueOf(this.f149435a.getTextScaleX()), Float.valueOf(this.f149435a.getTextSkewX()), Float.valueOf(this.f149435a.getLetterSpacing()), Integer.valueOf(this.f149435a.getFlags()), this.f149435a.getTextLocales(), this.f149435a.getTypeface(), Boolean.valueOf(this.f149435a.isElegantTextHeight()), this.f149436b, Integer.valueOf(this.f149437c), Integer.valueOf(this.f149438d));
        }

        public String toString() {
            StringBuilder sb4 = new StringBuilder("{");
            sb4.append("textSize=" + this.f149435a.getTextSize());
            sb4.append(", textScaleX=" + this.f149435a.getTextScaleX());
            sb4.append(", textSkewX=" + this.f149435a.getTextSkewX());
            sb4.append(", letterSpacing=" + this.f149435a.getLetterSpacing());
            sb4.append(", elegantTextHeight=" + this.f149435a.isElegantTextHeight());
            sb4.append(", textLocale=" + this.f149435a.getTextLocales());
            sb4.append(", typeface=" + this.f149435a.getTypeface());
            sb4.append(", variationSettings=" + this.f149435a.getFontVariationSettings());
            sb4.append(", textDir=" + this.f149436b);
            sb4.append(", breakStrategy=" + this.f149437c);
            sb4.append(", hyphenationFrequency=" + this.f149438d);
            sb4.append("}");
            return sb4.toString();
        }
    }

    /* renamed from: a */
    public PrecomputedText m115545a() {
        Spannable spannable = this.f149433d;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i14) {
        return this.f149433d.charAt(i14);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f149433d.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f149433d.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f149433d.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i14, int i15, Class<T> cls) {
        return (T[]) this.f149434e.getSpans(i14, i15, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f149433d.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i14, int i15, Class cls) {
        return this.f149433d.nextSpanTransition(i14, i15, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        this.f149434e.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i14, int i15, int i16) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        this.f149434e.setSpan(obj, i14, i15, i16);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i14, int i15) {
        return this.f149433d.subSequence(i14, i15);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.f149433d.toString();
    }
}
