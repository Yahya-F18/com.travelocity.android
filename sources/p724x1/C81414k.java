package p724x1;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import p226f1.AbstractC26245g;
import p226f1.InterfaceC26244f;
import p227f2.C26264b;
import p307i2.C33520k;
import p307i2.EnumC33518i;
import p396l2.C42753b;
import p396l2.C42754c;
import p724x1.C81433t0;

/* compiled from: MultiParagraph.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJP\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 JX\u0010%\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u001d\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020#¢\u0006\u0004\b-\u0010.J\u0018\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/ø\u0001\u0000¢\u0006\u0004\b1\u00102J(\u0010:\u001a\u0002092\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u0002032\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b<\u0010=J*\u0010B\u001a\u00020?2\u0006\u0010>\u001a\u0002092\u0006\u0010@\u001a\u00020?2\b\b\u0001\u0010A\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ\u001d\u0010E\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010D\u001a\u00020\b¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020G2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u00020G2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bJ\u0010IJ\u001b\u0010K\u001a\u0002092\u0006\u0010\f\u001a\u00020\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u0002032\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bM\u0010=J\u0015\u0010N\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bN\u0010OJ\u0015\u0010P\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bR\u0010QJ\u0015\u0010S\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bS\u0010QJ\u0015\u0010T\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bT\u0010QJ\u0015\u0010U\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bU\u0010OJ\u001f\u0010W\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010V\u001a\u00020\b¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bY\u0010ZR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b^\u0010\u0010\u001a\u0004\b_\u0010`R\u0017\u0010d\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bJ\u0010a\u001a\u0004\bb\u0010cR\u0017\u0010g\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b<\u0010%\u001a\u0004\be\u0010fR\u0017\u0010i\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bM\u0010%\u001a\u0004\bh\u0010fR\u0017\u0010k\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bb\u0010\u0010\u001a\u0004\bj\u0010`R\u001f\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030l8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR \u0010t\u001a\b\u0012\u0004\u0012\u00020r0l8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010n\u001a\u0004\bs\u0010pR\u0014\u0010w\u001a\u00020u8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010vR\u0011\u0010x\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\bm\u0010fR\u0011\u0010z\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\by\u0010f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006{"}, m122960d2 = {"Lx1/k;", "", "Lx1/l;", "intrinsics", "Ll2/b;", "constraints", "", "maxLines", "", "ellipsis", "<init>", "(Lx1/l;JIZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "offset", "", "H", "(I)V", "I", "lineIndex", "J", "Landroidx/compose/ui/graphics/d0;", "canvas", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/d2;", IconElement.JSON_PROPERTY_SHADOW, "Li2/k;", TextElement.JSON_PROPERTY_DECORATION, "Lf1/g;", "drawStyle", "Landroidx/compose/ui/graphics/w;", "blendMode", "D", "(Landroidx/compose/ui/graphics/d0;JLandroidx/compose/ui/graphics/d2;Li2/k;Lf1/g;I)V", "Landroidx/compose/ui/graphics/b0;", "brush", "", "alpha", "F", "(Landroidx/compose/ui/graphics/d0;Landroidx/compose/ui/graphics/b0;FLandroidx/compose/ui/graphics/d2;Li2/k;Lf1/g;I)V", "start", "end", "Landroidx/compose/ui/graphics/l1;", "x", "(II)Landroidx/compose/ui/graphics/l1;", "vertical", "p", "(F)I", "Ld1/g;", "position", "u", "(J)I", "Ld1/i;", "rect", "Lx1/h0;", "granularity", "Lx1/l0;", "inclusionStrategy", "Lx1/t0;", "z", "(Ld1/i;ILx1/l0;)J", "d", "(I)Ld1/i;", "range", "", "array", "arrayStart", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J[FI)[F", "usePrimaryDirection", "i", "(IZ)F", "Li2/i;", Defaults.ABLY_VERSION_PARAM, "(I)Li2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "B", "(I)J", "e", "o", "(I)I", "q", "(I)F", "r", "t", "l", "s", "visibleEnd", "n", "(IZ)I", "C", "(I)Z", "Lx1/l;", "j", "()Lx1/l;", "b", "getMaxLines", "()I", "Z", PhoneLaunchActivity.TAG, "()Z", "didExceedMaxLines", "A", "()F", OTUXParamsKeys.OT_UX_WIDTH, "h", OTUXParamsKeys.OT_UX_HEIGHT, "m", "lineCount", "", "g", "Ljava/util/List;", "y", "()Ljava/util/List;", "placeholderRects", "Lx1/q;", "w", "paragraphInfoList", "Lx1/d;", "()Lx1/d;", "annotatedString", "firstBaseline", "k", "lastBaseline", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.k */
/* loaded from: classes.dex */
public final class C81414k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C81416l intrinsics;

    /* renamed from: b, reason: from kotlin metadata */
    public final int maxLines;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean didExceedMaxLines;

    /* renamed from: d, reason: from kotlin metadata */
    public final float width;

    /* renamed from: e, reason: from kotlin metadata */
    public final float height;

    /* renamed from: f, reason: from kotlin metadata */
    public final int lineCount;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<C21063i> placeholderRects;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<ParagraphInfo> paragraphInfoList;

    /* compiled from: MultiParagraph.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/q;", "paragraphInfo", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/q;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.k$a */
    public static final class a extends Lambda implements Function1<ParagraphInfo, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f336487d;

        /* renamed from: e */
        public final /* synthetic */ float[] f336488e;

        /* renamed from: f */
        public final /* synthetic */ Ref.IntRef f336489f;

        /* renamed from: g */
        public final /* synthetic */ Ref.FloatRef f336490g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j14, float[] fArr, Ref.IntRef intRef, Ref.FloatRef floatRef) {
            super(1);
            this.f336487d = j14;
            this.f336488e = fArr;
            this.f336489f = intRef;
            this.f336490g = floatRef;
        }

        /* renamed from: a */
        public final void m257652a(@NotNull ParagraphInfo paragraphInfo) {
            long j14 = this.f336487d;
            float[] fArr = this.f336488e;
            Ref.IntRef intRef = this.f336489f;
            Ref.FloatRef floatRef = this.f336490g;
            long jM257778b = C81435u0.m257778b(paragraphInfo.m257738r(paragraphInfo.getStartIndex() > C81433t0.m257765l(j14) ? paragraphInfo.getStartIndex() : C81433t0.m257765l(j14)), paragraphInfo.m257738r(paragraphInfo.getEndIndex() < C81433t0.m257764k(j14) ? paragraphInfo.getEndIndex() : C81433t0.m257764k(j14)));
            paragraphInfo.getParagraph().mo257386p(jM257778b, fArr, intRef.f160326d);
            int iM257763j = intRef.f160326d + (C81433t0.m257763j(jM257778b) * 4);
            for (int i14 = intRef.f160326d; i14 < iM257763j; i14 += 4) {
                int i15 = i14 + 1;
                float f14 = fArr[i15];
                float f15 = floatRef.f160325d;
                fArr[i15] = f14 + f15;
                int i16 = i14 + 3;
                fArr[i16] = fArr[i16] + f15;
            }
            intRef.f160326d = iM257763j;
            floatRef.f160325d += paragraphInfo.getParagraph().getHeight();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ParagraphInfo paragraphInfo) {
            m257652a(paragraphInfo);
            return Unit.f159932a;
        }
    }

    /* compiled from: MultiParagraph.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/q;", "paragraphInfo", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/q;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x1.k$b */
    public static final class b extends Lambda implements Function1<ParagraphInfo, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3195l1 f336491d;

        /* renamed from: e */
        public final /* synthetic */ int f336492e;

        /* renamed from: f */
        public final /* synthetic */ int f336493f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3195l1 interfaceC3195l1, int i14, int i15) {
            super(1);
            this.f336491d = interfaceC3195l1;
            this.f336492e = i14;
            this.f336493f = i15;
        }

        /* renamed from: a */
        public final void m257653a(@NotNull ParagraphInfo paragraphInfo) {
            InterfaceC3195l1.m13486l(this.f336491d, paragraphInfo.m257730i(paragraphInfo.getParagraph().mo257394y(paragraphInfo.m257738r(this.f336492e), paragraphInfo.m257738r(this.f336493f))), 0L, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ParagraphInfo paragraphInfo) {
            m257653a(paragraphInfo);
            return Unit.f159932a;
        }
    }

    public /* synthetic */ C81414k(C81416l c81416l, long j14, int i14, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81416l, j14, i14, z14);
    }

    /* renamed from: G */
    public static /* synthetic */ void m257617G(C81414k c81414k, InterfaceC3162d0 interfaceC3162d0, AbstractC3154b0 abstractC3154b0, float f14, Shadow c3164d2, C33520k c33520k, AbstractC26245g abstractC26245g, int i14, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            f14 = Float.NaN;
        }
        c81414k.m257622F(interfaceC3162d0, abstractC3154b0, f14, (i15 & 8) != 0 ? null : c3164d2, (i15 & 16) != 0 ? null : c33520k, (i15 & 32) != 0 ? null : abstractC26245g, (i15 & 64) != 0 ? InterfaceC26244f.INSTANCE.m77896a() : i14);
    }

    /* renamed from: A, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* renamed from: B */
    public final long m257619B(int offset) {
        m257624I(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == m257627b().length() ? C41063f.m123529p(this.paragraphInfoList) : C81420n.m257671a(this.paragraphInfoList, offset));
        return paragraphInfo.m257732k(paragraphInfo.getParagraph().mo257379h(paragraphInfo.m257738r(offset)), false);
    }

    /* renamed from: C */
    public final boolean m257620C(int lineIndex) {
        m257625J(lineIndex);
        return this.paragraphInfoList.get(C81420n.m257672b(this.paragraphInfoList, lineIndex)).getParagraph().mo257390u(lineIndex);
    }

    /* renamed from: D */
    public final void m257621D(@NotNull InterfaceC3162d0 canvas, long color, Shadow shadow, C33520k decoration, AbstractC26245g drawStyle, int blendMode) {
        canvas.mo13211v();
        List<ParagraphInfo> list = this.paragraphInfoList;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            ParagraphInfo paragraphInfo = list.get(i14);
            paragraphInfo.getParagraph().mo257389t(canvas, color, shadow, decoration, drawStyle, blendMode);
            canvas.mo13196b(0.0f, paragraphInfo.getParagraph().getHeight());
        }
        canvas.mo13207n();
    }

    /* renamed from: F */
    public final void m257622F(@NotNull InterfaceC3162d0 canvas, @NotNull AbstractC3154b0 brush, float alpha, Shadow shadow, C33520k decoration, AbstractC26245g drawStyle, int blendMode) {
        C26264b.m77978a(this, canvas, brush, alpha, shadow, decoration, drawStyle, blendMode);
    }

    /* renamed from: H */
    public final void m257623H(int offset) {
        if (offset < 0 || offset >= m257627b().getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String().length()) {
            throw new IllegalArgumentException(("offset(" + offset + ") is out of bounds [0, " + m257627b().length() + ')').toString());
        }
    }

    /* renamed from: I */
    public final void m257624I(int offset) {
        if (offset < 0 || offset > m257627b().getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String().length()) {
            throw new IllegalArgumentException(("offset(" + offset + ") is out of bounds [0, " + m257627b().length() + ']').toString());
        }
    }

    /* renamed from: J */
    public final void m257625J(int lineIndex) {
        if (lineIndex < 0 || lineIndex >= this.lineCount) {
            throw new IllegalArgumentException(("lineIndex(" + lineIndex + ") is out of bounds [0, " + this.lineCount + ')').toString());
        }
    }

    @NotNull
    /* renamed from: a */
    public final float[] m257626a(long range, @NotNull float[] array, int arrayStart) {
        m257623H(C81433t0.m257765l(range));
        m257624I(C81433t0.m257764k(range));
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.f160326d = arrayStart;
        C81420n.m257674d(this.paragraphInfoList, range, new a(range, array, intRef, new Ref.FloatRef()));
        return array;
    }

    /* renamed from: b */
    public final C81400d m257627b() {
        return this.intrinsics.getAnnotatedString();
    }

    @NotNull
    /* renamed from: c */
    public final EnumC33518i m257628c(int offset) {
        m257624I(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == m257627b().length() ? C41063f.m123529p(this.paragraphInfoList) : C81420n.m257671a(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().mo257364C(paragraphInfo.m257738r(offset));
    }

    @NotNull
    /* renamed from: d */
    public final C21063i m257629d(int offset) {
        m257623H(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(C81420n.m257671a(this.paragraphInfoList, offset));
        return paragraphInfo.m257731j(paragraphInfo.getParagraph().mo257376e(paragraphInfo.m257738r(offset)));
    }

    @NotNull
    /* renamed from: e */
    public final C21063i m257630e(int offset) {
        m257624I(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == m257627b().length() ? C41063f.m123529p(this.paragraphInfoList) : C81420n.m257671a(this.paragraphInfoList, offset));
        return paragraphInfo.m257731j(paragraphInfo.getParagraph().mo257388s(paragraphInfo.m257738r(offset)));
    }

    /* renamed from: f, reason: from getter */
    public final boolean getDidExceedMaxLines() {
        return this.didExceedMaxLines;
    }

    /* renamed from: g */
    public final float m257632g() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        return this.paragraphInfoList.get(0).getParagraph().mo257380i();
    }

    /* renamed from: h, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* renamed from: i */
    public final float m257634i(int offset, boolean usePrimaryDirection) {
        m257624I(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == m257627b().length() ? C41063f.m123529p(this.paragraphInfoList) : C81420n.m257671a(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().mo257395z(paragraphInfo.m257738r(offset), usePrimaryDirection);
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final C81416l getIntrinsics() {
        return this.intrinsics;
    }

    /* renamed from: k */
    public final float m257636k() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        ParagraphInfo paragraphInfo = (ParagraphInfo) CollectionsKt.m123304G0(this.paragraphInfoList);
        return paragraphInfo.m257735o(paragraphInfo.getParagraph().mo257362A());
    }

    /* renamed from: l */
    public final float m257637l(int lineIndex) {
        m257625J(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(C81420n.m257672b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m257735o(paragraphInfo.getParagraph().mo257387q(paragraphInfo.m257739s(lineIndex)));
    }

    /* renamed from: m, reason: from getter */
    public final int getLineCount() {
        return this.lineCount;
    }

    /* renamed from: n */
    public final int m257639n(int lineIndex, boolean visibleEnd) {
        m257625J(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(C81420n.m257672b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m257733m(paragraphInfo.getParagraph().mo257383l(paragraphInfo.m257739s(lineIndex), visibleEnd));
    }

    /* renamed from: o */
    public final int m257640o(int offset) {
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset >= m257627b().length() ? C41063f.m123529p(this.paragraphInfoList) : offset < 0 ? 0 : C81420n.m257671a(this.paragraphInfoList, offset));
        return paragraphInfo.m257734n(paragraphInfo.getParagraph().mo257363B(paragraphInfo.m257738r(offset)));
    }

    /* renamed from: p */
    public final int m257641p(float vertical) {
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(C81420n.m257673c(this.paragraphInfoList, vertical));
        return paragraphInfo.m257725d() == 0 ? paragraphInfo.getStartLineIndex() : paragraphInfo.m257734n(paragraphInfo.getParagraph().mo257385n(paragraphInfo.m257740t(vertical)));
    }

    /* renamed from: q */
    public final float m257642q(int lineIndex) {
        m257625J(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(C81420n.m257672b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.getParagraph().mo257372a(paragraphInfo.m257739s(lineIndex));
    }

    /* renamed from: r */
    public final float m257643r(int lineIndex) {
        m257625J(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(C81420n.m257672b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.getParagraph().mo257374c(paragraphInfo.m257739s(lineIndex));
    }

    /* renamed from: s */
    public final int m257644s(int lineIndex) {
        m257625J(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(C81420n.m257672b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m257733m(paragraphInfo.getParagraph().mo257382k(paragraphInfo.m257739s(lineIndex)));
    }

    /* renamed from: t */
    public final float m257645t(int lineIndex) {
        m257625J(lineIndex);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(C81420n.m257672b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m257735o(paragraphInfo.getParagraph().mo257378g(paragraphInfo.m257739s(lineIndex)));
    }

    /* renamed from: u */
    public final int m257646u(long position) {
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(C81420n.m257673c(this.paragraphInfoList, C21061g.m61897n(position)));
        return paragraphInfo.m257725d() == 0 ? paragraphInfo.getStartIndex() : paragraphInfo.m257733m(paragraphInfo.getParagraph().mo257381j(paragraphInfo.m257737q(position)));
    }

    @NotNull
    /* renamed from: v */
    public final EnumC33518i m257647v(int offset) {
        m257624I(offset);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(offset == m257627b().length() ? C41063f.m123529p(this.paragraphInfoList) : C81420n.m257671a(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().mo257377f(paragraphInfo.m257738r(offset));
    }

    @NotNull
    /* renamed from: w */
    public final List<ParagraphInfo> m257648w() {
        return this.paragraphInfoList;
    }

    @NotNull
    /* renamed from: x */
    public final InterfaceC3195l1 m257649x(int start, int end) {
        if (start >= 0 && start <= end && end <= m257627b().getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String().length()) {
            if (start == end) {
                return C3213q.m13537a();
            }
            InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
            C81420n.m257674d(this.paragraphInfoList, C81435u0.m257778b(start, end), new b(interfaceC3195l1M13537a, start, end));
            return interfaceC3195l1M13537a;
        }
        throw new IllegalArgumentException(("Start(" + start + ") or End(" + end + ") is out of range [0.." + m257627b().getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String().length() + "), or start > end!").toString());
    }

    @NotNull
    /* renamed from: y */
    public final List<C21063i> m257650y() {
        return this.placeholderRects;
    }

    /* renamed from: z */
    public final long m257651z(@NotNull C21063i rect, int granularity, @NotNull InterfaceC81417l0 inclusionStrategy) {
        C81433t0.Companion companion;
        C81433t0.Companion companion2;
        int iM257673c = C81420n.m257673c(this.paragraphInfoList, rect.m61933r());
        if (this.paragraphInfoList.get(iM257673c).getBottom() >= rect.m61924i() || iM257673c == C41063f.m123529p(this.paragraphInfoList)) {
            ParagraphInfo paragraphInfo = this.paragraphInfoList.get(iM257673c);
            return ParagraphInfo.m257721l(paragraphInfo, paragraphInfo.getParagraph().mo257393x(paragraphInfo.m257736p(rect), granularity, inclusionStrategy), false, 1, null);
        }
        int iM257673c2 = C81420n.m257673c(this.paragraphInfoList, rect.m61924i());
        long jM257772a = C81433t0.INSTANCE.m257772a();
        while (true) {
            companion = C81433t0.INSTANCE;
            if (!C81433t0.m257760g(jM257772a, companion.m257772a()) || iM257673c > iM257673c2) {
                break;
            }
            ParagraphInfo paragraphInfo2 = this.paragraphInfoList.get(iM257673c);
            jM257772a = ParagraphInfo.m257721l(paragraphInfo2, paragraphInfo2.getParagraph().mo257393x(paragraphInfo2.m257736p(rect), granularity, inclusionStrategy), false, 1, null);
            iM257673c++;
        }
        if (C81433t0.m257760g(jM257772a, companion.m257772a())) {
            return companion.m257772a();
        }
        long jM257772a2 = companion.m257772a();
        while (true) {
            companion2 = C81433t0.INSTANCE;
            if (!C81433t0.m257760g(jM257772a2, companion2.m257772a()) || iM257673c > iM257673c2) {
                break;
            }
            ParagraphInfo paragraphInfo3 = this.paragraphInfoList.get(iM257673c2);
            jM257772a2 = ParagraphInfo.m257721l(paragraphInfo3, paragraphInfo3.getParagraph().mo257393x(paragraphInfo3.m257736p(rect), granularity, inclusionStrategy), false, 1, null);
            iM257673c2--;
        }
        return C81433t0.m257760g(jM257772a2, companion2.m257772a()) ? jM257772a : C81435u0.m257778b(C81433t0.m257767n(jM257772a), C81433t0.m257762i(jM257772a2));
    }

    public C81414k(C81416l c81416l, long j14, int i14, boolean z14) {
        boolean z15;
        this.intrinsics = c81416l;
        this.maxLines = i14;
        if (C42753b.m134729n(j14) != 0 || C42753b.m134728m(j14) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        List<ParagraphIntrinsicInfo> listM257656f = c81416l.m257656f();
        int size = listM257656f.size();
        int i15 = 0;
        float f14 = 0.0f;
        int i16 = 0;
        while (i16 < size) {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo = listM257656f.get(i16);
            InterfaceC81424p interfaceC81424pM257775c = C81434u.m257775c(paragraphIntrinsicInfo.getIntrinsics(), C42754c.m134740b(0, C42753b.m134727l(j14), 0, C42753b.m134722g(j14) ? C41123b.m123969g(C42753b.m134726k(j14) - C81434u.m257776d(f14), 0) : C42753b.m134726k(j14), 5, null), this.maxLines - i15, z14);
            float height = f14 + interfaceC81424pM257775c.getHeight();
            int iMo257391v = i15 + interfaceC81424pM257775c.mo257391v();
            arrayList.add(new ParagraphInfo(interfaceC81424pM257775c, paragraphIntrinsicInfo.getStartIndex(), paragraphIntrinsicInfo.getEndIndex(), i15, iMo257391v, f14, height));
            if (interfaceC81424pM257775c.mo257392w() || (iMo257391v == this.maxLines && i16 != C41063f.m123529p(this.intrinsics.m257656f()))) {
                z15 = true;
                i15 = iMo257391v;
                f14 = height;
                break;
            } else {
                i16++;
                i15 = iMo257391v;
                f14 = height;
            }
        }
        z15 = false;
        this.height = f14;
        this.lineCount = i15;
        this.didExceedMaxLines = z15;
        this.paragraphInfoList = arrayList;
        this.width = C42753b.m134727l(j14);
        List<C21063i> arrayList2 = new ArrayList<>(arrayList.size());
        int size2 = arrayList.size();
        for (int i17 = 0; i17 < size2; i17++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i17);
            List<C21063i> listMo257365D = paragraphInfo.getParagraph().mo257365D();
            ArrayList arrayList3 = new ArrayList(listMo257365D.size());
            int size3 = listMo257365D.size();
            for (int i18 = 0; i18 < size3; i18++) {
                C21063i c21063i = listMo257365D.get(i18);
                arrayList3.add(c21063i != null ? paragraphInfo.m257731j(c21063i) : null);
            }
            C41068k.m123544E(arrayList2, arrayList3);
        }
        if (arrayList2.size() < this.intrinsics.m257657g().size()) {
            int size4 = this.intrinsics.m257657g().size() - arrayList2.size();
            ArrayList arrayList4 = new ArrayList(size4);
            for (int i19 = 0; i19 < size4; i19++) {
                arrayList4.add(null);
            }
            arrayList2 = CollectionsKt.m123319V0(arrayList2, arrayList4);
        }
        this.placeholderRects = arrayList2;
    }
}
