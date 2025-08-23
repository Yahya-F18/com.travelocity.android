package p370k4;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3948c;

/* compiled from: TypefaceEmojiSpan.java */
/* renamed from: k4.j */
/* loaded from: classes.dex */
public final class C38678j extends AbstractC38673e {

    /* renamed from: j */
    public static Paint f149589j;

    /* renamed from: i */
    public TextPaint f149590i;

    public C38678j(@NonNull C38677i c38677i) {
        super(c38677i);
    }

    @NonNull
    /* renamed from: e */
    public static Paint m115637e() {
        if (f149589j == null) {
            TextPaint textPaint = new TextPaint();
            f149589j = textPaint;
            textPaint.setColor(C3948c.m17954c().m17960e());
            f149589j.setStyle(Paint.Style.FILL);
        }
        return f149589j;
    }

    /* renamed from: c */
    public final TextPaint m115638c(CharSequence charSequence, int i14, int i15, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i14, i15, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f149590i;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f149590i = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    /* renamed from: d */
    public void m115639d(Canvas canvas, TextPaint textPaint, float f14, float f15, float f16, float f17) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f14, f16, f15, f17, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i14, int i15, float f14, int i16, int i17, int i18, @NonNull Paint paint) {
        TextPaint textPaintM115638c = m115638c(charSequence, i14, i15, paint);
        if (textPaintM115638c != null && textPaintM115638c.bgColor != 0) {
            m115639d(canvas, textPaintM115638c, f14, f14 + m115603b(), i16, i18);
        }
        Paint paint2 = textPaintM115638c;
        if (C3948c.m17954c().m17963l()) {
            canvas.drawRect(f14, i16, f14 + m115603b(), i18, m115637e());
        }
        C38677i c38677iM115602a = m115602a();
        float f15 = i17;
        if (paint2 == null) {
            paint2 = paint;
        }
        c38677iM115602a.m115624a(canvas, f14, f15, paint2);
    }
}
