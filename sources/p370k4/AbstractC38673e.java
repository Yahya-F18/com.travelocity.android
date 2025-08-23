package p370k4;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import p397l3.C42826i;

/* compiled from: EmojiSpan.java */
/* renamed from: k4.e */
/* loaded from: classes.dex */
public abstract class AbstractC38673e extends ReplacementSpan {

    /* renamed from: e */
    @NonNull
    public final C38677i f149573e;

    /* renamed from: d */
    public final Paint.FontMetricsInt f149572d = new Paint.FontMetricsInt();

    /* renamed from: f */
    public short f149574f = -1;

    /* renamed from: g */
    public short f149575g = -1;

    /* renamed from: h */
    public float f149576h = 1.0f;

    public AbstractC38673e(@NonNull C38677i c38677i) {
        C42826i.m135061h(c38677i, "rasterizer cannot be null");
        this.f149573e = c38677i;
    }

    @NonNull
    /* renamed from: a */
    public final C38677i m115602a() {
        return this.f149573e;
    }

    /* renamed from: b */
    public final int m115603b() {
        return this.f149574f;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i14, int i15, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f149572d);
        Paint.FontMetricsInt fontMetricsInt2 = this.f149572d;
        this.f149576h = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f149573e.m115628e();
        this.f149575g = (short) (this.f149573e.m115628e() * this.f149576h);
        short sM115632i = (short) (this.f149573e.m115632i() * this.f149576h);
        this.f149574f = sM115632i;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f149572d;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sM115632i;
    }
}
