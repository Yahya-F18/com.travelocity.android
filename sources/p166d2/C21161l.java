package p166d2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.C81435u0;

/* compiled from: EditingBuffer.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0080\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R*\u0010)\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b8\u0000@BX\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010,\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b8\u0000@BX\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R$\u00100\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010&R$\u00102\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b1\u0010&R\u001c\u00104\u001a\u0004\u0018\u00010\u00048@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b.\u00103R\u001a\u0010\u0005\u001a\u00020\u00048@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b5\u00106R$\u00107\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000b8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b8\u0010&\"\u0004\b9\u0010(R\u0014\u0010;\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006<"}, m122960d2 = {"Ld2/l;", "", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/t0;", "selection", "<init>", "(Lx1/d;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "l", "()Z", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)C", "start", "end", "", "", "m", "(IILjava/lang/String;)V", "b", "(II)V", "p", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "toString", "()Ljava/lang/String;", "s", "()Lx1/d;", "Ld2/i0;", "Ld2/i0;", "gapBuffer", "value", "I", "k", "()I", "r", "(I)V", "selectionStart", "j", "q", "selectionEnd", "<set-?>", "d", PhoneLaunchActivity.TAG, "compositionStart", "e", "compositionEnd", "()Lx1/t0;", "composition", "i", "()J", "cursor", "g", "o", "h", "length", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d2.l */
/* loaded from: classes.dex */
public final class C21161l {

    /* renamed from: g */
    public static final int f72938g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C21156i0 gapBuffer;

    /* renamed from: b, reason: from kotlin metadata */
    public int selectionStart;

    /* renamed from: c, reason: from kotlin metadata */
    public int selectionEnd;

    /* renamed from: d, reason: from kotlin metadata */
    public int compositionStart;

    /* renamed from: e, reason: from kotlin metadata */
    public int compositionEnd;

    public /* synthetic */ C21161l(C81400d c81400d, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, j14);
    }

    /* renamed from: a */
    public final void m62088a() {
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    /* renamed from: b */
    public final void m62089b(int start, int end) {
        long jM257778b = C81435u0.m257778b(start, end);
        this.gapBuffer.m62078c(start, end, "");
        long jM62107a = C21163m.m62107a(C81435u0.m257778b(this.selectionStart, this.selectionEnd), jM257778b);
        m62105r(C81433t0.m257765l(jM62107a));
        m62104q(C81433t0.m257764k(jM62107a));
        if (m62099l()) {
            long jM62107a2 = C21163m.m62107a(C81435u0.m257778b(this.compositionStart, this.compositionEnd), jM257778b);
            if (C81433t0.m257761h(jM62107a2)) {
                m62088a();
            } else {
                this.compositionStart = C81433t0.m257765l(jM62107a2);
                this.compositionEnd = C81433t0.m257764k(jM62107a2);
            }
        }
    }

    /* renamed from: c */
    public final char m62090c(int index) {
        return this.gapBuffer.m62076a(index);
    }

    /* renamed from: d */
    public final C81433t0 m62091d() {
        if (m62099l()) {
            return C81433t0.m257755b(C81435u0.m257778b(this.compositionStart, this.compositionEnd));
        }
        return null;
    }

    /* renamed from: e, reason: from getter */
    public final int getCompositionEnd() {
        return this.compositionEnd;
    }

    /* renamed from: f, reason: from getter */
    public final int getCompositionStart() {
        return this.compositionStart;
    }

    /* renamed from: g */
    public final int m62094g() {
        int i14 = this.selectionStart;
        int i15 = this.selectionEnd;
        if (i14 == i15) {
            return i15;
        }
        return -1;
    }

    /* renamed from: h */
    public final int m62095h() {
        return this.gapBuffer.m62077b();
    }

    /* renamed from: i */
    public final long m62096i() {
        return C81435u0.m257778b(this.selectionStart, this.selectionEnd);
    }

    /* renamed from: j, reason: from getter */
    public final int getSelectionEnd() {
        return this.selectionEnd;
    }

    /* renamed from: k, reason: from getter */
    public final int getSelectionStart() {
        return this.selectionStart;
    }

    /* renamed from: l */
    public final boolean m62099l() {
        return this.compositionStart != -1;
    }

    /* renamed from: m */
    public final void m62100m(int start, int end, @NotNull String text) {
        if (start < 0 || start > this.gapBuffer.m62077b()) {
            throw new IndexOutOfBoundsException("start (" + start + ") offset is outside of text region " + this.gapBuffer.m62077b());
        }
        if (end < 0 || end > this.gapBuffer.m62077b()) {
            throw new IndexOutOfBoundsException("end (" + end + ") offset is outside of text region " + this.gapBuffer.m62077b());
        }
        if (start <= end) {
            this.gapBuffer.m62078c(start, end, text);
            m62105r(text.length() + start);
            m62104q(start + text.length());
            this.compositionStart = -1;
            this.compositionEnd = -1;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + start + " > " + end);
    }

    /* renamed from: n */
    public final void m62101n(int start, int end) {
        if (start < 0 || start > this.gapBuffer.m62077b()) {
            throw new IndexOutOfBoundsException("start (" + start + ") offset is outside of text region " + this.gapBuffer.m62077b());
        }
        if (end < 0 || end > this.gapBuffer.m62077b()) {
            throw new IndexOutOfBoundsException("end (" + end + ") offset is outside of text region " + this.gapBuffer.m62077b());
        }
        if (start < end) {
            this.compositionStart = start;
            this.compositionEnd = end;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed or empty range: " + start + " > " + end);
    }

    /* renamed from: o */
    public final void m62102o(int i14) {
        m62103p(i14, i14);
    }

    /* renamed from: p */
    public final void m62103p(int start, int end) {
        if (start < 0 || start > this.gapBuffer.m62077b()) {
            throw new IndexOutOfBoundsException("start (" + start + ") offset is outside of text region " + this.gapBuffer.m62077b());
        }
        if (end < 0 || end > this.gapBuffer.m62077b()) {
            throw new IndexOutOfBoundsException("end (" + end + ") offset is outside of text region " + this.gapBuffer.m62077b());
        }
        if (start <= end) {
            m62105r(start);
            m62104q(end);
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + start + " > " + end);
    }

    /* renamed from: q */
    public final void m62104q(int i14) {
        if (i14 >= 0) {
            this.selectionEnd = i14;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionEnd to a negative value: " + i14).toString());
    }

    /* renamed from: r */
    public final void m62105r(int i14) {
        if (i14 >= 0) {
            this.selectionStart = i14;
            return;
        }
        throw new IllegalArgumentException(("Cannot set selectionStart to a negative value: " + i14).toString());
    }

    @NotNull
    /* renamed from: s */
    public final C81400d m62106s() {
        return new C81400d(toString(), null, null, 6, null);
    }

    @NotNull
    public String toString() {
        return this.gapBuffer.toString();
    }

    public C21161l(C81400d c81400d, long j14) {
        this.gapBuffer = new C21156i0(c81400d.getText());
        this.selectionStart = C81433t0.m257765l(j14);
        this.selectionEnd = C81433t0.m257764k(j14);
        this.compositionStart = -1;
        this.compositionEnd = -1;
        int iM257765l = C81433t0.m257765l(j14);
        int iM257764k = C81433t0.m257764k(j14);
        if (iM257765l < 0 || iM257765l > c81400d.length()) {
            throw new IndexOutOfBoundsException("start (" + iM257765l + ") offset is outside of text region " + c81400d.length());
        }
        if (iM257764k < 0 || iM257764k > c81400d.length()) {
            throw new IndexOutOfBoundsException("end (" + iM257764k + ") offset is outside of text region " + c81400d.length());
        }
        if (iM257765l <= iM257764k) {
            return;
        }
        throw new IllegalArgumentException("Do not set reversed range: " + iM257765l + " > " + iM257764k);
    }
}
