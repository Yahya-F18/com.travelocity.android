package okio;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;

/* compiled from: Util.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a0\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0000\u001a \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0015H\u0000\u001a\u0019\u0010\u0017\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0015H\u0080\b\u001a\u0019\u0010\u0017\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0001H\u0080\b\u001a\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0000\u001a\u0015\u0010\u001a\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\f\u001a\u0015\u0010\u001a\u001a\u00020\u0015*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0080\f\u001a\u0015\u0010\u001a\u001a\u00020\u0015*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0015H\u0080\f\u001a\u0015\u0010\u001d\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u0001H\u0080\f\u001a\u0014\u0010\u0018\u001a\u00020\u0001*\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0018\u001a\u00020\u0001*\u00020 2\u0006\u0010!\u001a\u00020\u0001H\u0000\u001a\f\u0010\"\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\f\u0010\"\u001a\u00020\u0015*\u00020\u0015H\u0000\u001a\f\u0010\"\u001a\u00020#*\u00020#H\u0000\u001a\u0015\u0010$\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0001H\u0080\f\u001a\u0015\u0010%\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\f\u001a\u0015\u0010&\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\f\u001a\f\u0010'\u001a\u00020(*\u00020\u001bH\u0000\u001a\f\u0010'\u001a\u00020(*\u00020\u0001H\u0000\u001a\f\u0010'\u001a\u00020(*\u00020\u0015H\u0000\u001a\u0015\u0010)\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0080\f\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0004\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006*"}, m122960d2 = {"DEFAULT__ByteString_size", "", "getDEFAULT__ByteString_size", "()I", "DEFAULT__new_UnsafeCursor", "Lokio/Buffer$UnsafeCursor;", "getDEFAULT__new_UnsafeCursor$annotations", "()V", "getDEFAULT__new_UnsafeCursor", "()Lokio/Buffer$UnsafeCursor;", "arrayRangeEquals", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "aOffset", "b", "bOffset", "byteCount", "checkOffsetAndCount", "", "size", "", "offset", "minOf", "resolveDefaultParameter", "unsafeCursor", "and", "", "other", "leftRotate", "bitCount", "sizeParam", "Lokio/ByteString;", "position", "reverseBytes", "", "rightRotate", "shl", "shr", "toHexString", "", "xor", "okio"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: okio.-SegmentedByteString, reason: invalid class name */
/* loaded from: classes11.dex */
public final class SegmentedByteString {

    @NotNull
    private static final Buffer.UnsafeCursor DEFAULT__new_UnsafeCursor = new Buffer.UnsafeCursor();
    private static final int DEFAULT__ByteString_size = -1234567890;

    public static final int and(byte b14, int i14) {
        return b14 & i14;
    }

    public static final boolean arrayRangeEquals(@NotNull byte[] a14, int i14, @NotNull byte[] b14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        for (int i17 = 0; i17 < i16; i17++) {
            if (a14[i17 + i14] != b14[i17 + i15]) {
                return false;
            }
        }
        return true;
    }

    public static final void checkOffsetAndCount(long j14, long j15, long j16) {
        if ((j15 | j16) < 0 || j15 > j14 || j14 - j15 < j16) {
            throw new ArrayIndexOutOfBoundsException("size=" + j14 + " offset=" + j15 + " byteCount=" + j16);
        }
    }

    public static final int getDEFAULT__ByteString_size() {
        return DEFAULT__ByteString_size;
    }

    @NotNull
    public static final Buffer.UnsafeCursor getDEFAULT__new_UnsafeCursor() {
        return DEFAULT__new_UnsafeCursor;
    }

    public static final int leftRotate(int i14, int i15) {
        return (i14 >>> (32 - i15)) | (i14 << i15);
    }

    public static final long minOf(long j14, int i14) {
        return Math.min(j14, i14);
    }

    @NotNull
    public static final Buffer.UnsafeCursor resolveDefaultParameter(@NotNull Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return unsafeCursor == DEFAULT__new_UnsafeCursor ? new Buffer.UnsafeCursor() : unsafeCursor;
    }

    public static final int reverseBytes(int i14) {
        return ((i14 & SuggestionResultType.REGION) << 24) | (((-16777216) & i14) >>> 24) | ((16711680 & i14) >>> 8) | ((65280 & i14) << 8);
    }

    public static final long rightRotate(long j14, int i14) {
        return (j14 << (64 - i14)) | (j14 >>> i14);
    }

    public static final int shl(byte b14, int i14) {
        return b14 << i14;
    }

    public static final int shr(byte b14, int i14) {
        return b14 >> i14;
    }

    @NotNull
    public static final String toHexString(byte b14) {
        return C41405k.m130414s(new char[]{okio.internal.ByteString.getHEX_DIGIT_CHARS()[(b14 >> 4) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[b14 & 15]});
    }

    public static final byte xor(byte b14, byte b15) {
        return (byte) (b14 ^ b15);
    }

    public static final long and(byte b14, long j14) {
        return b14 & j14;
    }

    public static final long minOf(int i14, long j14) {
        return Math.min(i14, j14);
    }

    public static final int resolveDefaultParameter(@NotNull ByteString byteString, int i14) {
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        return i14 == DEFAULT__ByteString_size ? byteString.size() : i14;
    }

    public static final long reverseBytes(long j14) {
        return ((j14 & 255) << 56) | (((-72057594037927936L) & j14) >>> 56) | ((71776119061217280L & j14) >>> 40) | ((280375465082880L & j14) >>> 24) | ((1095216660480L & j14) >>> 8) | ((4278190080L & j14) << 8) | ((16711680 & j14) << 24) | ((65280 & j14) << 40);
    }

    public static final long and(int i14, long j14) {
        return i14 & j14;
    }

    public static final int resolveDefaultParameter(@NotNull byte[] bArr, int i14) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return i14 == DEFAULT__ByteString_size ? bArr.length : i14;
    }

    public static final short reverseBytes(short s14) {
        return (short) (((s14 & 255) << 8) | ((65280 & s14) >>> 8));
    }

    @NotNull
    public static final String toHexString(int i14) {
        if (i14 == 0) {
            return "0";
        }
        int i15 = 0;
        char[] cArr = {okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i14 >> 28) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i14 >> 24) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i14 >> 20) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i14 >> 16) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i14 >> 12) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i14 >> 8) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i14 >> 4) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[i14 & 15]};
        while (i15 < 8 && cArr[i15] == '0') {
            i15++;
        }
        return C41405k.m130415t(cArr, i15, 8);
    }

    @NotNull
    public static final String toHexString(long j14) {
        if (j14 == 0) {
            return "0";
        }
        int i14 = 0;
        char[] cArr = {okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 60) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 56) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 52) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 48) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 44) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 40) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 36) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 32) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 28) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 24) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 20) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 16) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 12) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 8) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j14 >> 4) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) (j14 & 15)]};
        while (i14 < 16 && cArr[i14] == '0') {
            i14++;
        }
        return C41405k.m130415t(cArr, i14, 16);
    }

    public static /* synthetic */ void getDEFAULT__new_UnsafeCursor$annotations() {
    }
}
