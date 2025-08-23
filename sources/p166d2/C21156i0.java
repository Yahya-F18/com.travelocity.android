package p166d2;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GapBuffer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\u0005R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001d¨\u0006 "}, m122960d2 = {"Ld2/i0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "", "start", "end", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IILjava/lang/String;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)C", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getText", "setText", "Ld2/o;", "b", "Ld2/o;", "buffer", "I", "bufStart", "d", "bufEnd", "()I", "length", "e", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.i0 */
/* loaded from: classes.dex */
public final class C21156i0 {

    /* renamed from: f */
    public static final int f72927f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String text;

    /* renamed from: b, reason: from kotlin metadata */
    public C21167o buffer;

    /* renamed from: c, reason: from kotlin metadata */
    public int bufStart = -1;

    /* renamed from: d, reason: from kotlin metadata */
    public int bufEnd = -1;

    public C21156i0(@NotNull String str) {
        this.text = str;
    }

    /* renamed from: a */
    public final char m62076a(int index) {
        C21167o c21167o = this.buffer;
        if (c21167o == null) {
            return this.text.charAt(index);
        }
        if (index < this.bufStart) {
            return this.text.charAt(index);
        }
        int iM62118e = c21167o.m62118e();
        int i14 = this.bufStart;
        return index < iM62118e + i14 ? c21167o.m62117d(index - i14) : this.text.charAt(index - ((iM62118e - this.bufEnd) + i14));
    }

    /* renamed from: b */
    public final int m62077b() {
        C21167o c21167o = this.buffer;
        return c21167o == null ? this.text.length() : (this.text.length() - (this.bufEnd - this.bufStart)) + c21167o.m62118e();
    }

    /* renamed from: c */
    public final void m62078c(int start, int end, @NotNull String text) {
        if (start > end) {
            throw new IllegalArgumentException(("start index must be less than or equal to end index: " + start + " > " + end).toString());
        }
        if (start < 0) {
            throw new IllegalArgumentException(("start must be non-negative, but was " + start).toString());
        }
        C21167o c21167o = this.buffer;
        if (c21167o != null) {
            int i14 = this.bufStart;
            int i15 = start - i14;
            int i16 = end - i14;
            if (i15 >= 0 && i16 <= c21167o.m62118e()) {
                c21167o.m62120g(i15, i16, text);
                return;
            }
            this.text = toString();
            this.buffer = null;
            this.bufStart = -1;
            this.bufEnd = -1;
            m62078c(start, end, text);
            return;
        }
        int iMax = Math.max(SuggestionResultType.REGION, text.length() + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(start, 64);
        int iMin2 = Math.min(this.text.length() - end, 64);
        int i17 = start - iMin;
        C21171q.m62125a(this.text, cArr, 0, i17, start);
        int i18 = iMax - iMin2;
        int i19 = iMin2 + end;
        C21171q.m62125a(this.text, cArr, i18, end, i19);
        C21169p.m62124b(text, cArr, iMin);
        this.buffer = new C21167o(cArr, iMin + text.length(), i18);
        this.bufStart = i17;
        this.bufEnd = i19;
    }

    @NotNull
    public String toString() {
        C21167o c21167o = this.buffer;
        if (c21167o == null) {
            return this.text;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append((CharSequence) this.text, 0, this.bufStart);
        c21167o.m62114a(sb4);
        String str = this.text;
        sb4.append((CharSequence) str, this.bufEnd, str.length());
        return sb4.toString();
    }
}
