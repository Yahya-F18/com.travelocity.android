package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* compiled from: StaticLayoutBuilderCompat.java */
/* renamed from: com.google.android.material.internal.i */
/* loaded from: classes10.dex */
public final class C18971i {

    /* renamed from: n */
    public static final int f62382n = 1;

    /* renamed from: a */
    public CharSequence f62383a;

    /* renamed from: b */
    public final TextPaint f62384b;

    /* renamed from: c */
    public final int f62385c;

    /* renamed from: e */
    public int f62387e;

    /* renamed from: l */
    public boolean f62394l;

    /* renamed from: d */
    public int f62386d = 0;

    /* renamed from: f */
    public Layout.Alignment f62388f = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: g */
    public int f62389g = Integer.MAX_VALUE;

    /* renamed from: h */
    public float f62390h = 0.0f;

    /* renamed from: i */
    public float f62391i = 1.0f;

    /* renamed from: j */
    public int f62392j = f62382n;

    /* renamed from: k */
    public boolean f62393k = true;

    /* renamed from: m */
    public TextUtils.TruncateAt f62395m = null;

    /* compiled from: StaticLayoutBuilderCompat.java */
    /* renamed from: com.google.android.material.internal.i$a */
    public static class a extends Exception {
    }

    public C18971i(CharSequence charSequence, TextPaint textPaint, int i14) {
        this.f62383a = charSequence;
        this.f62384b = textPaint;
        this.f62385c = i14;
        this.f62387e = charSequence.length();
    }

    @NonNull
    /* renamed from: b */
    public static C18971i m51080b(@NonNull CharSequence charSequence, @NonNull TextPaint textPaint, int i14) {
        return new C18971i(charSequence, textPaint, i14);
    }

    /* renamed from: a */
    public StaticLayout m51081a() throws a {
        if (this.f62383a == null) {
            this.f62383a = "";
        }
        int iMax = Math.max(0, this.f62385c);
        CharSequence charSequenceEllipsize = this.f62383a;
        if (this.f62389g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f62384b, iMax, this.f62395m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f62387e);
        this.f62387e = iMin;
        if (this.f62394l && this.f62389g == 1) {
            this.f62388f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f62386d, iMin, this.f62384b, iMax);
        builderObtain.setAlignment(this.f62388f);
        builderObtain.setIncludePad(this.f62393k);
        builderObtain.setTextDirection(this.f62394l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f62395m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f62389g);
        float f14 = this.f62390h;
        if (f14 != 0.0f || this.f62391i != 1.0f) {
            builderObtain.setLineSpacing(f14, this.f62391i);
        }
        if (this.f62389g > 1) {
            builderObtain.setHyphenationFrequency(this.f62392j);
        }
        return builderObtain.build();
    }

    @NonNull
    /* renamed from: c */
    public C18971i m51082c(@NonNull Layout.Alignment alignment) {
        this.f62388f = alignment;
        return this;
    }

    @NonNull
    /* renamed from: d */
    public C18971i m51083d(TextUtils.TruncateAt truncateAt) {
        this.f62395m = truncateAt;
        return this;
    }

    @NonNull
    /* renamed from: e */
    public C18971i m51084e(int i14) {
        this.f62392j = i14;
        return this;
    }

    @NonNull
    /* renamed from: f */
    public C18971i m51085f(boolean z14) {
        this.f62393k = z14;
        return this;
    }

    /* renamed from: g */
    public C18971i m51086g(boolean z14) {
        this.f62394l = z14;
        return this;
    }

    @NonNull
    /* renamed from: h */
    public C18971i m51087h(float f14, float f15) {
        this.f62390h = f14;
        this.f62391i = f15;
        return this;
    }

    @NonNull
    /* renamed from: i */
    public C18971i m51088i(int i14) {
        this.f62389g = i14;
        return this;
    }

    @NonNull
    /* renamed from: j */
    public C18971i m51089j(InterfaceC18972j interfaceC18972j) {
        return this;
    }
}
