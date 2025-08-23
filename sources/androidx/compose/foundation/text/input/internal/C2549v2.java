package androidx.compose.foundation.text.input.internal;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GapBuffer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0002\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010%\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006'"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/v2;", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/CharSequence;)V", "", "start", "end", "textStart", "textEnd", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IILjava/lang/CharSequence;II)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)C", "startIndex", "endIndex", "subSequence", "(II)Ljava/lang/CharSequence;", "", "toString", "()Ljava/lang/String;", "d", "Ljava/lang/CharSequence;", "Landroidx/compose/foundation/text/input/internal/w0;", "e", "Landroidx/compose/foundation/text/input/internal/w0;", "buffer", PhoneLaunchActivity.TAG, "I", "bufStart", "g", "bufEnd", "b", "()I", "length", "h", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.v2 */
/* loaded from: classes.dex */
public final class C2549v2 implements CharSequence {

    /* renamed from: i */
    public static final int f13045i = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public CharSequence text;

    /* renamed from: e, reason: from kotlin metadata */
    public C2551w0 buffer;

    /* renamed from: f, reason: from kotlin metadata */
    public int bufStart = -1;

    /* renamed from: g, reason: from kotlin metadata */
    public int bufEnd = -1;

    public C2549v2(@NotNull CharSequence charSequence) {
        this.text = charSequence;
    }

    /* renamed from: d */
    public static /* synthetic */ void m9759d(C2549v2 c2549v2, int i14, int i15, CharSequence charSequence, int i16, int i17, int i18, Object obj) {
        if ((i18 & 8) != 0) {
            i16 = 0;
        }
        int i19 = i16;
        if ((i18 & 16) != 0) {
            i17 = charSequence.length();
        }
        c2549v2.m9762c(i14, i15, charSequence, i19, i17);
    }

    /* renamed from: a */
    public char m9760a(int index) {
        C2551w0 c2551w0 = this.buffer;
        if (c2551w0 == null) {
            return this.text.charAt(index);
        }
        if (index < this.bufStart) {
            return this.text.charAt(index);
        }
        int iM9767e = c2551w0.m9767e();
        int i14 = this.bufStart;
        return index < iM9767e + i14 ? c2551w0.m9766d(index - i14) : this.text.charAt(index - ((iM9767e - this.bufEnd) + i14));
    }

    /* renamed from: b */
    public int m9761b() {
        C2551w0 c2551w0 = this.buffer;
        return c2551w0 == null ? this.text.length() : (this.text.length() - (this.bufEnd - this.bufStart)) + c2551w0.m9767e();
    }

    /* renamed from: c */
    public final void m9762c(int start, int end, @NotNull CharSequence text, int textStart, int textEnd) {
        if (start > end) {
            throw new IllegalArgumentException(("start=" + start + " > end=" + end).toString());
        }
        if (textStart > textEnd) {
            throw new IllegalArgumentException(("textStart=" + textStart + " > textEnd=" + textEnd).toString());
        }
        if (start < 0) {
            throw new IllegalArgumentException(("start must be non-negative, but was " + start).toString());
        }
        if (textStart < 0) {
            throw new IllegalArgumentException(("textStart must be non-negative, but was " + textStart).toString());
        }
        C2551w0 c2551w0 = this.buffer;
        int i14 = textEnd - textStart;
        if (c2551w0 != null) {
            int i15 = this.bufStart;
            int i16 = start - i15;
            int i17 = end - i15;
            if (i16 >= 0 && i17 <= c2551w0.m9767e()) {
                c2551w0.m9769g(i16, i17, text, textStart, textEnd);
                return;
            }
            this.text = toString();
            this.buffer = null;
            this.bufStart = -1;
            this.bufEnd = -1;
            m9762c(start, end, text, textStart, textEnd);
            return;
        }
        int iMax = Math.max(SuggestionResultType.REGION, i14 + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(start, 64);
        int iMin2 = Math.min(this.text.length() - end, 64);
        int i18 = start - iMin;
        C2481n3.m9566a(this.text, cArr, 0, i18, start);
        int i19 = iMax - iMin2;
        int i24 = iMin2 + end;
        C2481n3.m9566a(this.text, cArr, i19, end, i24);
        C2481n3.m9566a(text, cArr, iMin, textStart, textEnd);
        this.buffer = new C2551w0(cArr, iMin + i14, i19);
        this.bufStart = i18;
        this.bufEnd = i24;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i14) {
        return m9760a(i14);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return m9761b();
    }

    @Override // java.lang.CharSequence
    @NotNull
    public CharSequence subSequence(int startIndex, int endIndex) {
        return toString().subSequence(startIndex, endIndex);
    }

    @Override // java.lang.CharSequence
    @NotNull
    public String toString() {
        C2551w0 c2551w0 = this.buffer;
        if (c2551w0 == null) {
            return this.text.toString();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.text, 0, this.bufStart);
        c2551w0.m9763a(sb4);
        CharSequence charSequence = this.text;
        sb4.append(charSequence, this.bufEnd, charSequence.length());
        return sb4.toString();
    }
}
