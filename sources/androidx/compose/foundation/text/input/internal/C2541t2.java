package androidx.compose.foundation.text.input.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p724x1.C81433t0;
import p724x1.C81435u0;

/* compiled from: OffsetMappingCalculator.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u000eJ%\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001c\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/t2;", "", "<init>", "()V", "", "sourceStart", "sourceEnd", "newLength", "", "e", "(III)V", "offset", "Lx1/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)J", "b", "", "fromSource", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IZ)J", "opOffset", "untransformedLen", "transformedLen", "d", "(IIIIZ)J", "Landroidx/compose/foundation/text/input/internal/u2;", "[I", "ops", "I", "opsSize", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.t2 */
/* loaded from: classes.dex */
public final class C2541t2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public int[] ops = C2545u2.m9749a(10);

    /* renamed from: b, reason: from kotlin metadata */
    public int opsSize;

    /* renamed from: a */
    public final long m9741a(int offset, boolean fromSource) {
        int i14;
        int iMin;
        int[] iArr = this.ops;
        int i15 = this.opsSize;
        if (i15 >= 0) {
            if (fromSource) {
                iMin = offset;
                for (int i16 = 0; i16 < i15; i16++) {
                    int i17 = i16 * 3;
                    int i18 = iArr[i17];
                    int i19 = iArr[i17 + 1];
                    int i24 = iArr[i17 + 2];
                    long jM9744d = m9744d(iMin, i18, i19, i24, fromSource);
                    long jM9744d2 = m9744d(offset, i18, i19, i24, fromSource);
                    iMin = Math.min(C81433t0.m257767n(jM9744d), C81433t0.m257767n(jM9744d2));
                    offset = Math.max(C81433t0.m257762i(jM9744d), C81433t0.m257762i(jM9744d2));
                }
            } else {
                int i25 = i15 - 1;
                iMin = offset;
                while (-1 < i25) {
                    int i26 = i25 * 3;
                    int i27 = iArr[i26];
                    int i28 = iArr[i26 + 1];
                    int i29 = iArr[i26 + 2];
                    C2541t2 c2541t2 = this;
                    boolean z14 = fromSource;
                    long jM9744d3 = c2541t2.m9744d(iMin, i27, i28, i29, z14);
                    long jM9744d4 = c2541t2.m9744d(offset, i27, i28, i29, z14);
                    iMin = Math.min(C81433t0.m257767n(jM9744d3), C81433t0.m257767n(jM9744d4));
                    offset = Math.max(C81433t0.m257762i(jM9744d3), C81433t0.m257762i(jM9744d4));
                    i25--;
                    this = c2541t2;
                    fromSource = z14;
                }
            }
            i14 = offset;
            offset = iMin;
        } else {
            i14 = offset;
        }
        return C81435u0.m257778b(offset, i14);
    }

    /* renamed from: b */
    public final long m9742b(int offset) {
        return m9741a(offset, false);
    }

    /* renamed from: c */
    public final long m9743c(int offset) {
        return m9741a(offset, true);
    }

    /* renamed from: d */
    public final long m9744d(int offset, int opOffset, int untransformedLen, int transformedLen, boolean fromSource) {
        int i14 = fromSource ? untransformedLen : transformedLen;
        if (fromSource) {
            untransformedLen = transformedLen;
        }
        return offset < opOffset ? C81435u0.m257777a(offset) : offset == opOffset ? i14 == 0 ? C81435u0.m257778b(opOffset, untransformedLen + opOffset) : C81435u0.m257777a(opOffset) : offset < opOffset + i14 ? untransformedLen == 0 ? C81435u0.m257777a(opOffset) : C81435u0.m257778b(opOffset, untransformedLen + opOffset) : C81435u0.m257777a((offset - i14) + untransformedLen);
    }

    /* renamed from: e */
    public final void m9745e(int sourceStart, int sourceEnd, int newLength) {
        if (newLength < 0) {
            throw new IllegalArgumentException(("Expected newLen to be ≥ 0, was " + newLength).toString());
        }
        int iMin = Math.min(sourceStart, sourceEnd);
        int iMax = Math.max(iMin, sourceEnd) - iMin;
        if (iMax >= 2 || iMax != newLength) {
            int i14 = this.opsSize + 1;
            if (i14 > C2545u2.m9752d(this.ops)) {
                this.ops = C2545u2.m9751c(this.ops, Math.max(i14 * 2, C2545u2.m9752d(this.ops) * 2));
            }
            C2545u2.m9753e(this.ops, this.opsSize, iMin, iMax, newLength);
            this.opsSize = i14;
        }
    }
}
