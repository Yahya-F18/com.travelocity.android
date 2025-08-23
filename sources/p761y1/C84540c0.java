package p761y1;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LayoutIntrinsics.android.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\n\u0010\u001eR\u0011\u0010!\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000e\u0010 R\u0011\u0010\"\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\f\u0010 ¨\u0006#"}, m122960d2 = {"Ly1/c0;", "", "", "charSequence", "Landroid/text/TextPaint;", "textPaint", "", "textDirectionHeuristic", "<init>", "(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/CharSequence;", "b", "Landroid/text/TextPaint;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "", "d", "F", "_maxIntrinsicWidth", "e", "_minIntrinsicWidth", "Landroid/text/BoringLayout$Metrics;", PhoneLaunchActivity.TAG, "Landroid/text/BoringLayout$Metrics;", "_boringMetrics", "", "g", "Z", "boringMetricsIsInit", "()Landroid/text/BoringLayout$Metrics;", "boringMetrics", "()F", "minIntrinsicWidth", "maxIntrinsicWidth", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y1.c0 */
/* loaded from: classes.dex */
public final class C84540c0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CharSequence charSequence;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TextPaint textPaint;

    /* renamed from: c, reason: from kotlin metadata */
    public final int textDirectionHeuristic;

    /* renamed from: d, reason: from kotlin metadata */
    public float _maxIntrinsicWidth = Float.NaN;

    /* renamed from: e, reason: from kotlin metadata */
    public float _minIntrinsicWidth = Float.NaN;

    /* renamed from: f, reason: from kotlin metadata */
    public BoringLayout.Metrics _boringMetrics;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean boringMetricsIsInit;

    public C84540c0(@NotNull CharSequence charSequence, @NotNull TextPaint textPaint, int i14) {
        this.charSequence = charSequence;
        this.textPaint = textPaint;
        this.textDirectionHeuristic = i14;
    }

    /* renamed from: a */
    public final BoringLayout.Metrics m266079a() {
        if (!this.boringMetricsIsInit) {
            this._boringMetrics = C84555k.f348278a.m266109c(this.charSequence, this.textPaint, C84586z0.m266238k(this.textDirectionHeuristic));
            this.boringMetricsIsInit = true;
        }
        return this._boringMetrics;
    }

    /* renamed from: b */
    public final float m266080b() {
        if (!Float.isNaN(this._maxIntrinsicWidth)) {
            return this._maxIntrinsicWidth;
        }
        BoringLayout.Metrics metricsM266079a = m266079a();
        float fCeil = metricsM266079a != null ? metricsM266079a.width : -1;
        if (fCeil < 0.0f) {
            CharSequence charSequence = this.charSequence;
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), this.textPaint));
        }
        if (C84544e0.m266087e(fCeil, this.charSequence, this.textPaint)) {
            fCeil += 0.5f;
        }
        this._maxIntrinsicWidth = fCeil;
        return fCeil;
    }

    /* renamed from: c */
    public final float m266081c() {
        if (!Float.isNaN(this._minIntrinsicWidth)) {
            return this._minIntrinsicWidth;
        }
        float fM266085c = C84544e0.m266085c(this.charSequence, this.textPaint);
        this._minIntrinsicWidth = fM266085c;
        return fM266085c;
    }
}
