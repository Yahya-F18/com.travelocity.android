package p761y1;

import android.text.Layout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: LayoutHelper.android.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0011J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010,R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010,R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00101R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00104R\u0017\u00109\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b7\u00108¨\u0006:"}, m122960d2 = {"Ly1/b0;", "", "Landroid/text/Layout;", "layout", "<init>", "(Landroid/text/Layout;)V", "", "paragraphIndex", "Ljava/text/Bidi;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/text/Bidi;", "offset", "", "upstream", PhoneLaunchActivity.TAG, "(IZ)I", "h", "(I)I", "j", "(I)Z", "usePrimaryDirection", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IZZ)F", "lineIndex", "e", "", "Ly1/b0$a;", "d", "(I)[Ly1/b0$a;", "", "i", "(C)Z", "primary", "b", "(IZ)F", "lineEnd", "lineStart", "k", "(II)I", "Landroid/text/Layout;", "getLayout", "()Landroid/text/Layout;", "", "Ljava/util/List;", "paragraphEnds", "", "paragraphBidi", "", "[Z", "bidiProcessedParagraphs", "", "[C", "tmpBuffer", "I", "getParagraphCount", "()I", "paragraphCount", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y1.b0 */
/* loaded from: classes.dex */
public final class C84538b0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Layout layout;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> paragraphEnds;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<Bidi> paragraphBidi;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final boolean[] bidiProcessedParagraphs;

    /* renamed from: e, reason: from kotlin metadata */
    public char[] tmpBuffer;

    /* renamed from: f, reason: from kotlin metadata */
    public final int paragraphCount;

    /* compiled from: LayoutHelper.android.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ly1/b0$a;", "", "", "start", "end", "", "isRtl", "<init>", "(IIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: y1.b0$a, reason: from toString */
    public static final /* data */ class BidiRun {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int start;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int end;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isRtl;

        public BidiRun(int i14, int i15, boolean z14) {
            this.start = i14;
            this.end = i15;
            this.isRtl = z14;
        }

        /* renamed from: a, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* renamed from: b, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getIsRtl() {
            return this.isRtl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BidiRun)) {
                return false;
            }
            BidiRun bidiRun = (BidiRun) other;
            return this.start == bidiRun.start && this.end == bidiRun.end && this.isRtl == bidiRun.isRtl;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31) + Boolean.hashCode(this.isRtl);
        }

        @NotNull
        public String toString() {
            return "BidiRun(start=" + this.start + ", end=" + this.end + ", isRtl=" + this.isRtl + ')';
        }
    }

    public C84538b0(@NotNull Layout layout) {
        this.layout = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iK0 = StringsKt.m130333k0(this.layout.getText(), '\n', length, false, 4, null);
            length = iK0 < 0 ? this.layout.getText().length() : iK0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.layout.getText().length());
        this.paragraphEnds = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i14 = 0; i14 < size; i14++) {
            arrayList2.add(null);
        }
        this.paragraphBidi = arrayList2;
        this.bidiProcessedParagraphs = new boolean[this.paragraphEnds.size()];
        this.paragraphCount = this.paragraphEnds.size();
    }

    /* renamed from: g */
    public static /* synthetic */ int m266064g(C84538b0 c84538b0, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        return c84538b0.m266070f(i14, z14);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.text.Bidi m266065a(int r11) {
        /*
            r10 = this;
            boolean[] r0 = r10.bidiProcessedParagraphs
            boolean r0 = r0[r11]
            if (r0 == 0) goto Lf
            java.util.List<java.text.Bidi> r10 = r10.paragraphBidi
            java.lang.Object r10 = r10.get(r11)
            java.text.Bidi r10 = (java.text.Bidi) r10
            return r10
        Lf:
            r0 = 0
            if (r11 != 0) goto L14
            r1 = r0
            goto L22
        L14:
            java.util.List<java.lang.Integer> r1 = r10.paragraphEnds
            int r2 = r11 + (-1)
            java.lang.Object r1 = r1.get(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
        L22:
            java.util.List<java.lang.Integer> r2 = r10.paragraphEnds
            java.lang.Object r2 = r2.get(r11)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r8 = r2 - r1
            char[] r3 = r10.tmpBuffer
            if (r3 == 0) goto L3a
            int r4 = r3.length
            if (r4 >= r8) goto L38
            goto L3a
        L38:
            r4 = r3
            goto L3d
        L3a:
            char[] r3 = new char[r8]
            goto L38
        L3d:
            android.text.Layout r3 = r10.layout
            java.lang.CharSequence r3 = r3.getText()
            android.text.TextUtils.getChars(r3, r1, r2, r4, r0)
            boolean r0 = java.text.Bidi.requiresBidi(r4, r0, r8)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L60
            boolean r9 = r10.m266073j(r11)
            java.text.Bidi r3 = new java.text.Bidi
            r6 = 0
            r7 = 0
            r5 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            int r0 = r3.getRunCount()
            if (r0 != r2) goto L61
        L60:
            r3 = r1
        L61:
            java.util.List<java.text.Bidi> r0 = r10.paragraphBidi
            r0.set(r11, r3)
            boolean[] r0 = r10.bidiProcessedParagraphs
            r0[r11] = r2
            if (r3 == 0) goto L73
            char[] r11 = r10.tmpBuffer
            if (r4 != r11) goto L72
            r4 = r1
            goto L73
        L72:
            r4 = r11
        L73:
            r10.tmpBuffer = r4
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p761y1.C84538b0.m266065a(int):java.text.Bidi");
    }

    /* renamed from: b */
    public final float m266066b(int offset, boolean primary) {
        int iM123974l = C41123b.m123974l(offset, this.layout.getLineEnd(this.layout.getLineForOffset(offset)));
        return primary ? this.layout.getPrimaryHorizontal(iM123974l) : this.layout.getSecondaryHorizontal(iM123974l);
    }

    /* renamed from: c */
    public final float m266067c(int offset, boolean usePrimaryDirection, boolean upstream) {
        int iM266074k = offset;
        if (!upstream) {
            return m266066b(offset, usePrimaryDirection);
        }
        int iM266059a = C84535a0.m266059a(this.layout, iM266074k, upstream);
        int lineStart = this.layout.getLineStart(iM266059a);
        int lineEnd = this.layout.getLineEnd(iM266059a);
        if (iM266074k != lineStart && iM266074k != lineEnd) {
            return m266066b(offset, usePrimaryDirection);
        }
        if (iM266074k == 0 || iM266074k == this.layout.getText().length()) {
            return m266066b(offset, usePrimaryDirection);
        }
        int iM266070f = m266070f(iM266074k, upstream);
        boolean zM266073j = m266073j(iM266070f);
        int iM266074k2 = m266074k(lineEnd, lineStart);
        int iM266071h = m266071h(iM266070f);
        int i14 = lineStart - iM266071h;
        int i15 = iM266074k2 - iM266071h;
        Bidi bidiM266065a = m266065a(iM266070f);
        Bidi bidiCreateLineBidi = bidiM266065a != null ? bidiM266065a.createLineBidi(i14, i15) : null;
        boolean z14 = false;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = this.layout.isRtlCharAt(lineStart);
            if (usePrimaryDirection || zM266073j == zIsRtlCharAt) {
                zM266073j = !zM266073j;
            }
            if (iM266074k == lineStart) {
                z14 = zM266073j;
            } else if (!zM266073j) {
                z14 = true;
            }
            Layout layout = this.layout;
            return z14 ? layout.getLineLeft(iM266059a) : layout.getLineRight(iM266059a);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        BidiRun[] bidiRunArr = new BidiRun[runCount];
        for (int i16 = 0; i16 < runCount; i16++) {
            bidiRunArr[i16] = new BidiRun(bidiCreateLineBidi.getRunStart(i16) + lineStart, bidiCreateLineBidi.getRunLimit(i16) + lineStart, bidiCreateLineBidi.getRunLevel(i16) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i17 = 0; i17 < runCount2; i17++) {
            bArr[i17] = (byte) bidiCreateLineBidi.getRunLevel(i17);
        }
        Bidi.reorderVisually(bArr, 0, bidiRunArr, 0, runCount);
        int i18 = -1;
        if (iM266074k == lineStart) {
            int i19 = 0;
            while (true) {
                if (i19 >= runCount) {
                    break;
                }
                if (bidiRunArr[i19].getStart() == iM266074k) {
                    i18 = i19;
                    break;
                }
                i19++;
            }
            BidiRun bidiRun = bidiRunArr[i18];
            if (usePrimaryDirection || zM266073j == bidiRun.getIsRtl()) {
                zM266073j = !zM266073j;
            }
            return (i18 == 0 && zM266073j) ? this.layout.getLineLeft(iM266059a) : (i18 != ArraysKt___ArraysKt.m123251d0(bidiRunArr) || zM266073j) ? zM266073j ? this.layout.getPrimaryHorizontal(bidiRunArr[i18 - 1].getStart()) : this.layout.getPrimaryHorizontal(bidiRunArr[i18 + 1].getStart()) : this.layout.getLineRight(iM266059a);
        }
        if (iM266074k > iM266074k2) {
            iM266074k = m266074k(iM266074k, lineStart);
        }
        int i24 = 0;
        while (true) {
            if (i24 >= runCount) {
                break;
            }
            if (bidiRunArr[i24].getEnd() == iM266074k) {
                i18 = i24;
                break;
            }
            i24++;
        }
        BidiRun bidiRun2 = bidiRunArr[i18];
        if (!usePrimaryDirection && zM266073j != bidiRun2.getIsRtl()) {
            zM266073j = !zM266073j;
        }
        return (i18 == 0 && zM266073j) ? this.layout.getLineLeft(iM266059a) : (i18 != ArraysKt___ArraysKt.m123251d0(bidiRunArr) || zM266073j) ? zM266073j ? this.layout.getPrimaryHorizontal(bidiRunArr[i18 - 1].getEnd()) : this.layout.getPrimaryHorizontal(bidiRunArr[i18 + 1].getEnd()) : this.layout.getLineRight(iM266059a);
    }

    @NotNull
    /* renamed from: d */
    public final BidiRun[] m266068d(int lineIndex) {
        Bidi bidiCreateLineBidi;
        int lineStart = this.layout.getLineStart(lineIndex);
        int lineEnd = this.layout.getLineEnd(lineIndex);
        int iM266064g = m266064g(this, lineStart, false, 2, null);
        int iM266071h = m266071h(iM266064g);
        int i14 = lineStart - iM266071h;
        int i15 = lineEnd - iM266071h;
        Bidi bidiM266065a = m266065a(iM266064g);
        if (bidiM266065a == null || (bidiCreateLineBidi = bidiM266065a.createLineBidi(i14, i15)) == null) {
            return new BidiRun[]{new BidiRun(lineStart, lineEnd, this.layout.isRtlCharAt(lineStart))};
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        BidiRun[] bidiRunArr = new BidiRun[runCount];
        for (int i16 = 0; i16 < runCount; i16++) {
            int runStart = bidiCreateLineBidi.getRunStart(i16) + lineStart;
            int runLimit = bidiCreateLineBidi.getRunLimit(i16) + lineStart;
            boolean z14 = true;
            if (bidiCreateLineBidi.getRunLevel(i16) % 2 != 1) {
                z14 = false;
            }
            bidiRunArr[i16] = new BidiRun(runStart, runLimit, z14);
        }
        return bidiRunArr;
    }

    /* renamed from: e */
    public final int m266069e(int lineIndex) {
        return m266074k(this.layout.getLineEnd(lineIndex), this.layout.getLineStart(lineIndex));
    }

    /* renamed from: f */
    public final int m266070f(int offset, boolean upstream) {
        int iM123526m = C41063f.m123526m(this.paragraphEnds, Integer.valueOf(offset), 0, 0, 6, null);
        int i14 = iM123526m < 0 ? -(iM123526m + 1) : iM123526m + 1;
        if (upstream && i14 > 0) {
            int i15 = i14 - 1;
            if (offset == this.paragraphEnds.get(i15).intValue()) {
                return i15;
            }
        }
        return i14;
    }

    /* renamed from: h */
    public final int m266071h(int paragraphIndex) {
        if (paragraphIndex == 0) {
            return 0;
        }
        return this.paragraphEnds.get(paragraphIndex - 1).intValue();
    }

    /* renamed from: i */
    public final boolean m266072i(char c14) {
        if (c14 == ' ' || c14 == '\n' || c14 == 5760) {
            return true;
        }
        return (Intrinsics.m123814i(c14, Segment.SIZE) >= 0 && Intrinsics.m123814i(c14, 8202) <= 0 && c14 != 8199) || c14 == 8287 || c14 == 12288;
    }

    /* renamed from: j */
    public final boolean m266073j(int paragraphIndex) {
        return this.layout.getParagraphDirection(this.layout.getLineForOffset(m266071h(paragraphIndex))) == -1;
    }

    /* renamed from: k */
    public final int m266074k(int lineEnd, int lineStart) {
        while (lineEnd > lineStart && m266072i(this.layout.getText().charAt(lineEnd - 1))) {
            lineEnd--;
        }
        return lineEnd;
    }
}
