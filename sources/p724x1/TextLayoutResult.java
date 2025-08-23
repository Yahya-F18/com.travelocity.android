package p724x1;

import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p307i2.EnumC33518i;
import p396l2.C42769r;

/* compiled from: TextLayoutResult.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0016J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\rJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b%\u0010$J\u0018\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020&ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020*2\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b+\u0010,J\u001b\u0010.\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020*2\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b0\u0010,J\u001d\u00104\u001a\u0002032\u0006\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\n¢\u0006\u0004\b4\u00105J$\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u001a\u00109\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010M\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b+\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010O\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b0\u0010J\u001a\u0004\bN\u0010LR\u001f\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0011\u0010W\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bQ\u0010VR\u0011\u0010Y\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bX\u0010VR\u0011\u0010[\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bZ\u0010VR\u0011\u0010]\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\\\u0010<\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006^"}, m122960d2 = {"Lx1/o0;", "", "Lx1/n0;", "layoutInput", "Lx1/k;", "multiParagraph", "Ll2/r;", "size", "<init>", "(Lx1/n0;Lx1/k;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "lineIndex", "u", "(I)I", "", "visibleEnd", "o", "(IZ)I", "D", "(I)Z", "", Defaults.ABLY_VERSION_PARAM, "(I)F", "m", "s", "t", "offset", "q", "vertical", "r", "(F)I", "usePrimaryDirection", "j", "(IZ)F", "Li2/i;", "y", "(I)Li2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ld1/g;", "position", "x", "(J)I", "Ld1/i;", "d", "(I)Ld1/i;", "Lx1/t0;", "C", "(I)J", "e", "start", "end", "Landroidx/compose/ui/graphics/l1;", "z", "(II)Landroidx/compose/ui/graphics/l1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/n0;J)Lx1/o0;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lx1/n0;", "l", "()Lx1/n0;", "b", "Lx1/k;", "w", "()Lx1/k;", "J", "B", "()J", "F", "h", "()F", "firstBaseline", "k", "lastBaseline", "", PhoneLaunchActivity.TAG, "Ljava/util/List;", "A", "()Ljava/util/List;", "placeholderRects", "()Z", "didOverflowHeight", "g", "didOverflowWidth", "i", "hasVisualOverflow", "n", "lineCount", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.o0, reason: from toString */
/* loaded from: classes.dex */
public final class TextLayoutResult {

    /* renamed from: g */
    public static final int f336518g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextLayoutInput layoutInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final C81414k multiParagraph;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long size;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float firstBaseline;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float lastBaseline;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<C21063i> placeholderRects;

    public /* synthetic */ TextLayoutResult(TextLayoutInput textLayoutInput, C81414k c81414k, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(textLayoutInput, c81414k, j14);
    }

    /* renamed from: b */
    public static /* synthetic */ TextLayoutResult m257685b(TextLayoutResult textLayoutResult, TextLayoutInput textLayoutInput, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            textLayoutInput = textLayoutResult.layoutInput;
        }
        if ((i14 & 2) != 0) {
            j14 = textLayoutResult.size;
        }
        return textLayoutResult.m257691a(textLayoutInput, j14);
    }

    /* renamed from: p */
    public static /* synthetic */ int m257686p(TextLayoutResult textLayoutResult, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        return textLayoutResult.m257704o(i14, z14);
    }

    @NotNull
    /* renamed from: A */
    public final List<C21063i> m257687A() {
        return this.placeholderRects;
    }

    /* renamed from: B, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* renamed from: C */
    public final long m257689C(int offset) {
        return this.multiParagraph.m257619B(offset);
    }

    /* renamed from: D */
    public final boolean m257690D(int lineIndex) {
        return this.multiParagraph.m257620C(lineIndex);
    }

    @NotNull
    /* renamed from: a */
    public final TextLayoutResult m257691a(@NotNull TextLayoutInput layoutInput, long size) {
        return new TextLayoutResult(layoutInput, this.multiParagraph, size, null);
    }

    @NotNull
    /* renamed from: c */
    public final EnumC33518i m257692c(int offset) {
        return this.multiParagraph.m257628c(offset);
    }

    @NotNull
    /* renamed from: d */
    public final C21063i m257693d(int offset) {
        return this.multiParagraph.m257629d(offset);
    }

    @NotNull
    /* renamed from: e */
    public final C21063i m257694e(int offset) {
        return this.multiParagraph.m257630e(offset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextLayoutResult)) {
            return false;
        }
        TextLayoutResult textLayoutResult = (TextLayoutResult) other;
        return Intrinsics.m123810e(this.layoutInput, textLayoutResult.layoutInput) && Intrinsics.m123810e(this.multiParagraph, textLayoutResult.multiParagraph) && C42769r.m134844e(this.size, textLayoutResult.size) && this.firstBaseline == textLayoutResult.firstBaseline && this.lastBaseline == textLayoutResult.lastBaseline && Intrinsics.m123810e(this.placeholderRects, textLayoutResult.placeholderRects);
    }

    /* renamed from: f */
    public final boolean m257695f() {
        return this.multiParagraph.getDidExceedMaxLines() || ((float) C42769r.m134845f(this.size)) < this.multiParagraph.getHeight();
    }

    /* renamed from: g */
    public final boolean m257696g() {
        return ((float) C42769r.m134846g(this.size)) < this.multiParagraph.getWidth();
    }

    /* renamed from: h, reason: from getter */
    public final float getFirstBaseline() {
        return this.firstBaseline;
    }

    public int hashCode() {
        return (((((((((this.layoutInput.hashCode() * 31) + this.multiParagraph.hashCode()) * 31) + C42769r.m134847h(this.size)) * 31) + Float.hashCode(this.firstBaseline)) * 31) + Float.hashCode(this.lastBaseline)) * 31) + this.placeholderRects.hashCode();
    }

    /* renamed from: i */
    public final boolean m257698i() {
        return m257696g() || m257695f();
    }

    /* renamed from: j */
    public final float m257699j(int offset, boolean usePrimaryDirection) {
        return this.multiParagraph.m257634i(offset, usePrimaryDirection);
    }

    /* renamed from: k, reason: from getter */
    public final float getLastBaseline() {
        return this.lastBaseline;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final TextLayoutInput getLayoutInput() {
        return this.layoutInput;
    }

    /* renamed from: m */
    public final float m257702m(int lineIndex) {
        return this.multiParagraph.m257637l(lineIndex);
    }

    /* renamed from: n */
    public final int m257703n() {
        return this.multiParagraph.getLineCount();
    }

    /* renamed from: o */
    public final int m257704o(int lineIndex, boolean visibleEnd) {
        return this.multiParagraph.m257639n(lineIndex, visibleEnd);
    }

    /* renamed from: q */
    public final int m257705q(int offset) {
        return this.multiParagraph.m257640o(offset);
    }

    /* renamed from: r */
    public final int m257706r(float vertical) {
        return this.multiParagraph.m257641p(vertical);
    }

    /* renamed from: s */
    public final float m257707s(int lineIndex) {
        return this.multiParagraph.m257642q(lineIndex);
    }

    /* renamed from: t */
    public final float m257708t(int lineIndex) {
        return this.multiParagraph.m257643r(lineIndex);
    }

    @NotNull
    public String toString() {
        return "TextLayoutResult(layoutInput=" + this.layoutInput + ", multiParagraph=" + this.multiParagraph + ", size=" + ((Object) C42769r.m134848i(this.size)) + ", firstBaseline=" + this.firstBaseline + ", lastBaseline=" + this.lastBaseline + ", placeholderRects=" + this.placeholderRects + ')';
    }

    /* renamed from: u */
    public final int m257709u(int lineIndex) {
        return this.multiParagraph.m257644s(lineIndex);
    }

    /* renamed from: v */
    public final float m257710v(int lineIndex) {
        return this.multiParagraph.m257645t(lineIndex);
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final C81414k getMultiParagraph() {
        return this.multiParagraph;
    }

    /* renamed from: x */
    public final int m257712x(long position) {
        return this.multiParagraph.m257646u(position);
    }

    @NotNull
    /* renamed from: y */
    public final EnumC33518i m257713y(int offset) {
        return this.multiParagraph.m257647v(offset);
    }

    @NotNull
    /* renamed from: z */
    public final InterfaceC3195l1 m257714z(int start, int end) {
        return this.multiParagraph.m257649x(start, end);
    }

    public TextLayoutResult(TextLayoutInput textLayoutInput, C81414k c81414k, long j14) {
        this.layoutInput = textLayoutInput;
        this.multiParagraph = c81414k;
        this.size = j14;
        this.firstBaseline = c81414k.m257632g();
        this.lastBaseline = c81414k.m257636k();
        this.placeholderRects = c81414k.m257650y();
    }
}
