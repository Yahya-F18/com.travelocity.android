package p004a2;

import android.graphics.Paint;
import android.text.Layout;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p761y1.C84586z0;

/* compiled from: IndentationFixSpan.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m122960d2 = {"Landroid/text/Layout;", "", "lineIndex", "Landroid/graphics/Paint;", "paint", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/text/Layout;ILandroid/graphics/Paint;)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: a2.d */
/* loaded from: classes.dex */
public final class C0118d {

    /* compiled from: IndentationFixSpan.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: a2.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f540a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f540a = iArr;
        }
    }

    /* renamed from: a */
    public static final float m346a(@NotNull Layout layout, int i14, @NotNull Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i14);
        if (!C84586z0.m266240m(layout, i14) || layout.getParagraphDirection(i14) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float primaryHorizontal = (layout.getPrimaryHorizontal(layout.getLineStart(i14) + layout.getEllipsisStart(i14)) - lineLeft) + paint.measureText("…");
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i14);
        if ((paragraphAlignment == null ? -1 : a.f540a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - primaryHorizontal) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - primaryHorizontal;
        }
        return fAbs + width;
    }

    /* renamed from: b */
    public static /* synthetic */ float m347b(Layout layout, int i14, Paint paint, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            paint = layout.getPaint();
        }
        return m346a(layout, i14, paint);
    }

    /* renamed from: c */
    public static final float m348c(@NotNull Layout layout, int i14, @NotNull Paint paint) {
        float width;
        float width2;
        if (!C84586z0.m266240m(layout, i14)) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i14) != -1 || layout.getWidth() >= layout.getLineRight(i14)) {
            return 0.0f;
        }
        float lineRight = (layout.getLineRight(i14) - layout.getPrimaryHorizontal(layout.getLineStart(i14) + layout.getEllipsisStart(i14))) + paint.measureText("…");
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i14);
        if ((paragraphAlignment != null ? a.f540a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i14);
            width2 = (layout.getWidth() - lineRight) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i14);
            width2 = layout.getWidth() - lineRight;
        }
        return width - width2;
    }

    /* renamed from: d */
    public static /* synthetic */ float m349d(Layout layout, int i14, Paint paint, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            paint = layout.getPaint();
        }
        return m348c(layout, i14, paint);
    }
}
