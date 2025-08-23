package androidx.compose.foundation.text.input.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p031b0.C5812h;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.C81435u0;

/* compiled from: EditingBuffer.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u0000 C2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u000fJ\u001d\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u000fJ(\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u000fJ\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'R\u0017\u0010-\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b \u0010*\u001a\u0004\b+\u0010,R*\u00104\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u00107\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u00103R0\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010A\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010/\u001a\u0004\b@\u00101R$\u0010D\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bB\u0010/\u001a\u0004\bC\u00101R\u0019\u0010F\u001a\u0004\u0018\u00010\u00048Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bB\u0010ER\u0017\u0010\u0005\u001a\u00020\u00048Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bG\u0010HR$\u0010I\u001a\u00020\n2\u0006\u0010I\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u00101\"\u0004\bK\u00103R\u0011\u0010M\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bL\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006N"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j0;", "", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/t0;", "selection", "<init>", "(Lx1/d;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "start", "end", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)V", "", "p", "()Z", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "e", "(I)C", "", "q", "(IILjava/lang/CharSequence;)V", "d", "u", "Lb0/h;", "type", "t", "(III)V", "b", "()V", "r", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text/input/internal/v2;", "Landroidx/compose/foundation/text/input/internal/v2;", "gapBuffer", "Landroidx/compose/foundation/text/input/internal/m;", "Landroidx/compose/foundation/text/input/internal/m;", PhoneLaunchActivity.TAG, "()Landroidx/compose/foundation/text/input/internal/m;", "changeTracker", "value", "I", "o", "()I", "w", "(I)V", "selectionStart", "n", Defaults.ABLY_VERSION_PARAM, "selectionEnd", "Lkotlin/Pair;", "Lkotlin/Pair;", "k", "()Lkotlin/Pair;", "setHighlight", "(Lkotlin/Pair;)V", "highlight", "<set-?>", "i", "compositionStart", "g", "h", "compositionEnd", "()Lx1/t0;", "composition", "m", "()J", "cursor", "j", "s", "l", "length", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.j0 */
/* loaded from: classes.dex */
public final class C2458j0 {

    /* renamed from: i */
    public static final int f12744i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2549v2 gapBuffer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2472m changeTracker;

    /* renamed from: c, reason: from kotlin metadata */
    public int selectionStart;

    /* renamed from: d, reason: from kotlin metadata */
    public int selectionEnd;

    /* renamed from: e, reason: from kotlin metadata */
    public Pair<C5812h, C81433t0> highlight;

    /* renamed from: f, reason: from kotlin metadata */
    public int compositionStart;

    /* renamed from: g, reason: from kotlin metadata */
    public int compositionEnd;

    public /* synthetic */ C2458j0(String str, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j14);
    }

    /* renamed from: a */
    public final void m9441a(int start, int end) {
        if (start < 0 || start > this.gapBuffer.length()) {
            throw new IndexOutOfBoundsException("start (" + start + ") offset is outside of text region " + this.gapBuffer.length());
        }
        if (end < 0 || end > this.gapBuffer.length()) {
            throw new IndexOutOfBoundsException("end (" + end + ") offset is outside of text region " + this.gapBuffer.length());
        }
    }

    /* renamed from: b */
    public final void m9442b() {
        this.highlight = null;
    }

    /* renamed from: c */
    public final void m9443c() {
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    /* renamed from: d */
    public final void m9444d(int start, int end) {
        m9441a(start, end);
        long jM257778b = C81435u0.m257778b(start, end);
        this.changeTracker.m9538f(start, end, 0);
        C2549v2.m9759d(this.gapBuffer, C81433t0.m257765l(jM257778b), C81433t0.m257764k(jM257778b), "", 0, 0, 24, null);
        long jM9520a = C2463k0.m9520a(C81435u0.m257778b(this.selectionStart, this.selectionEnd), jM257778b);
        m9463w(C81433t0.m257767n(jM9520a));
        m9462v(C81433t0.m257762i(jM9520a));
        if (m9456p()) {
            long jM9520a2 = C2463k0.m9520a(C81435u0.m257778b(this.compositionStart, this.compositionEnd), jM257778b);
            if (C81433t0.m257761h(jM9520a2)) {
                m9443c();
            } else {
                this.compositionStart = C81433t0.m257765l(jM9520a2);
                this.compositionEnd = C81433t0.m257764k(jM9520a2);
            }
        }
        this.highlight = null;
    }

    /* renamed from: e */
    public final char m9445e(int index) {
        return this.gapBuffer.charAt(index);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final C2472m getChangeTracker() {
        return this.changeTracker;
    }

    /* renamed from: g */
    public final C81433t0 m9447g() {
        if (m9456p()) {
            return C81433t0.m257755b(C81435u0.m257778b(this.compositionStart, this.compositionEnd));
        }
        return null;
    }

    /* renamed from: h, reason: from getter */
    public final int getCompositionEnd() {
        return this.compositionEnd;
    }

    /* renamed from: i, reason: from getter */
    public final int getCompositionStart() {
        return this.compositionStart;
    }

    /* renamed from: j */
    public final int m9450j() {
        int i14 = this.selectionStart;
        int i15 = this.selectionEnd;
        if (i14 == i15) {
            return i15;
        }
        return -1;
    }

    /* renamed from: k */
    public final Pair<C5812h, C81433t0> m9451k() {
        return this.highlight;
    }

    /* renamed from: l */
    public final int m9452l() {
        return this.gapBuffer.length();
    }

    /* renamed from: m */
    public final long m9453m() {
        return C81435u0.m257778b(this.selectionStart, this.selectionEnd);
    }

    /* renamed from: n, reason: from getter */
    public final int getSelectionEnd() {
        return this.selectionEnd;
    }

    /* renamed from: o, reason: from getter */
    public final int getSelectionStart() {
        return this.selectionStart;
    }

    /* renamed from: p */
    public final boolean m9456p() {
        return this.compositionStart != -1;
    }

    /* renamed from: q */
    public final void m9457q(int start, int end, @NotNull CharSequence text) {
        m9441a(start, end);
        int iMin = Math.min(start, end);
        int iMax = Math.max(start, end);
        int i14 = 0;
        int i15 = iMin;
        while (i15 < iMax && i14 < text.length() && text.charAt(i14) == this.gapBuffer.charAt(i15)) {
            i14++;
            i15++;
        }
        int length = text.length();
        int i16 = iMax;
        while (i16 > iMin && length > i14 && text.charAt(length - 1) == this.gapBuffer.charAt(i16 - 1)) {
            length--;
            i16--;
        }
        this.changeTracker.m9538f(i15, i16, length - i14);
        C2549v2.m9759d(this.gapBuffer, iMin, iMax, text, 0, 0, 24, null);
        m9463w(text.length() + iMin);
        m9462v(iMin + text.length());
        this.compositionStart = -1;
        this.compositionEnd = -1;
        this.highlight = null;
    }

    /* renamed from: r */
    public final void m9458r(int start, int end) {
        if (start < 0 || start > this.gapBuffer.length()) {
            throw new IndexOutOfBoundsException("start (" + start + ") offset is outside of text region " + this.gapBuffer.length());
        }
        if (end < 0 || end > this.gapBuffer.length()) {
            throw new IndexOutOfBoundsException("end (" + end + ") offset is outside of text region " + this.gapBuffer.length());
        }
        if (start < end) {
            this.compositionStart = start;
            this.compositionEnd = end;
            return;
        }
        throw new IllegalArgumentException("Do not set reversed or empty range: " + start + " > " + end);
    }

    /* renamed from: s */
    public final void m9459s(int i14) {
        m9461u(i14, i14);
    }

    /* renamed from: t */
    public final void m9460t(int type, int start, int end) {
        if (start < end) {
            this.highlight = new Pair<>(C5812h.m26286c(type), C81433t0.m257755b(C81435u0.m257778b(C41123b.m123979q(start, 0, m9452l()), C41123b.m123979q(end, 0, m9452l()))));
        } else {
            throw new IllegalArgumentException("Do not set reversed or empty range: " + start + " > " + end);
        }
    }

    @NotNull
    public String toString() {
        return this.gapBuffer.toString();
    }

    /* renamed from: u */
    public final void m9461u(int start, int end) {
        int iM123979q = C41123b.m123979q(start, 0, m9452l());
        int iM123979q2 = C41123b.m123979q(end, 0, m9452l());
        m9463w(iM123979q);
        m9462v(iM123979q2);
    }

    /* renamed from: v */
    public final void m9462v(int i14) {
        if (i14 >= 0) {
            this.selectionEnd = i14;
            this.highlight = null;
        } else {
            throw new IllegalArgumentException(("Cannot set selectionEnd to a negative value: " + i14).toString());
        }
    }

    /* renamed from: w */
    public final void m9463w(int i14) {
        if (i14 >= 0) {
            this.selectionStart = i14;
            this.highlight = null;
        } else {
            throw new IllegalArgumentException(("Cannot set selectionStart to a negative value: " + i14).toString());
        }
    }

    public /* synthetic */ C2458j0(C81400d c81400d, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, j14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2458j0(C81400d c81400d, long j14) {
        this.gapBuffer = new C2549v2(c81400d.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String());
        this.changeTracker = new C2472m(null, 1, 0 == true ? 1 : 0);
        this.selectionStart = C81433t0.m257767n(j14);
        this.selectionEnd = C81433t0.m257762i(j14);
        this.compositionStart = -1;
        this.compositionEnd = -1;
        m9441a(C81433t0.m257767n(j14), C81433t0.m257762i(j14));
    }

    public C2458j0(String str, long j14) {
        this(new C81400d(str, null, null, 6, null), j14, (DefaultConstructorMarker) null);
    }
}
