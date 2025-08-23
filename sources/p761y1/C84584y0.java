package p761y1;

import android.graphics.RectF;
import android.text.Layout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import org.jetbrains.annotations.NotNull;
import p761y1.C84538b0;
import p796z1.C86442e;
import p796z1.C86445h;
import p796z1.InterfaceC86441d;

/* compiled from: TextLayoutGetRangeForRectExtensions.android.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\r\u001aO\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a]\u0010\u0013\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001am\u0010\u001e\u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001am\u0010 \u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b \u0010\u001f\u001a'\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#\u001a'\u0010$\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010#\u001a#\u0010'\u001a\u00020\n*\u00020\u00052\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Ly1/x0;", "Landroid/text/Layout;", "layout", "Ly1/b0;", "layoutHelper", "Landroid/graphics/RectF;", "rect", "", "granularity", "Lkotlin/Function2;", "", "inclusionStrategy", "", "d", "(Ly1/x0;Landroid/text/Layout;Ly1/b0;Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I", "lineIndex", "Lz1/d;", "segmentFinder", "getStart", PhoneLaunchActivity.TAG, "(Ly1/x0;Landroid/text/Layout;Ly1/b0;ILandroid/graphics/RectF;Lz1/d;Lkotlin/jvm/functions/Function2;Z)I", "Ly1/b0$a;", "lineStart", "lineTop", "lineBottom", "", "runLeft", "runRight", "", "horizontalBounds", "e", "(Ly1/b0$a;Landroid/graphics/RectF;IIIFF[FLz1/d;Lkotlin/jvm/functions/Function2;)I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "offset", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II[F)F", "b", "left", "right", "g", "(Landroid/graphics/RectF;FF)Z", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y1.y0 */
/* loaded from: classes.dex */
public final class C84584y0 {
    /* renamed from: a */
    public static final float m266219a(int i14, int i15, float[] fArr) {
        return fArr[(i14 - i15) * 2];
    }

    /* renamed from: b */
    public static final float m266220b(int i14, int i15, float[] fArr) {
        return fArr[((i14 - i15) * 2) + 1];
    }

    /* renamed from: c */
    public static final int m266221c(C84538b0.BidiRun bidiRun, RectF rectF, int i14, int i15, int i16, float f14, float f15, float[] fArr, InterfaceC86441d interfaceC86441d, Function2<? super RectF, ? super RectF, Boolean> function2) {
        int start;
        int iMo271229d;
        if (!m266225g(rectF, f14, f15)) {
            return -1;
        }
        if ((bidiRun.getIsRtl() || rectF.right < f15) && (!bidiRun.getIsRtl() || rectF.left > f14)) {
            start = bidiRun.getStart();
            int end = bidiRun.getEnd();
            while (end - start > 1) {
                int i17 = (end + start) / 2;
                float fM266219a = m266219a(i17, i14, fArr);
                if ((bidiRun.getIsRtl() || fM266219a <= rectF.right) && (!bidiRun.getIsRtl() || fM266219a >= rectF.left)) {
                    start = i17;
                } else {
                    end = i17;
                }
            }
            if (bidiRun.getIsRtl()) {
                start = end;
            }
        } else {
            start = bidiRun.getEnd() - 1;
        }
        int iMo271228c = interfaceC86441d.mo271228c(start + 1);
        if (iMo271228c == -1 || (iMo271229d = interfaceC86441d.mo271229d(iMo271228c)) <= bidiRun.getStart()) {
            return -1;
        }
        int iM123969g = C41123b.m123969g(iMo271228c, bidiRun.getStart());
        int iM123974l = C41123b.m123974l(iMo271229d, bidiRun.getEnd());
        RectF rectF2 = new RectF(0.0f, i15, 0.0f, i16);
        while (true) {
            rectF2.left = bidiRun.getIsRtl() ? m266219a(iM123974l - 1, i14, fArr) : m266219a(iM123969g, i14, fArr);
            rectF2.right = bidiRun.getIsRtl() ? m266220b(iM123969g, i14, fArr) : m266220b(iM123974l - 1, i14, fArr);
            if (function2.invoke(rectF2, rectF).booleanValue()) {
                return iM123974l;
            }
            iM123974l = interfaceC86441d.mo271226a(iM123974l);
            if (iM123974l == -1 || iM123974l <= bidiRun.getStart()) {
                break;
            }
            iM123969g = C41123b.m123969g(interfaceC86441d.mo271228c(iM123974l), bidiRun.getStart());
        }
        return -1;
    }

    /* renamed from: d */
    public static final int[] m266222d(@NotNull C84582x0 c84582x0, @NotNull Layout layout, @NotNull C84538b0 c84538b0, @NotNull RectF rectF, int i14, @NotNull Function2<? super RectF, ? super RectF, Boolean> function2) {
        int i15;
        InterfaceC86441d c86445h = i14 == 1 ? new C86445h(c84582x0.m266181G(), c84582x0.m266183I()) : C86442e.m271232a(c84582x0.m266181G(), c84582x0.getTextPaint());
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > c84582x0.m266199l(lineForVertical) && (lineForVertical = lineForVertical + 1) >= c84582x0.getLineCount()) {
            return null;
        }
        int i16 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < c84582x0.m266210w(0)) {
            return null;
        }
        int iM266224f = m266224f(c84582x0, layout, c84538b0, i16, rectF, c86445h, function2, true);
        while (true) {
            i15 = i16;
            if (iM266224f != -1 || i15 >= lineForVertical2) {
                break;
            }
            i16 = i15 + 1;
            iM266224f = m266224f(c84582x0, layout, c84538b0, i16, rectF, c86445h, function2, true);
        }
        if (iM266224f == -1) {
            return null;
        }
        int iM266224f2 = m266224f(c84582x0, layout, c84538b0, lineForVertical2, rectF, c86445h, function2, false);
        while (iM266224f2 == -1 && i15 < lineForVertical2) {
            int i17 = lineForVertical2 - 1;
            iM266224f2 = m266224f(c84582x0, layout, c84538b0, i17, rectF, c86445h, function2, false);
            lineForVertical2 = i17;
        }
        if (iM266224f2 == -1) {
            return null;
        }
        return new int[]{c86445h.mo271228c(iM266224f + 1), c86445h.mo271229d(iM266224f2 - 1)};
    }

    /* renamed from: e */
    public static final int m266223e(C84538b0.BidiRun bidiRun, RectF rectF, int i14, int i15, int i16, float f14, float f15, float[] fArr, InterfaceC86441d interfaceC86441d, Function2<? super RectF, ? super RectF, Boolean> function2) {
        int start;
        int iMo271228c;
        if (!m266225g(rectF, f14, f15)) {
            return -1;
        }
        if ((bidiRun.getIsRtl() || rectF.left > f14) && (!bidiRun.getIsRtl() || rectF.right < f15)) {
            start = bidiRun.getStart();
            int end = bidiRun.getEnd();
            while (end - start > 1) {
                int i17 = (end + start) / 2;
                float fM266219a = m266219a(i17, i14, fArr);
                if ((bidiRun.getIsRtl() || fM266219a <= rectF.left) && (!bidiRun.getIsRtl() || fM266219a >= rectF.right)) {
                    start = i17;
                } else {
                    end = i17;
                }
            }
            if (bidiRun.getIsRtl()) {
                start = end;
            }
        } else {
            start = bidiRun.getStart();
        }
        int iMo271229d = interfaceC86441d.mo271229d(start);
        if (iMo271229d == -1 || (iMo271228c = interfaceC86441d.mo271228c(iMo271229d)) >= bidiRun.getEnd()) {
            return -1;
        }
        int iM123969g = C41123b.m123969g(iMo271228c, bidiRun.getStart());
        int iM123974l = C41123b.m123974l(iMo271229d, bidiRun.getEnd());
        RectF rectF2 = new RectF(0.0f, i15, 0.0f, i16);
        while (true) {
            rectF2.left = bidiRun.getIsRtl() ? m266219a(iM123974l - 1, i14, fArr) : m266219a(iM123969g, i14, fArr);
            rectF2.right = bidiRun.getIsRtl() ? m266220b(iM123969g, i14, fArr) : m266220b(iM123974l - 1, i14, fArr);
            if (function2.invoke(rectF2, rectF).booleanValue()) {
                return iM123969g;
            }
            iM123969g = interfaceC86441d.mo271227b(iM123969g);
            if (iM123969g == -1 || iM123969g >= bidiRun.getEnd()) {
                break;
            }
            iM123974l = C41123b.m123974l(interfaceC86441d.mo271229d(iM123969g), bidiRun.getEnd());
        }
        return -1;
    }

    /* renamed from: f */
    public static final int m266224f(C84582x0 c84582x0, Layout layout, C84538b0 c84538b0, int i14, RectF rectF, InterfaceC86441d interfaceC86441d, Function2<? super RectF, ? super RectF, Boolean> function2, boolean z14) {
        int lineTop = layout.getLineTop(i14);
        int lineBottom = layout.getLineBottom(i14);
        int lineStart = layout.getLineStart(i14);
        int lineEnd = layout.getLineEnd(i14);
        if (lineStart == lineEnd) {
            return -1;
        }
        float[] fArr = new float[(lineEnd - lineStart) * 2];
        c84582x0.m266189b(i14, fArr);
        C84538b0.BidiRun[] bidiRunArrM266068d = c84538b0.m266068d(i14);
        IntProgression intProgressionM123243Z = z14 ? ArraysKt___ArraysKt.m123243Z(bidiRunArrM266068d) : C41123b.m123986x(ArraysKt___ArraysKt.m123251d0(bidiRunArrM266068d), 0);
        int first = intProgressionM123243Z.getFirst();
        int last = intProgressionM123243Z.getLast();
        int step = intProgressionM123243Z.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            int i15 = first;
            while (true) {
                C84538b0.BidiRun bidiRun = bidiRunArrM266068d[i15];
                float fM266219a = bidiRun.getIsRtl() ? m266219a(bidiRun.getEnd() - 1, lineStart, fArr) : m266219a(bidiRun.getStart(), lineStart, fArr);
                float fM266220b = bidiRun.getIsRtl() ? m266220b(bidiRun.getStart(), lineStart, fArr) : m266220b(bidiRun.getEnd() - 1, lineStart, fArr);
                int iM266223e = z14 ? m266223e(bidiRun, rectF, lineStart, lineTop, lineBottom, fM266219a, fM266220b, fArr, interfaceC86441d, function2) : m266221c(bidiRun, rectF, lineStart, lineTop, lineBottom, fM266219a, fM266220b, fArr, interfaceC86441d, function2);
                if (iM266223e < 0) {
                    if (i15 == last) {
                        break;
                    }
                    i15 += step;
                } else {
                    return iM266223e;
                }
            }
        }
        return -1;
    }

    /* renamed from: g */
    public static final boolean m266225g(RectF rectF, float f14, float f15) {
        return f15 >= rectF.left && f14 <= rectF.right;
    }
}
