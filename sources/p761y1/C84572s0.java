package p761y1;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: StaticLayoutFactory.android.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jß\u0001\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0003\u0010\u0010\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0003\u0010\u0013\u001a\u00020\b2\b\b\u0003\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Ly1/s0;", "", "<init>", "()V", "", TextNodeElement.JSON_PROPERTY_TEXT, "Landroid/text/TextPaint;", "paint", "", OTUXParamsKeys.OT_UX_WIDTH, "start", "end", "Landroid/text/TextDirectionHeuristic;", "textDir", "Landroid/text/Layout$Alignment;", "alignment", "maxLines", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", "ellipsizedWidth", "", "lineSpacingMultiplier", "lineSpacingExtra", "justificationMode", "", "includePadding", "useFallbackLineSpacing", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "hyphenationFrequency", "", "leftIndents", "rightIndents", "Landroid/text/StaticLayout;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/CharSequence;Landroid/text/TextPaint;IIILandroid/text/TextDirectionHeuristic;Landroid/text/Layout$Alignment;ILandroid/text/TextUtils$TruncateAt;IFFIZZIIII[I[I)Landroid/text/StaticLayout;", "layout", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/text/StaticLayout;Z)Z", "Ly1/t0;", "b", "Ly1/t0;", "delegate", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y1.s0 */
/* loaded from: classes.dex */
public final class C84572s0 {

    /* renamed from: a */
    @NotNull
    public static final C84572s0 f348286a = new C84572s0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC84574t0 delegate = new C84552i0();

    /* renamed from: c */
    public static final int f348288c = 8;

    /* renamed from: b */
    public static /* synthetic */ StaticLayout m266143b(C84572s0 c84572s0, CharSequence charSequence, TextPaint textPaint, int i14, int i15, int i16, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i17, TextUtils.TruncateAt truncateAt, int i18, float f14, float f15, int i19, boolean z14, boolean z15, int i24, int i25, int i26, int i27, int[] iArr, int[] iArr2, int i28, Object obj) {
        int[] iArr3;
        C84572s0 c84572s02;
        CharSequence charSequence2;
        TextPaint textPaint2;
        int i29;
        int i34 = (i28 & 8) != 0 ? 0 : i15;
        int length = (i28 & 16) != 0 ? charSequence.length() : i16;
        TextDirectionHeuristic textDirectionHeuristicM266227b = (i28 & 32) != 0 ? C84585z.f348340a.m266227b() : textDirectionHeuristic;
        Layout.Alignment alignmentM266226a = (i28 & 64) != 0 ? C84585z.f348340a.m266226a() : alignment;
        int i35 = (i28 & 128) != 0 ? Integer.MAX_VALUE : i17;
        TextUtils.TruncateAt truncateAt2 = (i28 & 256) != 0 ? null : truncateAt;
        int i36 = (i28 & 512) != 0 ? i14 : i18;
        float f16 = (i28 & 1024) != 0 ? 1.0f : f14;
        float f17 = (i28 & 2048) != 0 ? 0.0f : f15;
        int i37 = (i28 & 4096) != 0 ? 0 : i19;
        boolean z16 = (i28 & Segment.SIZE) != 0 ? false : z14;
        boolean z17 = (i28 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? true : z15;
        int i38 = (32768 & i28) != 0 ? 0 : i24;
        int i39 = (65536 & i28) != 0 ? 0 : i25;
        int i44 = (131072 & i28) != 0 ? 0 : i26;
        int i45 = (262144 & i28) != 0 ? 0 : i27;
        int[] iArr4 = (524288 & i28) != 0 ? null : iArr;
        if ((i28 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0) {
            iArr3 = null;
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            i29 = i14;
            c84572s02 = c84572s0;
        } else {
            iArr3 = iArr2;
            c84572s02 = c84572s0;
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            i29 = i14;
        }
        return c84572s02.m266144a(charSequence2, textPaint2, i29, i34, length, textDirectionHeuristicM266227b, alignmentM266226a, i35, truncateAt2, i36, f16, f17, i37, z16, z17, i38, i39, i44, i45, iArr4, iArr3);
    }

    @NotNull
    /* renamed from: a */
    public final StaticLayout m266144a(@NotNull CharSequence text, @NotNull TextPaint paint, int width, int start, int end, @NotNull TextDirectionHeuristic textDir, @NotNull Layout.Alignment alignment, int maxLines, TextUtils.TruncateAt ellipsize, int ellipsizedWidth, float lineSpacingMultiplier, float lineSpacingExtra, int justificationMode, boolean includePadding, boolean useFallbackLineSpacing, int breakStrategy, int lineBreakStyle, int lineBreakWordStyle, int hyphenationFrequency, int[] leftIndents, int[] rightIndents) {
        return delegate.mo266101a(new C84576u0(text, start, end, paint, width, textDir, alignment, maxLines, ellipsize, ellipsizedWidth, lineSpacingMultiplier, lineSpacingExtra, justificationMode, includePadding, useFallbackLineSpacing, breakStrategy, lineBreakStyle, lineBreakWordStyle, hyphenationFrequency, leftIndents, rightIndents));
    }

    /* renamed from: c */
    public final boolean m266145c(@NotNull StaticLayout layout, boolean useFallbackLineSpacing) {
        return delegate.mo266102b(layout, useFallbackLineSpacing);
    }
}
