package p276h2;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3184i2;
import androidx.compose.p019ui.graphics.C3201n;
import androidx.compose.p019ui.graphics.InterfaceC3199m1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p226f1.AbstractC26245g;
import p226f1.C26248j;
import p226f1.Stroke;

/* compiled from: DrawStyleSpan.android.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"Lh2/a;", "Landroid/text/style/CharacterStyle;", "Landroid/text/style/UpdateAppearance;", "Lf1/g;", "drawStyle", "<init>", "(Lf1/g;)V", "Landroid/text/TextPaint;", "textPaint", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "Landroidx/compose/ui/graphics/i2;", "Landroid/graphics/Paint$Join;", "b", "(I)Landroid/graphics/Paint$Join;", "Landroidx/compose/ui/graphics/h2;", "Landroid/graphics/Paint$Cap;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroid/graphics/Paint$Cap;", "d", "Lf1/g;", "getDrawStyle", "()Lf1/g;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h2.a */
/* loaded from: classes.dex */
public final class C31238a extends CharacterStyle implements UpdateAppearance {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC26245g drawStyle;

    public C31238a(@NotNull AbstractC26245g abstractC26245g) {
        this.drawStyle = abstractC26245g;
    }

    /* renamed from: a */
    public final Paint.Cap m93140a(int i14) {
        C3180h2.Companion companion = C3180h2.INSTANCE;
        return C3180h2.m13356e(i14, companion.m13359a()) ? Paint.Cap.BUTT : C3180h2.m13356e(i14, companion.m13360b()) ? Paint.Cap.ROUND : C3180h2.m13356e(i14, companion.m13361c()) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    /* renamed from: b */
    public final Paint.Join m93141b(int i14) {
        C3184i2.Companion companion = C3184i2.INSTANCE;
        return C3184i2.m13384e(i14, companion.m13388b()) ? Paint.Join.MITER : C3184i2.m13384e(i14, companion.m13389c()) ? Paint.Join.ROUND : C3184i2.m13384e(i14, companion.m13387a()) ? Paint.Join.BEVEL : Paint.Join.MITER;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            AbstractC26245g abstractC26245g = this.drawStyle;
            if (Intrinsics.m123810e(abstractC26245g, C26248j.f95199a)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (abstractC26245g instanceof Stroke) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((Stroke) this.drawStyle).getWidth());
                textPaint.setStrokeMiter(((Stroke) this.drawStyle).getMiter());
                textPaint.setStrokeJoin(m93141b(((Stroke) this.drawStyle).getJoin()));
                textPaint.setStrokeCap(m93140a(((Stroke) this.drawStyle).getCap()));
                InterfaceC3199m1 pathEffect = ((Stroke) this.drawStyle).getPathEffect();
                textPaint.setPathEffect(pathEffect != null ? C3201n.m13497b(pathEffect) : null);
            }
        }
    }
}
