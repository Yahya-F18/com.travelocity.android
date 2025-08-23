package p724x1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.C3217r1;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p004a2.C0124j;
import p165d1.C21061g;
import p165d1.C21063i;
import p165d1.C21068n;
import p226f1.AbstractC26245g;
import p227f2.C26265c;
import p227f2.C26266d;
import p227f2.C26271i;
import p276h2.C31239b;
import p307i2.C33515f;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.EnumC33518i;
import p396l2.C42753b;
import p761y1.C84582x0;
import p796z1.C86443f;
import p796z1.C86444g;

/* compiled from: AndroidParagraph.android.kt */
@Metadata(m122959d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u0006*\u00020\u00112\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJQ\u0010#\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010,J*\u00104\u001a\u0002032\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0016ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020-2\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u00108J,\u0010=\u001a\u00020\u00182\u0006\u00109\u001a\u0002032\u0006\u0010;\u001a\u00020:2\b\b\u0001\u0010<\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u001f\u0010B\u001a\u00020A2\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020-2\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\bD\u00108J\u001d\u0010E\u001a\u0002032\u0006\u00106\u001a\u00020\u0004H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020%2\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020%2\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bJ\u0010IJ\u0017\u0010K\u001a\u00020%2\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bK\u0010IJ\u0017\u0010L\u001a\u00020%2\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bL\u0010IJ\u0017\u0010M\u001a\u00020%2\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bM\u0010IJ\u0017\u0010N\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bN\u0010OJ\u001f\u0010Q\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\bU\u0010OJ\u001f\u0010W\u001a\u00020%2\u0006\u00106\u001a\u00020\u00042\u0006\u0010V\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020Y2\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020Y2\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\\\u0010[JH\u0010g\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010^\u001a\u00020]2\b\u0010`\u001a\u0004\u0018\u00010_2\b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010d\u001a\u0004\u0018\u00010c2\u0006\u0010f\u001a\u00020eH\u0016ø\u0001\u0000¢\u0006\u0004\bg\u0010hJP\u0010l\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010j\u001a\u00020i2\u0006\u0010k\u001a\u00020%2\b\u0010`\u001a\u0004\u0018\u00010_2\b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010d\u001a\u0004\u0018\u00010c2\u0006\u0010f\u001a\u00020eH\u0016ø\u0001\u0000¢\u0006\u0004\bl\u0010mR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u0010n\u001a\u0004\bo\u0010pR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bq\u0010\u0014\u001a\u0004\br\u0010sR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bJ\u0010t\u001a\u0004\bu\u0010vR\u001d\u0010\t\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bw\u0010\u0019\u001a\u0004\bx\u0010yR\u0014\u0010{\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010zR#\u0010\u0082\u0001\u001a\u00020|8\u0000X\u0081\u0004¢\u0006\u0014\n\u0004\bZ\u0010}\u0012\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0004\b~\u0010\u007fR'\u0010\u0087\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010-0\u0083\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bK\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u008a\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008c\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u0089\u0001R\u0016\u0010\u008d\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bw\u0010\u0089\u0001R\u0016\u0010\u008e\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bq\u0010\u0089\u0001R\u0017\u0010\u0090\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0089\u0001R\u0017\u0010\u0092\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u0089\u0001R\u0016\u0010\u0094\u0001\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010vR\u0016\u0010\u0096\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010sR \u0010\u009b\u0001\u001a\u00030\u0097\u00018@X\u0081\u0004¢\u0006\u0010\u0012\u0006\b\u009a\u0001\u0010\u0081\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u009c\u0001"}, m122960d2 = {"Lx1/a;", "Lx1/p;", "Lf2/d;", "paragraphIntrinsics", "", "maxLines", "", "ellipsis", "Ll2/b;", "constraints", "<init>", "(Lf2/d;IZJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ly1/x0;", "", "Lh2/b;", "G", "(Ly1/x0;)[Lh2/b;", "Landroid/text/Spanned;", "Ljava/lang/Class;", "clazz", "I", "(Landroid/text/Spanned;Ljava/lang/Class;)Z", "Landroidx/compose/ui/graphics/d0;", "canvas", "", "J", "(Landroidx/compose/ui/graphics/d0;)V", "alignment", "justificationMode", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", HeadingElement.JSON_PROPERTY_HYPHENS, "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "E", "(IILandroid/text/TextUtils$TruncateAt;IIIII)Ly1/x0;", "", "vertical", "n", "(F)I", "Ld1/g;", "position", "j", "(J)I", "Ld1/i;", "rect", "Lx1/h0;", "granularity", "Lx1/l0;", "inclusionStrategy", "Lx1/t0;", "x", "(Ld1/i;ILx1/l0;)J", "offset", "e", "(I)Ld1/i;", "range", "", "array", "arrayStart", "p", "(J[FI)V", "start", "end", "Landroidx/compose/ui/graphics/l1;", "y", "(II)Landroidx/compose/ui/graphics/l1;", "s", "h", "(I)J", "lineIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "F", "q", "k", "(I)I", "visibleEnd", "l", "(IZ)I", "u", "(I)Z", "B", "usePrimaryDirection", "z", "(IZ)F", "Li2/i;", PhoneLaunchActivity.TAG, "(I)Li2/i;", "C", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/d2;", IconElement.JSON_PROPERTY_SHADOW, "Li2/k;", "textDecoration", "Lf1/g;", "drawStyle", "Landroidx/compose/ui/graphics/w;", "blendMode", "t", "(Landroidx/compose/ui/graphics/d0;JLandroidx/compose/ui/graphics/d2;Li2/k;Lf1/g;I)V", "Landroidx/compose/ui/graphics/b0;", "brush", "alpha", "m", "(Landroidx/compose/ui/graphics/d0;Landroidx/compose/ui/graphics/b0;FLandroidx/compose/ui/graphics/d2;Li2/k;Lf1/g;I)V", "Lf2/d;", "getParagraphIntrinsics", "()Lf2/d;", "b", "getMaxLines", "()I", "Z", "getEllipsis", "()Z", "d", "getConstraints-msEJaDk", "()J", "Ly1/x0;", "layout", "", "Ljava/lang/CharSequence;", "getCharSequence$ui_text_release", "()Ljava/lang/CharSequence;", "getCharSequence$ui_text_release$annotations", "()V", "charSequence", "", "Ljava/util/List;", "D", "()Ljava/util/List;", "placeholderRects", "getWidth", "()F", OTUXParamsKeys.OT_UX_WIDTH, "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "maxIntrinsicWidth", "minIntrinsicWidth", "i", "firstBaseline", "A", "lastBaseline", "w", "didExceedMaxLines", Defaults.ABLY_VERSION_PARAM, "lineCount", "Lf2/i;", "H", "()Lf2/i;", "getTextPaint$ui_text_release$annotations", "textPaint", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.a */
/* loaded from: classes.dex */
public final class C81394a implements InterfaceC81424p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C26266d paragraphIntrinsics;

    /* renamed from: b, reason: from kotlin metadata */
    public final int maxLines;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean ellipsis;

    /* renamed from: d, reason: from kotlin metadata */
    public final long constraints;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C84582x0 layout;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CharSequence charSequence;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<C21063i> placeholderRects;

    /* compiled from: AndroidParagraph.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x1.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f336337a;

        static {
            int[] iArr = new int[EnumC33518i.values().length];
            try {
                iArr[EnumC33518i.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC33518i.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f336337a = iArr;
        }
    }

    /* compiled from: AndroidParagraph.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroid/graphics/RectF;", "segmentBounds", "area", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/graphics/RectF;Landroid/graphics/RectF;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.a$b */
    public static final class b extends Lambda implements Function2<RectF, RectF, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC81417l0 f336338d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC81417l0 interfaceC81417l0) {
            super(2);
            this.f336338d = interfaceC81417l0;
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull RectF rectF, @NotNull RectF rectF2) {
            return Boolean.valueOf(this.f336338d.mo257615a(C3217r1.m13556f(rectF), C3217r1.m13556f(rectF2)));
        }
    }

    public /* synthetic */ C81394a(C26266d c26266d, int i14, boolean z14, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c26266d, i14, z14, j14);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: A */
    public float mo257362A() {
        return m257367F(mo257391v() - 1);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: B */
    public int mo257363B(int offset) {
        return this.layout.m266204q(offset);
    }

    @Override // p724x1.InterfaceC81424p
    @NotNull
    /* renamed from: C */
    public EnumC33518i mo257364C(int offset) {
        return this.layout.m266186L(offset) ? EnumC33518i.Rtl : EnumC33518i.Ltr;
    }

    @Override // p724x1.InterfaceC81424p
    @NotNull
    /* renamed from: D */
    public List<C21063i> mo257365D() {
        return this.placeholderRects;
    }

    /* renamed from: E */
    public final C84582x0 m257366E(int alignment, int justificationMode, TextUtils.TruncateAt ellipsize, int maxLines, int hyphens, int breakStrategy, int lineBreakStyle, int lineBreakWordStyle) {
        return new C84582x0(this.charSequence, getWidth(), m257369H(), alignment, ellipsize, this.paragraphIntrinsics.getTextDirectionHeuristic(), 1.0f, 0.0f, C26265c.m77981b(this.paragraphIntrinsics.getStyle()), true, maxLines, breakStrategy, lineBreakStyle, lineBreakWordStyle, hyphens, justificationMode, null, null, this.paragraphIntrinsics.getLayoutIntrinsics(), 196736, null);
    }

    /* renamed from: F */
    public float m257367F(int lineIndex) {
        return this.layout.m266198k(lineIndex);
    }

    /* renamed from: G */
    public final C31239b[] m257368G(C84582x0 c84582x0) {
        if (!(c84582x0.m266181G() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceM266181G = c84582x0.m266181G();
        Intrinsics.m123813h(charSequenceM266181G, "null cannot be cast to non-null type android.text.Spanned");
        if (!m257370I((Spanned) charSequenceM266181G, C31239b.class)) {
            return null;
        }
        CharSequence charSequenceM266181G2 = c84582x0.m266181G();
        Intrinsics.m123813h(charSequenceM266181G2, "null cannot be cast to non-null type android.text.Spanned");
        return (C31239b[]) ((Spanned) charSequenceM266181G2).getSpans(0, c84582x0.m266181G().length(), C31239b.class);
    }

    @NotNull
    /* renamed from: H */
    public final C26271i m257369H() {
        return this.paragraphIntrinsics.getTextPaint();
    }

    /* renamed from: I */
    public final boolean m257370I(Spanned spanned, Class<?> cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    /* renamed from: J */
    public final void m257371J(InterfaceC3162d0 canvas) {
        Canvas canvasM13233d = C3157c.m13233d(canvas);
        if (mo257392w()) {
            canvasM13233d.save();
            canvasM13233d.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        }
        this.layout.m266187M(canvasM13233d);
        if (mo257392w()) {
            canvasM13233d.restore();
        }
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: a */
    public float mo257372a(int lineIndex) {
        return this.layout.m266207t(lineIndex);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: b */
    public float mo257373b() {
        return this.paragraphIntrinsics.mo77985b();
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: c */
    public float mo257374c(int lineIndex) {
        return this.layout.m266208u(lineIndex);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: d */
    public float mo257375d() {
        return this.paragraphIntrinsics.mo77986d();
    }

    @Override // p724x1.InterfaceC81424p
    @NotNull
    /* renamed from: e */
    public C21063i mo257376e(int offset) {
        if (offset >= 0 && offset < this.charSequence.length()) {
            RectF rectFM266190c = this.layout.m266190c(offset);
            return new C21063i(rectFM266190c.left, rectFM266190c.top, rectFM266190c.right, rectFM266190c.bottom);
        }
        throw new IllegalArgumentException(("offset(" + offset + ") is out of bounds [0," + this.charSequence.length() + ')').toString());
    }

    @Override // p724x1.InterfaceC81424p
    @NotNull
    /* renamed from: f */
    public EnumC33518i mo257377f(int offset) {
        return this.layout.m266213z(this.layout.m266204q(offset)) == 1 ? EnumC33518i.Ltr : EnumC33518i.Rtl;
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: g */
    public float mo257378g(int lineIndex) {
        return this.layout.m266210w(lineIndex);
    }

    @Override // p724x1.InterfaceC81424p
    public float getHeight() {
        return this.layout.m266193f();
    }

    @Override // p724x1.InterfaceC81424p
    public float getWidth() {
        return C42753b.m134727l(this.constraints);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: h */
    public long mo257379h(int offset) {
        C86444g c86444gM266183I = this.layout.m266183I();
        return C81435u0.m257778b(C86443f.m271234b(c86444gM266183I, offset), C86443f.m271233a(c86444gM266183I, offset));
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: i */
    public float mo257380i() {
        return m257367F(0);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: j */
    public int mo257381j(long position) {
        return this.layout.m266212y(this.layout.m266205r((int) C21061g.m61897n(position)), C21061g.m61896m(position));
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: k */
    public int mo257382k(int lineIndex) {
        return this.layout.m266209v(lineIndex);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: l */
    public int mo257383l(int lineIndex, boolean visibleEnd) {
        return visibleEnd ? this.layout.m266211x(lineIndex) : this.layout.m266203p(lineIndex);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: m */
    public void mo257384m(@NotNull InterfaceC3162d0 canvas, @NotNull AbstractC3154b0 brush, float alpha, Shadow shadow, C33520k textDecoration, AbstractC26245g drawStyle, int blendMode) {
        int backingBlendMode = m257369H().getBackingBlendMode();
        C26271i c26271iM257369H = m257369H();
        c26271iM257369H.m78007e(brush, C21068n.m61976a(getWidth(), getHeight()), alpha);
        c26271iM257369H.m78010h(shadow);
        c26271iM257369H.m78011i(textDecoration);
        c26271iM257369H.m78009g(drawStyle);
        c26271iM257369H.m78006d(blendMode);
        m257371J(canvas);
        m257369H().m78006d(backingBlendMode);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: n */
    public int mo257385n(float vertical) {
        return this.layout.m266205r((int) vertical);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: p */
    public void mo257386p(long range, @NotNull float[] array, int arrayStart) {
        this.layout.m266188a(C81433t0.m257765l(range), C81433t0.m257764k(range), array, arrayStart);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: q */
    public float mo257387q(int lineIndex) {
        return this.layout.m266199l(lineIndex);
    }

    @Override // p724x1.InterfaceC81424p
    @NotNull
    /* renamed from: s */
    public C21063i mo257388s(int offset) {
        if (offset >= 0 && offset <= this.charSequence.length()) {
            float fM266175B = C84582x0.m266175B(this.layout, offset, false, 2, null);
            int iM266204q = this.layout.m266204q(offset);
            return new C21063i(fM266175B, this.layout.m266210w(iM266204q), fM266175B, this.layout.m266199l(iM266204q));
        }
        throw new IllegalArgumentException(("offset(" + offset + ") is out of bounds [0," + this.charSequence.length() + ']').toString());
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: t */
    public void mo257389t(@NotNull InterfaceC3162d0 canvas, long color, Shadow shadow, C33520k textDecoration, AbstractC26245g drawStyle, int blendMode) {
        int backingBlendMode = m257369H().getBackingBlendMode();
        C26271i c26271iM257369H = m257369H();
        c26271iM257369H.m78008f(color);
        c26271iM257369H.m78010h(shadow);
        c26271iM257369H.m78011i(textDecoration);
        c26271iM257369H.m78009g(drawStyle);
        c26271iM257369H.m78006d(blendMode);
        m257371J(canvas);
        m257369H().m78006d(backingBlendMode);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: u */
    public boolean mo257390u(int lineIndex) {
        return this.layout.m266185K(lineIndex);
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: v */
    public int mo257391v() {
        return this.layout.getLineCount();
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: w */
    public boolean mo257392w() {
        return this.layout.getDidExceedMaxLines();
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: x */
    public long mo257393x(@NotNull C21063i rect, int granularity, @NotNull InterfaceC81417l0 inclusionStrategy) {
        int[] iArrM266178C = this.layout.m266178C(C3217r1.m13553c(rect), C81396b.m257417r(granularity), new b(inclusionStrategy));
        return iArrM266178C == null ? C81433t0.INSTANCE.m257772a() : C81435u0.m257778b(iArrM266178C[0], iArrM266178C[1]);
    }

    @Override // p724x1.InterfaceC81424p
    @NotNull
    /* renamed from: y */
    public InterfaceC3195l1 mo257394y(int start, int end) {
        if (start >= 0 && start <= end && end <= this.charSequence.length()) {
            Path path = new Path();
            this.layout.m266180F(start, end, path);
            return C3213q.m13539c(path);
        }
        throw new IllegalArgumentException(("start(" + start + ") or end(" + end + ") is out of range [0.." + this.charSequence.length() + "], or start > end!").toString());
    }

    @Override // p724x1.InterfaceC81424p
    /* renamed from: z */
    public float mo257395z(int offset, boolean usePrimaryDirection) {
        return usePrimaryDirection ? C84582x0.m266175B(this.layout, offset, false, 2, null) : C84582x0.m266176E(this.layout, offset, false, 2, null);
    }

    public C81394a(C26266d c26266d, int i14, boolean z14, long j14) {
        C81394a c81394a;
        List<C21063i> listM123527n;
        C21063i c21063i;
        float fMo257395z;
        float fM266198k;
        int iM358b;
        float fM266210w;
        float fM358b;
        float fM266198k2;
        this.paragraphIntrinsics = c26266d;
        this.maxLines = i14;
        this.ellipsis = z14;
        this.constraints = j14;
        if (C42753b.m134728m(j14) != 0 || C42753b.m134729n(j14) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i14 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        TextStyle style = c26266d.getStyle();
        this.charSequence = C81396b.m257411l(style, z14) ? C81396b.m257409j(c26266d.getCharSequence()) : c26266d.getCharSequence();
        int iM257412m = C81396b.m257412m(style.m257797A());
        boolean zM99521k = C33519j.m99521k(style.m257797A(), C33519j.INSTANCE.m99527c());
        int iM257414o = C81396b.m257414o(style.m257830v().getHyphens());
        int iM257413n = C81396b.m257413n(C33515f.m99445g(style.m257826r()));
        int iM257415p = C81396b.m257415p(C33515f.m99446h(style.m257826r()));
        int iM257416q = C81396b.m257416q(C33515f.m99447i(style.m257826r()));
        TextUtils.TruncateAt truncateAt = z14 ? TextUtils.TruncateAt.END : null;
        C84582x0 c84582x0M257366E = m257366E(iM257412m, zM99521k ? 1 : 0, truncateAt, i14, iM257414o, iM257413n, iM257415p, iM257416q);
        if (!z14 || c84582x0M257366E.m266193f() <= C42753b.m134726k(j14) || i14 <= 1) {
            c81394a = this;
            c81394a.layout = c84582x0M257366E;
        } else {
            int iM257410k = C81396b.m257410k(c84582x0M257366E, C42753b.m134726k(j14));
            if (iM257410k < 0 || iM257410k == i14) {
                c81394a = this;
            } else {
                int iM123969g = C41123b.m123969g(iM257410k, 1);
                c81394a = this;
                c84582x0M257366E = c81394a.m257366E(iM257412m, zM99521k ? 1 : 0, truncateAt, iM123969g, iM257414o, iM257413n, iM257415p, iM257416q);
            }
            c81394a.layout = c84582x0M257366E;
        }
        c81394a.m257369H().m78007e(style.m257815g(), C21068n.m61976a(c81394a.getWidth(), c81394a.getHeight()), style.m257812d());
        C31239b[] c31239bArrM257368G = c81394a.m257368G(c81394a.layout);
        if (c31239bArrM257368G != null) {
            Iterator itM123776a = ArrayIteratorKt.m123776a(c31239bArrM257368G);
            while (itM123776a.hasNext()) {
                ((C31239b) itM123776a.next()).m93144c(C21068n.m61976a(c81394a.getWidth(), c81394a.getHeight()));
            }
        }
        CharSequence charSequence = c81394a.charSequence;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            boolean z15 = false;
            Object[] spans = spanned.getSpans(0, charSequence.length(), C0124j.class);
            ArrayList arrayList = new ArrayList(spans.length);
            int length = spans.length;
            int i15 = 0;
            while (i15 < length) {
                C0124j c0124j = (C0124j) spans[i15];
                int spanStart = spanned.getSpanStart(c0124j);
                int spanEnd = spanned.getSpanEnd(c0124j);
                int iM266204q = c81394a.layout.m266204q(spanStart);
                boolean z16 = iM266204q >= c81394a.maxLines ? true : z15;
                boolean z17 = (c81394a.layout.m266201n(iM266204q) <= 0 || spanEnd <= c81394a.layout.m266202o(iM266204q)) ? z15 : true;
                boolean z18 = spanEnd > c81394a.layout.m266203p(iM266204q) ? true : z15;
                if (z17 || z18 || z16) {
                    c21063i = null;
                } else {
                    int i16 = a.f336337a[c81394a.mo257364C(spanStart).ordinal()];
                    if (i16 == 1) {
                        fMo257395z = c81394a.mo257395z(spanStart, true);
                    } else {
                        if (i16 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fMo257395z = c81394a.mo257395z(spanStart, true) - c0124j.m360d();
                    }
                    float fM360d = c0124j.m360d() + fMo257395z;
                    C84582x0 c84582x0 = c81394a.layout;
                    switch (c0124j.getVerticalAlign()) {
                        case 0:
                            fM266198k = c84582x0.m266198k(iM266204q);
                            iM358b = c0124j.m358b();
                            fM266210w = fM266198k - iM358b;
                            c21063i = new C21063i(fMo257395z, fM266210w, fM360d, c0124j.m358b() + fM266210w);
                            break;
                        case 1:
                            fM266210w = c84582x0.m266210w(iM266204q);
                            c21063i = new C21063i(fMo257395z, fM266210w, fM360d, c0124j.m358b() + fM266210w);
                            break;
                        case 2:
                            fM266198k = c84582x0.m266199l(iM266204q);
                            iM358b = c0124j.m358b();
                            fM266210w = fM266198k - iM358b;
                            c21063i = new C21063i(fMo257395z, fM266210w, fM360d, c0124j.m358b() + fM266210w);
                            break;
                        case 3:
                            fM266210w = ((c84582x0.m266210w(iM266204q) + c84582x0.m266199l(iM266204q)) - c0124j.m358b()) / 2;
                            c21063i = new C21063i(fMo257395z, fM266210w, fM360d, c0124j.m358b() + fM266210w);
                            break;
                        case 4:
                            fM358b = c0124j.m357a().ascent;
                            fM266198k2 = c84582x0.m266198k(iM266204q);
                            fM266210w = fM358b + fM266198k2;
                            c21063i = new C21063i(fMo257395z, fM266210w, fM360d, c0124j.m358b() + fM266210w);
                            break;
                        case 5:
                            fM266198k = c0124j.m357a().descent + c84582x0.m266198k(iM266204q);
                            iM358b = c0124j.m358b();
                            fM266210w = fM266198k - iM358b;
                            c21063i = new C21063i(fMo257395z, fM266210w, fM360d, c0124j.m358b() + fM266210w);
                            break;
                        case 6:
                            Paint.FontMetricsInt fontMetricsIntM357a = c0124j.m357a();
                            fM358b = ((fontMetricsIntM357a.ascent + fontMetricsIntM357a.descent) - c0124j.m358b()) / 2;
                            fM266198k2 = c84582x0.m266198k(iM266204q);
                            fM266210w = fM358b + fM266198k2;
                            c21063i = new C21063i(fMo257395z, fM266210w, fM360d, c0124j.m358b() + fM266210w);
                            break;
                        default:
                            throw new IllegalStateException("unexpected verticalAlignment");
                    }
                }
                arrayList.add(c21063i);
                i15++;
                z15 = false;
            }
            listM123527n = arrayList;
        } else {
            listM123527n = C41063f.m123527n();
        }
        c81394a.placeholderRects = listM123527n;
    }
}
