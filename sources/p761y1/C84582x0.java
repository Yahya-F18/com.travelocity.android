package p761y1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p004a2.C0115a;
import p004a2.C0118d;
import p004a2.C0122h;
import p796z1.C86444g;

/* compiled from: TextLayout.android.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010!J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b$\u0010!J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b%\u0010!J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b&\u0010!J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b'\u0010!J\u0015\u0010(\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b(\u0010!J\u0015\u0010)\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b+\u0010*J\u0015\u0010,\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b,\u0010*J\u0015\u0010-\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b/\u0010*J\u0015\u00100\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b0\u0010*J\u0015\u00102\u001a\u00020\b2\u0006\u00101\u001a\u00020\b¢\u0006\u0004\b2\u0010*J\u001d\u00104\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020\u00042\u0006\u00106\u001a\u00020\b2\b\b\u0002\u00107\u001a\u00020\u000f¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020\u00042\u0006\u00106\u001a\u00020\b2\b\b\u0002\u00107\u001a\u00020\u000f¢\u0006\u0004\b:\u00109J\u0015\u0010;\u001a\u00020\b2\u0006\u00106\u001a\u00020\b¢\u0006\u0004\b;\u0010*J\u0015\u0010<\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\b¢\u0006\u0004\b<\u0010.J\u0015\u0010=\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b=\u0010*J%\u0010C\u001a\u00020B2\u0006\u0010>\u001a\u00020\b2\u0006\u0010?\u001a\u00020\b2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bC\u0010DJ9\u0010J\u001a\u0004\u0018\u00010\u00182\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\b2\u0018\u0010I\u001a\u0014\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u000f0H¢\u0006\u0004\bJ\u0010KJ\u001f\u0010N\u001a\u00020B2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010M\u001a\u00020LH\u0000¢\u0006\u0004\bN\u0010OJ-\u0010S\u001a\u00020B2\u0006\u0010P\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\b2\u0006\u0010M\u001a\u00020L2\u0006\u0010R\u001a\u00020\b¢\u0006\u0004\bS\u0010TJ\u0015\u0010U\u001a\u00020E2\u0006\u00106\u001a\u00020\b¢\u0006\u0004\bU\u0010VJ\u0015\u0010Y\u001a\u00020B2\u0006\u0010X\u001a\u00020W¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u000fH\u0000¢\u0006\u0004\b[\u0010\\R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bS\u0010]\u001a\u0004\b^\u0010_R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bN\u0010`\u001a\u0004\ba\u0010\\R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bU\u0010`\u001a\u0004\bb\u0010\\R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0017\u0010g\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bb\u0010`\u001a\u0004\bc\u0010\\R\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR \u0010r\u001a\u00020l8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010m\u0012\u0004\bp\u0010q\u001a\u0004\bn\u0010oR\u0017\u0010v\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\ba\u0010s\u001a\u0004\bt\u0010uR \u0010y\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bn\u0010s\u0012\u0004\bx\u0010q\u001a\u0004\bw\u0010uR \u0010}\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bz\u0010s\u0012\u0004\b|\u0010q\u001a\u0004\b{\u0010uR\u0014\u0010~\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010CR\u0014\u0010\u007f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010CR\u0015\u0010\u0080\u0001\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010`R\u0019\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b0\u0010\u0082\u0001R\u0015\u0010\u0084\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010sR \u0010\u0088\u0001\u001a\f\u0012\u0005\u0012\u00030\u0086\u0001\u0018\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010\u0087\u0001R\u0016\u0010F\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b;\u0010\u008a\u0001R\u001b\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b2\u0010\u008c\u0001R\u0017\u0010\u008f\u0001\u001a\u00030\u008b\u00018BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bz\u0010\u008e\u0001R\u0013\u0010\u0091\u0001\u001a\u00020h8F¢\u0006\u0007\u001a\u0005\bs\u0010\u0090\u0001R\u0014\u0010\u0094\u0001\u001a\u00020\u00028F¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0012\u0010\u0095\u0001\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bi\u0010u¨\u0006\u0096\u0001"}, m122960d2 = {"Ly1/x0;", "", "", "charSequence", "", OTUXParamsKeys.OT_UX_WIDTH, "Landroid/text/TextPaint;", "textPaint", "", "alignment", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", "textDirectionHeuristic", "lineSpacingMultiplier", "lineSpacingExtra", "", "includePadding", "fallbackLineSpacing", "maxLines", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "hyphenationFrequency", "justificationMode", "", "leftIndents", "rightIndents", "Ly1/c0;", "layoutIntrinsics", "<init>", "(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IFFZZIIIIII[I[ILy1/c0;)V", "line", "g", "(I)F", "lineIndex", "t", "u", "w", "l", "k", "s", Defaults.ABLY_VERSION_PARAM, "(I)I", "p", "x", "K", "(I)Z", "o", "n", "vertical", "r", "horizontal", "y", "(IF)I", "offset", "upstream", "A", "(IZ)F", "D", "q", "L", "z", "start", "end", "Landroid/graphics/Path;", "dest", "", "F", "(IILandroid/graphics/Path;)V", "Landroid/graphics/RectF;", "rect", "granularity", "Lkotlin/Function2;", "inclusionStrategy", "C", "(Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I", "", "array", "b", "(I[F)V", "startOffset", "endOffset", "arrayStart", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II[FI)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Landroid/graphics/RectF;", "Landroid/graphics/Canvas;", "canvas", "M", "(Landroid/graphics/Canvas;)V", "J", "()Z", "Landroid/text/TextPaint;", "H", "()Landroid/text/TextPaint;", "Z", "h", "e", "d", "Ly1/c0;", "getLayoutIntrinsics", "()Ly1/c0;", "didExceedMaxLines", "Lz1/g;", PhoneLaunchActivity.TAG, "Lz1/g;", "backingWordIterator", "Landroid/text/Layout;", "Landroid/text/Layout;", "i", "()Landroid/text/Layout;", "getLayout$annotations", "()V", "layout", "I", "m", "()I", "lineCount", "getTopPadding$ui_text_release", "getTopPadding$ui_text_release$annotations", "topPadding", "j", "getBottomPadding$ui_text_release", "getBottomPadding$ui_text_release$annotations", "bottomPadding", "leftPadding", "rightPadding", "isBoringLayout", "Landroid/graphics/Paint$FontMetricsInt;", "Landroid/graphics/Paint$FontMetricsInt;", "lastLineFontMetrics", "lastLineExtra", "", "La2/h;", "[La2/h;", "lineHeightSpans", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "Ly1/b0;", "Ly1/b0;", "backingLayoutHelper", "()Ly1/b0;", "layoutHelper", "()Lz1/g;", "wordIterator", "G", "()Ljava/lang/CharSequence;", TextNodeElement.JSON_PROPERTY_TEXT, OTUXParamsKeys.OT_UX_HEIGHT, "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y1.x0 */
/* loaded from: classes.dex */
public final class C84582x0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TextPaint textPaint;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean includePadding;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean fallbackLineSpacing;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C84540c0 layoutIntrinsics;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean didExceedMaxLines;

    /* renamed from: f, reason: from kotlin metadata */
    public C86444g backingWordIterator;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Layout layout;

    /* renamed from: h, reason: from kotlin metadata */
    public final int lineCount;

    /* renamed from: i, reason: from kotlin metadata */
    public final int topPadding;

    /* renamed from: j, reason: from kotlin metadata */
    public final int bottomPadding;

    /* renamed from: k, reason: from kotlin metadata */
    public final float leftPadding;

    /* renamed from: l, reason: from kotlin metadata */
    public final float rightPadding;

    /* renamed from: m, reason: from kotlin metadata */
    public final boolean isBoringLayout;

    /* renamed from: n, reason: from kotlin metadata */
    public final Paint.FontMetricsInt lastLineFontMetrics;

    /* renamed from: o, reason: from kotlin metadata */
    public final int lastLineExtra;

    /* renamed from: p, reason: from kotlin metadata */
    public final C0122h[] lineHeightSpans;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Rect rect;

    /* renamed from: r, reason: from kotlin metadata */
    public C84538b0 backingLayoutHelper;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    public C84582x0(@NotNull CharSequence charSequence, float f14, @NotNull TextPaint textPaint, int i14, TextUtils.TruncateAt truncateAt, int i15, float f15, float f16, boolean z14, boolean z15, int i16, int i17, int i18, int i19, int i24, int i25, int[] iArr, int[] iArr2, @NotNull C84540c0 c84540c0) {
        int i26;
        boolean z16;
        TextDirectionHeuristic textDirectionHeuristic;
        boolean z17;
        Layout layoutM266144a;
        TextPaint textPaint2;
        this.textPaint = textPaint;
        this.includePadding = z14;
        this.fallbackLineSpacing = z15;
        this.layoutIntrinsics = c84540c0;
        this.rect = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicM266238k = C84586z0.m266238k(i15);
        Layout.Alignment alignmentM266170a = C84578v0.f348310a.m266170a(i14);
        boolean z18 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, C0115a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        boolean z19 = z18;
        try {
            BoringLayout.Metrics metricsM266079a = c84540c0.m266079a();
            double d14 = f14;
            int iCeil = (int) Math.ceil(d14);
            if (metricsM266079a == null || c84540c0.m266080b() > f14 || z19) {
                this.isBoringLayout = false;
                i26 = i16;
                z16 = false;
                textDirectionHeuristic = textDirectionHeuristicM266238k;
                z17 = true;
                layoutM266144a = C84572s0.f348286a.m266144a(charSequence, textPaint, iCeil, 0, charSequence.length(), textDirectionHeuristic, alignmentM266170a, i26, truncateAt, (int) Math.ceil(d14), f15, f16, i25, z14, z15, i17, i18, i19, i24, iArr, iArr2);
                textPaint2 = textPaint;
            } else {
                this.isBoringLayout = true;
                Layout layoutM266107a = C84555k.f348278a.m266107a(charSequence, textPaint, iCeil, metricsM266079a, alignmentM266170a, z14, z15, truncateAt, iCeil);
                textPaint2 = textPaint;
                i26 = i16;
                layoutM266144a = layoutM266107a;
                textDirectionHeuristic = textDirectionHeuristicM266238k;
                z17 = true;
                z16 = false;
            }
            this.layout = layoutM266144a;
            Trace.endSection();
            int iMin = Math.min(layoutM266144a.getLineCount(), i26);
            this.lineCount = iMin;
            int i27 = iMin - 1;
            this.didExceedMaxLines = (iMin >= i26 && (layoutM266144a.getEllipsisCount(i27) > 0 || layoutM266144a.getLineEnd(i27) != charSequence.length())) ? z17 : z16;
            long jM266239l = C84586z0.m266239l(this);
            C0122h[] c0122hArrM266237j = C84586z0.m266237j(this);
            this.lineHeightSpans = c0122hArrM266237j;
            long jM266236i = c0122hArrM266237j != null ? C84586z0.m266236i(c0122hArrM266237j) : C84586z0.f348345b;
            this.topPadding = Math.max(C84536a1.m266062c(jM266239l), C84536a1.m266062c(jM266236i));
            this.bottomPadding = Math.max(C84536a1.m266061b(jM266239l), C84536a1.m266061b(jM266236i));
            Paint.FontMetricsInt fontMetricsIntM266235h = C84586z0.m266235h(this, textPaint2, textDirectionHeuristic, c0122hArrM266237j);
            this.lastLineExtra = fontMetricsIntM266235h != null ? fontMetricsIntM266235h.bottom - ((int) m266206s(i27)) : z16;
            this.lastLineFontMetrics = fontMetricsIntM266235h;
            this.leftPadding = C0118d.m347b(layoutM266144a, i27, null, 2, null);
            this.rightPadding = C0118d.m349d(layoutM266144a, i27, null, 2, null);
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    /* renamed from: B */
    public static /* synthetic */ float m266175B(C84582x0 c84582x0, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        return c84582x0.m266177A(i14, z14);
    }

    /* renamed from: E */
    public static /* synthetic */ float m266176E(C84582x0 c84582x0, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        return c84582x0.m266179D(i14, z14);
    }

    /* renamed from: A */
    public final float m266177A(int offset, boolean upstream) {
        return m266197j().m266067c(offset, true, upstream) + m266194g(m266204q(offset));
    }

    /* renamed from: C */
    public final int[] m266178C(@NotNull RectF rect, int granularity, @NotNull Function2<? super RectF, ? super RectF, Boolean> inclusionStrategy) {
        return Build.VERSION.SDK_INT >= 34 ? C84545f.f348274a.m266090c(this, rect, granularity, inclusionStrategy) : C84584y0.m266222d(this, this.layout, m266197j(), rect, granularity, inclusionStrategy);
    }

    /* renamed from: D */
    public final float m266179D(int offset, boolean upstream) {
        return m266197j().m266067c(offset, false, upstream) + m266194g(m266204q(offset));
    }

    /* renamed from: F */
    public final void m266180F(int start, int end, @NotNull Path dest) {
        this.layout.getSelectionPath(start, end, dest);
        if (this.topPadding == 0 || dest.isEmpty()) {
            return;
        }
        dest.offset(0.0f, this.topPadding);
    }

    @NotNull
    /* renamed from: G */
    public final CharSequence m266181G() {
        return this.layout.getText();
    }

    @NotNull
    /* renamed from: H, reason: from getter */
    public final TextPaint getTextPaint() {
        return this.textPaint;
    }

    @NotNull
    /* renamed from: I */
    public final C86444g m266183I() {
        C86444g c86444g = this.backingWordIterator;
        if (c86444g != null) {
            return c86444g;
        }
        C86444g c86444g2 = new C86444g(this.layout.getText(), 0, this.layout.getText().length(), this.textPaint.getTextLocale());
        this.backingWordIterator = c86444g2;
        return c86444g2;
    }

    /* renamed from: J */
    public final boolean m266184J() {
        if (this.isBoringLayout) {
            C84555k c84555k = C84555k.f348278a;
            Layout layout = this.layout;
            Intrinsics.m123813h(layout, "null cannot be cast to non-null type android.text.BoringLayout");
            return c84555k.m266108b((BoringLayout) layout);
        }
        C84572s0 c84572s0 = C84572s0.f348286a;
        Layout layout2 = this.layout;
        Intrinsics.m123813h(layout2, "null cannot be cast to non-null type android.text.StaticLayout");
        return c84572s0.m266145c((StaticLayout) layout2, this.fallbackLineSpacing);
    }

    /* renamed from: K */
    public final boolean m266185K(int lineIndex) {
        return C84586z0.m266240m(this.layout, lineIndex);
    }

    /* renamed from: L */
    public final boolean m266186L(int offset) {
        return this.layout.isRtlCharAt(offset);
    }

    /* renamed from: M */
    public final void m266187M(@NotNull Canvas canvas) {
        if (canvas.getClipBounds(this.rect)) {
            int i14 = this.topPadding;
            if (i14 != 0) {
                canvas.translate(0.0f, i14);
            }
            C84580w0 c84580w0 = C84586z0.f348344a;
            c84580w0.m266174a(canvas);
            this.layout.draw(c84580w0);
            int i15 = this.topPadding;
            if (i15 != 0) {
                canvas.translate(0.0f, (-1) * i15);
            }
        }
    }

    /* renamed from: a */
    public final void m266188a(int startOffset, int endOffset, @NotNull float[] array, int arrayStart) {
        float fM266217d;
        float fM266218e;
        int length = m266181G().length();
        if (startOffset < 0) {
            throw new IllegalArgumentException("startOffset must be > 0");
        }
        if (startOffset >= length) {
            throw new IllegalArgumentException("startOffset must be less than text length");
        }
        if (endOffset <= startOffset) {
            throw new IllegalArgumentException("endOffset must be greater than startOffset");
        }
        if (endOffset > length) {
            throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
        }
        if (array.length - arrayStart < (endOffset - startOffset) * 4) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int iM266204q = m266204q(startOffset);
        int iM266204q2 = m266204q(endOffset - 1);
        C84583y c84583y = new C84583y(this);
        if (iM266204q > iM266204q2) {
            return;
        }
        while (true) {
            int iM266209v = m266209v(iM266204q);
            int iM266203p = m266203p(iM266204q);
            int iMin = Math.min(endOffset, iM266203p);
            float fM266210w = m266210w(iM266204q);
            float fM266199l = m266199l(iM266204q);
            boolean z14 = m266213z(iM266204q) == 1;
            for (int iMax = Math.max(startOffset, iM266209v); iMax < iMin; iMax++) {
                boolean zM266186L = m266186L(iMax);
                if (z14 && !zM266186L) {
                    fM266217d = c84583y.m266215b(iMax);
                    fM266218e = c84583y.m266216c(iMax + 1);
                } else if (z14 && zM266186L) {
                    fM266218e = c84583y.m266217d(iMax);
                    fM266217d = c84583y.m266218e(iMax + 1);
                } else if (z14 || !zM266186L) {
                    fM266217d = c84583y.m266217d(iMax);
                    fM266218e = c84583y.m266218e(iMax + 1);
                } else {
                    fM266218e = c84583y.m266215b(iMax);
                    fM266217d = c84583y.m266216c(iMax + 1);
                }
                array[arrayStart] = fM266217d;
                array[arrayStart + 1] = fM266210w;
                array[arrayStart + 2] = fM266218e;
                array[arrayStart + 3] = fM266199l;
                arrayStart += 4;
            }
            if (iM266204q == iM266204q2) {
                return;
            } else {
                iM266204q++;
            }
        }
    }

    /* renamed from: b */
    public final void m266189b(int lineIndex, @NotNull float[] array) {
        float fM266217d;
        float fM266218e;
        int iM266209v = m266209v(lineIndex);
        int iM266203p = m266203p(lineIndex);
        if (array.length < (iM266203p - iM266209v) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        C84583y c84583y = new C84583y(this);
        int i14 = 0;
        boolean z14 = m266213z(lineIndex) == 1;
        while (iM266209v < iM266203p) {
            boolean zM266186L = m266186L(iM266209v);
            if (z14 && !zM266186L) {
                fM266217d = c84583y.m266215b(iM266209v);
                fM266218e = c84583y.m266216c(iM266209v + 1);
            } else if (z14 && zM266186L) {
                fM266218e = c84583y.m266217d(iM266209v);
                fM266217d = c84583y.m266218e(iM266209v + 1);
            } else if (zM266186L) {
                fM266218e = c84583y.m266215b(iM266209v);
                fM266217d = c84583y.m266216c(iM266209v + 1);
            } else {
                fM266217d = c84583y.m266217d(iM266209v);
                fM266218e = c84583y.m266218e(iM266209v + 1);
            }
            array[i14] = fM266217d;
            array[i14 + 1] = fM266218e;
            i14 += 2;
            iM266209v++;
        }
    }

    @NotNull
    /* renamed from: c */
    public final RectF m266190c(int offset) {
        float fM266179D;
        float fM266179D2;
        float fM266177A;
        float fM266177A2;
        int iM266204q = m266204q(offset);
        float fM266210w = m266210w(iM266204q);
        float fM266199l = m266199l(iM266204q);
        boolean z14 = m266213z(iM266204q) == 1;
        boolean zIsRtlCharAt = this.layout.isRtlCharAt(offset);
        if (!z14 || zIsRtlCharAt) {
            if (z14 && zIsRtlCharAt) {
                fM266177A = m266179D(offset, false);
                fM266177A2 = m266179D(offset + 1, true);
            } else if (zIsRtlCharAt) {
                fM266177A = m266177A(offset, false);
                fM266177A2 = m266177A(offset + 1, true);
            } else {
                fM266179D = m266179D(offset, false);
                fM266179D2 = m266179D(offset + 1, true);
            }
            float f14 = fM266177A;
            fM266179D = fM266177A2;
            fM266179D2 = f14;
        } else {
            fM266179D = m266177A(offset, false);
            fM266179D2 = m266177A(offset + 1, true);
        }
        return new RectF(fM266179D, fM266210w, fM266179D2, fM266199l);
    }

    /* renamed from: d, reason: from getter */
    public final boolean getDidExceedMaxLines() {
        return this.didExceedMaxLines;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getFallbackLineSpacing() {
        return this.fallbackLineSpacing;
    }

    /* renamed from: f */
    public final int m266193f() {
        return (this.didExceedMaxLines ? this.layout.getLineBottom(this.lineCount - 1) : this.layout.getHeight()) + this.topPadding + this.bottomPadding + this.lastLineExtra;
    }

    /* renamed from: g */
    public final float m266194g(int line) {
        if (line == this.lineCount - 1) {
            return this.leftPadding + this.rightPadding;
        }
        return 0.0f;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIncludePadding() {
        return this.includePadding;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final Layout getLayout() {
        return this.layout;
    }

    /* renamed from: j */
    public final C84538b0 m266197j() {
        C84538b0 c84538b0 = this.backingLayoutHelper;
        if (c84538b0 != null) {
            Intrinsics.m123812g(c84538b0);
            return c84538b0;
        }
        C84538b0 c84538b02 = new C84538b0(this.layout);
        this.backingLayoutHelper = c84538b02;
        return c84538b02;
    }

    /* renamed from: k */
    public final float m266198k(int line) {
        return this.topPadding + ((line != this.lineCount + (-1) || this.lastLineFontMetrics == null) ? this.layout.getLineBaseline(line) : m266210w(line) - this.lastLineFontMetrics.ascent);
    }

    /* renamed from: l */
    public final float m266199l(int line) {
        if (line != this.lineCount - 1 || this.lastLineFontMetrics == null) {
            return this.topPadding + this.layout.getLineBottom(line) + (line == this.lineCount + (-1) ? this.bottomPadding : 0);
        }
        return this.layout.getLineBottom(line - 1) + this.lastLineFontMetrics.bottom;
    }

    /* renamed from: m, reason: from getter */
    public final int getLineCount() {
        return this.lineCount;
    }

    /* renamed from: n */
    public final int m266201n(int lineIndex) {
        return this.layout.getEllipsisCount(lineIndex);
    }

    /* renamed from: o */
    public final int m266202o(int lineIndex) {
        return this.layout.getEllipsisStart(lineIndex);
    }

    /* renamed from: p */
    public final int m266203p(int lineIndex) {
        return this.layout.getEllipsisStart(lineIndex) == 0 ? this.layout.getLineEnd(lineIndex) : this.layout.getText().length();
    }

    /* renamed from: q */
    public final int m266204q(int offset) {
        return this.layout.getLineForOffset(offset);
    }

    /* renamed from: r */
    public final int m266205r(int vertical) {
        return this.layout.getLineForVertical(vertical - this.topPadding);
    }

    /* renamed from: s */
    public final float m266206s(int lineIndex) {
        return m266199l(lineIndex) - m266210w(lineIndex);
    }

    /* renamed from: t */
    public final float m266207t(int lineIndex) {
        return this.layout.getLineLeft(lineIndex) + (lineIndex == this.lineCount + (-1) ? this.leftPadding : 0.0f);
    }

    /* renamed from: u */
    public final float m266208u(int lineIndex) {
        return this.layout.getLineRight(lineIndex) + (lineIndex == this.lineCount + (-1) ? this.rightPadding : 0.0f);
    }

    /* renamed from: v */
    public final int m266209v(int lineIndex) {
        return this.layout.getLineStart(lineIndex);
    }

    /* renamed from: w */
    public final float m266210w(int line) {
        return this.layout.getLineTop(line) + (line == 0 ? 0 : this.topPadding);
    }

    /* renamed from: x */
    public final int m266211x(int lineIndex) {
        return this.layout.getEllipsisStart(lineIndex) == 0 ? m266197j().m266069e(lineIndex) : this.layout.getLineStart(lineIndex) + this.layout.getEllipsisStart(lineIndex);
    }

    /* renamed from: y */
    public final int m266212y(int line, float horizontal) {
        return this.layout.getOffsetForHorizontal(line, horizontal + ((-1) * m266194g(line)));
    }

    /* renamed from: z */
    public final int m266213z(int line) {
        return this.layout.getParagraphDirection(line);
    }

    public /* synthetic */ C84582x0(CharSequence charSequence, float f14, TextPaint textPaint, int i14, TextUtils.TruncateAt truncateAt, int i15, float f15, float f16, boolean z14, boolean z15, int i16, int i17, int i18, int i19, int i24, int i25, int[] iArr, int[] iArr2, C84540c0 c84540c0, int i26, DefaultConstructorMarker defaultConstructorMarker) {
        CharSequence charSequence2;
        TextPaint textPaint2;
        C84540c0 c84540c02;
        int i27 = (i26 & 8) != 0 ? 0 : i14;
        TextUtils.TruncateAt truncateAt2 = (i26 & 16) != 0 ? null : truncateAt;
        int i28 = (i26 & 32) != 0 ? 2 : i15;
        float f17 = (i26 & 64) != 0 ? 1.0f : f15;
        float f18 = (i26 & 128) != 0 ? 0.0f : f16;
        boolean z16 = (i26 & 256) != 0 ? false : z14;
        boolean z17 = (i26 & 512) != 0 ? true : z15;
        int i29 = (i26 & 1024) != 0 ? Integer.MAX_VALUE : i16;
        int i34 = (i26 & 2048) != 0 ? 0 : i17;
        int i35 = (i26 & 4096) != 0 ? 0 : i18;
        int i36 = (i26 & Segment.SIZE) != 0 ? 0 : i19;
        int i37 = (i26 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? 0 : i24;
        int i38 = (32768 & i26) != 0 ? 0 : i25;
        int[] iArr3 = (65536 & i26) != 0 ? null : iArr;
        int[] iArr4 = (131072 & i26) != 0 ? null : iArr2;
        if ((i26 & 262144) != 0) {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            c84540c02 = new C84540c0(charSequence2, textPaint2, i28);
        } else {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            c84540c02 = c84540c0;
        }
        this(charSequence2, f14, textPaint2, i27, truncateAt2, i28, f17, f18, z16, z17, i29, i34, i35, i36, i37, i38, iArr3, iArr4, c84540c02);
    }
}
