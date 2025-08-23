package okio.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import okio.ByteString;
import okio.C90427SegmentedByteString;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: SegmentedByteString.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a-\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u0017\u0010\u000e\u001a\u00020\u000f*\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0080\b\u001a\r\u0010\u0012\u001a\u00020\u0001*\u00020\bH\u0080\b\u001a\r\u0010\u0013\u001a\u00020\u0001*\u00020\bH\u0080\b\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0080\b\u001a-\u0010\u0017\u001a\u00020\u000f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a-\u0010\u0017\u001a\u00020\u000f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u001d\u0010\u001a\u001a\u00020\u0019*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\b\u001a\r\u0010\u001d\u001a\u00020\u000b*\u00020\bH\u0080\b\u001a%\u0010\u001e\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a]\u0010!\u001a\u00020\u0007*\u00020\b2K\u0010\"\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070#H\u0080\bø\u0001\u0000\u001aj\u0010!\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012K\u0010\"\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070#H\u0082\b\u001a\u0014\u0010'\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006("}, m122960d2 = {"binarySearch", "", "", "value", "fromIndex", "toIndex", "commonCopyInto", "", "Lokio/SegmentedByteString;", "offset", "target", "", "targetOffset", "byteCount", "commonEquals", "", "other", "", "commonGetSize", "commonHashCode", "commonInternalGet", "", "pos", "commonRangeEquals", "otherOffset", "Lokio/ByteString;", "commonSubstring", "beginIndex", "endIndex", "commonToByteArray", "commonWrite", "buffer", "Lokio/Buffer;", "forEachSegment", "action", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "data", "segment", "okio"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* loaded from: classes11.dex */
public final class SegmentedByteString {
    public static final int binarySearch(@NotNull int[] iArr, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i17 = i16 - 1;
        while (i15 <= i17) {
            int i18 = (i15 + i17) >>> 1;
            int i19 = iArr[i18];
            if (i19 < i14) {
                i15 = i18 + 1;
            } else {
                if (i19 <= i14) {
                    return i18;
                }
                i17 = i18 - 1;
            }
        }
        return (-i15) - 1;
    }

    public static final void commonCopyInto(@NotNull C90427SegmentedByteString c90427SegmentedByteString, int i14, @NotNull byte[] target, int i15, int i16) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        long j14 = i16;
        okio.SegmentedByteString.checkOffsetAndCount(c90427SegmentedByteString.size(), i14, j14);
        okio.SegmentedByteString.checkOffsetAndCount(target.length, i15, j14);
        int i17 = i16 + i14;
        int iSegment = segment(c90427SegmentedByteString, i14);
        while (i14 < i17) {
            int i18 = iSegment == 0 ? 0 : c90427SegmentedByteString.getDirectory()[iSegment - 1];
            int i19 = c90427SegmentedByteString.getDirectory()[iSegment] - i18;
            int i24 = c90427SegmentedByteString.getDirectory()[c90427SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i17, i19 + i18) - i14;
            int i25 = i24 + (i14 - i18);
            ArraysKt___ArraysJvmKt.m123149g(c90427SegmentedByteString.getSegments()[iSegment], target, i15, i25, i25 + iMin);
            i15 += iMin;
            i14 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(@NotNull C90427SegmentedByteString c90427SegmentedByteString, Object obj) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        if (obj == c90427SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c90427SegmentedByteString.size() && c90427SegmentedByteString.rangeEquals(0, byteString, 0, c90427SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(@NotNull C90427SegmentedByteString c90427SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        return c90427SegmentedByteString.getDirectory()[c90427SegmentedByteString.getSegments().length - 1];
    }

    public static final int commonHashCode(@NotNull C90427SegmentedByteString c90427SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        int hashCode = c90427SegmentedByteString.getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = c90427SegmentedByteString.getSegments().length;
        int i14 = 0;
        int i15 = 1;
        int i16 = 0;
        while (i14 < length) {
            int i17 = c90427SegmentedByteString.getDirectory()[length + i14];
            int i18 = c90427SegmentedByteString.getDirectory()[i14];
            byte[] bArr = c90427SegmentedByteString.getSegments()[i14];
            int i19 = (i18 - i16) + i17;
            while (i17 < i19) {
                i15 = (i15 * 31) + bArr[i17];
                i17++;
            }
            i14++;
            i16 = i18;
        }
        c90427SegmentedByteString.setHashCode$okio(i15);
        return i15;
    }

    public static final byte commonInternalGet(@NotNull C90427SegmentedByteString c90427SegmentedByteString, int i14) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c90427SegmentedByteString.getDirectory()[c90427SegmentedByteString.getSegments().length - 1], i14, 1L);
        int iSegment = segment(c90427SegmentedByteString, i14);
        return c90427SegmentedByteString.getSegments()[iSegment][(i14 - (iSegment == 0 ? 0 : c90427SegmentedByteString.getDirectory()[iSegment - 1])) + c90427SegmentedByteString.getDirectory()[c90427SegmentedByteString.getSegments().length + iSegment]];
    }

    public static final boolean commonRangeEquals(@NotNull C90427SegmentedByteString c90427SegmentedByteString, int i14, @NotNull ByteString other, int i15, int i16) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i14 < 0 || i14 > c90427SegmentedByteString.size() - i16) {
            return false;
        }
        int i17 = i16 + i14;
        int iSegment = segment(c90427SegmentedByteString, i14);
        while (i14 < i17) {
            int i18 = iSegment == 0 ? 0 : c90427SegmentedByteString.getDirectory()[iSegment - 1];
            int i19 = c90427SegmentedByteString.getDirectory()[iSegment] - i18;
            int i24 = c90427SegmentedByteString.getDirectory()[c90427SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i17, i19 + i18) - i14;
            if (!other.rangeEquals(i15, c90427SegmentedByteString.getSegments()[iSegment], i24 + (i14 - i18), iMin)) {
                return false;
            }
            i15 += iMin;
            i14 += iMin;
            iSegment++;
        }
        return true;
    }

    @NotNull
    public static final ByteString commonSubstring(@NotNull C90427SegmentedByteString c90427SegmentedByteString, int i14, int i15) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c90427SegmentedByteString, i15);
        if (i14 < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i14 + " < 0").toString());
        }
        if (iResolveDefaultParameter > c90427SegmentedByteString.size()) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " > length(" + c90427SegmentedByteString.size() + ')').toString());
        }
        int i16 = iResolveDefaultParameter - i14;
        if (i16 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " < beginIndex=" + i14).toString());
        }
        if (i14 == 0 && iResolveDefaultParameter == c90427SegmentedByteString.size()) {
            return c90427SegmentedByteString;
        }
        if (i14 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c90427SegmentedByteString, i14);
        int iSegment2 = segment(c90427SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) ArraysKt___ArraysJvmKt.m123160r(c90427SegmentedByteString.getSegments(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i17 = iSegment;
            int i18 = 0;
            while (true) {
                iArr[i18] = Math.min(c90427SegmentedByteString.getDirectory()[i17] - i14, i16);
                int i19 = i18 + 1;
                iArr[i18 + bArr.length] = c90427SegmentedByteString.getDirectory()[c90427SegmentedByteString.getSegments().length + i17];
                if (i17 == iSegment2) {
                    break;
                }
                i17++;
                i18 = i19;
            }
        }
        int i24 = iSegment != 0 ? c90427SegmentedByteString.getDirectory()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i14 - i24);
        return new C90427SegmentedByteString(bArr, iArr);
    }

    @NotNull
    public static final byte[] commonToByteArray(@NotNull C90427SegmentedByteString c90427SegmentedByteString) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        byte[] bArr = new byte[c90427SegmentedByteString.size()];
        int length = c90427SegmentedByteString.getSegments().length;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < length) {
            int i17 = c90427SegmentedByteString.getDirectory()[length + i14];
            int i18 = c90427SegmentedByteString.getDirectory()[i14];
            int i19 = i18 - i15;
            ArraysKt___ArraysJvmKt.m123149g(c90427SegmentedByteString.getSegments()[i14], bArr, i16, i17, i17 + i19);
            i16 += i19;
            i14++;
            i15 = i18;
        }
        return bArr;
    }

    public static final void commonWrite(@NotNull C90427SegmentedByteString c90427SegmentedByteString, @NotNull Buffer buffer, int i14, int i15) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i16 = i14 + i15;
        int iSegment = segment(c90427SegmentedByteString, i14);
        while (i14 < i16) {
            int i17 = iSegment == 0 ? 0 : c90427SegmentedByteString.getDirectory()[iSegment - 1];
            int i18 = c90427SegmentedByteString.getDirectory()[iSegment] - i17;
            int i19 = c90427SegmentedByteString.getDirectory()[c90427SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i16, i18 + i17) - i14;
            int i24 = i19 + (i14 - i17);
            Segment segment = new Segment(c90427SegmentedByteString.getSegments()[iSegment], i24, i24 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                Intrinsics.m123812g(segment2);
                Segment segment3 = segment2.prev;
                Intrinsics.m123812g(segment3);
                segment3.push(segment);
            }
            i14 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + i15);
    }

    public static final void forEachSegment(@NotNull C90427SegmentedByteString c90427SegmentedByteString, @NotNull Function3<? super byte[], ? super Integer, ? super Integer, Unit> action) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int length = c90427SegmentedByteString.getSegments().length;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int i16 = c90427SegmentedByteString.getDirectory()[length + i14];
            int i17 = c90427SegmentedByteString.getDirectory()[i14];
            action.invoke(c90427SegmentedByteString.getSegments()[i14], Integer.valueOf(i16), Integer.valueOf(i17 - i15));
            i14++;
            i15 = i17;
        }
    }

    public static final int segment(@NotNull C90427SegmentedByteString c90427SegmentedByteString, int i14) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c90427SegmentedByteString.getDirectory(), i14 + 1, 0, c90427SegmentedByteString.getSegments().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private static final void forEachSegment(C90427SegmentedByteString c90427SegmentedByteString, int i14, int i15, Function3<? super byte[], ? super Integer, ? super Integer, Unit> function3) {
        int iSegment = segment(c90427SegmentedByteString, i14);
        while (i14 < i15) {
            int i16 = iSegment == 0 ? 0 : c90427SegmentedByteString.getDirectory()[iSegment - 1];
            int i17 = c90427SegmentedByteString.getDirectory()[iSegment] - i16;
            int i18 = c90427SegmentedByteString.getDirectory()[c90427SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i15, i17 + i16) - i14;
            function3.invoke(c90427SegmentedByteString.getSegments()[iSegment], Integer.valueOf(i18 + (i14 - i16)), Integer.valueOf(iMin));
            i14 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(@NotNull C90427SegmentedByteString c90427SegmentedByteString, int i14, @NotNull byte[] other, int i15, int i16) {
        Intrinsics.checkNotNullParameter(c90427SegmentedByteString, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i14 < 0 || i14 > c90427SegmentedByteString.size() - i16 || i15 < 0 || i15 > other.length - i16) {
            return false;
        }
        int i17 = i16 + i14;
        int iSegment = segment(c90427SegmentedByteString, i14);
        while (i14 < i17) {
            int i18 = iSegment == 0 ? 0 : c90427SegmentedByteString.getDirectory()[iSegment - 1];
            int i19 = c90427SegmentedByteString.getDirectory()[iSegment] - i18;
            int i24 = c90427SegmentedByteString.getDirectory()[c90427SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i17, i19 + i18) - i14;
            if (!okio.SegmentedByteString.arrayRangeEquals(c90427SegmentedByteString.getSegments()[iSegment], i24 + (i14 - i18), other, i15, iMin)) {
                return false;
            }
            i15 += iMin;
            i14 += iMin;
            iSegment++;
        }
        return true;
    }
}
