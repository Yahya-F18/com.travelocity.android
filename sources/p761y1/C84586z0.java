package p761y1;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p004a2.C0122h;

/* compiled from: TextLayout.android.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001d\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 \"\u0014\u0010$\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"", "textDirectionHeuristic", "Landroid/text/TextDirectionHeuristic;", "k", "(I)Landroid/text/TextDirectionHeuristic;", "topPadding", "bottomPadding", "Ly1/a1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)J", "Ly1/x0;", "l", "(Ly1/x0;)J", "", "La2/h;", "i", "([La2/h;)J", "Landroid/text/TextPaint;", "textPaint", "frameworkTextDir", "lineHeightSpans", "Landroid/graphics/Paint$FontMetricsInt;", "h", "(Ly1/x0;Landroid/text/TextPaint;Landroid/text/TextDirectionHeuristic;[La2/h;)Landroid/graphics/Paint$FontMetricsInt;", "j", "(Ly1/x0;)[La2/h;", "Landroid/text/Layout;", "lineIndex", "", "m", "(Landroid/text/Layout;I)Z", "Ly1/w0;", "Ly1/w0;", "SharedTextAndroidCanvas", "b", "J", "ZeroVerticalPadding", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y1.z0 */
/* loaded from: classes.dex */
public final class C84586z0 {

    /* renamed from: a */
    @NotNull
    public static final C84580w0 f348344a = new C84580w0();

    /* renamed from: b */
    public static final long f348345b = m266228a(0, 0);

    /* renamed from: a */
    public static final long m266228a(int i14, int i15) {
        return C84536a1.m266060a((i15 & 4294967295L) | (i14 << 32));
    }

    /* renamed from: h */
    public static final Paint.FontMetricsInt m266235h(C84582x0 c84582x0, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, C0122h[] c0122hArr) {
        int iM266200m = c84582x0.m266200m() - 1;
        if (c84582x0.m266196i().getLineStart(iM266200m) != c84582x0.m266196i().getLineEnd(iM266200m) || c0122hArr == null || c0122hArr.length == 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        C0122h c0122h = (C0122h) ArraysKt___ArraysKt.m123235V(c0122hArr);
        spannableString.setSpan(c0122h.m352b(0, spannableString.length(), (iM266200m == 0 || !c0122h.getTrimLastLineBottom()) ? c0122h.getTrimLastLineBottom() : false), 0, spannableString.length(), 33);
        StaticLayout staticLayoutM266143b = C84572s0.m266143b(C84572s0.f348286a, spannableString, textPaint, Integer.MAX_VALUE, 0, spannableString.length(), textDirectionHeuristic, null, 0, null, 0, 0.0f, 0.0f, 0, c84582x0.m266195h(), c84582x0.m266192e(), 0, 0, 0, 0, null, null, 2072512, null);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutM266143b.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutM266143b.getLineDescent(0);
        fontMetricsInt.top = staticLayoutM266143b.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutM266143b.getLineBottom(0);
        return fontMetricsInt;
    }

    /* renamed from: i */
    public static final long m266236i(C0122h[] c0122hArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (C0122h c0122h : c0122hArr) {
            if (c0122h.getFirstAscentDiff() < 0) {
                iMax = Math.max(iMax, Math.abs(c0122h.getFirstAscentDiff()));
            }
            if (c0122h.getLastDescentDiff() < 0) {
                iMax2 = Math.max(iMax, Math.abs(c0122h.getLastDescentDiff()));
            }
        }
        return (iMax == 0 && iMax2 == 0) ? f348345b : m266228a(iMax, iMax2);
    }

    /* renamed from: j */
    public static final C0122h[] m266237j(C84582x0 c84582x0) {
        if (!(c84582x0.m266181G() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceM266181G = c84582x0.m266181G();
        Intrinsics.m123813h(charSequenceM266181G, "null cannot be cast to non-null type android.text.Spanned");
        if (!C84550h0.m266098a((Spanned) charSequenceM266181G, C0122h.class) && c84582x0.m266181G().length() > 0) {
            return null;
        }
        CharSequence charSequenceM266181G2 = c84582x0.m266181G();
        Intrinsics.m123813h(charSequenceM266181G2, "null cannot be cast to non-null type android.text.Spanned");
        return (C0122h[]) ((Spanned) charSequenceM266181G2).getSpans(0, c84582x0.m266181G().length(), C0122h.class);
    }

    @NotNull
    /* renamed from: k */
    public static final TextDirectionHeuristic m266238k(int i14) {
        return i14 != 0 ? i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE : TextDirectionHeuristics.ANYRTL_LTR : TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
    }

    /* renamed from: l */
    public static final long m266239l(C84582x0 c84582x0) {
        if (c84582x0.m266195h() || c84582x0.m266184J()) {
            return f348345b;
        }
        TextPaint paint = c84582x0.m266196i().getPaint();
        CharSequence text = c84582x0.m266196i().getText();
        Rect rectM266095c = C84548g0.m266095c(paint, text, c84582x0.m266196i().getLineStart(0), c84582x0.m266196i().getLineEnd(0));
        int lineAscent = c84582x0.m266196i().getLineAscent(0);
        int i14 = rectM266095c.top;
        int topPadding = i14 < lineAscent ? lineAscent - i14 : c84582x0.m266196i().getTopPadding();
        if (c84582x0.m266200m() != 1) {
            int iM266200m = c84582x0.m266200m() - 1;
            rectM266095c = C84548g0.m266095c(paint, text, c84582x0.m266196i().getLineStart(iM266200m), c84582x0.m266196i().getLineEnd(iM266200m));
        }
        int lineDescent = c84582x0.m266196i().getLineDescent(c84582x0.m266200m() - 1);
        int i15 = rectM266095c.bottom;
        int bottomPadding = i15 > lineDescent ? i15 - lineDescent : c84582x0.m266196i().getBottomPadding();
        return (topPadding == 0 && bottomPadding == 0) ? f348345b : m266228a(topPadding, bottomPadding);
    }

    /* renamed from: m */
    public static final boolean m266240m(@NotNull Layout layout, int i14) {
        return layout.getEllipsisCount(i14) > 0;
    }
}
