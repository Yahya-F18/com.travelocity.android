package p004a2;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlaceholderSpan.android.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 82\u00020\u0001:\u0001,B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0014\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015JY\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010 R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010(R$\u0010.\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00128\u0006@BX\u0086.¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R$\u00100\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u0010\"\u001a\u0004\b\u001f\u0010(R$\u00103\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010\"\u001a\u0004\b2\u0010(R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, m122960d2 = {"La2/j;", "Landroid/text/style/ReplacementSpan;", "", OTUXParamsKeys.OT_UX_WIDTH, "", "widthUnit", OTUXParamsKeys.OT_UX_HEIGHT, "heightUnit", "pxPerSp", "verticalAlign", "<init>", "(FIFIFI)V", "Landroid/graphics/Paint;", "paint", "", TextNodeElement.JSON_PROPERTY_TEXT, "start", "end", "Landroid/graphics/Paint$FontMetricsInt;", "fm", "getSize", "(Landroid/graphics/Paint;Ljava/lang/CharSequence;IILandroid/graphics/Paint$FontMetricsInt;)I", "Landroid/graphics/Canvas;", "canvas", "x", "top", "y", "bottom", "", "draw", "(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V", "d", "F", "e", "I", PhoneLaunchActivity.TAG, "g", "h", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "<set-?>", "j", "Landroid/graphics/Paint$FontMetricsInt;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/graphics/Paint$FontMetricsInt;", "fontMetrics", "k", "widthPx", "l", "b", "heightPx", "", "m", "Z", "isLaidOut", "n", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a2.j */
/* loaded from: classes.dex */
public final class C0124j extends ReplacementSpan {

    /* renamed from: o */
    public static final int f557o = 8;

    /* renamed from: d, reason: from kotlin metadata */
    public final float width;

    /* renamed from: e, reason: from kotlin metadata */
    public final int widthUnit;

    /* renamed from: f, reason: from kotlin metadata */
    public final float height;

    /* renamed from: g, reason: from kotlin metadata */
    public final int heightUnit;

    /* renamed from: h, reason: from kotlin metadata */
    public final float pxPerSp;

    /* renamed from: i, reason: from kotlin metadata */
    public final int verticalAlign;

    /* renamed from: j, reason: from kotlin metadata */
    public Paint.FontMetricsInt fontMetrics;

    /* renamed from: k, reason: from kotlin metadata */
    public int widthPx;

    /* renamed from: l, reason: from kotlin metadata */
    public int heightPx;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean isLaidOut;

    public C0124j(float f14, int i14, float f15, int i15, float f16, int i16) {
        this.width = f14;
        this.widthUnit = i14;
        this.height = f15;
        this.heightUnit = i15;
        this.pxPerSp = f16;
        this.verticalAlign = i16;
    }

    @NotNull
    /* renamed from: a */
    public final Paint.FontMetricsInt m357a() {
        Paint.FontMetricsInt fontMetricsInt = this.fontMetrics;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        Intrinsics.m123828w("fontMetrics");
        return null;
    }

    /* renamed from: b */
    public final int m358b() {
        if (this.isLaidOut) {
            return this.heightPx;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    /* renamed from: c, reason: from getter */
    public final int getVerticalAlign() {
        return this.verticalAlign;
    }

    /* renamed from: d */
    public final int m360d() {
        if (this.isLaidOut) {
            return this.widthPx;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    @Override // android.text.style.ReplacementSpan
    @SuppressLint({"DocumentExceptions"})
    public int getSize(@NotNull Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm4) {
        float f14;
        int iM361a;
        this.isLaidOut = true;
        float textSize = paint.getTextSize();
        this.fontMetrics = paint.getFontMetricsInt();
        if (m357a().descent <= m357a().ascent) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.");
        }
        int i14 = this.widthUnit;
        if (i14 == 0) {
            f14 = this.width * this.pxPerSp;
        } else {
            if (i14 != 1) {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            f14 = this.width * textSize;
        }
        this.widthPx = C0125k.m361a(f14);
        int i15 = this.heightUnit;
        if (i15 == 0) {
            iM361a = C0125k.m361a(this.height * this.pxPerSp);
        } else {
            if (i15 != 1) {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            iM361a = C0125k.m361a(this.height * textSize);
        }
        this.heightPx = iM361a;
        if (fm4 != null) {
            fm4.ascent = m357a().ascent;
            fm4.descent = m357a().descent;
            fm4.leading = m357a().leading;
            switch (this.verticalAlign) {
                case 0:
                    if (fm4.ascent > (-m358b())) {
                        fm4.ascent = -m358b();
                        break;
                    }
                    break;
                case 1:
                case 4:
                    if (fm4.ascent + m358b() > fm4.descent) {
                        fm4.descent = fm4.ascent + m358b();
                        break;
                    }
                    break;
                case 2:
                case 5:
                    if (fm4.ascent > fm4.descent - m358b()) {
                        fm4.ascent = fm4.descent - m358b();
                        break;
                    }
                    break;
                case 3:
                case 6:
                    if (fm4.descent - fm4.ascent < m358b()) {
                        int iM358b = fm4.ascent - ((m358b() - (fm4.descent - fm4.ascent)) / 2);
                        fm4.ascent = iM358b;
                        fm4.descent = iM358b + m358b();
                        break;
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unknown verticalAlign.");
            }
            fm4.top = Math.min(m357a().top, fm4.ascent);
            fm4.bottom = Math.max(m357a().bottom, fm4.descent);
        }
        return m360d();
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NotNull Canvas canvas, CharSequence text, int start, int end, float x14, int top, int y14, int bottom, @NotNull Paint paint) {
    }
}
